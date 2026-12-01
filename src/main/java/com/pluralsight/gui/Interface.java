package com.pluralsight.gui;

import com.pluralsight.products.*;
import com.pluralsight.Order;
import com.pluralsight.Receipt;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.geom.*;
import java.io.IOException;
import java.math.BigDecimal;

/** Graphical storefront; the original domain classes own pricing and receipts. */
public class Interface extends JFrame {
    private static final Color PAPER = new Color(248, 244, 237);
    private static final Color INK = new Color(48, 35, 31);
    private static final Color GOLD = new Color(159, 119, 75);
    private static final Color WHITE = new Color(255, 252, 247);
    private static final Color MUTED = new Color(111, 94, 85);

    private final Order order = new Order();
    private final JPanel content = new JPanel(new BorderLayout());
    private final JButton bag = button("Your bag", false);

    private final String[] names = {"Over My Dead Body", "All Love", "Mob Ties", "Dreams and Nightmares"};
    private final String[] families = {"Woody", "Gourmand", "Floral", "Fresh"};
    private final String[] blends = {
            "Oud • Saffron • Sandalwood",
            "Vanilla • Coconut • Sandalwood",
            "Rose • Jasmine absolute • Pear",
            "Bergamot • Lavender • Pear"
    };
    private final String[] signatureStories = {
            "Dark, bold, and unforgettable. A woody scent with richness and edge.",
            "Soft sweetness with warmth underneath. Comforting, creamy, and romantic.",
            "Floral with attitude. Elegant rose softened by pear and jasmine.",
            "Fresh and airy with a slightly moody twist. Clean, bright, and smooth."
    };
    private final String[] notes = {"Vanilla", "Rose", "Lavender", "Bergamot", "Pear", "Coconut", "Oud", "Saffron", "Sandalwood", "Jasmine absolute"};

    public Interface() {
        super("Note to Self | Fragrance Atelier");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1180, 820);
        setMinimumSize(new Dimension(920, 700));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(PAPER);
        setContentPane(root);

        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setBackground(INK);
        header.setBorder(new EmptyBorder(18, 30, 18, 30));

        JLabel logo = label("note to self.", 34, true);
        logo.setForeground(PAPER);
        header.add(logo, BorderLayout.WEST);

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        nav.setOpaque(false);
        JButton home = button("Home", false);
        JButton signatures = button("Signature perfumes", false);
        JButton custom = button("Create your own", false);
        JButton ritual = button("Body & home", false);

        home.addActionListener(e -> home());
        signatures.addActionListener(e -> signatureCollection());
        custom.addActionListener(e -> perfume(-1));
        ritual.addActionListener(e -> rituals());
        bag.addActionListener(e -> checkout());

        nav.add(home);
        nav.add(signatures);
        nav.add(custom);
        nav.add(ritual);
        nav.add(bag);
        header.add(nav, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);

