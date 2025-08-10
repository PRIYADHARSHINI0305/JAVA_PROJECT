import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ShoppingCartGUI extends JFrame {

    private JTable cartTable;
    private DefaultTableModel cartModel;
    private JLabel totalLabel;
    private double total = 0.0;

    public ShoppingCartGUI() {
        setTitle("🛒 Shopping Cart");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 245, 245));

        // Title
        JLabel titleLabel = new JLabel("Shopping Cart System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(50, 50, 50));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Product selection
        String[] products = {
                "Laptop - RS 50000",
                "Headphones - RS 2000",
                "Mouse - RS 800",
                "Keyboard - RS 1500"
        };
        JComboBox<String> productBox = new JComboBox<>(products);
        productBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JButton addButton = new JButton("Add to Cart");
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        addButton.setBackground(new Color(34, 139, 34));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.setBackground(new Color(245, 245, 245));
        topPanel.add(new JLabel("Select Product:"));
        topPanel.add(productBox);
        topPanel.add(addButton);

        // Cart table
        cartModel = new DefaultTableModel(new String[]{"Product", "Price"}, 0);
        cartTable = new JTable(cartModel);
        cartTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cartTable.setRowHeight(25);
        cartTable.setSelectionBackground(new Color(173, 216, 230));

        JScrollPane tableScroll = new JScrollPane(cartTable);
        tableScroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        // Total label
        totalLabel = new JLabel("Total: RS 0.00", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(new Color(0, 102, 204));

        // Checkout button
        JButton checkoutButton = new JButton("Checkout");
        checkoutButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        checkoutButton.setBackground(new Color(0, 102, 204));
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.setFocusPainted(false);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(245, 245, 245));
        bottomPanel.add(totalLabel, BorderLayout.CENTER);
        bottomPanel.add(checkoutButton, BorderLayout.EAST);

        // Add components
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(tableScroll, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        // Add to cart action
        addButton.addActionListener(e -> {
            String selected = (String) productBox.getSelectedItem();
            String[] parts = selected.split(" - RS");
            String productName = parts[0];
            double price = Double.parseDouble(parts[1]);

            cartModel.addRow(new Object[]{productName, "RS" + price});
            total += price;
            totalLabel.setText("Total: RS" + String.format("%.2f", total));
        });

        // Checkout action
        checkoutButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Total payable: RS" + total, "Checkout", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ShoppingCartGUI().setVisible(true));
    }
}
