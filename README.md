# Wheel of Fortune (1–32) – Spring Boot

Requirements: Java 17+, Maven 3.6+

    mvn spring-boot:run

Open http://localhost:8080

## How it works
- The wheel has the numbers 1 to 32.
- You start with 1000 credits, pick a number and a bet, then spin.
- The result is drawn on the server (`SecureRandom`, 1–32), so the browser can't cheat.
- A correct pick returns the bet x 32 (a fair payout for a 1-in-32 chance).
- Game state lives in the HTTP session.

## API
| Method | Path        | Body                       |
|--------|-------------|----------------------------|
| GET    | /api/state  |                            |
| POST   | /api/spin   | `{"number": 7, "bet": 50}` |
| POST   | /api/reset  |                            |

Tests: `mvn test`
