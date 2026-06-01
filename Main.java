import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Main extends JFrame implements ActionListener {

    // User Storage
    HashMap<String, String> users = new HashMap<>();

    // Login Components
    JTextField usernameField;
    JPasswordField passwordField;

    // Exam Components
    JLabel questionLabel, timerLabel;
    JRadioButton op1, op2, op3, op4;
    ButtonGroup bg;
    JButton nextButton, submitButton;

    // Questions
    String[] questions = {

            "1. Java is a ?",
            "2. JVM stands for ?",
            "3. Which keyword is used for inheritance ?",
            "4. Java developed by ?",
            "5. Which method is entry point ?",
            "6. Which package contains Scanner ?",
            "7. Java supports ?",
            "8. Array index starts from ?",
            "9. Which loop executes atleast once ?",
            "10. Which keyword handles exceptions ?",

            "11. Which keyword creates object ?",
            "12. Java file extension is ?",
            "13. Which operator compares values ?",
            "14. Which collection stores unique values ?",
            "15. Which keyword prevents inheritance ?",
            "16. Which symbol is used for comments ?",
            "17. Java is platform ?",
            "18. Which method prints output ?",
            "19. Parent class is called ?",
            "20. Which keyword refers current object ?",

            "21. Java supports multithreading ?",
            "22. Which package contains ArrayList ?",
            "23. Which loop is entry controlled ?",
            "24. Which exception occurs dividing by zero ?",
            "25. Which keyword is used for package ?",
            "26. Java is compiled into ?",
            "27. Which keyword is used for constant ?",
            "28. Which company owns Java now ?",
            "29. Which method reads integer input ?",
            "30. Java is secure ?"
    };

    // Options
    String[][] options = {

            {"Programming Language", "Operating System", "Databse Management System", "Machine Language"},
            {"Java Virtual Machine", "Joint VM", "Java Variable Machine", "None"},
            {"extends", "super", "this", "new"},
            {"Sun Microsystems", "Google", "Microsoft", "Apple"},
            {"main()", "start()", "run()", "init()"},
            {"java.util", "java.io", "java.sql", "java.net"},
            {"OOP", "POP", "Both", "None"},
            {"0", "1", "-1", "2"},
            {"do-while", "for", "while", "if"},
            {"catch", "final", "throw", "super"},

            {"new", "create", "class", "main"},
            {".java", ".class", ".py", ".js"},
            {"==", "=", "!=", "<>"},
            {"Set", "List", "Array", "Queue"},
            {"final", "static", "const", "private"},
            {"//", "<!-- -->", "##", "**"},
            {"Independent", "Dependent", "Slow", "Weak"},
            {"System.out.println()", "print()", "echo()", "cout"},
            {"Superclass", "Subclass", "Object", "Method"},
            {"this", "super", "self", "current"},

            {"Yes", "No", "Partial", "None"},
            {"java.util", "java.io", "java.sql", "java.net"},
            {"for", "do-while", "switch", "try"},
            {"ArithmeticException", "IOException", "NullPointerException", "None"},
            {"package", "import", "class", "new"},
            {"Bytecode", "Machine Code", "Binary", "Script"},
            {"final", "const", "static", "private"},
            {"Oracle", "Google", "Microsoft", "IBM"},
            {"nextInt()", "next()", "read()", "scan()"},
            {"Yes", "No", "Sometimes", "Partial"}
    };

    // Correct Answers
    int[] answers = {

            0,0,0,0,0,
            0,0,0,0,0,
            0,0,0,0,0,
            0,0,0,0,0,
            0,0,0,0,0,
            0,0,0,0,0
    };

    int current = 0;
    int score = 0;
    int timeLeft = 300;

    Timer timer;

    CardLayout cardLayout;
    JPanel mainPanel;

    JPanel registerPanel, loginPanel, examPanel, resultPanel;

    JLabel resultLabel;

    public Main() {

        users.put("admin", "1234");

        setTitle("Online Examination System");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createRegisterPanel();
        createLoginPanel();
        createExamPanel();
        createResultPanel();

        mainPanel.add(registerPanel, "Register");
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(examPanel, "Exam");
        mainPanel.add(resultPanel, "Result");

        add(mainPanel);

        cardLayout.show(mainPanel, "Register");

        setVisible(true);
    }

    // REGISTER PANEL
    void createRegisterPanel() {

        registerPanel = new JPanel();
        registerPanel.setLayout(null);
        registerPanel.setBackground(new Color(70,70,70));

        JLabel title = new JLabel("REGISTER ACCOUNT");
        title.setBounds(280, 50, 400, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel user = new JLabel("Username");
        user.setBounds(250, 180, 100, 30);
        user.setForeground(Color.WHITE);

        JTextField regUser = new JTextField();
        regUser.setBounds(350, 180, 250, 35);

        JLabel pass = new JLabel("Password");
        pass.setBounds(250, 250, 100, 30);
        pass.setForeground(Color.WHITE);

        JPasswordField regPass = new JPasswordField();
        regPass.setBounds(350, 250, 250, 35);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(350, 330, 250, 40);

        JButton gotoLogin = new JButton("Go To Login");
        gotoLogin.setBounds(350, 390, 250, 40);

        registerBtn.addActionListener(e -> {

            String u = regUser.getText();
            String p = regPass.getText();

            users.put(u, p);

            JOptionPane.showMessageDialog(this,
                    "Registration Successful");

            cardLayout.show(mainPanel, "Login");
        });

        gotoLogin.addActionListener(e ->
                cardLayout.show(mainPanel, "Login"));

        registerPanel.add(title);
        registerPanel.add(user);
        registerPanel.add(regUser);
        registerPanel.add(pass);
        registerPanel.add(regPass);
        registerPanel.add(registerBtn);
        registerPanel.add(gotoLogin);
    }

    // LOGIN PANEL
    void createLoginPanel() {

        loginPanel = new JPanel();
        loginPanel.setLayout(null);
        loginPanel.setBackground(new Color(80,80,80));

        JLabel title = new JLabel("ONLINE EXAM LOGIN");
        title.setBounds(250, 60, 500, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel user = new JLabel("Username");
        user.setBounds(250, 180, 100, 30);
        user.setForeground(Color.WHITE);

        usernameField = new JTextField();
        usernameField.setBounds(350, 180, 250, 35);

        JLabel pass = new JLabel("Password");
        pass.setBounds(250, 250, 100, 30);
        pass.setForeground(Color.WHITE);

        passwordField = new JPasswordField();
        passwordField.setBounds(350, 250, 250, 35);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(350, 330, 250, 40);

        loginBtn.addActionListener(e -> {

            String u = usernameField.getText();
            String p = passwordField.getText();

            if (users.containsKey(u) &&
                    users.get(u).equals(p)) {

                startExam();

                cardLayout.show(mainPanel, "Exam");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Login");
            }
        });

        loginPanel.add(title);
        loginPanel.add(user);
        loginPanel.add(usernameField);
        loginPanel.add(pass);
        loginPanel.add(passwordField);
        loginPanel.add(loginBtn);
    }

    // EXAM PANEL
    void createExamPanel() {

        examPanel = new JPanel();
        examPanel.setLayout(null);
        examPanel.setBackground(new Color(90,90,90));

        timerLabel = new JLabel("Time Left : 300");
        timerLabel.setBounds(700, 20, 200, 30);
        timerLabel.setForeground(Color.YELLOW);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));

        questionLabel = new JLabel();
        questionLabel.setBounds(50, 70, 800, 40);
        questionLabel.setForeground(Color.WHITE);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));

        op1 = new JRadioButton();
        op2 = new JRadioButton();
        op3 = new JRadioButton();
        op4 = new JRadioButton();

        JRadioButton[] ops = {op1, op2, op3, op4};

        int y = 150;

        for (JRadioButton rb : ops) {

            rb.setBounds(80, y, 600, 40);
            rb.setBackground(new Color(90,90,90));
            rb.setForeground(Color.WHITE);
            rb.setFont(new Font("Arial", Font.PLAIN, 18));

            examPanel.add(rb);

            y += 60;
        }

        bg = new ButtonGroup();

        bg.add(op1);
        bg.add(op2);
        bg.add(op3);
        bg.add(op4);

        nextButton = new JButton("Next");
        nextButton.setBounds(250, 520, 180, 40);

        submitButton = new JButton("Submit");
        submitButton.setBounds(500, 520, 180, 40);

        nextButton.addActionListener(this);
        submitButton.addActionListener(this);

        examPanel.add(timerLabel);
        examPanel.add(questionLabel);
        examPanel.add(nextButton);
        examPanel.add(submitButton);

        loadQuestion();
    }

    // RESULT PANEL
    void createResultPanel() {

        resultPanel = new JPanel();
        resultPanel.setBackground(new Color(75,75,75));
        resultPanel.setLayout(null);

        JLabel title = new JLabel("EXAM RESULT");
        title.setBounds(300, 100, 400, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 32));

        resultLabel = new JLabel();
        resultLabel.setBounds(320, 250, 400, 40);
        resultLabel.setForeground(Color.YELLOW);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 28));

        JButton logout = new JButton("Logout");
        logout.setBounds(350, 380, 220, 45);

        logout.addActionListener(e -> {

            current = 0;
            score = 0;
            timeLeft = 300;

            cardLayout.show(mainPanel, "Login");
        });

        resultPanel.add(title);
        resultPanel.add(resultLabel);
        resultPanel.add(logout);
    }

    // LOAD QUESTION
    void loadQuestion() {

        if (current < questions.length) {

            questionLabel.setText(questions[current]);

            op1.setText(options[current][0]);
            op2.setText(options[current][1]);
            op3.setText(options[current][2]);
            op4.setText(options[current][3]);

            bg.clearSelection();
        }
    }

    // CHECK ANSWER
    void checkAnswer() {

        int selected = -1;

        if (op1.isSelected()) selected = 0;
        if (op2.isSelected()) selected = 1;
        if (op3.isSelected()) selected = 2;
        if (op4.isSelected()) selected = 3;

        if (selected == answers[current]) {
            score++;
        }
    }

    // START EXAM
    void startExam() {

        timer = new Timer(1000, e -> {

            timeLeft--;

            timerLabel.setText("Time Left : " + timeLeft);

            if (timeLeft <= 0) {

                timer.stop();

                finishExam();
            }
        });

        timer.start();

        loadQuestion();
    }

    // FINISH EXAM
    void finishExam() {

        resultLabel.setText("Your Score : " +
                score + " / " + questions.length);

        cardLayout.show(mainPanel, "Result");
    }

    // BUTTON ACTIONS
    public void actionPerformed(ActionEvent e) {

        checkAnswer();

        if (e.getSource() == nextButton) {

            current++;

            if (current < questions.length) {

                loadQuestion();

            } else {

                timer.stop();

                finishExam();
            }
        }

        if (e.getSource() == submitButton) {

            timer.stop();

            finishExam();
        }
    }

    public static void main(String[] args) {

        new Main();
    }
}