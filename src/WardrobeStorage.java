import java.io.*;
import java.util.ArrayList;

public class WardrobeStorage {

    private final String filePath = "data/clothes.txt";

    public void saveClothes(ArrayList<ClothingItem> clothes) {

        try {

            File folder = new File("data");
            folder.mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter(filePath)
            );

            for (ClothingItem item : clothes) {

                writer.write(
                    item.getId() + "," +
                    item.getName() + "," +
                    item.getCategory() + "," +
                    item.getColor() + "," +
                    item.getSize() + "," +
                    item.getPrice() + "," +
                    item.getImagePath() + "," +
                    item.getTimesWorn()
                );

                writer.newLine();
            }

            writer.close();

            System.out.println("Clothing saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving clothes: " + e.getMessage());
        }
    }

    public ArrayList<ClothingItem> loadClothes() {

        ArrayList<ClothingItem> clothes = new ArrayList<>();

        File file = new File(filePath);

        if (!file.exists()) {
            return clothes;
        }

        try {

            BufferedReader reader = new BufferedReader(
                new FileReader(file)
            );

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 8) {

                    ClothingItem item = new ClothingItem(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        Double.parseDouble(data[5]),
                        data[6]
                    );

                    item.setTimesWorn(
                        Integer.parseInt(data[7])
                    );

                    clothes.add(item);
                }
            }

            reader.close();

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error loading clothes: " + e.getMessage());
        }

        return clothes;
    }
}
