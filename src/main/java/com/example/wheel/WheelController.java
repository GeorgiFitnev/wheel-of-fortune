package com.example.wheel;

import com.example.wheel.Dtos.SpinRequest;
import com.example.wheel.Dtos.SpinResponse;
import com.example.wheel.Dtos.StateResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WheelController {

    private static final String SESSION_KEY = "gameState";

    private final WheelService service;

    public WheelController(WheelService service) {
        this.service = service;
    }

    @GetMapping("/state")
    public StateResponse state(HttpSession session) {
        return service.state(gameState(session));
    }

    @PostMapping("/spin")
    public SpinResponse spin(@RequestBody SpinRequest request, HttpSession session) {
        return service.spin(gameState(session), request.number(), request.bet());
    }

    @PostMapping("/reset")
    public StateResponse reset(HttpSession session) {
        GameState state = gameState(session);
        state.reset();
        return service.state(state);
    }

    private GameState gameState(HttpSession session) {
        GameState state = (GameState) session.getAttribute(SESSION_KEY);
        if (state == null) {
            state = new GameState();
            session.setAttribute(SESSION_KEY, state);
        }
        return state;
    }
}
