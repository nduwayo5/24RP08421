import java.awt.*;
import java.awt.event.*;

public class MultiplicationTableAWT extends Frame implements ActionListener {
    Label lblEnter;
    TextField txtNumber;
    Button btnDisplay;
    TextArea txtResult;

    // Project name + registration number
    private static final String PROJECT_NAME = "Multiplication Table Project 24rp08421";

    public MultiplicationTableAWT() {
        // Frame setup
        setTitle(PROJECT_NAME);
        setSize(400, 400);
        setLayout(new FlowLayout());
        setBackground(Color.BLACK);

        // Label
        lblEnter = new Label("Enter a number:");
        lblEnter.setForeground(Color.WHITE);
        add(lblEnter);

        // Input field
        txtNumber = new TextField("5", 5);
        add(txtNumber);

        // Display button
        btnDisplay = new Button("DISPLAY");
        btnDisplay.setBackground(Color.CYAN);
        add(btnDisplay);
        btnDisplay.addActionListener(this);

        // Text area for results
        txtResult = new TextArea(12, 30);
        txtResult.setEditable(false);
        txtResult.setBackground(Color.ORANGE);
        add(txtResult);

        // Handle window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        // Show default table
        generateTable(5);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int n;
        try {
            n = Integer.parseInt(txtNumber.getText());
        } catch (NumberFormatException ex) {
            n = 5;
        }
        generateTable(n);
    }

    // Generate multiplication table with project info
    private void generateTable(int n) {
        StringBuilder sb = new StringBuilder();
        sb.append(PROJECT_NAME).append("\n\n"); // Add project name + reg number
        for (int i = 1; i <= 10; i++) {
            sb.append(n).append(" * ").append(i).append(" = ").append(n * i).append("\n");
        }
        txtResult.setText(sb.toString());
    }

    public static void main(String[] args) {
        new MultiplicationTableAWT();
    }
}
