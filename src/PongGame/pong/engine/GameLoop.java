package PongGame.pong.engine;
import PongGame.pong.UI.GamePanel;
import PongGame.pong.UI.InputHandler;
import java.awt.event.KeyEvent;

public class GameLoop implements Runnable {
    private final GameData data;
    private final GamePanel panel;
    private final InputHandler input ;
    private boolean running = true;

    public GameLoop(GameData data,GamePanel panel , InputHandler input){
        this.data=data;
        this.panel = panel;
        this.input = input;
    }

    @Override
    public void run(){
        while(running){
            updatePhysics();
            panel.repaint(); //refresh the UI

            try{
                Thread.sleep(16);
            } catch (InterruptedException e) {
                running=false;
            }
        }
    }
    private void updatePhysics(){

        if(input.isPressed(KeyEvent.VK_W) && data.paddleL.y>0) data.paddleL.y -=7;
        if (input.isPressed(KeyEvent.VK_S) && data.paddleL.y < 500) data.paddleL.y += 7;
        if (input.isPressed(KeyEvent.VK_UP) && data.paddleR.y > 0) data.paddleR.y -= 7;
        if (input.isPressed(KeyEvent.VK_DOWN) && data.paddleR.y < 500) data.paddleR.y += 7;

        //ball movement
        data.ball.x +=data.ballXSpeed;
        data.ball.y+= data.ballYSpeed;

        //dealing with top and bottom collisions
        if(data.ball.y<=0||data.ball.y>=585){
            data.ballYSpeed*=-1;
        }

        // Paddle Collisions
        if (data.ball.intersects(data.paddleL)) {
            data.ballXSpeed = Math.abs(data.ballXSpeed); // Force move RIGHT
            data.ball.x = data.paddleL.x + data.paddleL.width + 1; // Nudge out
            data.ballXSpeed += 1; // Optional speed boost
        }

        if (data.ball.intersects(data.paddleR)) {
            data.ballXSpeed = -Math.abs(data.ballXSpeed); // Force move LEFT
            data.ball.x = data.paddleR.x - data.ball.width - 1; // Nudge out
            data.ballXSpeed -= 1; // Optional speed boost
        }
        //this will increase the scores and update it
        if(data.ball.x<0){
            data.scoreR++;
            data.resetBall();//right wins
        } else if (data.ball.x>800) {
            data.scoreL++;
            data.resetBall();//left wins

        }

    }



}
