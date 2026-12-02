package com.example.wheel;

import java.util.List;

public final class Dtos {
    private Dtos() {}

    /** Body of POST /api/spin. */
    public record SpinRequest(int number, int bet) {}

    /** Snapshot of the player's game. */
    public record StateResponse(int balance, List<Integer> history, int segments, int payoutMultiplier) {}

    /** Result of one spin. */
    public record SpinResponse(int result, boolean won, int payout, int balance, List<Integer> history) {}
}
