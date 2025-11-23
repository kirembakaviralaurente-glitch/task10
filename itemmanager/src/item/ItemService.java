package item;
import java.util.ArrayList;
import java.util.List;

public class ItemService {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item){
        if(item != null){
            items.add(item);
            System.out.println("Item added: " + item.getName());
        } else {
            System.out.println("Item is null");
        }
    }

    public Item getItem(int index){
        if(index >= 0 && index < items.size()){
            return items.get(index);
        }
        return null;
    }

    public void displayItem(int index, String mode){
        Item item = getItem(index);
        if(item == null){
            System.out.println("Item not found at index: " + index);
            return;
        }
        displaySingleItem(item, mode);
    }

    public void displayAllItems(String mode){
        if(items.isEmpty()){
            System.out.println("No items found");
            return;
        }
        for(Item item : items){
            displaySingleItem(item, mode);
        }
    }
    private void displaySingleItem(Item item, String mode){
        switch(mode.toLowerCase()){
            case "minimal":
                System.out.println("Name: " + item.getName() + ", ID: " + item.getId());
                break;
            case "features":
            case "full":
                System.out.println("Name: " + item.getName() + ", ID: " + item.getId() +
                        ", Category: " + item.getCategory() + ", Price: $" +
                        item.getPrice() + ", Quantity: " + item.getQuantity());
                break;
            case "price":
                System.out.println("Name: " + item.getName() + ", Price: $" + item.getPrice());
                break;
            case "quantity":
                System.out.println("Name: " + item.getName() + ", Quantity: " + item.getQuantity());
                break;
            case "category":
                System.out.println("Name: " + item.getName() + ", Category: " + item.getCategory());
                break;
            default:
                System.out.println("Invalid display mode");
                break;
        }
    }

    public void displayLowStockItems(int threshold) {
        System.out.println("=== LOW STOCK ITEMS (below " + threshold + ") ===");
        boolean found = false;
        for(Item item : items) {
            if(item.getQuantity() < threshold) {
                System.out.println("Item: " + item.getName() + ", Quantity: " + item.getQuantity());
                found = true;
            }
        }
        if(!found) {
            System.out.println("No low stock items");
        }
    }
}