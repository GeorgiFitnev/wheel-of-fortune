package com.example.wheel;

import java.util.ArrayList;
import java.util.List;

/** Per-player state, kept in the HTTP session. */
public class GameState {

    private int balance = WheelService.START_BALANCE;
    private final List<Integer> history = new ArrayList<>();

    public int getBalance() { return balance; }
    public void setBalance(int balance) { this.balance = balance; }

    public List<Integer> getHistory() { return history; }

    public void addResult(int number) {
        history.add(0, number);
        while (history.size() > 12) {
            history.remove(history.size() - 1);
        }
    }

    public void reset() {
        balance = WheelService.START_BALANCE;
        history.clear();
    }
}
