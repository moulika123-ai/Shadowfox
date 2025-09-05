
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InventorySystem extends JFrame {
    private JTextField nameField, barcodeField, priceField, qtyField, filterField;
    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel totalValueLabel;

    public InventorySystem() {
        setTitle("Inventory Management System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Product"));

        formPanel.add(new JLabel("Product Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Barcode:"));
        barcodeField = new JTextField();
        formPanel.add(barcodeField);

        formPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        formPanel.add(priceField);

        formPanel.add(new JLabel("Quantity:"));
        qtyField = new JTextField();
        formPanel.add(qtyField);

        JButton addButton = new JButton("Add Product");
        formPanel.add(addButton);

        JButton calcButton = new JButton("Calculate Total Value");
        formPanel.add(calcButton);

        // Table Panel
        String[] columns = {"Product Name", "Barcode", "Price", "Quantity"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JScrollPane tableScroll = new JScrollPane(table);

        // Filter Panel
        JPanel filterPanel = new JPanel(new FlowLayout());
        filterPanel.add(new JLabel("Filter by Min Quantity:"));
        filterField = new JTextField(5);
        filterPanel.add(filterField);
        JButton filterButton = new JButton("Apply Filter");
        filterPanel.add(filterButton);

        // Total Value Label
        totalValueLabel = new JLabel("Total Stock Value: 0.0");
        filterPanel.add(totalValueLabel);

        // Add panels to frame
        add(formPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);
        add(filterPanel, BorderLayout.SOUTH);

        // Action Listeners (using _ since parameter is unused)
        addButton.addActionListener(_ -> addProduct());
        calcButton.addActionListener(_ -> calculateTotalValue());
        filterButton.addActionListener(_ -> applyFilter());
    }

    private void addProduct() {
        String name = nameField.getText().trim();
        String barcode = barcodeField.getText().trim();
        String priceText = priceField.getText().trim();
        String qtyText = qtyField.getText().trim();

        if (name.isEmpty() || barcode.isEmpty() || priceText.isEmpty() || qtyText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            int qty = Integer.parseInt(qtyText);

            Object[] row = {name, barcode, price, qty};
            tableModel.addRow(row);

            nameField.setText("");
            barcodeField.setText("");
            priceField.setText("");
            qtyField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Price must be a number, Quantity must be an integer!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calculateTotalValue() {
        double total = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            double price = (double) tableModel.getValueAt(i, 2);
            int qty = (int) tableModel.getValueAt(i, 3);
            total += price * qty;
        }
        totalValueLabel.setText("Total Stock Value: " + total);
    }

    private void applyFilter() {
        String filterText = filterField.getText().trim();
        if (filterText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a minimum quantity to filter!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int minQty = Integer.parseInt(filterText);

            // Create new model for filtered data
            DefaultTableModel filteredModel = new DefaultTableModel(new String[]{"Product Name", "Barcode", "Price", "Quantity"}, 0);

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                int qty = (int) tableModel.getValueAt(i, 3);
                if (qty >= minQty) {
                    filteredModel.addRow(new Object[]{
                        tableModel.getValueAt(i, 0),
                        tableModel.getValueAt(i, 1),
                        tableModel.getValueAt(i, 2),
                        qty
                    });
                }
            }

            table.setModel(filteredModel);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be an integer!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventorySystem().setVisible(true));
    }
}
