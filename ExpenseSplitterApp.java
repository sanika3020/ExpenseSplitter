// import com.formdev.flatlaf.FlatDarkLaf;
// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.text.SimpleDateFormat;
// import java.time.LocalDate;
// import java.util.*;
// import java.util.List;

// public class ExpenseSplitterApp extends JFrame {

//     private DefaultTableModel participantsModel;
//     private DefaultTableModel expensesModel;
//     private JTable participantsTable;
//     private JTable expensesTable;

//     private JTextField nameField;
//     private JTextField amountField;
//     private JTextField descField;
//     private JSpinner dateSpinner;

//     private List<Participant> participants = new ArrayList<>();
//     private List<Expense> expenses = new ArrayList<>();

//     private Font bigFont = new Font("Segoe UI", Font.BOLD, 14);

//     public ExpenseSplitterApp() {
//         setTitle("💰 Expense Splitter");
//         setSize(800, 600);
//         setLocationRelativeTo(null);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         initUI();
//     }

//     private void initUI() {
//         JPanel root = new JPanel(new BorderLayout(10, 10));
//         root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//         setContentPane(root);

//         // Tabs
//         JTabbedPane tabs = new JTabbedPane();
//         tabs.setFont(bigFont);
//         root.add(tabs, BorderLayout.CENTER);

//         // --- Participants tab ---
//         JPanel participantsPanel = new JPanel(new BorderLayout(10, 10));
//         participantsModel = new DefaultTableModel(new String[] { "Name" }, 0);
//         participantsTable = new JTable(participantsModel);
//         styleTable(participantsTable);

//         participantsPanel.add(new JScrollPane(participantsTable), BorderLayout.CENTER);

//         JPanel addParticipantPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
//         nameField = new JTextField(15);
//         nameField.setFont(bigFont);
//         JButton addParticipantBtn = createStyledButton("➕ Add Participant");
//         JButton removeParticipantBtn = createStyledButton("❌ Remove Selected");
//         addParticipantPanel.add(new JLabel("Name:")).setFont(bigFont);
//         addParticipantPanel.add(nameField);
//         addParticipantPanel.add(addParticipantBtn);
//         addParticipantPanel.add(removeParticipantBtn);

//         participantsPanel.add(addParticipantPanel, BorderLayout.SOUTH);
//         tabs.add("Participants", participantsPanel);

//         // --- Expenses tab ---
//         JPanel expensesPanel = new JPanel(new BorderLayout(10, 10));
//         expensesModel = new DefaultTableModel(new String[] { "Payer", "Amount", "Description", "Date" }, 0);
//         expensesTable = new JTable(expensesModel);
//         styleTable(expensesTable);

//         expensesPanel.add(new JScrollPane(expensesTable), BorderLayout.CENTER);

//         JPanel addExpensePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
//         JTextField amountField = new JTextField(8);
//         amountField.setFont(bigFont);
//         descField = new JTextField(12);
//         descField.setFont(bigFont);
//         JComboBox<String> payerBox = new JComboBox<>();
//         payerBox.setFont(bigFont);

//         // Date Picker
//         JLabel dateLabel = new JLabel("Date:");
//         dateLabel.setFont(bigFont);
//         SpinnerDateModel dateModel = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
//         dateSpinner = new JSpinner(dateModel);
//         JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
//         dateSpinner.setEditor(dateEditor);
//         dateSpinner.setFont(bigFont);

//         JButton addExpenseBtn = createStyledButton("➕ Add Expense");
//         JButton removeExpenseBtn = createStyledButton("❌ Remove Selected");

//         addExpensePanel.add(new JLabel("Payer:")).setFont(bigFont);
//         addExpensePanel.add(payerBox);
//         addExpensePanel.add(new JLabel("Amount:")).setFont(bigFont);
//         addExpensePanel.add(amountField);
//         addExpensePanel.add(new JLabel("Description:")).setFont(bigFont);
//         addExpensePanel.add(descField);
//         addExpensePanel.add(dateLabel);
//         addExpensePanel.add(dateSpinner);
//         addExpensePanel.add(addExpenseBtn);
//         addExpensePanel.add(removeExpenseBtn);

//         expensesPanel.add(addExpensePanel, BorderLayout.SOUTH);
//         tabs.add("Expenses", expensesPanel);

