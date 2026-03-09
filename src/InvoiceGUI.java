import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class InvoiceGUI extends JFrame {
private JTextField nameField;
private JTextField priceField;
private JTextField quantityField;
private JTextArea outputArea;
private Invoice invoice;
public InvoiceGUI() {
invoice = new Invoice();
setTitle("Invoice Generator");
setSize(500,400);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
JPanel panel = new JPanel();
panel.add(new JLabel("Product Name"));
nameField = new JTextField(10);
panel.add(nameField);
panel.add(new JLabel("Unit Price"));
priceField = new JTextField(5);
panel.add(priceField);
panel.add(new JLabel("Quantity"));
quantityField = new JTextField(5);
panel.add(quantityField);
JButton addButton = new JButton("Add Item");
panel.add(addButton);
JButton showButton = new JButton("Show Invoice");
panel.add(showButton);
outputArea = new JTextArea(15,40);
JScrollPane scroll = new JScrollPane(outputArea);
add(panel,"North");
add(scroll,"Center");
addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int qty = Integer.parseInt(quantityField.getText());
            Product product = new Product(name, price);
            LineItem item = new LineItem(product, qty);
            invoice.addItem(item);
            nameField.setText("");
            priceField.setText("");
            quantityField.setText("");
            }
        });

showButton.addActionListener(new ActionListener() {
public void actionPerformed(ActionEvent e) {
outputArea.setText(invoice.displayInvoice());
}
});
}
public static void main(String[] args) {
        new InvoiceGUI().setVisible(true);
    }
}