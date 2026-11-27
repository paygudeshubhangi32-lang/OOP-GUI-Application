
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

// Product Class
class Product {
    private int id;
    private String name;
    private double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

// Cart Item Class
class CartItem {
    Product product;
    int quantity;

    CartItem(Product product) {
        this.product = product;
        quantity = 1;
    }

    double getSubtotal() {
        return product.getPrice() * quantity;
    }
}

// Shopping Cart Class
class ShoppingCart {
    ArrayList<CartItem> items = new ArrayList<>();

    void addProduct(Product p) {
        for (CartItem item : items) {
            if (item.product.getId() == p.getId()) {
                item.quantity++;
                return;
            }
        }
        items.add(new CartItem(p));
    }

    void removeProduct(int index) {
        if (index >= 0 && index < items.size())
            items.remove(index);
    }

    double getTotal() {
        double total = 0;
        for (CartItem item : items)
            total += item.getSubtotal();
        return total;
    }

    void clearCart() {
        items.clear();
    }
}

// Main GUI Class
public class FashionStore extends JFrame {

    ShoppingCart cart = new ShoppingCart();

    DefaultTableModel model;
    JTable table;
    JLabel totalLabel;

    Color pink = new Color(230, 130, 165);

    FashionStore() {

        setTitle("Fashion Store");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(Color.WHITE);
        main.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        // Heading
        JLabel heading = new JLabel(
            "FASHION STORE - Your Style, Your Choice!",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(190, 60, 110));

        main.add(heading, BorderLayout.NORTH);

        // Products
        JPanel products = new JPanel(new GridLayout(3, 2, 10, 10));
        products.setBackground(Color.WHITE);

        Product[] list = {
            new Product(1, "Stylish Kurti", 599),
            new Product(2, "Casual Shirt", 799),
            new Product(3, "Blue Jeans", 999),
            new Product(4, "Summer Dress", 899),
            new Product(5, "Fashion Top", 499),
            new Product(6, "Traditional Saree", 1499)
        };

        for (Product p : list) {

            JPanel card = new JPanel(new GridLayout(3, 1));
            card.setBackground(new Color(255, 235, 242));
            card.setBorder(BorderFactory.createLineBorder(pink));

            JLabel name = new JLabel(p.getName(), JLabel.CENTER);
            JLabel price = new JLabel(
                "Price: Rs. " + p.getPrice(), JLabel.CENTER
            );

            JButton add = new JButton("Add to Cart");

            add.addActionListener(e -> {
                cart.addProduct(p);
                updateCart();
            });

            card.add(name);
            card.add(price);
            card.add(add);

            products.add(card);
        }

        JScrollPane productScroll = new JScrollPane(products);
        productScroll.setBorder(
            BorderFactory.createTitledBorder("Available Products")
        );

        // Cart Table
        model = new DefaultTableModel(
            new String[]{"Product", "Price", "Quantity", "Subtotal"}, 0
        );

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane cartScroll = new JScrollPane(table);
        cartScroll.setBorder(
            BorderFactory.createTitledBorder("Shopping Cart")
        );

        // Buttons
        JButton remove = new JButton("Remove Item");
        JButton clear = new JButton("Clear Cart");
        JButton checkout = new JButton("Checkout");

        totalLabel = new JLabel("Total: Rs. 0.00");

        remove.addActionListener(e -> removeItem());
        clear.addActionListener(e -> clearCart());
        checkout.addActionListener(e -> checkout());

        JPanel buttons = new JPanel(new GridLayout(2, 2, 5, 5));

        buttons.add(remove);
        buttons.add(clear);
        buttons.add(totalLabel);
        buttons.add(checkout);

        JPanel cartPanel = new JPanel(new BorderLayout(10, 10));
        cartPanel.add(cartScroll, BorderLayout.CENTER);
        cartPanel.add(buttons, BorderLayout.SOUTH);

        // Main Layout
        JSplitPane split = new JSplitPane(
            JSplitPane.HORIZONTAL_SPLIT,
            productScroll,
            cartPanel
        );

        split.setDividerLocation(400);

        main.add(split, BorderLayout.CENTER);
        add(main);

        setVisible(true);
    }

    // Update Cart
    void updateCart() {

        model.setRowCount(0);

        for (CartItem item : cart.items) {
            model.addRow(new Object[]{
                item.product.getName(),
                item.product.getPrice(),
                item.quantity,
                item.getSubtotal()
            });
        }

        totalLabel.setText(
            "Total: Rs. " + String.format("%.2f", cart.getTotal())
        );
    }

    // Remove Product
    void removeItem() {

        int row = table.getSelectedRow();

        if (row >= 0) {
            cart.removeProduct(row);
            updateCart();
        } else {
            JOptionPane.showMessageDialog(this, "Select an item!");
        }
    }

    // Clear Cart
    void clearCart() {

        cart.clearCart();
        updateCart();

        JOptionPane.showMessageDialog(this, "Cart Cleared!");
    }

    // Checkout
    void checkout() {

        if (cart.items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is Empty!");
            return;
        }

        String bill = "FASHION STORE\n\n";

        for (CartItem item : cart.items) {
            bill += item.product.getName()
                + " x " + item.quantity
                + " = Rs. " + item.getSubtotal() + "\n";
        }

        bill += "\nTotal Amount: Rs. " + cart.getTotal();
        bill += "\n\nThank You For Shopping!";

        JOptionPane.showMessageDialog(this, bill, "Final Bill",
            JOptionPane.INFORMATION_MESSAGE);

        cart.clearCart();
        updateCart();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FashionStore());
    }
}
