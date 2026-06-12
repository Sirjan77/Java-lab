import javax.swing.*;
import java.awt.*;

public class NewspaperPage extends JFrame {

    public NewspaperPage() {
        setTitle("Daily News");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Newspaper Title
        JLabel title = new JLabel("THE DAILY NEWS", SwingConstants.CENTER);
        title.setFont(new Font("Times New Roman", Font.BOLD, 32));
        panel.add(title, BorderLayout.NORTH);

        // News Content
        JTextArea newsArea = new JTextArea();
        newsArea.setEditable(false);
        newsArea.setFont(new Font("Serif", Font.PLAIN, 16));

        newsArea.setText(
                "HEADLINE: Technology is Changing the World\n\n" +
                "Artificial Intelligence continues to transform industries, " +
                "improving efficiency and creating new opportunities.\n\n" +
                "SPORTS:\n" +
                "The local team secured a thrilling victory in yesterday's match.\n\n" +
                "WEATHER:\n" +
                "Sunny skies are expected throughout the week."
        );

        JScrollPane scrollPane = new JScrollPane(newsArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Published: Today", SwingConstants.CENTER);
        panel.add(footer, BorderLayout.SOUTH);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NewspaperPage page = new NewspaperPage();
            page.setVisible(true);
        });
    }
}