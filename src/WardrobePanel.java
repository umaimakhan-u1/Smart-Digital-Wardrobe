import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class WardrobePanel extends JPanel {

    private JPanel gallery;
    private ArrayList<ClothingItem> clothes;
    private WardrobeStorage storage;

    private UndoStack undoStack = new UndoStack();
    private ClothingBST clothingBST = new ClothingBST();

    private final Color ivory = new Color(247, 243, 237);
    private final Color forest = new Color(52, 68, 59);
    private final Color forestLight = new Color(75, 95, 80);
    private final Color sand = new Color(216, 195, 165);
    private final Color brown = new Color(114, 92, 77);
    private final Color mutedRed = new Color(174, 91, 91);
    private final Color white = Color.WHITE;

    public WardrobePanel() {

        setLayout(new BorderLayout());
        setBackground(ivory);

        storage = new WardrobeStorage();
        clothes = storage.loadClothes();

        if (clothes.isEmpty()) {

            clothes.add(new ClothingItem(
                1, "Blue Button-Down Shirt",
                "Shirt", "Blue", "M", 1500,
                "images/blue-shirt.jpg"
            ));

            clothes.add(new ClothingItem(
                2, "Brown Trouser",
                "Trouser", "Brown", "M", 2000,
                "images/brown-trouser.jpg"
            ));

            clothes.add(new ClothingItem(
                3, "Beige Shoes",
                "Shoes", "Beige", "42", 3000,
                "images/beige-shoes.jpg"
            ));

            storage.saveClothes(clothes);
        }

        rebuildBST();

        createHeader();
        createGallery();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout(10, 15));
        header.setBackground(ivory);
        header.setBorder(
            new EmptyBorder(25, 30, 15, 30)
        );

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(
            new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );
        titlePanel.setBackground(ivory);

        JLabel heading = new JLabel("My Wardrobe");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(forest);

        JLabel subtitle = new JLabel(
            "Your collection, organized in one beautiful place."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(brown);

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        JButton searchButton = createButton(
            "Search by ID", forestLight
        );

        JButton undoButton = createButton(
            "Undo Delete", brown
        );

        JButton addButton = createButton(
            "+ Add Clothing", forest
        );

        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 9, 5)
        );
        actions.setBackground(ivory);

        actions.add(searchButton);
        actions.add(undoButton);
        actions.add(addButton);

        header.add(actions, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        searchButton.addActionListener(e -> searchClothing());
        undoButton.addActionListener(e -> undoDelete());
        addButton.addActionListener(e -> showAddClothingDialog());
    }

    private void createGallery() {

        gallery = new JPanel(new GridLayout(0, 3, 22, 22));
        gallery.setBackground(ivory);
        gallery.setBorder(
            new EmptyBorder(15, 30, 30, 30)
        );

        refreshGallery();

        JScrollPane scrollPane = new JScrollPane(gallery);
        scrollPane.setBorder(null);
        scrollPane.setBackground(ivory);
        scrollPane.getViewport().setBackground(ivory);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void rebuildBST() {

        clothingBST.clear();

        for (ClothingItem item : clothes) {
            clothingBST.insert(item);
        }
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(white);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setBorder(
            new EmptyBorder(11, 15, 11, 15)
        );
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    private void refreshGallery() {

        gallery.removeAll();

        for (ClothingItem item : clothes) {
            addClothingCard(item);
        }

        gallery.revalidate();
        gallery.repaint();
    }

    private void addClothingCard(ClothingItem item) {

        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(white);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(230, 224, 215)
                ),
                new EmptyBorder(13, 13, 13, 13)
            )
        );

        JLabel imageLabel = new JLabel(
            "No Image", SwingConstants.CENTER
        );

        imageLabel.setPreferredSize(new Dimension(200, 205));
        imageLabel.setBackground(new Color(244, 240, 233));
        imageLabel.setOpaque(true);

        File imageFile = new File(item.getImagePath());

        if (!imageFile.exists()) {
            imageFile = new File(
                "images", new File(item.getImagePath()).getName()
            );
        }

        if (imageFile.exists()) {

            ImageIcon original = new ImageIcon(
                imageFile.getAbsolutePath()
            );

            Image resized = original.getImage().getScaledInstance(
                200, 205, Image.SCALE_SMOOTH
            );

            imageLabel.setText("");
            imageLabel.setIcon(new ImageIcon(resized));
        }

        card.add(imageLabel, BorderLayout.CENTER);

        JPanel details = new JPanel();
        details.setLayout(
            new BoxLayout(details, BoxLayout.Y_AXIS)
        );
        details.setBackground(white);

        JLabel nameLabel = new JLabel(item.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setForeground(forest);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel categoryLabel = new JLabel(
            item.getCategory().toUpperCase()
        );
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 10));
        categoryLabel.setForeground(brown);
        categoryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel priceLabel = new JLabel(
            "Rs. " + item.getPrice()
        );
        priceLabel.setFont(new Font("Arial", Font.BOLD, 13));
        priceLabel.setForeground(forestLight);
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel wornLabel = new JLabel(
            "Worn " + item.getTimesWorn() + " times"
        );
        wornLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        wornLabel.setForeground(brown);
        wornLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        details.add(nameLabel);
        details.add(Box.createVerticalStrut(6));
        details.add(categoryLabel);
        details.add(Box.createVerticalStrut(6));
        details.add(priceLabel);
        details.add(Box.createVerticalStrut(5));
        details.add(wornLabel);

        card.add(details, BorderLayout.NORTH);

        JButton editButton = createButton("Edit", forestLight);
        JButton wornButton = createButton("Mark Worn", forest);
        JButton deleteButton = createButton("Delete", mutedRed);

        JPanel buttons = new JPanel(
            new GridLayout(1, 3, 7, 0)
        );
        buttons.setBackground(white);

        buttons.add(editButton);
        buttons.add(wornButton);
        buttons.add(deleteButton);

        card.add(buttons, BorderLayout.SOUTH);

        editButton.addActionListener(e -> editClothing(item));

        wornButton.addActionListener(e -> {

            item.wearItem();

            storage.saveClothes(clothes);
            refreshGallery();

            JOptionPane.showMessageDialog(
                this,
                item.getName() + " marked as worn!\n"
                + "Total times worn: " + item.getTimesWorn(),
                "Wear Count Updated",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        deleteButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete "
                    + item.getName() + "?",
                "Delete Clothing",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                undoStack.push(item);

                clothes.remove(item);
                storage.saveClothes(clothes);

                rebuildBST();
                refreshGallery();

                JOptionPane.showMessageDialog(
                    this, "Clothing deleted successfully!"
                );
            }
        });

        gallery.add(card);
    }

    private void searchClothing() {

        String input = JOptionPane.showInputDialog(
            this, "Enter Clothing ID:"
        );

        if (input == null || input.trim().isEmpty()) {
            return;
        }

        try {

            int id = Integer.parseInt(input.trim());
            ClothingItem foundItem = clothingBST.search(id);

            if (foundItem != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Clothing Found!\n\n"
                    + "ID: " + foundItem.getId() + "\n"
                    + "Name: " + foundItem.getName() + "\n"
                    + "Category: " + foundItem.getCategory() + "\n"
                    + "Color: " + foundItem.getColor() + "\n"
                    + "Size: " + foundItem.getSize() + "\n"
                    + "Price: Rs. " + foundItem.getPrice() + "\n"
                    + "Times Worn: " + foundItem.getTimesWorn(),
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "No clothing item found with ID: " + id,
                    "Not Found",
                    JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid numeric ID."
            );
        }
    }

    private void undoDelete() {

        if (undoStack.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "There are no deleted items to restore."
            );

            return;
        }

        ClothingItem restoredItem = undoStack.pop();

        clothes.add(restoredItem);

        storage.saveClothes(clothes);

        rebuildBST();
        refreshGallery();

        JOptionPane.showMessageDialog(
            this,
            restoredItem.getName() + " has been restored!"
        );
    }

    private void editClothing(ClothingItem item) {

        JTextField nameField = new JTextField(item.getName());
        JTextField categoryField = new JTextField(item.getCategory());
        JTextField colorField = new JTextField(item.getColor());
        JTextField sizeField = new JTextField(item.getSize());

        JTextField priceField = new JTextField(
            String.valueOf(item.getPrice())
        );

        JTextField imageField = new JTextField(
            new File(item.getImagePath()).getName()
        );

        Object[] fields = {
            "Clothing Name:", nameField,
            "Category:", categoryField,
            "Color:", colorField,
            "Size:", sizeField,
            "Price:", priceField,
            "Image Filename:", imageField
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Edit Clothing",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {

                String name = nameField.getText().trim();
                String category = categoryField.getText().trim();
                String color = colorField.getText().trim();
                String size = sizeField.getText().trim();
                String imageName = imageField.getText().trim();

                double price = Double.parseDouble(
                    priceField.getText().trim()
                );

                if (name.isEmpty() || category.isEmpty()
                    || color.isEmpty() || size.isEmpty()
                    || imageName.isEmpty() || price < 0) {

                    JOptionPane.showMessageDialog(
                        this, "Please enter valid details."
                    );

                    return;
                }

                item.setName(name);
                item.setCategory(category);
                item.setColor(color);
                item.setSize(size);
                item.setPrice(price);
                item.setImagePath("images/" + imageName);

                storage.saveClothes(clothes);
                refreshGallery();

                JOptionPane.showMessageDialog(
                    this, "Clothing updated successfully!"
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this, "Please enter a valid numeric price."
                );
            }
        }
    }

    private void showAddClothingDialog() {

        JTextField nameField = new JTextField();
        JTextField imageField = new JTextField();

        Object[] fields = {
            "Clothing Name:", nameField,
            "Image Filename:", imageField
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Add New Clothing",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String name = nameField.getText().trim();
            String imageName = imageField.getText().trim();

            if (name.isEmpty() || imageName.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill in both fields."
                );

                return;
            }

            int newId = 1;

            for (ClothingItem item : clothes) {
                if (item.getId() >= newId) {
                    newId = item.getId() + 1;
                }
            }

            ClothingItem newItem = new ClothingItem(
                newId, name, "Other",
                "Not specified", "Not specified",
                0.0, "images/" + imageName
            );

            clothes.add(newItem);

            storage.saveClothes(clothes);

            rebuildBST();
            refreshGallery();

            JOptionPane.showMessageDialog(
                this, "Clothing added successfully!"
            );
        }
    }
}
