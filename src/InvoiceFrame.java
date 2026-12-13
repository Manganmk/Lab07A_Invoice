import javax.swing.*;
import java.awt.*;

public class InvoiceFrame extends JFrame
{
    private Invoice invoice = new Invoice(null);

    private JPanel mainPanel;
    private JPanel inputPanel;
    private JPanel customerPanel;
    private JPanel itemPanel;
    private JPanel displayPanel;
    private JPanel buttonPanel;

    private JTextField nameField;
    private JTextField streetField;
    private JTextField cityField;
    private JTextField stateField;
    private JTextField zipField;

    private JTextField productField;
    private JTextField priceField;
    private JTextField quantityField;
    private JButton addButton;

    private JTextArea invoiceArea;
    private JScrollPane scrollPane;

    private JButton showButton;
    private JButton newButton;
    private JButton quitButton;

    private Font fieldFont = new Font("SansSerif", Font.PLAIN, 15);
    private Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

    public InvoiceFrame()
    {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        createInputPanel();
        mainPanel.add(inputPanel, BorderLayout.NORTH);

        createDisplayPanel();
        mainPanel.add(displayPanel, BorderLayout.CENTER);

        createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setSize(900, 800);
        setLocationRelativeTo(null);
    }

    private void createInputPanel()
    {
        inputPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        customerPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        customerPanel.setBorder(BorderFactory.createTitledBorder("Bill To"));
        nameField = addField(customerPanel, "Name:");
        streetField = addField(customerPanel, "Street:");
        cityField = addField(customerPanel, "City:");
        stateField = addField(customerPanel, "State:");
        zipField = addField(customerPanel, "Zip:");

        itemPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        itemPanel.setBorder(BorderFactory.createTitledBorder("Add Line Item"));
        productField = addField(itemPanel, "Product:");
        priceField = addField(itemPanel, "Unit Price:");
        quantityField = addField(itemPanel, "Quantity:");

        itemPanel.add(new JLabel(""));
        addButton = new JButton("Add Item");
        addButton.setFont(buttonFont);
        addButton.addActionListener(e -> addLineItem());
        itemPanel.add(addButton);

        inputPanel.add(customerPanel);
        inputPanel.add(itemPanel);
    }

    private JTextField addField(JPanel panel, String labelText)
    {
        JLabel label = new JLabel(labelText, JLabel.RIGHT);
        label.setFont(fieldFont);
        JTextField field = new JTextField(15);
        field.setFont(fieldFont);
        panel.add(label);
        panel.add(field);
        return field;
    }

    private void createDisplayPanel()
    {
        displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBorder(BorderFactory.createTitledBorder("Invoice"));

        invoiceArea = new JTextArea(18, 55);
        invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        invoiceArea.setEditable(false);
        invoiceArea.setMargin(new Insets(10, 15, 10, 15));

        scrollPane = new JScrollPane(invoiceArea);
        displayPanel.add(scrollPane, BorderLayout.CENTER);
    }

    private void createButtonPanel()
    {
        buttonPanel = new JPanel(new GridLayout(1, 3, 30, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 100, 5, 100));

        showButton = new JButton("Show Invoice");
        newButton = new JButton("New Invoice");
        quitButton = new JButton("Quit");

        showButton.setFont(buttonFont);
        newButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);

        showButton.addActionListener(e -> showInvoice());
        newButton.addActionListener(e -> newInvoice());
        quitButton.addActionListener(e -> quit());

        buttonPanel.add(showButton);
        buttonPanel.add(newButton);
        buttonPanel.add(quitButton);
    }

    private void addLineItem()
    {
        String description = productField.getText().trim();
        if (description.isEmpty())
        {
            showError("Please enter a product name.");
            return;
        }

        double price;
        try
        {
            price = Double.parseDouble(priceField.getText().trim());
        }
        catch (NumberFormatException ex)
        {
            showError("Unit price must be a number, like 29.95");
            return;
        }
        if (price < 0)
        {
            showError("Unit price cannot be negative.");
            return;
        }

        int quantity;
        try
        {
            quantity = Integer.parseInt(quantityField.getText().trim());
        }
        catch (NumberFormatException ex)
        {
            showError("Quantity must be a whole number, like 3");
            return;
        }
        if (quantity < 1)
        {
            showError("Quantity must be at least 1.");
            return;
        }

        invoice.add(new Product(description, price), quantity);

        productField.setText("");
        priceField.setText("");
        quantityField.setText("");
        productField.requestFocus();

        showInvoice();
    }

    private void showInvoice()
    {
        invoice.setBillingAddress(new Address(
                nameField.getText().trim(),
                streetField.getText().trim(),
                cityField.getText().trim(),
                stateField.getText().trim(),
                zipField.getText().trim()));

        invoiceArea.setText(invoice.format());
        invoiceArea.setCaretPosition(0);
    }

    private void newInvoice()
    {
        invoice = new Invoice(null);

        nameField.setText("");
        streetField.setText("");
        cityField.setText("");
        stateField.setText("");
        zipField.setText("");
        productField.setText("");
        priceField.setText("");
        quantityField.setText("");
        invoiceArea.setText("");
    }

    private void quit()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Quit",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }

    private void showError(String message)
    {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.WARNING_MESSAGE);
    }
}
