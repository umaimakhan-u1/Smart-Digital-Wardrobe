import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class AnalyticsPanel extends JPanel {

    private WardrobeStorage storage;

    private final Color ivory = new Color(247, 243, 237);
    private final Color forest = new Color(52, 68, 59);
    private final Color forestLight = new Color(75, 95, 80);
    private final Color sand = new Color(216, 195, 165);
    private final Color brown = new Color(114, 92, 77);
    private final Color white = Color.WHITE;
    private final Color lightBorder = new Color(229, 222, 211);

    private JLabel totalLabel;
    private JLabel topsLabel;
    private JLabel bottomsLabel;
    private JLabel shoesLabel;

    private JPanel mostWornPanel;

    public AnalyticsPanel() {

        storage = new WardrobeStorage();

        setLayout(new BorderLayout());
        setBackground(ivory);

        add(createHeader(), BorderLayout.NORTH);
        add(createMainPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        loadAnalytics();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(ivory);
        header.setBorder(new EmptyBorder(28, 35, 20, 35));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(ivory);

        JLabel heading = new JLabel("Wardrobe Analytics");
        heading.setFont(new Font("Serif", Font.BOLD, 32));
        heading.setForeground(forest);

        JLabel subtitle = new JLabel(
            "Understand your clothing collection and usage"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(brown);

        textPanel.add(heading);
        textPanel.add(Box.createVerticalStrut(7));
        textPanel.add(subtitle);

        JLabel tag = new JLabel("COLLECTION INSIGHTS");
        tag.setFont(new Font("Arial", Font.BOLD, 11));
        tag.setForeground(forest);
        tag.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(sand),
            new EmptyBorder(9, 13, 9, 13)
        ));

        header.add(textPanel, BorderLayout.WEST);
        header.add(tag, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainPanel() {

        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(ivory);
        main.setBorder(new EmptyBorder(10, 35, 20, 35));

        JLabel overviewTitle = new JLabel("Collection Overview");
        overviewTitle.setFont(new Font("Arial", Font.BOLD, 19));
        overviewTitle.setForeground(forest);
        overviewTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(overviewTitle);
        main.add(Box.createVerticalStrut(15));

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.setBackground(ivory);
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        totalLabel = createValueLabel();
        topsLabel = createValueLabel();
        bottomsLabel = createValueLabel();
        shoesLabel = createValueLabel();

        statsPanel.add(createStatCard("TOTAL ITEMS", totalLabel));
        statsPanel.add(createStatCard("TOPS", topsLabel));
        statsPanel.add(createStatCard("BOTTOMS", bottomsLabel));
        statsPanel.add(createStatCard("SHOES", shoesLabel));

        main.add(statsPanel);
        main.add(Box.createVerticalStrut(30));

        JLabel mostWornTitle = new JLabel("Most Worn Clothing");
        mostWornTitle.setFont(new Font("Serif", Font.BOLD, 23));
        mostWornTitle.setForeground(forest);
        mostWornTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(mostWornTitle);
        main.add(Box.createVerticalStrut(13));

        mostWornPanel = new JPanel();
        mostWornPanel.setLayout(
            new BoxLayout(mostWornPanel, BoxLayout.Y_AXIS)
        );
        mostWornPanel.setBackground(white);
        mostWornPanel.setBorder(new EmptyBorder(18, 22, 18, 22));
        mostWornPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        main.add(mostWornPanel);

        return main;
    }

    private JLabel createValueLabel() {

        JLabel label = new JLabel("0", SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, 32));
        label.setForeground(forest);

        return label;
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {

        JPanel card = new JPanel(new BorderLayout(5, 15));
        card.setBackground(white);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBorder),
            new EmptyBorder(20, 10, 20, 10)
        ));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setForeground(brown);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createBottomPanel() {

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBackground(ivory);
        bottom.setBorder(new EmptyBorder(8, 10, 22, 10));

        JButton refreshButton = new JButton("Refresh Analytics");

        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setForeground(white);
        refreshButton.setBackground(forest);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.setPreferredSize(new Dimension(200, 44));
        refreshButton.setBorder(new EmptyBorder(10, 15, 10, 15));

        refreshButton.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                refreshButton.setBackground(forestLight);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                refreshButton.setBackground(forest);
            }
        });

        refreshButton.addActionListener(e -> loadAnalytics());

        bottom.add(refreshButton);

        return bottom;
    }

    private void loadAnalytics() {

        ArrayList<ClothingItem> clothes = storage.loadClothes();

        int tops = 0;
        int bottoms = 0;
        int shoes = 0;

        for (ClothingItem item : clothes) {

            String category = item.getCategory();

            if (category.equalsIgnoreCase("Shirt")
                || category.equalsIgnoreCase("Top")) {
                tops++;
            }

            if (category.equalsIgnoreCase("Trouser")
                || category.equalsIgnoreCase("Bottom")) {
                bottoms++;
            }

            if (category.equalsIgnoreCase("Shoes")) {
                shoes++;
            }
        }

        totalLabel.setText(String.valueOf(clothes.size()));
        topsLabel.setText(String.valueOf(tops));
        bottomsLabel.setText(String.valueOf(bottoms));
        shoesLabel.setText(String.valueOf(shoes));

        ClothingPriorityQueue priorityQueue =
            new ClothingPriorityQueue();

        for (ClothingItem item : clothes) {
            priorityQueue.insert(item);
        }

        mostWornPanel.removeAll();

        if (clothes.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                "No clothing items found. Add clothes to view analytics."
            );

            emptyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            emptyLabel.setForeground(brown);

            mostWornPanel.add(emptyLabel);

        } else {

            int count = Math.min(5, clothes.size());

            for (int i = 0; i < count; i++) {

                ClothingItem item =
                    priorityQueue.removeHighestPriority();

                JPanel itemRow = new JPanel(new BorderLayout(15, 5));
                itemRow.setBackground(white);
                itemRow.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 43)
                );
                itemRow.setAlignmentX(Component.LEFT_ALIGNMENT);

                JLabel rankLabel = new JLabel(
                    String.format("%02d", i + 1)
                );

                rankLabel.setFont(new Font("Arial", Font.BOLD, 15));
                rankLabel.setForeground(forest);

                JLabel nameLabel = new JLabel(item.getName());
                nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
                nameLabel.setForeground(brown);

                JLabel wornLabel = new JLabel(
                    "Worn " + item.getTimesWorn() + " times"
                );

                wornLabel.setFont(new Font("Arial", Font.PLAIN, 13));
                wornLabel.setForeground(forestLight);

                itemRow.add(rankLabel, BorderLayout.WEST);
                itemRow.add(nameLabel, BorderLayout.CENTER);
                itemRow.add(wornLabel, BorderLayout.EAST);

                mostWornPanel.add(itemRow);

                if (i < count - 1) {
                    JSeparator separator = new JSeparator();
                    separator.setForeground(lightBorder);
                    separator.setMaximumSize(
                        new Dimension(Integer.MAX_VALUE, 1)
                    );

                    mostWornPanel.add(Box.createVerticalStrut(8));
                    mostWornPanel.add(separator);
                    mostWornPanel.add(Box.createVerticalStrut(8));
                }
            }
        }

        mostWornPanel.revalidate();
        mostWornPanel.repaint();
    }
}
