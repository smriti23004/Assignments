package PongGame.pong.UI;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

public class InputHandler extends KeyAdapter {
    private final Set<Integer> pressedKeys = new HashSet<>();

    @Override
    public synchronized  void keyPressed(KeyEvent e){
        pressedKeys.add(e.getKeyCode());
    }

    @Override
    public synchronized  void keyReleased(KeyEvent e){
        pressedKeys.remove(e.getKeyCode());
    }

    public synchronized  boolean isPressed(int keyCode){
        return pressedKeys.contains(keyCode);
    }


}