//         // --- Settlement button ---
//         JButton calculateBtn = createStyledButton("⚖️ Calculate Settlement");
//         root.add(calculateBtn, BorderLayout.SOUTH);

//         // --- Event Listeners ---
//         addParticipantBtn.addActionListener((ActionEvent e) -> {
//             String name = nameField.getText().trim();
//             if (!name.isEmpty()) {
//                 Participant p = new Participant(name);
//                 participants.add(p);
//                 participantsModel.addRow(new Object[] { name });
//                 payerBox.addItem(name);
//                 nameField.setText("");
//             }
//         });

//         removeParticipantBtn.addActionListener((ActionEvent e) -> {
//             int row = participantsTable.getSelectedRow();
//             if (row >= 0) {
//                 String name = participantsModel.getValueAt(row, 0).toString();
//                 participants.removeIf(p -> p.getName().equals(name));
//                 participantsModel.removeRow(row);
//                 payerBox.removeItem(name);
//             }
//         });

//         addExpenseBtn.addActionListener((ActionEvent e) -> {
//             String payer = (String) payerBox.getSelectedItem();
//             String amtText = amountField.getText().trim();
//             String desc = descField.getText().trim();

//             if (payer != null && !amtText.isEmpty()) {
//                 try {
//                     double amount = Double.parseDouble(amtText);
//                     Date utilDate = (Date) dateSpinner.getValue();
//                     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//                     String dateStr = sdf.format(utilDate);

//                     Participant payerObj = participants.stream()
//                             .filter(p -> p.getName().equals(payer))
//                             .findFirst()
//                             .orElse(null);

//                     if (payerObj != null) {
//                         expenses.add(new Expense(payerObj, amount, desc, utilDate.toInstant()
//                                 .atZone(java.time.ZoneId.systemDefault()).toLocalDate()));
//                         expensesModel.addRow(new Object[] { payerObj.getName(), amount, desc, dateStr });
//                         amountField.setText("");
//                         descField.setText("");
//                         dateSpinner.setValue(new Date());
//                     }
//                 } catch (NumberFormatException ex) {
//                     JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
//                 }
//             }
//         });

//         removeExpenseBtn.addActionListener((ActionEvent e) -> {
//             int row = expensesTable.getSelectedRow();
//             if (row >= 0) {
//                 expenses.remove(row);
//                 expensesModel.removeRow(row);
//             }
//         });

//         calculateBtn.addActionListener((ActionEvent e) -> calculateSettlement());
//     }

//     private JButton createStyledButton(String text) {
//         JButton button = new JButton(text);
//         button.setFont(bigFont);
//         button.setBackground(new Color(60, 63, 65));
//         button.setForeground(Color.WHITE);
//         button.setFocusPainted(false);
//         button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
//         button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//         return button;
//     }

//     private void styleTable(JTable table) {
//         table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
//         table.setRowHeight(28);
//         table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
//         table.setSelectionBackground(new Color(75, 110, 175));
//         table.setGridColor(Color.GRAY);

//         // Alternating row colors
//         table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
//             @Override
//             public Component getTableCellRendererComponent(JTable tbl, Object val, boolean isSel, boolean hasFocus,
//                     int row, int col) {
//                 Component c = super.getTableCellRendererComponent(tbl, val, isSel, hasFocus, row, col);
//                 if (!isSel) {
//                     c.setBackground(row % 2 == 0 ? new Color(43, 43, 43) : new Color(60, 63, 65));
//                     c.setForeground(Color.WHITE);
//                 } else {
//                     c.setBackground(new Color(75, 110, 175));
//                     c.setForeground(Color.WHITE);
//                 }
//                 return c;
//             }
//         });
//     }

//     private void calculateSettlement() {
//         if (participants.isEmpty() || expenses.isEmpty()) {
//             JOptionPane.showMessageDialog(this, "Please add participants and expenses first!", "Warning",
//                     JOptionPane.WARNING_MESSAGE);
//             return;
//         }

//         double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
//         double share = total / participants.size();

//         StringBuilder result = new StringBuilder("Settlement:\n");
//         for (Participant p : participants) {
//             double paid = expenses.stream().filter(exp -> exp.getPayer().getName().equals(p.getName()))
//                     .mapToDouble(Expense::getAmount).sum();
//             double balance = paid - share;
//             if (balance > 0)
//                 result.append(p.getName()).append(" should receive ₹").append(String.format("%.2f", balance))
//                         .append("\n");
//             else if (balance < 0)
//                 result.append(p.getName()).append(" should pay ₹").append(String.format("%.2f", -balance)).append("\n");
//             else
//                 result.append(p.getName()).append(" is settled.\n");
//         }

