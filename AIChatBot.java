import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AIChatBot extends JFrame {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    AIChatBot() {

        setTitle("AI Chatbot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));

        JScrollPane scroll = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scroll, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);


        sendButton.addActionListener(e -> chat());

        inputField.addActionListener(e -> chat());

        chatArea.append("Bot: Hello! I am your AI Chatbot.\n");
        chatArea.append("Bot: Ask me anything.\n\n");

        setVisible(true);
    }


    void chat() {

        String userText = inputField.getText();

        chatArea.append("You: " + userText + "\n");

        String response = getResponse(userText);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }


    // NLP + Rule Based AI Logic
    String getResponse(String message) {

        message = message.toLowerCase().trim();


        if(message.contains("hello") || message.contains("hi")) {
            return "Hello! How can I help you?";
        }

        else if(message.contains("name")) {
            return "My name is Java AI Chatbot.";
        }

        else if(message.contains("how are you")) {
            return "I am working perfectly!";
        }

        else if(message.contains("java")) {
            return "Java is a popular Object Oriented Programming language.";
        }

        else if(message.contains("ai")) {
            return "AI means Artificial Intelligence.";
        }

        else if(message.contains("machine learning")) {
            return "Machine Learning allows systems to learn from data.";
        }

        else if(message.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        else {
            return "Sorry, I don't understand. Please ask another question.";
        }
    }


    public static void main(String[] args) {

        new AIChatBot();

    }
}