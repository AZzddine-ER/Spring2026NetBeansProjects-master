package universalinterfacegui;

import java.awt.Color;
import java.util.Observable;
import javax.swing.*;

public class UniversalInterfaceObserver implements java.util.Observer {
    
    private final Object targetComponent;

    public UniversalInterfaceObserver(Object component) {
        this.targetComponent = component;
    }
    
    @Override
    public void update(Observable o, Object arg) {
        System.out.println("Update Occurred for component: " + targetComponent.getClass().getSimpleName());
        
        // 1. Disable and clear the universal output console
        if (targetComponent instanceof JTextArea) {
            JTextArea console = (JTextArea) targetComponent;
            console.setText("");
            console.setEnabled(false);
        }
        
        // 2. Handle button state and label changes
        else if (targetComponent instanceof JButton) {
            JButton button = (JButton) targetComponent;
            
            if (button.getText().equals("Start") || button.getActionCommand().equals("LeftButton")) {
                button.setEnabled(false);
            } else {
                button.setText("Lottery Game");
            }
        }
        
        // 3. Enable the specialized game interface and turn its background white
        else if (targetComponent instanceof JPanel) {
            JPanel panel = (JPanel) targetComponent;
            panel.setEnabled(true);
            panel.setBackground(new Color(255, 255, 255));
        }
    }
}