package com.example.wheel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.wheel.Dtos.SpinResponse;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

class WheelServiceTest {

    private final WheelService service = new WheelService();

    @Test
    void resultIsAlwaysBetween1And32() {
        GameState state = new GameState();
        state.setBalance(1_000_000);
        for (int i = 0; i < 2000; i++) {
            SpinResponse r = service.spin(state, 7, 1);
            assertTrue(r.result() >= 1 && r.result() <= 32);
        }
    }

    @Test
    void balanceMatchesOutcome() {
        GameState state = new GameState();
        SpinResponse r = service.spin(state, 5, 100);
        int expected = WheelService.START_BALANCE - 100 + (r.won() ? 100 * WheelService.PAYOUT_MULTIPLIER : 0);
        assertEquals(expected, r.balance());
    }

    @Test
    void rejectsNumbersOutsideRange() {
        GameState state = new GameState();
        assertThrows(ResponseStatusException.class, () -> service.spin(state, 0, 10));
        assertThrows(ResponseStatusException.class, () -> service.spin(state, 33, 10));
    }

    @Test
    void rejectsBetsAboveBalance() {
        GameState state = new GameState();
        assertThrows(ResponseStatusException.class, () -> service.spin(state, 1, 5000));
    }
}
