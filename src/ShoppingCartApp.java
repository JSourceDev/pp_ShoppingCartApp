import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCartApp {

    // Main UI components
    JFrame frame;
    JPanel productPanel;
    JPanel cartPanel;
    JLabel totalLabel;
    JButton clearCartButton;

    // Shared fonts for consistent styling
    private final Font mainFont = new Font("Arial", Font.PLAIN, 14);
    private final Font boldFont = new Font("Arial", Font.BOLD, 16);

    // The products in the store
    private final Product[] products = {
            new Product("Apples", 1.70),
            new Product("Bananas", 1.10),
            new Product("Bread", 2.10),
            new Product("Milk", 0.99),
            new Product("Cheese", 3.10)
    };

    // Current items in the shopping cart
    private final List<Product> cartItems = new ArrayList<>();
    private double total = 0.0;

    public ShoppingCartApp() {
        // Frame setup
        frame = new JFrame("Shopping Cart");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 450);
        frame.setLayout(new BorderLayout(10, 10)); // spacing between regions

        // Product list panel (left side)
        productPanel = new JPanel();
        productPanel.setBorder(BorderFactory.createTitledBorder("Products"));
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        productPanel.setBackground(Color.WHITE);

        // Shopping cart panel (center)
        cartPanel = new JPanel();
        cartPanel.setBorder(BorderFactory.createTitledBorder("My Cart"));
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBackground(Color.WHITE);

        // Total sum and clear cart section (bottom)
        totalLabel = new JLabel("Total: $0.00");
        totalLabel.setFont(boldFont);
        totalLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        clearCartButton = new JButton("Clear Cart");
        clearCartButton.setFont(mainFont);
        clearCartButton.setBackground(new Color(220, 53, 69)); // Red button
        clearCartButton.setForeground(Color.WHITE);
        clearCartButton.setFocusPainted(false);
        clearCartButton.setOpaque(true);
        clearCartButton.setBorderPainted(false);
        clearCartButton.addActionListener(e -> clearCart());

        // Layout for bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bottomPanel.add(totalLabel, BorderLayout.CENTER);
        bottomPanel.add(clearCartButton, BorderLayout.EAST);

        // Add all panels to main frame
        frame.add(productPanel, BorderLayout.WEST);
        frame.add(cartPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        displayProducts(); // Show products in the list
        frame.setVisible(true); // Show UI
    }


    // Fill left-side product panel with product names and "Add to Cart" buttons
    private void displayProducts() {
        for (Product product : products) {
            JPanel itemPanel = new JPanel(new BorderLayout(10, 0));
            itemPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            itemPanel.setBackground(Color.WHITE);

            JLabel nameLabel = new JLabel(product.name + " - $" + product.price);
            nameLabel.setFont(mainFont);

            JButton addButton = new JButton("Add to Cart");
            addButton.setFont(mainFont);
            addButton.setBackground(new Color(40, 167, 69)); // Green button color
            addButton.setForeground(Color.WHITE);
            addButton.setFocusPainted(false);
            addButton.setOpaque(true);
            addButton.setBorderPainted(false);

            // Add product to cart when clicked
            addButton.addActionListener(e -> addToCart(product));

            itemPanel.add(nameLabel, BorderLayout.CENTER);
            itemPanel.add(addButton, BorderLayout.EAST);

            productPanel.add(itemPanel);
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

     private void recalculateTotal() {
        total = 0.0;

        for (Product item : cartItems) {
            total += item.price;
        }

        // Safety check to avoid -0.00
        if (Math.abs(total) < 0.0001) {
            total = 0.0;
        }

        updateTotal();
    }


    // Adds a product to the cart panel and updates the total sum
    // Also adds a click-to-remove feature
    private void addToCart(Product product) {
        cartItems.add(product);

        JLabel itemLabel = new JLabel(product.name + " - $" + product.price);
        itemLabel.setFont(mainFont);
        itemLabel.setToolTipText("Click to remove");

        // Clicking an item in the cart removes it
        itemLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                cartItems.remove(product);
                cartPanel.remove(itemLabel);
                recalculateTotal();
                cartPanel.revalidate();
                cartPanel.repaint();
            }
        });

        cartPanel.add(itemLabel);
        recalculateTotal();
        cartPanel.revalidate();
        cartPanel.repaint();
    }

    // Clear the entire shopping cart and reset the total
    private void clearCart() {
        cartItems.clear();
        cartPanel.removeAll();
        recalculateTotal();
        cartPanel.revalidate();
        cartPanel.repaint();
    }

    // Updates the total cost label (up to date and clean format)
    private void updateTotal() {
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    // Ensures UI is created on the Swing event thread (avoid bugs/crashes)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShoppingCartApp::new);
    }
}
