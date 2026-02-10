package PongGame.pong.Main;
import PongGame.pong.engine.GameData;
import PongGame.pong.engine.GameLoop;
import PongGame.pong.UI.GamePanel;
import PongGame.pong.UI.InputHandler;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args){
        GameData data = new GameData();
        InputHandler input = new InputHandler();
        GamePanel panel = new GamePanel(data);

        JFrame frame = new JFrame("Welcome to the game!");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(panel);
        frame.addKeyListener(input);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        //starting the logic thread
        GameLoop game = new GameLoop(data,panel,input);
        Thread logicThread = new Thread(game);
        logicThread.start();
    }
}
