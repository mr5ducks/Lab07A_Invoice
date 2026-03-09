import java.util.ArrayList;
public class Invoice {
    private ArrayList<LineItem> items;
    public Invoice() {
        items = new ArrayList<>();
    }
    public void addItem(LineItem item) {
        items.add(item);
    }
    public double getTotalAmount() {
    double total = 0;
    for (LineItem item : items) {
    total += item.getTotal();
    }
    return total;
    }
    public String displayInvoice() {
    StringBuilder output = new StringBuilder();
    output.append("ITEM\tQTY\tPRICE\tTOTAL\n");
    output.append("---------------------------------\n");
    for (LineItem item : items) {
    Product p = item.getProduct();
    output.append(p.getName())
    .append("\t")
    .append(item.getQuantity())
    .append("\t$")
    .append(p.getUnitPrice())
    .append("\t$")
    .append(item.getTotal())
    .append("\n");
    }
    output.append("\nAMOUNT DUE: $").append(getTotalAmount());
    return output.toString();
    }
}