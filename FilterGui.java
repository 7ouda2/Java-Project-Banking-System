package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FilterGui extends JFrame {
    private final JTextField txtFilter;
    private final JButton btnSearch;
    private final JTextArea txtResults;

    public FilterGui() {
        setTitle("Filter Accounts");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null); // center on screen

        // Use BorderLayout for frame
        setLayout(new BorderLayout(10, 10)); // with gaps between components

        // Panel for label, text field and button
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 5, 5, 5);  // padding around components
        gbc.anchor = GridBagConstraints.WEST;

        // Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("Enter partial account number, name or mobile:"), gbc);

        // Text field
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;  // expand text field horizontally
        txtFilter = new JTextField(20);
        inputPanel.add(txtFilter, gbc);

        // Button
        gbc.gridx = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        btnSearch = new JButton("Search");
        inputPanel.add(btnSearch, gbc);

        add(inputPanel, BorderLayout.NORTH);

        // Text area for results with scroll pane
        txtResults = new JTextArea();
        txtResults.setEditable(false);
        txtResults.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12)); // monospaced for better readability
        JScrollPane scrollPane = new JScrollPane(txtResults);
        add(scrollPane, BorderLayout.CENTER);

        // Button action
        btnSearch.addActionListener(e -> searchAccounts());

        setVisible(true);
    }

    private void searchAccounts() {
        String keyword = txtFilter.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search keyword.");
            return;
        }

        ArrayList<Account> accounts = DatabaseHandler.getAllAccounts();
        txtResults.setText("");  // clear previous results
        boolean found = false;

        for (Account acc : accounts) {
            String accNumStr = String.valueOf(acc.getAccountNumber());
            String name = acc.getCustomerName().toLowerCase();
            String mobile = acc.getMobileNumber().toLowerCase();
            if (accNumStr.contains(keyword) || name.contains(keyword) || mobile.contains(keyword)) {
                txtResults.append(acc.displayInfo() + "\n");
                found = true;
            }
        }
        if (!found) {
            txtResults.setText("No accounts found matching: " + keyword);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FilterGui::new);
    }
}