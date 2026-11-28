import java.util.ArrayList;

public class WardrobeManager {

    private ArrayList<ClothingItem> clothes;

    public WardrobeManager() {
        clothes = new ArrayList<>();
    }

    public void addClothing(ClothingItem item) {
        clothes.add(item);
        System.out.println("Clothing item added successfully!");
    }

    public ArrayList<ClothingItem> getAllClothes() {
        return clothes;
    }

    public ClothingItem searchById(int id) {

        for (ClothingItem item : clothes) {
            if (item.getId() == id) {
                return item;
            }
        }

        return null;
    }

    public void deleteClothing(int id) {

        ClothingItem item = searchById(id);

        if (item != null) {
            clothes.remove(item);
            System.out.println("Clothing item deleted!");
        } else {
            System.out.println("Clothing item not found!");
        }
    }

    public int getTotalClothes() {
        return clothes.size();
    }
}