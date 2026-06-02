import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class AIChatBot extends JFrame {
    private final JTextArea chatArea;
    private final JTextField inputField;
    private final JButton sendButton;

    // Knowledge base (FAQ responses)
    private final Map<String, String> knowledgeBase;

    public AIChatBot() {
        setTitle("AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        // Initialize FAQ knowledge base
        knowledgeBase = new HashMap<>();
        knowledgeBase.put("hello", "Hi there! How can I help you?");
        knowledgeBase.put("hi", "Hello! What’s on your mind?");
        knowledgeBase.put("how are you", "I’m just code, but I’m doing great!");
        knowledgeBase.put("what is ai", "AI (Artificial Intelligence) is the simulation of human intelligence by machines.");
        knowledgeBase.put("bye", "Goodbye! Have a nice day!");
        knowledgeBase.put("your name", "I’m your AI ChatBot built in Java.");

        // Event handling
        sendButton.addActionListener(e -> processInput());
        inputField.addActionListener(e -> processInput());
    }

    private void processInput() {
        String userInput = inputField.getText().trim().toLowerCase();
        if (userInput.isEmpty()) return;

        chatArea.append("You: " + userInput + "\n");

        String response = getResponse(userInput);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    private String getResponse(String input) {
        // Rule-based response
        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }
        // Default fallback response
        return "I’m not sure about that. Can you rephrase?";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AIChatBot bot = new AIChatBot();
            bot.setVisible(true);
        });
    }
}
