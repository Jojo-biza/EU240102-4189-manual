import java.util.ArrayList;
import java.util.List;

class Item {
    private String skuName;
    private int quantity;

    public Item(String skuName, int quantity) {
        this.skuName = skuName;
        this.quantity = quantity;
    }
    public String getSkuName() { return skuName; }
    public int getQuantity() { return quantity; }
}

class Inventory {
    private List<Item> stockList = new ArrayList<>();

    public void registerItem(Item item) { stockList.add(item); }
    
    public void inspectInventory() {
        for (Item item : stockList) {
            System.out.println("SKU: " + item.getSkuName() + " | Stock level: " + item.getQuantity());
        }
    }
}