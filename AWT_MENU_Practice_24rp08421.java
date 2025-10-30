import java.awt.*;
import java.awt.event.*;

public class AWT_MENU_Practice_24rp08421 extends Frame {
    private static final String PROJECT_NAME = "AWT MENU Practice 24rp08421";

    private CardLayout cardLayout;
    private Panel cardPanel;

    private static final String FULL_NAME = "Your Full Name";
    private static final String REG_NUMBER = "24rp08421";

    public AWT_MENU_Practice_24rp08421() {
        super(PROJECT_NAME);

        cardLayout = new CardLayout();
        cardPanel = new Panel(cardLayout);

        Panel loginPanel = createLoginPanel();
        Panel studentPanel = createStudentPanel();

        cardPanel.add(loginPanel, "Login");
        cardPanel.add(studentPanel, "Student");

        add(cardPanel, BorderLayout.CENTER);

        MenuBar menuBar = new MenuBar();

        Menu pagesMenu = new Menu("Pages");
        MenuItem loginItem = new MenuItem("Login");
        MenuItem studentItem = new MenuItem("Student");

        loginItem.addActionListener(e -> cardLayout.show(cardPanel, "Login"));
        studentItem.addActionListener(e -> cardLayout.show(cardPanel, "Student"));

        pagesMenu.add(loginItem);
        pagesMenu.add(studentItem);

        Menu editMenu = new Menu("Edit");
        editMenu.add(new MenuItem("Cut"));
        editMenu.add(new MenuItem("Copy"));
        editMenu.add(new MenuItem("Paste"));

        Menu helpMenu = new Menu("Help");
        helpMenu.add(new MenuItem("About"));

        menuBar.add(pagesMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        setMenuBar(menuBar);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setSize(400, 300);
        cardLayout.show(cardPanel, "Login");
        setVisible(true);
    }

    private Panel createLoginPanel() {
        Panel panel = new Panel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        Label title = new Label("LOGIN PAGE", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(50, 40, 300, 30);
        panel.add(title);

        Label userLabel = new Label("Username");
        userLabel.setBounds(80, 100, 80, 25);
        panel.add(userLabel);

        TextField userField = new TextField();
        userField.setBounds(160, 100, 150, 25);
        panel.add(userField);

        Label passLabel = new Label("Password");
        passLabel.setBounds(80, 140, 80, 25);
        panel.add(passLabel);

        TextField passField = new TextField();
        passField.setEchoChar('*');
        passField.setBounds(160, 140, 150, 25);
        panel.add(passField);

        Button loginBtn = new Button("LOGIN");
        loginBtn.setBounds(160, 190, 80, 30);
        loginBtn.addActionListener(e -> {
            if (userField.getText().equals("admin") && passField.getText().equals("123")) {
                cardLayout.show(cardPanel, "Student");
            } else {
                Dialog dialog = new Dialog(this, "Error", true);
                dialog.setLayout(new FlowLayout());
                dialog.add(new Label("Invalid credentials! Try admin/123"));
                Button ok = new Button("OK");
                ok.addActionListener(e2 -> dialog.setVisible(false));
                dialog.add(ok);
                dialog.setSize(250, 100);
                dialog.setVisible(true);
            }
        });
        panel.add(loginBtn);

        return panel;
    }

    private Panel createStudentPanel() {
        Panel panel = new Panel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        Label infoLabel = new Label("Welcome, " + FULL_NAME, Label.CENTER);
        infoLabel.setFont(new Font("Serif", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(infoLabel, gbc);

        Label regLabel = new Label("Reg No: " + REG_NUMBER, Label.CENTER);
        regLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        gbc.gridy = 1;
        panel.add(regLabel, gbc);

        return panel;
    }

    public static void main(String[] args) {
        new AWT_MENU_Practice_24rp08421();
    }
}
