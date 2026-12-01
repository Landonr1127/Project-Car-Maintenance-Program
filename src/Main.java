import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class Main {
    private static final String DATA_FILE_NAME = "car_data.csv";
    private static CardLayout screenLayout = new CardLayout();
    private static JPanel containerPanel = new JPanel(screenLayout);
    private static JComboBox<String> viewSectionDropdown = new JComboBox<>();
    private static JTextArea viewDisplayArea = new JTextArea();

    public static void main(String[] arguments) {
        SwingUtilities.invokeLater(() -> {
            JFrame windowFrame = new JFrame("Project Car Maintenance Program");
            windowFrame.setSize(600, 520);
            windowFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            windowFrame.setLocationRelativeTo(null);

            containerPanel.add(createMainMenuPanel(), "MENU");
            containerPanel.add(createViewDataPanel(), "VIEW");
            containerPanel.add(createAddDataPanel(windowFrame), "ADD");

            windowFrame.add(containerPanel);
            screenLayout.show(containerPanel, "MENU");
            windowFrame.setVisible(true);
        });
    }

    private static JButton createQuitButton() {
        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener(actionEvent -> {
            System.exit(0);
        });
        return quitButton;
    }

    private static JPanel createMainMenuPanel() {
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBorder(BorderFactory.createEmptyBorder(25, 45, 25, 45));
        GridBagConstraints layoutConstraints = new GridBagConstraints();
        layoutConstraints.fill = GridBagConstraints.HORIZONTAL;
        layoutConstraints.insets = new Insets(10, 0, 10, 0);
        layoutConstraints.gridx = 0;

        JLabel titleLabel = new JLabel("Main Menu", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        layoutConstraints.gridy = 0;
        menuPanel.add(titleLabel, layoutConstraints);

        JButton viewPreviousButton = new JButton("View Previous Data");
        viewPreviousButton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        viewPreviousButton.addActionListener(actionEvent -> {
            refreshViewDropdown();
            viewDisplayArea.setText("");
            screenLayout.show(containerPanel, "VIEW");
        });
        layoutConstraints.gridy = 1;
        menuPanel.add(viewPreviousButton, layoutConstraints);

        JButton addNewButton = new JButton("Add New Data");
        addNewButton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        addNewButton.addActionListener(actionEvent -> {
            screenLayout.show(containerPanel, "ADD");
        });
        layoutConstraints.gridy = 2;
        menuPanel.add(addNewButton, layoutConstraints);

        JButton quitProgramButton = createQuitButton();
        quitProgramButton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        layoutConstraints.gridy = 3;
        menuPanel.add(quitProgramButton, layoutConstraints);

        return menuPanel;
    }

    private static JPanel createViewDataPanel() {
        JPanel viewPanel = new JPanel(new BorderLayout(10, 10));
        viewPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel topSelectionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topSelectionPanel.add(new JLabel("Choose Section:"));
        topSelectionPanel.add(viewSectionDropdown);

        JButton pullDataButton = new JButton("Pull Data");
        topSelectionPanel.add(pullDataButton);

        viewDisplayArea.setEditable(false);
        viewDisplayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(viewDisplayArea);

        pullDataButton.addActionListener(actionEvent -> {
            String chosenSection = (String) viewSectionDropdown.getSelectedItem();
            if (chosenSection == null) {
                return;
            }
            loadSectionData(chosenSection);
        });

        JPanel bottomNavigationPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backToMenuButton = new JButton("Back to Main Menu");
        backToMenuButton.addActionListener(actionEvent -> {
            screenLayout.show(containerPanel, "MENU");
        });

        bottomNavigationPanel.add(backToMenuButton);
        bottomNavigationPanel.add(createQuitButton());

        viewPanel.add(topSelectionPanel, BorderLayout.NORTH);
        viewPanel.add(scrollPane, BorderLayout.CENTER);
        viewPanel.add(bottomNavigationPanel, BorderLayout.SOUTH);

        return viewPanel;
    }
    private static JPanel createAddDataPanel(JFrame parentFrame) {
        JPanel addPanel = new JPanel(new BorderLayout(10, 10));
        addPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel formPanel = new JPanel(new GridLayout(9, 2, 10, 8));

        String[] sectionChoices = {
            "Torque Specs",
            "Fluid Capacities",
            "Maintenance",
            "Custom User Section"
        };
        JComboBox<String> addSectionDropdown = new JComboBox<>(sectionChoices);
        JTextField customSectionField = new JTextField();
        customSectionField.setEnabled(false);

        JTextField itemNameField = new JTextField();
        JTextField specValueField = new JTextField();
        JTextField notesField = new JTextField();

        JLabel maintenanceTrackingLabel = new JLabel("Maintenance Tracking:");
        JCheckBox calculateMilesCheckBox = new JCheckBox("Calculate Miles Until Next Change");
        JLabel currentMileageLabel = new JLabel("Current Vehicle Mileage:");
        JTextField currentMileageField = new JTextField();
        JLabel lastChangedMileageLabel = new JLabel("Mileage at Last Change:");
        JTextField lastChangedMileageField = new JTextField();
        JLabel serviceIntervalLabel = new JLabel("Change Interval (Miles):");
        JTextField serviceIntervalField = new JTextField();

        maintenanceTrackingLabel.setVisible(false);
        calculateMilesCheckBox.setVisible(false);
        currentMileageLabel.setVisible(false);
        currentMileageField.setVisible(false);
        lastChangedMileageLabel.setVisible(false);
        lastChangedMileageField.setVisible(false);
        serviceIntervalLabel.setVisible(false);
        serviceIntervalField.setVisible(false);

        addSectionDropdown.addActionListener(actionEvent -> {
            String selectedChoice = (String) addSectionDropdown.getSelectedItem();
            boolean isCustomSelected = "Custom User Section".equals(selectedChoice);
            customSectionField.setEnabled(isCustomSelected);
            if (!isCustomSelected) {
                customSectionField.setText("");
            }

            boolean isMaintenanceSelected = "Maintenance".equals(selectedChoice);
            maintenanceTrackingLabel.setVisible(isMaintenanceSelected);
            calculateMilesCheckBox.setVisible(isMaintenanceSelected);
            if (!isMaintenanceSelected) {
                calculateMilesCheckBox.setSelected(false);
                currentMileageLabel.setVisible(false);
                currentMileageField.setVisible(false);
                lastChangedMileageLabel.setVisible(false);
                lastChangedMileageField.setVisible(false);
                serviceIntervalLabel.setVisible(false);
                serviceIntervalField.setVisible(false);
                currentMileageField.setText("");
                lastChangedMileageField.setText("");
                serviceIntervalField.setText("");
            }
        });

        calculateMilesCheckBox.addActionListener(actionEvent -> {
            boolean isChecked = calculateMilesCheckBox.isSelected();
            currentMileageLabel.setVisible(isChecked);
            currentMileageField.setVisible(isChecked);
            lastChangedMileageLabel.setVisible(isChecked);
            lastChangedMileageField.setVisible(isChecked);
            serviceIntervalLabel.setVisible(isChecked);
            serviceIntervalField.setVisible(isChecked);
            if (!isChecked) {
                currentMileageField.setText("");
                lastChangedMileageField.setText("");
                serviceIntervalField.setText("");
            }
        });

        formPanel.add(new JLabel("Choose Section:"));
        formPanel.add(addSectionDropdown);
        formPanel.add(new JLabel("Custom Section Name:"));
        formPanel.add(customSectionField);
        formPanel.add(new JLabel("Item Name:"));
        formPanel.add(itemNameField);
        formPanel.add(new JLabel("Spec / Value:"));
        formPanel.add(specValueField);
        formPanel.add(new JLabel("Notes (Optional):"));
        formPanel.add(notesField);
        formPanel.add(maintenanceTrackingLabel);
        formPanel.add(calculateMilesCheckBox);
        formPanel.add(currentMileageLabel);
        formPanel.add(currentMileageField);
        formPanel.add(lastChangedMileageLabel);
        formPanel.add(lastChangedMileageField);
        formPanel.add(serviceIntervalLabel);
        formPanel.add(serviceIntervalField);

        JPanel bottomNavigationPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addDataButton = new JButton("Add Data to CSV");
        JButton backToMenuButton = new JButton("Back to Main Menu");

        addDataButton.addActionListener(actionEvent -> {
            String chosenSection = (String) addSectionDropdown.getSelectedItem();
            if ("Custom User Section".equals(chosenSection)) {
                chosenSection = customSectionField.getText().trim();
            }

            String itemName = itemNameField.getText().trim();
            String specValue = specValueField.getText().trim();
            String optionalNotes = notesField.getText().trim();

            if (chosenSection == null || chosenSection.isEmpty() || itemName.isEmpty() || specValue.isEmpty()) {
                JOptionPane.showMessageDialog(parentFrame, "Please fill in Section, Item Name, and Spec / Value.");
                return;
            }

            if (calculateMilesCheckBox.isSelected()) {
                String mileageSummary = computeRemainingMilesSummary(
                    parentFrame,
                    currentMileageField.getText().trim(),
                    lastChangedMileageField.getText().trim(),
                    serviceIntervalField.getText().trim()
                );
                if (mileageSummary == null) {
                    return;
                }
                optionalNotes = optionalNotes.isEmpty() ? mileageSummary : optionalNotes + " | " + mileageSummary;
            }

            saveEntryToCsv(parentFrame, chosenSection, itemName, specValue, optionalNotes);
            itemNameField.setText("");
            specValueField.setText("");
            notesField.setText("");
            customSectionField.setText("");
            currentMileageField.setText("");
            lastChangedMileageField.setText("");
            serviceIntervalField.setText("");
            calculateMilesCheckBox.setSelected(false);
            currentMileageLabel.setVisible(false);
            currentMileageField.setVisible(false);
            lastChangedMileageLabel.setVisible(false);
            lastChangedMileageField.setVisible(false);
            serviceIntervalLabel.setVisible(false);
            serviceIntervalField.setVisible(false);
        });

        backToMenuButton.addActionListener(actionEvent -> {
            screenLayout.show(containerPanel, "MENU");
        });

        bottomNavigationPanel.add(addDataButton);
        bottomNavigationPanel.add(backToMenuButton);
        bottomNavigationPanel.add(createQuitButton());

        addPanel.add(formPanel, BorderLayout.CENTER);
        addPanel.add(bottomNavigationPanel, BorderLayout.SOUTH);

        return addPanel;
    }
    private static String computeRemainingMilesSummary(JFrame parentFrame, String currentText, String lastText, String intervalText) {
        try {
            int currentMileage = Integer.parseInt(currentText);
            int lastChangedMileage = Integer.parseInt(lastText);
            int intervalMiles = Integer.parseInt(intervalText);

            if (currentMileage < 0 || lastChangedMileage < 0 || intervalMiles <= 0) {
                JOptionPane.showMessageDialog(parentFrame, "Mileage numbers must be positive.");
                return null;
            }

            int milesDrivenSinceChange = currentMileage - lastChangedMileage;
            int milesRemaining = intervalMiles - milesDrivenSinceChange;

            if (milesRemaining > 0) {
                return milesRemaining + " miles until next change";
            } else if (milesRemaining == 0) {
                return "Due for change right now";
            } else {
                return "Overdue by " + Math.abs(milesRemaining) + " miles";
            }
        } catch (NumberFormatException numberException) {
            JOptionPane.showMessageDialog(parentFrame, "Please enter whole numbers for all mileage fields.");
            return null;
        }
    }

    private static void saveEntryToCsv(JFrame parentFrame, String section, String item, String value, String notes) {
        String cleanSection = section.replace(",", ";");
        String cleanItem = item.replace(",", ";");
        String cleanValue = value.replace(",", ";");
        String cleanNotes = notes.replace(",", ";");

        try (FileWriter fileWriter = new FileWriter(DATA_FILE_NAME, true)) {
            fileWriter.write(cleanSection + "," + cleanItem + "," + cleanValue + "," + cleanNotes + "\n");
            JOptionPane.showMessageDialog(parentFrame, "Saved to " + DATA_FILE_NAME + "!");
        } catch (IOException inputOutputException) {
            JOptionPane.showMessageDialog(parentFrame, "Error saving data to CSV file.");
        }
    }

    private static void refreshViewDropdown() {
        ArrayList<String> availableSections = new ArrayList<>();
        availableSections.add("Torque Specs");
        availableSections.add("Fluid Capacities");
        availableSections.add("Maintenance");

        File dataFile = new File(DATA_FILE_NAME);
        if (dataFile.exists()) {
            try (BufferedReader bufferedReader = new BufferedReader(new FileReader(dataFile))) {
                String currentLine;
                while ((currentLine = bufferedReader.readLine()) != null) {
                    String[] rowParts = currentLine.split(",", 4);
                    if (rowParts.length > 0) {
                        String savedSection = rowParts[0].trim();
                        if (!savedSection.isEmpty() && !availableSections.contains(savedSection)) {
                            availableSections.add(savedSection);
                        }
                    }
                }
            } catch (IOException inputOutputException) {
                viewDisplayArea.setText("Error loading section names.");
            }
        }

        viewSectionDropdown.removeAllItems();
        for (int index = 0; index < availableSections.size(); index++) {
            viewSectionDropdown.addItem(availableSections.get(index));
        }
    }

    private static void loadSectionData(String targetSection) {
        viewDisplayArea.setText("=== " + targetSection + " ===\n\n");
        File dataFile = new File(DATA_FILE_NAME);
        if (!dataFile.exists()) {
            viewDisplayArea.append("No saved data found yet.");
            return;
        }

        boolean foundAnyMatch = false;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(dataFile))) {
            String currentLine;
            while ((currentLine = bufferedReader.readLine()) != null) {
                String[] rowParts = currentLine.split(",", 4);
                if (rowParts.length >= 3 && rowParts[0].equalsIgnoreCase(targetSection)) {
                    String item = rowParts[1];
                    String value = rowParts[2];
                    String notes = rowParts.length == 4 ? rowParts[3] : "";
                    if (notes.isEmpty()) {
                        viewDisplayArea.append("- " + item + ": " + value + "\n");
                    } else {
                        viewDisplayArea.append("- " + item + ": " + value + " (" + notes + ")\n");
                    }
                    foundAnyMatch = true;
                }
            }
        } catch (IOException inputOutputException) {
            viewDisplayArea.setText("Error reading CSV file.");
            return;
        }

        if (!foundAnyMatch) {
            viewDisplayArea.append("No entries saved under " + targetSection + " yet.");
        }
    }
}
