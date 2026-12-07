
import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;

public class RecursiveListerGUI extends JFrame
{
    private JTextArea outputArea;
    private JButton startButton;
    private JButton quitButton;

    public RecursiveListerGUI()
    {
        setTitle("Recursive File Lister");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        startButton.addActionListener(e -> chooseDirectory());
        quitButton.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void chooseDirectory()
    {
        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        fileChooser.setDialogTitle("Select a Directory");

        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            Path selectedDirectory = fileChooser.getSelectedFile().toPath();

            outputArea.setText("");

            outputArea.append("Listing contents of: " + selectedDirectory + "\n\n");

            StringBuilder output = new StringBuilder();

            RecursiveFileLister.listFiles(selectedDirectory, output, 0);

            outputArea.append(output.toString());
        }
    }

    public static void main(String[] args)
    {
        new RecursiveListerGUI();
    }
}