import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Dashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private final Color forest = new Color(52, 68, 59);
    private final Color forestLight = new Color(72, 91, 78);
    private final Color ivory = new Color(247, 243, 237);
    private final Color sand = new Color(216, 195, 165);
    private final Color brown = new Color(114, 92, 77);
    private final Color white = Color.WHITE;

    private JButton activeButton;

    public Dashboard() {

        setTitle("Smart Digital Wardrobe");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(ivory);

        createSidebar();
        createMainContent();

        setVisible(true);
    }

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(forest);
        sidebar.setPreferredSize(new Dimension(250, 750));

        sidebar.setBorder(
            new EmptyBorder(30, 18, 25, 18)
        );

        JLabel logoIcon = new JLabel("W");
        logoIcon.setFont(new Font("Serif", Font.BOLD, 34));
        logoIcon.setForeground(sand);
        logoIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel logo = new JLabel("SMART WARDROBE");
        logo.setFont(new Font("Arial", Font.BOLD, 18));
        logo.setForeground(white);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("YOUR PERSONAL STYLE SPACE");
        tagline.setFont(new Font("Arial", Font.PLAIN, 9));
        tagline.setForeground(new Color(210, 205, 190));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logoIcon);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(tagline);

        sidebar.add(Box.createVerticalStrut(45));

        JLabel menuTitle = new JLabel("MENU");
        menuTitle.setFont(new Font("Arial", Font.BOLD, 11));
        menuTitle.setForeground(new Color(190, 190, 175));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuTitle);
        sidebar.add(Box.createVerticalStrut(15));

        addMenuButton(sidebar, "⌂   Dashboard", "WARDROBE");
        addMenuButton(sidebar, "▣   My Wardrobe", "WARDROBE");
        addMenuButton(sidebar, "✧   Outfit Creator", "OUTFIT");
        addMenuButton(sidebar, "✦   Smart Suggestions", "SUGGESTIONS");
        addMenuButton(sidebar, "▤   Analytics", "ANALYTICS");
        addMenuButton(sidebar, "♡   Wishlist", "WISHLIST");

        sidebar.add(Box.createVerticalGlue());

        JPanel footer = new JPanel();
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setBackground(forest);
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel footerLine = new JLabel(
            "────────────────────"
        );
        footerLine.setForeground(forestLight);

        JLabel footerTitle = new JLabel("STYLE YOUR EVERYDAY");
        footerTitle.setFont(new Font("Arial", Font.BOLD, 11));
        footerTitle.setForeground(sand);

        JLabel footerText = new JLabel("Organize. Create. Discover.");
        footerText.setFont(new Font("Arial", Font.PLAIN, 11));
        footerText.setForeground(new Color(215, 215, 205));

        footer.add(footerLine);
        footer.add(Box.createVerticalStrut(12));
        footer.add(footerTitle);
        footer.add(Box.createVerticalStrut(6));
        footer.add(footerText);

        sidebar.add(footer);

        add(sidebar, BorderLayout.WEST);
    }

    private void createMainContent() {

        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.setBackground(ivory);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(white);
        topBar.setBorder(
            new EmptyBorder(18, 30, 18, 30)
        );

        JLabel pageTitle = new JLabel("Welcome to Your Wardrobe");
        pageTitle.setFont(new Font("Arial", Font.BOLD, 21));
        pageTitle.setForeground(forest);

        JLabel pageSubtitle = new JLabel(
            "Manage your collection and discover your personal style."
        );
        pageSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        pageSubtitle.setForeground(brown);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(white);

        titlePanel.add(pageTitle);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(pageSubtitle);

        topBar.add(titlePanel, BorderLayout.WEST);

        JLabel profile = new JLabel("  MY STYLE  ");
        profile.setFont(new Font("Arial", Font.BOLD, 12));
        profile.setForeground(forest);
        profile.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(sand),
                new EmptyBorder(8, 10, 8, 10)
            )
        );

        topBar.add(profile, BorderLayout.EAST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(ivory);

        contentPanel.add(new WardrobePanel(), "WARDROBE");
        contentPanel.add(new OutfitPanel(), "OUTFIT");
        contentPanel.add(
            new SmartSuggestionsPanel(), "SUGGESTIONS"
        );
        contentPanel.add(
            new AnalyticsPanel(), "ANALYTICS"
        );
        contentPanel.add(
            new WishlistPanel(), "WISHLIST"
        );

        mainArea.add(topBar, BorderLayout.NORTH);
        mainArea.add(contentPanel, BorderLayout.CENTER);

        add(mainArea, BorderLayout.CENTER);
    }

    private void addMenuButton(
        JPanel sidebar, String text, String screen
    ) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(new Color(235, 232, 220));
        button.setBackground(forest);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setMaximumSize(new Dimension(215, 48));
        button.setPreferredSize(new Dimension(215, 48));
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
            new EmptyBorder(0, 15, 0, 10)
        );

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {

                if (button != activeButton) {
                    button.setBackground(forestLight);
                }
            }

            public void mouseExited(java.awt.event.MouseEvent e) {

                if (button != activeButton) {
                    button.setBackground(forest);
                }
            }
        });

        button.addActionListener(e -> {

            cardLayout.show(contentPanel, screen);

            if (activeButton != null) {
                activeButton.setBackground(forest);
                activeButton.setForeground(
                    new Color(235, 232, 220)
                );
            }

            activeButton = button;

            activeButton.setBackground(sand);
            activeButton.setForeground(forest);
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(9));

        if (activeButton == null) {
            activeButton = button;
            button.setBackground(sand);
            button.setForeground(forest);
        }
    }
}
