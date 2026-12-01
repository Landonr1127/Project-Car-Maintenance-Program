import javax.swing.*;
import java.awt.*;
import java.io.*;

public class Main {
    public static void main(String[] arguments) {
        JFrame windowFrame = new JFrame("Car Maintenance MVP");
        windowFrame.setSize(450, 380);
        windowFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        windowFrame.setLayout(new BorderLayout(10, 10));

        String[] sections = {"Torque Specs", "Fluid Capacities", "Maintenance"};
        JComboBox<String> sectionDropdown = new JComboBox<>(sections);
        JTextField itemTextField = new JTextField();
        JTextField valueTextField = new JTextField();

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.add(new JLabel("Section:"));
        inputPanel.add(sectionDropdown);
        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(itemTextField);
        inputPanel.add(new JLabel("Spec / Value:"));
        inputPanel.add(valueTextField);

        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load Saved Data");
        JButton clearButton = new JButton("Clear Data");
        inputPanel.add(saveButton);
        inputPanel.add(loadButton);
        inputPanel.add(clearButton);

        JTextArea displayTextArea = new JTextArea();
        displayTextArea.setEditable(false);

        saveButton.addActionListener(actionEvent -> {
            String selectedSection = (String) sectionDropdown.getSelectedItem();
            String itemName = itemTextField.getText().trim();
            String itemValue = valueTextField.getText().trim();

            if (itemName.isEmpty() || itemValue.isEmpty()) {
                JOptionPane.showMessageDialog(windowFrame, "Fill in both Item and Value.");
                return;
            }

            try (FileWriter fileWriter = new FileWriter("car_data.csv", true)) {
                fileWriter.write(selectedSection + "- " + itemName + ": " + itemValue + "\n");
                JOptionPane.showMessageDialog(windowFrame, "Saved!");
                itemTextField.setText("");
                valueTextField.setText("");
            } catch (IOException inputOutputException) {
                JOptionPane.showMessageDialog(windowFrame, "Error saving file.");
            }
        });

        loadButton.addActionListener(actionEvent -> {
            displayTextArea.setText("");
            File dataFile = new File("car_data.csv");
            if (!dataFile.exists()) {
                displayTextArea.setText("No data saved yet.");
                return;
            }

            try (BufferedReader bufferedReader = new BufferedReader(new FileReader(dataFile))) {
                String currentLine;
                while ((currentLine = bufferedReader.readLine()) != null) {
                    displayTextArea.append(currentLine + "\n");
                }
            } catch (IOException inputOutputException) {
                displayTextArea.setText("Error reading file.");
            }
        });

        clearButton.addActionListener(actionEvent -> {
            int confirmationChoice = JOptionPane.showConfirmDialog(
                windowFrame,
                "Wipe all saved data?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
            );
            if (confirmationChoice == JOptionPane.YES_OPTION) {
                try (FileWriter fileWriter = new FileWriter("car_data.csv", false)) {
                    displayTextArea.setText("Data wiped.");
                } catch (IOException inputOutputException) {
                    JOptionPane.showMessageDialog(windowFrame, "Error clearing file.");
                }
            }
        });

        windowFrame.add(inputPanel, BorderLayout.NORTH);
        windowFrame.add(new JScrollPane(displayTextArea), BorderLayout.CENTER);
        windowFrame.setVisible(true);
    }
}