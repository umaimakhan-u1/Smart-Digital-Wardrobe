import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class OutfitPanel extends JPanel {

    private JComboBox<ClothingItem> topBox;
    private JComboBox<ClothingItem> bottomBox;
    private JComboBox<ClothingItem> shoesBox;

    private JLabel topImage;
    private JLabel bottomImage;
    private JLabel shoesImage;
    private JLabel queueStatus;

    private WardrobeStorage storage;
    private OutfitQueue outfitQueue;

    // Premium theme colors
    private final Color ivory = new Color(247, 243, 237);
    private final Color forest = new Color(52, 68, 59);
    private final Color forestLight = new Color(75, 95, 80);
    private final Color sand = new Color(216, 195, 165);
    private final Color brown = new Color(114, 92, 77);
    private final Color white = Color.WHITE;
    private final Color lightBorder = new Color(229, 222, 211);

    public OutfitPanel() {

        setLayout(new BorderLayout());
        setBackground(ivory);

        storage = new WardrobeStorage();
        outfitQueue = new OutfitQueue();

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);

        updateQueueStatus();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ivory);
        header.setBorder(new EmptyBorder(28, 35, 18, 35));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(ivory);

        JLabel heading = new JLabel("Outfit Creator");
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(forest);

        JLabel subtitle = new JLabel(
            "Create your perfect look by mixing and matching your clothes"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(brown);

        textPanel.add(heading);
        textPanel.add(Box.createVerticalStrut(7));
        textPanel.add(subtitle);

        JLabel tag = new JLabel("MY STYLE");
        tag.setFont(new Font("Arial", Font.BOLD, 12));
        tag.setForeground(forest);
        tag.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(sand),
            new EmptyBorder(9, 15, 9, 15)
        ));

        header.add(textPanel, BorderLayout.WEST);
        header.add(tag, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(ivory);
        main.setBorder(new EmptyBorder(5, 35, 25, 35));

        JPanel previewSection = new JPanel(new BorderLayout(10, 12));
        previewSection.setBackground(ivory);

        JLabel previewHeading = new JLabel("Your Outfit Preview");
        previewHeading.setFont(new Font("Arial", Font.BOLD, 19));
        previewHeading.setForeground(forest);

        previewSection.add(previewHeading, BorderLayout.NORTH);

        JPanel previewPanel = new JPanel(new GridLayout(1, 3, 18, 0));
        previewPanel.setBackground(ivory);

        topImage = new JLabel("Select a Top", SwingConstants.CENTER);
        bottomImage = new JLabel("Select Bottom", SwingConstants.CENTER);
        shoesImage = new JLabel("Select Shoes", SwingConstants.CENTER);

        styleImageLabel(topImage);
        styleImageLabel(bottomImage);
        styleImageLabel(shoesImage);

        previewPanel.add(createPreviewCard("01  TOP", topImage));
        previewPanel.add(createPreviewCard("02  BOTTOM", bottomImage));
        previewPanel.add(createPreviewCard("03  SHOES", shoesImage));

        previewSection.add(previewPanel, BorderLayout.CENTER);

        JPanel lowerSection = new JPanel();
        lowerSection.setLayout(new BoxLayout(lowerSection, BoxLayout.Y_AXIS));
        lowerSection.setBackground(ivory);

        JPanel selectionCard = createSelectionCard();

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 15)
        );
        buttonPanel.setBackground(ivory);

        JButton previewButton = createStyledButton(
            "Preview Outfit", forest
        );

        JButton addQueueButton = createStyledButton(
            "Add to Queue", forestLight
        );

        JButton processButton = createStyledButton(
            "Process Next", brown
        );

        JButton viewQueueButton = createStyledButton(
            "View Queue", new Color(155, 119, 88)
        );

        buttonPanel.add(previewButton);
        buttonPanel.add(addQueueButton);
        buttonPanel.add(processButton);
        buttonPanel.add(viewQueueButton);

        queueStatus = new JLabel("", SwingConstants.CENTER);
        queueStatus.setFont(new Font("Arial", Font.BOLD, 14));
        queueStatus.setForeground(forest);
        queueStatus.setBorder(new EmptyBorder(5, 0, 0, 0));

        lowerSection.add(selectionCard);
        lowerSection.add(buttonPanel);
        lowerSection.add(queueStatus);

        main.add(previewSection, BorderLayout.CENTER);
        main.add(lowerSection, BorderLayout.SOUTH);

        previewButton.addActionListener(e -> createOutfit());
        addQueueButton.addActionListener(e -> addOutfitToQueue());
        processButton.addActionListener(e -> processNextOutfit());
        viewQueueButton.addActionListener(e -> viewQueue());

        return main;
    }

    private JPanel createSelectionCard() {

        JPanel card = new JPanel(new GridLayout(3, 2, 15, 12));
        card.setBackground(white);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBorder),
            new EmptyBorder(18, 22, 18, 22)
        ));

        topBox = new JComboBox<>();
        bottomBox = new JComboBox<>();
        shoesBox = new JComboBox<>();

        styleComboBox(topBox);
        styleComboBox(bottomBox);
        styleComboBox(shoesBox);

        loadClothingOptions();

        card.add(createLabel("Choose Your Top"));
        card.add(topBox);

        card.add(createLabel("Choose Your Bottom"));
        card.add(bottomBox);

        card.add(createLabel("Choose Your Shoes"));
        card.add(shoesBox);

        return card;
    }

    private JPanel createPreviewCard(String title, JLabel imageLabel) {

        JPanel card = new JPanel(new BorderLayout(8, 10));
        card.setBackground(white);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBorder),
            new EmptyBorder(13, 13, 13, 13)
        ));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));
        titleLabel.setForeground(forest);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(imageLabel, BorderLayout.CENTER);

        return card;
    }

    private void styleImageLabel(JLabel label) {

        label.setFont(new Font("Arial", Font.PLAIN, 13));
        label.setForeground(brown);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(180, 190));
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(forest);

        return label;
    }

    private void styleComboBox(JComboBox<ClothingItem> combo) {

        combo.setFont(new Font("Arial", Font.PLAIN, 14));
        combo.setBackground(white);
        combo.setForeground(forest);
        combo.setPreferredSize(new Dimension(250, 38));
    }

    private JButton createStyledButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(white);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(155, 43));
        button.setBorder(new EmptyBorder(8, 14, 8, 14));

        Color originalColor = color;

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(originalColor.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(originalColor);
            }
        });

        return button;
    }

    private void loadClothingOptions() {

        ArrayList<ClothingItem> clothes = storage.loadClothes();

        for (ClothingItem item : clothes) {

            String category = item.getCategory();

            if (category.equalsIgnoreCase("Shirt")
                || category.equalsIgnoreCase("Top")) {
                topBox.addItem(item);
            }

            if (category.equalsIgnoreCase("Trouser")
                || category.equalsIgnoreCase("Bottom")) {
                bottomBox.addItem(item);
            }

            if (category.equalsIgnoreCase("Shoes")) {
                shoesBox.addItem(item);
            }
        }
    }

    private ClothingItem[] getSelectedClothes() {

        ClothingItem top =
            (ClothingItem) topBox.getSelectedItem();

        ClothingItem bottom =
            (ClothingItem) bottomBox.getSelectedItem();

        ClothingItem shoes =
            (ClothingItem) shoesBox.getSelectedItem();

        if (top == null || bottom == null || shoes == null) {

            JOptionPane.showMessageDialog(
                this,
                "Please add a top, bottom and shoes to your wardrobe."
            );

            return null;
        }

        return new ClothingItem[] {top, bottom, shoes};
    }

    private String getOutfitDescription(ClothingItem[] outfit) {

        return "Top: " + outfit[0].getName()
            + " | Bottom: " + outfit[1].getName()
            + " | Shoes: " + outfit[2].getName();
    }

    private void createOutfit() {

        ClothingItem[] outfit = getSelectedClothes();

        if (outfit == null) {
            return;
        }

        showImage(topImage, outfit[0]);
        showImage(bottomImage, outfit[1]);
        showImage(shoesImage, outfit[2]);
    }

    private void addOutfitToQueue() {

        ClothingItem[] outfit = getSelectedClothes();

        if (outfit == null) {
            return;
        }

        String description = getOutfitDescription(outfit);

        outfitQueue.enqueue(description);

        updateQueueStatus();

        JOptionPane.showMessageDialog(
            this,
            "Outfit added to the queue successfully!",
            "Outfit Queue",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void processNextOutfit() {

        if (outfitQueue.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "There are no outfits waiting in the queue.",
                "Queue Empty",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String outfit = outfitQueue.dequeue();

        updateQueueStatus();

        JOptionPane.showMessageDialog(
            this,
            "Next Outfit Processed:\n\n" + outfit,
            "Outfit Processing",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void viewQueue() {

        if (outfitQueue.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Your outfit queue is currently empty.",
                "View Queue",
                JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        ArrayList<String> outfits = outfitQueue.getAllOutfits();

        StringBuilder queueDetails = new StringBuilder();
        queueDetails.append("OUTFITS WAITING IN QUEUE\n\n");

        for (int i = 0; i < outfits.size(); i++) {

            queueDetails.append(i + 1)
                .append(". ")
                .append(outfits.get(i))
                .append("\n\n");
        }

        JTextArea textArea = new JTextArea(queueDetails.toString());

        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setEditable(false);
        textArea.setBackground(ivory);
        textArea.setForeground(forest);
        textArea.setBorder(new EmptyBorder(15, 15, 15, 15));

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(textArea),
            "Your Outfit Queue",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void updateQueueStatus() {

        queueStatus.setText(
            "Outfits Waiting in Queue: " + outfitQueue.size()
        );
    }

    private void showImage(JLabel label, ClothingItem item) {

        File file = new File(item.getImagePath());

        if (!file.exists()) {
            file = new File("images",
                new File(item.getImagePath()).getName());
        }

        if (file.exists()) {

            ImageIcon icon = new ImageIcon(file.getAbsolutePath());

            Image image = icon.getImage().getScaledInstance(
                170, 180, Image.SCALE_SMOOTH
            );

            label.setText("");
            label.setIcon(new ImageIcon(image));

        } else {

            label.setIcon(null);
            label.setText("Image not found");
        }
    }
}