//         JOptionPane.showMessageDialog(this, result.toString(), "Settlement Result", JOptionPane.INFORMATION_MESSAGE);
//     }

//     public static void main(String[] args) {
//         try {
//             FlatDarkLaf.setup();
//         } catch (Exception ex) {
//             System.err.println("Failed to init FlatLaf");
//         }

//         SwingUtilities.invokeLater(() -> new ExpenseSplitterApp().setVisible(true));
//     }
// }

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.List;

public class ExpenseSplitterApp extends JFrame {

    private DefaultTableModel participantsModel;
    private DefaultTableModel expensesModel;
    private JTable participantsTable;
    private JTable expensesTable;

    private JTextField nameField;
    private JTextField amountField;
    private JTextField descField;
    private JSpinner dateSpinner;

    private List<Participant> participants = new ArrayList<>();
    private List<Expense> expenses = new ArrayList<>();

    private Font bigFont = new Font("Segoe UI", Font.BOLD, 14);

    public ExpenseSplitterApp() {
        setTitle("💰 Expense Splitter");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(root);

        // Tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(bigFont);
        root.add(tabs, BorderLayout.CENTER);

        // --- Participants tab ---
        JPanel participantsPanel = new JPanel(new BorderLayout(10, 10));
        participantsModel = new DefaultTableModel(new String[] { "Name" }, 0);
        participantsTable = new JTable(participantsModel);
        styleTable(participantsTable);

        participantsPanel.add(new JScrollPane(participantsTable), BorderLayout.CENTER);

        JPanel addParticipantPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        nameField = new JTextField(15);
        nameField.setFont(bigFont);
        JButton addParticipantBtn = createStyledButton("➕ Add Participant");
        JButton removeParticipantBtn = createStyledButton("❌ Remove Selected");
        addParticipantPanel.add(new JLabel("Name:")).setFont(bigFont);
        addParticipantPanel.add(nameField);
        addParticipantPanel.add(addParticipantBtn);
        addParticipantPanel.add(removeParticipantBtn);

        participantsPanel.add(addParticipantPanel, BorderLayout.SOUTH);
        tabs.add("Participants", participantsPanel);

        // --- Expenses tab ---
        JPanel expensesPanel = new JPanel(new BorderLayout(10, 10));
        expensesModel = new DefaultTableModel(new String[] { "Payer", "Amount", "Description", "Date" }, 0);
        expensesTable = new JTable(expensesModel);
        styleTable(expensesTable);

        expensesPanel.add(new JScrollPane(expensesTable), BorderLayout.CENTER);

        JPanel addExpensePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField amountField = new JTextField(8);
        amountField.setFont(bigFont);
        descField = new JTextField(12);
        descField.setFont(bigFont);
        JComboBox<String> payerBox = new JComboBox<>();
        payerBox.setFont(bigFont);

        // Date Picker
        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setFont(bigFont);
        SpinnerDateModel dateModel = new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH);
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setFont(bigFont);

        JButton addExpenseBtn = createStyledButton("➕ Add Expense");
        JButton removeExpenseBtn = createStyledButton("❌ Remove Selected");

        addExpensePanel.add(new JLabel("Payer:")).setFont(bigFont);
        addExpensePanel.add(payerBox);
        addExpensePanel.add(new JLabel("Amount:")).setFont(bigFont);
        addExpensePanel.add(amountField);
        addExpensePanel.add(new JLabel("Description:")).setFont(bigFont);
        addExpensePanel.add(descField);
        addExpensePanel.add(dateLabel);
        addExpensePanel.add(dateSpinner);
        addExpensePanel.add(addExpenseBtn);
        addExpensePanel.add(removeExpenseBtn);

        expensesPanel.add(addExpensePanel, BorderLayout.SOUTH);
        tabs.add("Expenses", expensesPanel);

        // --- Bottom panel with Settlement & Export ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton calculateBtn = createStyledButton("⚖️ Calculate Settlement");
        JButton exportBtn = createStyledButton("📄 Export Expenses to CSV");
        bottomPanel.add(calculateBtn);
        bottomPanel.add(exportBtn);
        root.add(bottomPanel, BorderLayout.SOUTH);

