import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class SmartSuggestionsPanel extends JPanel {

    private WardrobeStorage storage;
    private JPanel suggestionsPanel;

    private final Color ivory = new Color(247, 243, 237);
    private final Color forest = new Color(52, 68, 59);
    private final Color forestLight = new Color(75, 95, 80);
    private final Color sand = new Color(216, 195, 165);
    private final Color brown = new Color(114, 92, 77);
    private final Color white = Color.WHITE;
    private final Color lightBorder = new Color(229, 222, 211);

    public SmartSuggestionsPanel() {

        storage = new WardrobeStorage();

        setLayout(new BorderLayout());
        setBackground(ivory);

        add(createHeader(), BorderLayout.NORTH);
        add(createSuggestionsArea(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        generateSuggestions();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ivory);
        header.setBorder(new EmptyBorder(28, 35, 20, 35));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(ivory);

        JLabel heading = new JLabel("Smart Outfit Suggestions");
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(forest);

        JLabel subtitle = new JLabel(
            "Discover new combinations using clothes you already own"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(brown);

        textPanel.add(heading);
        textPanel.add(Box.createVerticalStrut(7));
        textPanel.add(subtitle);

        JLabel tag = new JLabel("SMART STYLE");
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

    private JPanel createSuggestionsArea() {

        suggestionsPanel = new JPanel();
        suggestionsPanel.setLayout(
            new BoxLayout(suggestionsPanel, BoxLayout.Y_AXIS)
        );
        suggestionsPanel.setBackground(ivory);
        suggestionsPanel.setBorder(
            new EmptyBorder(10, 35, 20, 35)
        );

        JScrollPane scrollPane = new JScrollPane(suggestionsPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(ivory);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(ivory);
        wrapper.add(scrollPane, BorderLayout.CENTER);

        return wrapper;
    }

    private JPanel createBottomPanel() {

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBackground(ivory);
        bottom.setBorder(new EmptyBorder(10, 10, 22, 10));

        JButton suggestButton = createStyledButton(
            "Generate Suggestions", forest
        );

        suggestButton.addActionListener(
            e -> generateSuggestions()
        );

        bottom.add(suggestButton);

        return bottom;
    }

    private JButton createStyledButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(white);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(220, 45));
        button.setBorder(new EmptyBorder(10, 15, 10, 15));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(forestLight);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    private void generateSuggestions() {

        suggestionsPanel.removeAll();

        ArrayList<ClothingItem> clothes = storage.loadClothes();

        ArrayList<ClothingItem> tops = new ArrayList<>();
        ArrayList<ClothingItem> bottoms = new ArrayList<>();
        ArrayList<ClothingItem> shoes = new ArrayList<>();

        for (ClothingItem item : clothes) {

            String category = item.getCategory();

            if (category.equalsIgnoreCase("Shirt")
                || category.equalsIgnoreCase("Top")) {
                tops.add(item);
            }

            if (category.equalsIgnoreCase("Trouser")
                || category.equalsIgnoreCase("Bottom")) {
                bottoms.add(item);
            }

            if (category.equalsIgnoreCase("Shoes")) {
                shoes.add(item);
            }
        }

        if (tops.isEmpty() || bottoms.isEmpty() || shoes.isEmpty()) {

            JPanel emptyCard = new JPanel(new BorderLayout());
            emptyCard.setBackground(white);
            emptyCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(lightBorder),
                new EmptyBorder(25, 25, 25, 25)
            ));

            JLabel message = new JLabel(
                "Add at least one top, one bottom and one pair of shoes."
            );

            message.setFont(new Font("Arial", Font.PLAIN, 15));
            message.setForeground(brown);

            emptyCard.add(message, BorderLayout.CENTER);
            emptyCard.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 90)
            );

            suggestionsPanel.add(emptyCard);

        } else {

            int suggestionNumber = 1;

            for (ClothingItem top : tops) {
                for (ClothingItem bottom : bottoms) {
                    for (ClothingItem shoe : shoes) {

                        JPanel card = new JPanel(new BorderLayout(10, 10));
                        card.setBackground(white);

                        card.setBorder(
                            BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(lightBorder),
                                new EmptyBorder(18, 22, 18, 22)
                            )
                        );

                        JLabel title = new JLabel(
                            "OUTFIT " + suggestionNumber
                        );

                        title.setFont(
                            new Font("Arial", Font.BOLD, 15)
                        );
                        title.setForeground(forest);

                        JLabel details = new JLabel(
                            "<html>"
                            + "<div style='line-height:1.7;'>"
                            + "<b>Top:</b> " + top.getName()
                            + "<br><b>Bottom:</b> " + bottom.getName()
                            + "<br><b>Shoes:</b> " + shoe.getName()
                            + "</div></html>"
                        );

                        details.setFont(
                            new Font("Arial", Font.PLAIN, 14)
                        );
                        details.setForeground(brown);

                        card.add(title, BorderLayout.NORTH);
                        card.add(details, BorderLayout.CENTER);

                        card.setMaximumSize(
                            new Dimension(Integer.MAX_VALUE, 135)
                        );

                        card.setAlignmentX(Component.LEFT_ALIGNMENT);

                        suggestionsPanel.add(card);
                        suggestionsPanel.add(
                            Box.createVerticalStrut(14)
                        );

                        suggestionNumber++;
                    }
                }
            }
        }

        suggestionsPanel.revalidate();
        suggestionsPanel.repaint();
    }
}
