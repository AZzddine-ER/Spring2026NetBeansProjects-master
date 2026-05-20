package universalinterfacegui;

import javax.swing.*;
import java.awt.*;

public class UniversalInterfaceGUI {

    private JFrame frame;
    private JButton startButton;
    private JTextArea console;
    private JPanel specializedPanel;

    public UniversalInterfaceGUI() {

        frame = new JFrame("Universal Interface");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ✅ Console (top)
        console = new JTextArea();
        console.setEditable(false);
        console.setFont(new Font("Monospaced", Font.BOLD, 14));
        frame.add(new JScrollPane(console), BorderLayout.NORTH);

        // ✅ Start button
        startButton = new JButton("Start");
        frame.add(startButton, BorderLayout.SOUTH);

        // ✅ Game panel
        specializedPanel = new JPanel();
        specializedPanel.setBackground(new Color(232,232,232));
        frame.add(specializedPanel, BorderLayout.CENTER);

        // ✅ Start button logic
        startButton.addActionListener(e -> {

            startButton.setEnabled(false);
            specializedPanel.setBackground(new Color(255,255,255));

            LotteryGame game = new LotteryGame(
                    console,
                    startButton,
                    specializedPanel
            );

            specializedPanel.setLayout(new BorderLayout());
            specializedPanel.add(game, BorderLayout.CENTER);

            specializedPanel.revalidate();
            specializedPanel.repaint();
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new UniversalInterfaceGUI();
    }
}