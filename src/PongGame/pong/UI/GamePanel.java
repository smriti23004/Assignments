package PongGame.pong.UI;
import PongGame.pong.engine.GameData;
import javax.swing.*;
import java.awt.*;
public class GamePanel extends JPanel{
    private final GameData data;

    public GamePanel(GameData data){
        this.data = data;
        this.setPreferredSize(new Dimension(800,600));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true); // this will prevent flcikering of screen
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);

        //drawing middle line
        g2.setStroke(new BasicStroke(2));
        g2.drawLine(400,0,400,600);

        g2.fillOval(data.ball.x, data.ball.y, data.ball.width, data.ball.height); // draw ball

        g2.fillRect(data.paddleL.x, data.paddleL.y, data.paddleL.width, data.paddleL.height);
        g2.fillRect(data.paddleR.x, data.paddleR.y, data.paddleR.width, data.paddleR.height);


        //scores
        g2.setFont(new Font("Monospaced", Font.BOLD, 50));
        g2.drawString(String.valueOf(data.scoreL), 300, 50);
        g2.drawString(String.valueOf(data.scoreR), 460, 50);

    }

}

