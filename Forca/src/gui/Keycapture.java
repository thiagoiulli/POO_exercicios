package gui;

import javax.swing.JButton;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;

public class Keycapture implements KeyListener {
    private HashMap<Character, JButton> buttonMap;

    public Keycapture(HashMap<Character, JButton> buttonMap) {
        this.buttonMap = new HashMap<>();
        this.buttonMap.putAll(buttonMap);
    }
    @Override
    public void keyTyped(KeyEvent e){
        try {
            buttonMap.get(e.getKeyChar()).doClick();
        }
        catch (NullPointerException ex) { //mapeando enter, esc e backspace
            //efeitozinho
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
