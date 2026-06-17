import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AIChatbot extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    public AIChatbot() {

        setTitle("AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! I am your AI chatbot.\n");
        chatArea.append("Bot: Ask me anything.\n\n");

        setVisible(true);
    }

    public String getResponse(String message) {

        message = message.toLowerCase().trim();

        if (message.contains("hello")
                || message.contains("hi")) {

            return "Hello! How can I help you?";
        }

        else if (message.contains("your name")) {

            return "I am a Java AI Chatbot.";
        }

        else if (message.contains("how are you")) {

            return "I am doing great!";
        }

        else if (message.contains("java")) {

            return "Java is an object-oriented programming language.";
        }

        else if (message.contains("oops")
                || message.contains("oop")) {

            return "OOP stands for Object Oriented Programming.";
        }

        else if (message.contains("codealpha")) {

            return "CodeAlpha provides internship projects.";
        }

        else if (message.contains("bye")) {

            return "Goodbye. Have a nice day!";
        }

        else if (message.contains("thank")) {

            return "You're welcome.";
        }

        else {

            return "Sorry, I don't understand. Please ask another question.";
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userMessage = inputField.getText();

        if (userMessage.isEmpty()) {
            return;
        }

        chatArea.append("You: " + userMessage + "\n");

        String response = getResponse(userMessage);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new AIChatbot();
        });
    }
}