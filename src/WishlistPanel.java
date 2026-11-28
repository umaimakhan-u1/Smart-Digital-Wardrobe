import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

public class WishlistPanel extends JPanel {

    private ArrayList<String> wishlist;
    private DefaultListModel<String> listModel;
    private JList<String> itemList;

    private final String filePath = "data/wishlist.txt";

    private final Color cream = new Color(248, 244, 237);
    private final Color brown = new Color(75, 58, 48);

    public WishlistPanel() {

        wishlist = new ArrayList<>();
        listModel = new DefaultListModel<>();

        setLayout(new BorderLayout());
        setBackground(cream);

        JLabel heading = new JLabel("My Wishlist");
        heading.setFont(new Font("Serif", Font.BOLD, 30));
        heading.setForeground(brown);

        JLabel subtitle = new JLabel(
            "Keep track of clothing items you want to buy"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(120, 105, 92));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(cream);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 20, 30)
        );

        header.add(heading);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        itemList = new JList<>(listModel);
        itemList.setFont(new Font("Arial", Font.PLAIN, 16));
        itemList.setSelectionBackground(new Color(225, 215, 202));
        itemList.setSelectionForeground(brown);
        itemList.setFixedCellHeight(45);
        itemList.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        JScrollPane scrollPane = new JScrollPane(itemList);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(225, 215, 202)
            )
        );

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(cream);
        centerPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 30, 20, 30)
        );

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        JButton addButton = createButton("Add Item");
        JButton deleteButton = createButton("Delete Selected");

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(cream);
        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 25, 10)
        );

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addItem());
        deleteButton.addActionListener(e -> deleteItem());

        loadWishlist();
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(brown);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(155, 42));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void addItem() {

        String item = JOptionPane.showInputDialog(
            this,
            "Enter the clothing item you want to buy:"
        );

        if (item == null || item.trim().isEmpty()) {
            return;
        }

        wishlist.add(item.trim());
        listModel.addElement(item.trim());

        saveWishlist();

        JOptionPane.showMessageDialog(
            this,
            "Item added to your wishlist!"
        );
    }

    private void deleteItem() {

        int selectedIndex = itemList.getSelectedIndex();

        if (selectedIndex == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an item to delete."
            );

            return;
        }

        wishlist.remove(selectedIndex);
        listModel.remove(selectedIndex);

        saveWishlist();
    }

    private void saveWishlist() {

        try {

            File folder = new File("data");
            folder.mkdirs();

            BufferedWriter writer = new BufferedWriter(
                new FileWriter(filePath)
            );

            for (String item : wishlist) {
                writer.write(item);
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error saving wishlist: " + e.getMessage()
            );
        }
    }

    private void loadWishlist() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(
                new FileReader(file)
            );

            String line;

            while ((line = reader.readLine()) != null) {

                wishlist.add(line);
                listModel.addElement(line);
            }

            reader.close();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading wishlist: " + e.getMessage()
            );
        }
    }
}
