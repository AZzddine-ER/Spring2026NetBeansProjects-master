package universalinterfacegui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class LotteryGame extends JPanel implements ActionListener {

    private JTextArea outputArea;
    private JButton generateButton, checkButton, finishButton;

    private ArrayList<Integer> winningNumbers;
    private ArrayList<Integer> take3;
    private ArrayList<Integer> take4;
    private ArrayList<Integer> take5;

    private int bonus3, bonus4, bonus5;

    private JTextArea universalConsole;
    private JButton startButton;
    private JPanel parentPanel;

    public LotteryGame(JTextArea console, JButton startBtn, JPanel parent) {

        this.universalConsole = console;
        this.startButton = startBtn;
        this.parentPanel = parent;

        setLayout(new BorderLayout());

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.BOLD, 14)); 
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JPanel panel = new JPanel();

        generateButton = new JButton("Generate Numbers");
        checkButton = new JButton("Check Winners");
        finishButton = new JButton("Finish Game");

        generateButton.addActionListener(this);
        checkButton.addActionListener(this);
        finishButton.addActionListener(this);

        panel.add(generateButton);
        panel.add(checkButton);
        panel.add(finishButton);

        add(panel, BorderLayout.SOUTH);
    }

    private ArrayList<Integer> generateNumbers(int count) {
        ArrayList<Integer> numbers = new ArrayList<>();
        Random random = new Random();

        while (numbers.size() < count) {
            int num = random.nextInt(64) + 1;
            if (!numbers.contains(num)) {
                numbers.add(num);
            }
        }
        return numbers;
    }

    private int generateBonus() {
        return new Random().nextInt(64) + 1;
    }

    private int countMatches(ArrayList<Integer> winning, ArrayList<Integer> ticket) {
        int matches = 0;
        for (int num : ticket) {
            if (winning.contains(num)) matches++;
        }
        return matches;
    }

    private String checkPrize(ArrayList<Integer> ticket, int bonus, int size, int prize) {
        int matches = countMatches(winningNumbers, ticket);
        boolean bonusMatch = winningNumbers.contains(bonus);

        if (matches == size) {
            return bonusMatch ? "WINNER $" + (prize * 10) : "WINNER $" + prize;
        }
        return "Not a winner";
    }

    // ✅ SHOW NUMBERS 
    private void generateAll() {

        winningNumbers = generateNumbers(18);
        take3 = generateNumbers(3);
        take4 = generateNumbers(4);
        take5 = generateNumbers(5);

        bonus3 = generateBonus();
        bonus4 = generateBonus();
        bonus5 = generateBonus();

        outputArea.setText(""); // clear

        outputArea.append("Winning Numbers: " + winningNumbers + "\n\n");
        outputArea.append("Take 3: " + take3 + " | Bonus: " + bonus3 + "\n");
        outputArea.append("Take 4: " + take4 + " | Bonus: " + bonus4 + "\n");
        outputArea.append("Take 5: " + take5 + " | Bonus: " + bonus5 + "\n");
    }

    private void checkAll() {

        if (winningNumbers == null) {
            outputArea.append("\nGenerate numbers first\n");
            return;
        }

        String result = "\n--- Results ---\n";
        result += checkPrize(take3, bonus3, 3, 1000) + "\n";
        result += checkPrize(take4, bonus4, 4, 10000) + "\n";
        result += checkPrize(take5, bonus5, 5, 10000) + "\n";

        outputArea.append(result);

        // ✅PRINT TO UNIVERSAL CONSOLE
        universalConsole.append(result);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == generateButton) {
            generateAll();

        } else if (e.getSource() == checkButton) {
            checkAll();

        } else if (e.getSource() == finishButton) {

            
            startButton.setEnabled(true);
            parentPanel.setBackground(new Color(232,232,232));

            parentPanel.removeAll();
            parentPanel.revalidate();
            parentPanel.repaint();
        }
    }
}