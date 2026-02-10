package PongGame.pong.engine;

import java.awt.Rectangle;

public class GameData {

    //volatile keyword guarantees the visibility of changes to other threads (reads and updates any changes in main memory)
    public volatile Rectangle ball = new Rectangle(392, 292, 15, 15);
    public volatile Rectangle paddleL = new Rectangle(10, 250, 15, 100);
    public volatile Rectangle paddleR = new Rectangle(775, 250, 15, 100);

    public int ballXSpeed = 5;
    public int ballYSpeed = 5;

    public int scoreL = 0;
    public int scoreR = 0;
    public void resetBall() {
        ball.x = 392;
        ball.y = 292;
        // Reversing the direction on reset
        ballXSpeed = (ballXSpeed > 0) ? -5 : 5;
        ballYSpeed = 5;
    }
}