        // --- Event Listeners ---
        addParticipantBtn.addActionListener((ActionEvent e) -> {
            String name = nameField.getText().trim();
            if (!name.isEmpty()) {
                Participant p = new Participant(name);
                participants.add(p);
                participantsModel.addRow(new Object[] { name });
                payerBox.addItem(name);
                nameField.setText("");
            }
        });

        removeParticipantBtn.addActionListener((ActionEvent e) -> {
            int row = participantsTable.getSelectedRow();
            if (row >= 0) {
                String name = participantsModel.getValueAt(row, 0).toString();
                participants.removeIf(p -> p.getName().equals(name));
                participantsModel.removeRow(row);
                payerBox.removeItem(name);
            }
        });

        addExpenseBtn.addActionListener((ActionEvent e) -> {
            String payer = (String) payerBox.getSelectedItem();
            String amtText = amountField.getText().trim();
            String desc = descField.getText().trim();

            if (payer != null && !amtText.isEmpty()) {
                try {
                    double amount = Double.parseDouble(amtText);
                    Date utilDate = (Date) dateSpinner.getValue();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    String dateStr = sdf.format(utilDate);

                    Participant payerObj = participants.stream()
                            .filter(p -> p.getName().equals(payer))
                            .findFirst()
                            .orElse(null);

                    if (payerObj != null) {
                        expenses.add(new Expense(payerObj, amount, desc, utilDate.toInstant()
                                .atZone(java.time.ZoneId.systemDefault()).toLocalDate()));
                        expensesModel.addRow(new Object[] { payerObj.getName(), amount, desc, dateStr });
                        amountField.setText("");
                        descField.setText("");
                        dateSpinner.setValue(new Date());
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        removeExpenseBtn.addActionListener((ActionEvent e) -> {
            int row = expensesTable.getSelectedRow();
            if (row >= 0) {
                expenses.remove(row);
                expensesModel.removeRow(row);
            }
        });

        calculateBtn.addActionListener((ActionEvent e) -> calculateSettlement());

        exportBtn.addActionListener(e -> exportToCSV());
    }

    private void exportToCSV() {
        if (expenses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No expenses to export!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Expenses CSV");
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            try (FileWriter fw = new FileWriter(fileToSave)) {
                fw.append("Payer,Amount,Description,Date\n");
                for (Expense exp : expenses) {
                    fw.append(exp.getPayer().getName()).append(",");
                    fw.append(String.valueOf(exp.getAmount())).append(",");
                    fw.append(exp.getDescription()).append(",");
                    fw.append(exp.getDate().toString()).append("\n");
                }
                JOptionPane.showMessageDialog(this, "Expenses exported successfully!", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error exporting CSV: " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(bigFont);
        button.setBackground(new Color(60, 63, 65));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setSelectionBackground(new Color(75, 110, 175));
        table.setGridColor(Color.GRAY);

        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean isSel, boolean hasFocus,
                    int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, val, isSel, hasFocus, row, col);
                if (!isSel) {
                    c.setBackground(row % 2 == 0 ? new Color(43, 43, 43) : new Color(60, 63, 65));
                    c.setForeground(Color.WHITE);
                } else {
                    c.setBackground(new Color(75, 110, 175));
                    c.setForeground(Color.WHITE);
                }
                return c;
            }
        });
    }

    private void calculateSettlement() {
        if (participants.isEmpty() || expenses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add participants and expenses first!", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        double share = total / participants.size();

        StringBuilder result = new StringBuilder("Settlement:\n");
        for (Participant p : participants) {
            double paid = expenses.stream().filter(exp -> exp.getPayer().getName().equals(p.getName()))
                    .mapToDouble(Expense::getAmount).sum();
            double balance = paid - share;
            if (balance > 0)
                result.append(p.getName()).append(" should receive ₹").append(String.format("%.2f", balance))
                        .append("\n");
            else if (balance < 0)
                result.append(p.getName()).append(" should pay ₹").append(String.format("%.2f", -balance)).append("\n");
            else
                result.append(p.getName()).append(" is settled.\n");
        }

        JOptionPane.showMessageDialog(this, result.toString(), "Settlement Result", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        try {
            FlatDarkLaf.setup();
        } catch (Exception ex) {
            System.err.println("Failed to init FlatLaf");
        }

        SwingUtilities.invokeLater(() -> new ExpenseSplitterApp().setVisible(true));
    }
}
