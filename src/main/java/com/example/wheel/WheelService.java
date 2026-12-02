package com.example.wheel;

import com.example.wheel.Dtos.SpinResponse;
import com.example.wheel.Dtos.StateResponse;
import java.security.SecureRandom;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class WheelService {

    /** The wheel has the numbers 1..32. */
    public static final int SEGMENTS = 32;
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 32;
    public static final int START_BALANCE = 1000;
    /** A winning bet returns the stake times this value (31 profit per 1 staked, a fair 32-way bet). */
    public static final int PAYOUT_MULTIPLIER = 32;

    private final SecureRandom random = new SecureRandom();

    public StateResponse state(GameState state) {
        return new StateResponse(state.getBalance(), List.copyOf(state.getHistory()), SEGMENTS, PAYOUT_MULTIPLIER);
    }

    public SpinResponse spin(GameState state, int number, int bet) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Pick a number from " + MIN_NUMBER + " to " + MAX_NUMBER + ".");
        }
        if (bet <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bet must be at least 1.");
        }
        if (bet > state.getBalance()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Not enough credits for that bet.");
        }

        // nextInt(32) -> 0..31, shifted to 1..32
        int result = random.nextInt(SEGMENTS) + 1;
        boolean won = result == number;
        int payout = won ? bet * PAYOUT_MULTIPLIER : 0;

        state.setBalance(state.getBalance() - bet + payout);
        state.addResult(result);

        return new SpinResponse(result, won, payout, state.getBalance(), List.copyOf(state.getHistory()));
    }
}
