public class ClothingItem {

    private int id;
    private String name;
    private String category;
    private String color;
    private String size;
    private double price;
    private String imagePath;
    private int timesWorn;

    public ClothingItem(int id, String name, String category,
                        String color, String size, double price,
                        String imagePath) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.color = color;
        this.size = size;
        this.price = price;
        this.imagePath = imagePath;
        this.timesWorn = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getColor() {
        return color;
    }

    public String getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }

    public String getImagePath() {
        return imagePath;
    }

    public int getTimesWorn() {
        return timesWorn;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void wearItem() {
        timesWorn++;
    }

    public void setTimesWorn(int timesWorn) {
        this.timesWorn = timesWorn;
    }
}