        JLabel footer = label("N O T E  T O  S E L F     /     Your scent. Your story. Your signature.", 12, false);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(12, 10, 12, 10));
        root.add(footer, BorderLayout.SOUTH);
        home();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Interface().setVisible(true));
    }

    private static JLabel label(String text, int size, boolean serif) {
        JLabel l = new JLabel(text);
        l.setForeground(INK);
        l.setFont(new Font(serif ? "Serif" : "SansSerif", Font.PLAIN, size));
        return l;
    }

    private static JButton button(String text, boolean primary) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBackground(primary ? INK : PAPER);
        b.setForeground(primary ? WHITE : INK);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(12, 16, 12, 16));
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private static JPanel stack(Color bg) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(bg);
        return p;
    }

    private static JPanel row() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        p.setOpaque(false);
        return p;
    }

    private static void line(JPanel p, JComponent c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(c);
        p.add(Box.createVerticalStrut(9));
    }

    private static String money(BigDecimal amount) {
        return "$" + amount.setScale(2);
    }

    private void showPage(JPanel p) {
        content.removeAll();
        WidthPanel fitted = new WidthPanel();
        fitted.add(p, BorderLayout.CENTER);
        JScrollPane s = new JScrollPane(fitted);
        s.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        s.setBorder(null);
        s.getVerticalScrollBar().setUnitIncrement(18);
        content.add(s);
        content.revalidate();
        content.repaint();
        bag.setText(order.isEmpty() ? "Your bag" : "Your bag · " + order.getProductCount());
    }

    private static class WidthPanel extends JPanel implements Scrollable {
        WidthPanel() { super(new BorderLayout()); }
        public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
        public int getScrollableUnitIncrement(Rectangle r, int orientation, int direction) { return 18; }
        public int getScrollableBlockIncrement(Rectangle r, int orientation, int direction) { return Math.max(18, r.height - 18); }
        public boolean getScrollableTracksViewportWidth() { return true; }
        public boolean getScrollableTracksViewportHeight() { return false; }
    }

    private JPanel page(String eyebrow, String title, String subtitle) {
        JPanel p = stack(PAPER);
        p.setBorder(new EmptyBorder(25, 35, 25, 35));
        line(p, label(eyebrow, 12, false));
        line(p, label(title, 38, true));
        line(p, label(subtitle, 15, false));
        return p;
    }

    private void home() {
        JPanel p = stack(PAPER);
        p.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel hero = new JPanel(new BorderLayout());
        hero.setBackground(new Color(229, 216, 199));
        hero.setBorder(new EmptyBorder(15, 20, 15, 15));
        hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 290));

        JPanel copy = stack(hero.getBackground());
        line(copy, label("T H E   P E R S O N A L   A T E L I E R", 12, false));
        line(copy, label("Choose a signature scent", 32, true));
        line(copy, label("or create your own.", 32, true));
        line(copy, label("Shop ready-made perfumes, body care, candles, or build something completely personal.", 15, false));

        JPanel heroButtons = row();
        JButton shopSignatures = button("Shop signature perfumes  →", true);
        JButton create = button("Create your own scent  →", false);
        JButton body = button("Shop lotion, oil & more  →", false);
        shopSignatures.addActionListener(e -> signatureCollection());
        create.addActionListener(e -> perfume(-1));
        body.addActionListener(e -> rituals());
        heroButtons.add(shopSignatures);
        heroButtons.add(create);
        heroButtons.add(body);
        line(copy, heroButtons);

        hero.add(copy, BorderLayout.CENTER);
        hero.add(new BottleArt(0, true), BorderLayout.EAST);
        line(p, hero);

        line(p, label("Shop by collection", 30, true));
        line(p, label("Everything below is available directly in the app.", 14, false));

        JPanel collections = new JPanel(new GridLayout(1, 3, 10, 0));
        collections.setOpaque(false);
        collections.add(collectionCard("Signature perfumes", "Choose one of the four signature scents already created for the brand.", "Explore signature scents", () -> signatureCollection(), 0));
        collections.add(collectionCard("Custom perfume", "Build your own bottle by choosing the fragrance family, notes, size, and engraving.", "Create a custom scent", () -> perfume(-1), 1));
        collections.add(collectionCard("Body & home", "Shop body oil, body lotion, body wash, and scented candles.", "Explore body & home", () -> rituals(), 2));
        line(p, collections);

        line(p, label("Featured signature perfumes", 28, true));
        JPanel cards = new JPanel(new GridLayout(1, 4, 10, 0));
        cards.setOpaque(false);
        for (int i = 0; i < names.length; i++) {
            final int index = i;
            JPanel card = stack(WHITE);
            card.setBorder(new EmptyBorder(12, 12, 12, 12));
            BottleArt art = new BottleArt(i, false);
            art.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(art);
            line(card, label(families[i].toUpperCase(), 11, false));
            line(card, label("<html><div style='width: 140px;'>" + names[i] + "</div></html>", 16, true));
            line(card, label("<html><div style='width: 140px;'>" + blends[i] + "</div></html>", 12, false));
            line(card, label("From " + money(new SignaturePerfume(names[i], 30, families[i]).getPrice()), 13, false));
            JButton shop = button("Choose scent", true);
            shop.addActionListener(e -> perfume(index));
            line(card, shop);
            cards.add(card);
        }
        line(p, cards);
        showPage(p);
    }

    private JPanel collectionCard(String title, String description, String cta, Runnable action, int artVariant) {
        JPanel card = stack(WHITE);
        card.setBorder(new EmptyBorder(16, 16, 16, 16));
        if (artVariant == 2) {
            JPanel display = new JPanel(new GridLayout(1, 4, 0, 0));
            display.setOpaque(false);
            for (int i = 0; i < 4; i++) display.add(new BodyHomeArt(i));
            display.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
            display.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(display);
        } else {
            line(card, new BottleArt(artVariant, false));
        }
        line(card, label(title, 22, true));
        line(card, label("<html><div style='width: 190px;'>" + description + "</div></html>", 12, false));
        JButton button = button(cta, true);
        button.addActionListener(e -> action.run());
        line(card, button);
        return card;
    }

    private void signatureCollection() {
        JPanel p = page("01 / SIGNATURE PERFUMES", "The signature collection", "Four ready-made perfumes the customer can choose right away.");
        JPanel cards = new JPanel(new GridLayout(2, 2, 14, 14));
        cards.setOpaque(false);

        for (int i = 0; i < names.length; i++) {
            final int index = i;
            SignaturePerfume perfume = new SignaturePerfume(names[i], 30, families[i]);

            JPanel card = stack(WHITE);
            card.setBorder(new EmptyBorder(18, 18, 18, 18));
            line(card, new BottleArt(i, false));
            line(card, label(names[i], 24, true));
            line(card, label(families[i] + " fragrance", 14, false));
            line(card, label("<html>" + signatureStories[i] + "</html>", 13, false));
            line(card, label("Signature notes: " + blends[i], 12, false));
            line(card, label("Starting at " + money(perfume.getPrice()), 16, true));
            JButton choose = button("Choose this perfume", true);
            choose.addActionListener(e -> perfume(index));
            line(card, choose);
            cards.add(card);
        }

        line(p, cards);
        JButton custom = button("Want something different? Create your own scent  →", false);
        custom.addActionListener(e -> perfume(-1));
        line(p, custom);
        showPage(p);
    }

    private void perfume(int index) {
        boolean isSignature = index >= 0;
        BodyOil.Perfume product = isSignature ? new SignaturePerfume(names[index], 30, families[index]) : new BodyOil.Perfume(30, "Floral");
        String title = isSignature ? names[index] : "Compose your scent";
        String subtitle = isSignature
                ? "A ready-made signature perfume with optional size changes and engraving."
                : "Make every detail a reflection of you.";

        JPanel p = page(isSignature ? "01 / SIGNATURE PERFUME" : "01 / THE FRAGRANCE BAR", title, subtitle);
        JPanel columns = new JPanel(new BorderLayout(24, 0));
        columns.setOpaque(false);

        JPanel form = stack(WHITE);
        form.setBorder(new EmptyBorder(20, 22, 20, 22));

        JPanel preview = stack(new Color(229, 216, 199));
        preview.setBorder(new EmptyBorder(20, 20, 20, 20));
        preview.setPreferredSize(new Dimension(290, 550));

        BottleArt bottle = new BottleArt(isSignature ? index : 0, true);
        line(preview, bottle);
        JLabel price = label("", 34, true);
        line(preview, price);

        JTextArea details = new JTextArea();
        details.setEditable(false);
        details.setOpaque(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setFont(new Font("SansSerif", 0, 13));
        details.setForeground(INK);
        details.setAlignmentX(Component.LEFT_ALIGNMENT);
        preview.add(details);

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> selected = new JList<>(model);
        selected.setVisibleRowCount(4);
        selected.setFont(new Font("SansSerif", 0, 13));

        Runnable refresh = () -> {
            bottle.setEngraving(product.getEngravingText());
            price.setText(money(product.getPrice()));
            details.setText(product.getDetails());
            model.clear();
            for (FragranceNote n : product.getNotes()) {
                model.addElement(n.toString());
            }
        };

        if (isSignature) {
            line(form, label("01  /  Signature profile", 19, true));
            line(form, label("This perfume already comes with its signature notes:", 13, false));
            JTextArea story = new JTextArea(signatureStories[index] + "\n\n" + "Notes: " + blends[index]);
            story.setEditable(false);
            story.setOpaque(false);
            story.setLineWrap(true);
            story.setWrapStyleWord(true);
            story.setFont(new Font("SansSerif", 0, 13));
            story.setForeground(MUTED);
            line(form, story);
            line(form, new JScrollPane(selected));
        } else {
            line(form, label("01  /  Fragrance family", 19, true));
            JComboBox<String> family = new JComboBox<>(families);
            family.setSelectedItem("Floral");
            family.addActionListener(e -> {
                product.setFragranceFamily((String) family.getSelectedItem());
                refresh.run();
            });
            line(form, family);
            line(form, label("Floral: romantic • Woody: warm • Gourmand: sweet • Fresh: bright", 12, false));

            line(form, label("02  /  Build your fragrance notes", 19, true));
            line(form, label("Regular notes are free. Premium notes: $5 + $2.50 per extra portion.", 12, false));
            JComboBox<String> note = new JComboBox<>(notes);
            JComboBox<String> intensity = new JComboBox<>(new String[]{"1 · Subtle", "2 · Mild", "3 · Balanced", "4 · Pronounced", "5 · Dominant"});
            JPanel nrow = row();
            nrow.add(note);
            nrow.add(intensity);
            JButton add = button("Add note", true);
            nrow.add(add);
            line(form, nrow);
            add.addActionListener(e -> {
                product.addNote(new FragranceNote((String) note.getSelectedItem(), note.getSelectedIndex() < 6 ? "Regular" : "Premium", intensity.getSelectedIndex() + 1));
                refresh.run();
            });
            line(form, new JScrollPane(selected));
            JButton remove = button("Remove selected note", false);
            remove.addActionListener(e -> {
                product.removeNote(selected.getSelectedIndex());
                refresh.run();
            });
            line(form, remove);
        }

        line(form, label(isSignature ? "02  /  Bottle size" : "03  /  Bottle size", 19, true));
        JComboBox<String> size = new JComboBox<>(new String[]{"The Mini · 30 mL · $30", "The Signature · 50 mL · $50", "The Statement · 100 mL · $80"});
        size.addActionListener(e -> {
            product.setSize(new int[]{30, 50, 100}[size.getSelectedIndex()]);
            refresh.run();
        });
        line(form, size);

        line(form, label(isSignature ? "03  /  Fragrance strength" : "04  /  Fragrance strength", 19, true));
        JComboBox<String> strength = new JComboBox<>(new String[]{"Light · Eau de Cologne", "Moderate · Eau de Toilette", "Strong · Eau de Parfum (recommended)", "Intense · Parfum"});
        strength.setSelectedIndex(2);
        strength.addActionListener(e -> {
            product.setConcentration(new String[]{"Eau de Cologne", "Eau de Toilette", "Eau de Parfum", "Parfum"}[strength.getSelectedIndex()]);
            refresh.run();
        });
        line(form, strength);

        line(form, label(isSignature ? "04  /  Personalization" : "05  /  A note to yourself", 19, true));
        JCheckBox personalize = new JCheckBox("Personalize my bottle (+$5.00)");
        personalize.setOpaque(false);
        personalize.setForeground(INK);
        line(form, personalize);

        JPanel engravingPanel = stack(WHITE);
        line(engravingPanel, label("What would you like engraved?", 15, true));
        JTextField engraving = new JTextField();
        engraving.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        engraving.setToolTipText("Enter your name or initials");
        line(engravingPanel, engraving);
        JLabel count = label("0 / 40 characters", 12, false);
        line(engravingPanel, count);

        ((javax.swing.text.AbstractDocument) engraving.getDocument()).setDocumentFilter(new javax.swing.text.DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String text, javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {
                replace(fb, offset, 0, text, attrs);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, javax.swing.text.AttributeSet attrs) throws javax.swing.text.BadLocationException {
                if (text == null || fb.getDocument().getLength() - length + text.length() <= 40) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        engravingPanel.setVisible(false);
        line(form, engravingPanel);

        Runnable updateEngraving = () -> {
            product.setEngraving(personalize.isSelected() ? engraving.getText() : "");
            count.setText(engraving.getText().length() + " / 40 characters");
            refresh.run();
        };

        personalize.addActionListener(e -> {
            engravingPanel.setVisible(personalize.isSelected());
            updateEngraving.run();
            form.revalidate();
            form.repaint();
            if (personalize.isSelected()) {
                engraving.requestFocusInWindow();
            }
        });

        engraving.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateEngraving.run(); }
            public void removeUpdate(DocumentEvent e) { updateEngraving.run(); }
            public void changedUpdate(DocumentEvent e) { updateEngraving.run(); }
        });

        JButton addBag = button(isSignature ? "Add signature perfume to bag  →" : "Add creation to bag  →", true);
        addBag.addActionListener(e -> {
            if (personalize.isSelected() && engraving.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a name or initials to engrave, or turn off personalization.");
                return;
            }
            addProduct(product);
        });
        line(form, addBag);

        columns.add(form, BorderLayout.CENTER);
        columns.add(preview, BorderLayout.EAST);
        line(p, columns);
        refresh.run();
        showPage(p);
    }

    private void rituals() {
        JPanel p = page("02 / BODY & HOME", "The daily ritual", "Shop body oil, lotion, body wash, and candles right from the app.");
        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 0));
        cards.setOpaque(false);
        String[] types = {"Body Oil", "Body Lotion", "Body Wash", "Scented Candle"};
        String[] desc = {
                "A luminous finishing touch that layers beautifully with perfume.",
                "Softness with a signature scent you can wear every day.",
                "A cleansing step that keeps the scent story going.",
                "Bring the fragrance experience into your space."
        };
        for (int i = 0; i < 4; i++) {
            final int k = i;
            JPanel c = stack(WHITE);
            c.setBorder(new EmptyBorder(14, 14, 14, 14));
            line(c, new BodyHomeArt(i));
            line(c, label(types[i], 23, true));
            line(c, label("<html>" + desc[i] + "</html>", 13, false));
            JButton b = button("Customize", true);
            b.addActionListener(e -> ritual(k));
            line(c, b);
            cards.add(c);
        }
        line(p, cards);
        showPage(p);
    }

    private void ritual(int type) {
        String[] titles = {"Body Oil", "Body Lotion", "Body Wash", "Scented Candle"};
        JPanel p = page("THE DAILY RITUAL", titles[type], "Choose a scent that feels like home.");
        JPanel form = stack(WHITE);
        form.setBorder(new EmptyBorder(20, 20, 20, 20));

        line(form, new BodyHomeArt(type));
        int[][] sizes = {{30, 60, 100}, {50, 100, 200}, {100, 200, 300}, {0}};
        JComboBox<Integer> size = new JComboBox<>();
        for (int s : sizes[type]) {
            size.addItem(s);
        }

        JComboBox<String> scent = new JComboBox<>(type == 3
                ? new String[]{"Vanilla Dream", "Amber Nights", "Rose Garden", "Sunday Morning"}
                : new String[]{"Vanilla", "Rose", "Sandalwood", "Lavender", "Amber"});

        if (type != 3) {
            line(form, label("Size (mL)", 20, true));
            line(form, size);
        }
        line(form, label("Scent", 20, true));
        line(form, scent);

        JLabel price = label("", 32, true);
        line(form, price);

        java.util.function.Supplier<Product> build = () -> {
            int s = (Integer) size.getSelectedItem();
            String n = (String) scent.getSelectedItem();
            return switch (type) {
                case 0 -> new BodyOil(s, n);
                case 1 -> new BodyLotion(s, n);
                default -> new ScentedCandle(n);
            };
        };

        Runnable refresh = () -> price.setText(money(build.get().getPrice()));
        size.addActionListener(e -> refresh.run());
        scent.addActionListener(e -> refresh.run());
        refresh.run();

        JButton add = button("Add to bag", true);
        add.addActionListener(e -> addProduct(build.get()));
        line(form, add);
        line(p, form);
        showPage(p);
    }

    private void addProduct(Product product) {
        order.addProduct(product);
        checkout();
    }

    private void checkout() {
        JPanel p = page("03 / YOUR SELECTION", "Your fragrance wardrobe", order.isEmpty() ? "Your bag is waiting for something beautiful." : "A collection as individual as you are.");
        if (!order.isEmpty()) {
            for (Product product : order.getProducts()) {
                JPanel item = stack(WHITE);
                item.setBorder(new EmptyBorder(15, 18, 15, 18));
                line(item, label(product.getName() + "  ·  " + money(product.getPrice()), 23, true));
                JTextArea t = new JTextArea(product.getDetails());
                t.setEditable(false);
                t.setOpaque(false);
                t.setFont(new Font("SansSerif", 0, 13));
                line(item, t);
                line(p, item);
            }
            line(p, label("Total  " + money(order.getTotal()), 34, true));
            JPanel actions = row();
            JButton confirm = button("Confirm order & save receipt", true);
            JButton cancel = button("Cancel order", false);
            confirm.addActionListener(e -> {
                try {
                    String path = new Receipt().saveReceipt(order);
                    order.clearOrder();
                    JPanel done = page("WITH LOVE / NOTE TO SELF", "Thank you for your order.", "Your order is complete. Receipt saved to " + path);
                    JButton again = button("Return to the atelier", true);
                    again.addActionListener(a -> home());
                    line(done, again);
                    showPage(done);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Receipt could not be saved", JOptionPane.ERROR_MESSAGE);
                }
            });
            cancel.addActionListener(e -> {
                if (JOptionPane.showConfirmDialog(this, "Clear your entire order?", "Cancel order", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    order.clearOrder();
                    home();
                }
            });
            actions.add(confirm);
            actions.add(cancel);
            line(p, actions);
        }
        JButton more = button("Continue exploring", false);
        more.addActionListener(e -> home());
        line(p, more);
        showPage(p);
    }

    /** Vector artwork painted locally, with no external image dependencies. */
    private static class BottleArt extends JComponent {
        private final int variant;
        private final boolean large;
        private String engraving = "";

        void setEngraving(String text) {
            engraving = text;
            repaint();
        }

        BottleArt(int variant, boolean large) {
            this.variant = variant;
            this.large = large;
            setPreferredSize(new Dimension(large ? 200 : 100, large ? 180 : 110));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, large ? 180 : 110));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D a = (Graphics2D) g.create();
            a.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            double scale = Math.min(getWidth() / 200.0, getHeight() / 180.0);
            a.translate((getWidth() - 200 * scale) / 2, (getHeight() - 180 * scale) / 2);
            a.scale(scale, scale);
            Color[] colors = {new Color(153, 105, 63), new Color(218, 174, 127), new Color(181, 113, 111), new Color(143, 158, 142)};
            a.setColor(new Color(0, 0, 0, 24));
            a.fill(new Ellipse2D.Double(36, 153, 130, 15));
            a.setColor(new Color(85, 62, 46));
            a.fillRoundRect(77, 9, 46, 35, 5, 5);
            a.setColor(GOLD);
            a.fillRect(81, 42, 38, 9);
            a.setPaint(new GradientPaint(47, 50, new Color(251, 239, 215), 150, 150, colors[Math.max(0, Math.min(variant, colors.length - 1))]));
            a.fillRoundRect(45, 50, 110, 107, 15, 15);
            a.setColor(new Color(255, 255, 255, 100));
            a.fillRoundRect(51, 56, 8, 92, 7, 7);
            a.setColor(new Color(250, 244, 230));
            a.fillRect(62, 83, 76, 48);
            a.setColor(INK);
            a.setFont(new Font("Serif", 0, 13));
            a.drawString("note to self.", 69, 104);
            a.setFont(new Font("SansSerif", 0, 7));
            a.drawString("EAU DE PARFUM", 71, 118);
            if (!engraving.isBlank()) {
                a.setColor(new Color(88, 57, 32));
                int fontSize = 15;
                a.setFont(new Font("Serif", Font.ITALIC, fontSize));
                while (a.getFontMetrics().stringWidth(engraving) > 96 && fontSize > 5) {
                    a.setFont(new Font("Serif", Font.ITALIC, --fontSize));
                }
                int w = a.getFontMetrics().stringWidth(engraving);
                Graphics2D engravingGraphics = (Graphics2D) a.create();
                engravingGraphics.clipRect(48, 131, 104, 24);
                engravingGraphics.translate(100, 0);
                engravingGraphics.scale(Math.min(1.0, 96.0 / Math.max(1, w)), 1);
                engravingGraphics.drawString(engraving, -w / 2, 145);
                engravingGraphics.dispose();
            }
            a.dispose();
        }
    }

    // Individual illustrations for the body and home collection.
    private static class BodyHomeArt extends JComponent {
        private final int type;
        BodyHomeArt(int type) {
            this.type = type;
            setPreferredSize(new Dimension(65, 110));
            setMinimumSize(new Dimension(25, 70));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D a = (Graphics2D) g.create();
            a.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            double scale = Math.min(getWidth()/110.0, getHeight()/150.0);
            a.translate((getWidth()-110*scale)/2, (getHeight()-150*scale)/2);
            a.scale(scale, scale);
            a.setColor(new Color(0,0,0,22));
            a.fillOval(9,135,92,9);
            Color cap = new Color(80,57,43);
            String name;
            int x, y, w, h;
            Color shade;
            switch (type) {
                case 0 -> {
                    name="body oil"; x=25; y=51; w=60; h=85; shade=new Color(190,139,69);
                    a.setColor(cap); a.fillRoundRect(45,19,20,25,14,14);
                    a.setColor(GOLD); a.fillRoundRect(40,40,30,13,4,4);
                }
                case 1 -> {
                    name="body lotion"; x=20; y=34; w=70; h=102; shade=new Color(215,195,170);
                    a.setColor(cap); a.fillRoundRect(41,25,28,13,4,4);
                    a.fillRect(52,9,7,20); a.fillRoundRect(52,7,29,7,3,3);
                }
                case 2 -> {
                    name="body wash"; x=22; y=29; w=66; h=107; shade=new Color(183,128,122);
                    a.setColor(cap); a.fillRoundRect(39,15,32,17,5,5);
                }
                default -> {
                    name="candle"; x=15; y=73; w=80; h=63; shade=new Color(177,150,118);
                }
            }
            a.setPaint(new GradientPaint(x,y,new Color(251,239,215),x+w,y+h,shade));
            a.fillRoundRect(x,y,w,h,15,15);
            if(type==3) {
                a.setColor(new Color(241,228,201)); a.fillOval(x,y-6,w,15);
                a.setColor(cap); a.fillRect(54,63,2,12);
                a.setColor(new Color(226,164,67));
                Path2D flame=new Path2D.Double(); flame.moveTo(55,43); flame.quadTo(71,62,55,67); flame.quadTo(43,62,55,43); a.fill(flame);
            }
            a.setColor(new Color(255,255,255,100)); a.fillRoundRect(x+5,y+8,5,h-16,4,4);
            int ly=y+h/2-4;
            a.setColor(new Color(250,244,230)); a.fillRoundRect(x+7,ly,w-14,29,3,3);
            a.setColor(INK); a.setFont(new Font("Serif",Font.PLAIN,10));
            a.drawString(name,55-a.getFontMetrics().stringWidth(name)/2,ly+12);
            a.setFont(new Font("SansSerif",Font.PLAIN,7));
            String brand="note to self.";
            a.drawString(brand,55-a.getFontMetrics().stringWidth(brand)/2,ly+23);
            a.dispose();
        }
    }
}
