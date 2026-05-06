package clases;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
public class items extends JFrame {



        // ── Color palette ──────────────────────────────────────────
        private static final Color BG_OUTER    = new Color(0xF0F4F8);
        private static final Color BG_CARD     = new Color(0xFFFFFF);
        private static final Color ACCENT      = new Color(0x2563EB);
        private static final Color ACCENT_DARK = new Color(0x1D4ED8);
        private static final Color BORDER_CLR  = new Color(0xE2E8F0);
        private static final Color LABEL_CLR   = new Color(0x374151);
        private static final Color INPUT_BG    = new Color(0xF9FAFB);
        private static final Color TITLE_CLR   = new Color(0x111827);
        private static final Color SUBTITLE    = new Color(0x6B7280);
        private static final Color BTN_TEXT    = Color.WHITE;

        // ── Font ──────────────────────────────────────────────────
        private static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD, 22);
        private static final Font FONT_LABEL   = new Font("Segoe UI", Font.BOLD, 12);
        private static final Font FONT_INPUT   = new Font("Segoe UI", Font.PLAIN, 13);
        private static final Font FONT_BTN     = new Font("Segoe UI", Font.BOLD, 13);
        private static final Font FONT_SUB     = new Font("Segoe UI", Font.PLAIN, 12);

        // ── Fields ────────────────────────────────────────────────
        private JTextField  tfId, tfAnio, tfEditorial, tfCantidad, tfEdicion;
        private JComboBox<String> cbTipo, cbAutor, cbUbicacion;

        public items() {
            setTitle("Gestión de Items");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setResizable(false);
            getContentPane().setBackground(BG_OUTER);
            setLayout(new GridBagLayout());

            add(buildCard(), new GridBagConstraints());

            pack();
            setMinimumSize(new Dimension(520, 600));
            setLocationRelativeTo(null);
            setVisible(true);
        }

        // ── Card panel ────────────────────────────────────────────
        private JPanel buildCard() {
            JPanel card = new JPanel() {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(BG_CARD);
                    g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 20, 20));
                    g2.dispose();
                }
            };
            card.setOpaque(false);
            card.setLayout(new BorderLayout(0, 0));
            card.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

            // Drop shadow via compound border trick (simple version)
            card.setBorder(new CompoundBorder(
                    BorderFactory.createEmptyBorder(12, 12, 12, 12),
                    new ShadowBorder()
            ));

            card.add(buildHeader(), BorderLayout.NORTH);
            card.add(buildForm(),   BorderLayout.CENTER);
            card.add(buildFooter(), BorderLayout.SOUTH);
            return card;
        }

        // ── Header ────────────────────────────────────────────────
        private JPanel buildHeader() {
            JPanel hdr = new JPanel(new BorderLayout());
            hdr.setOpaque(false);
            hdr.setBorder(BorderFactory.createEmptyBorder(28, 32, 4, 32));

            // Accent stripe
            JPanel stripe = new JPanel() {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    GradientPaint gp = new GradientPaint(0, 0, ACCENT, getWidth(), 0, ACCENT_DARK);
                    g2.setPaint(gp);
                    g2.fillRoundRect(0, 0, 40, 4, 4, 4);
                    g2.dispose();
                }
                @Override public Dimension getPreferredSize() { return new Dimension(40, 4); }
            };
            stripe.setOpaque(false);

            JLabel title = new JLabel("Gestión de Items");
            title.setFont(FONT_TITLE);
            title.setForeground(TITLE_CLR);

            JLabel sub = new JLabel("Complete todos los campos y guarde el registro");
            sub.setFont(FONT_SUB);
            sub.setForeground(SUBTITLE);

            JPanel text = new JPanel();
            text.setOpaque(false);
            text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
            text.add(stripe);
            text.add(Box.createVerticalStrut(10));
            text.add(title);
            text.add(Box.createVerticalStrut(2));
            text.add(sub);

            hdr.add(text, BorderLayout.CENTER);
            return hdr;
        }

        // ── Form ──────────────────────────────────────────────────
        private JPanel buildForm() {
            JPanel form = new JPanel(new GridBagLayout());
            form.setOpaque(false);
            form.setBorder(BorderFactory.createEmptyBorder(20, 32, 8, 32));

            GridBagConstraints lc = new GridBagConstraints();
            lc.anchor = GridBagConstraints.LINE_END;
            lc.insets = new Insets(7, 0, 7, 14);
            lc.gridx = 0;

            GridBagConstraints fc = new GridBagConstraints();
            fc.fill = GridBagConstraints.HORIZONTAL;
            fc.weightx = 1.0;
            fc.insets = new Insets(7, 0, 7, 0);
            fc.gridx = 1;

            String[] tipos      = {"Libro", "Revista", "Tesis", "Manual", "Artículo"};
            String[] autores    = {"García, J.", "López, M.", "Martínez, A.", "Rodríguez, L.", "Hernández, C."};
            String[] ubicaciones= {"Sala A - Estante 1", "Sala A - Estante 2", "Sala B - Estante 1",
                    "Sala B - Estante 2", "Depósito Central"};

            tfId        = styledField("Ingrese el ID del item");
            cbTipo      = styledCombo(tipos);
            cbAutor     = styledCombo(autores);
            tfAnio      = styledField("YYYY");
            tfEditorial = styledField("Nombre de la editorial");
            tfCantidad  = styledField("0");
            cbUbicacion = styledCombo(ubicaciones);
            tfEdicion   = styledField("Ej: 1ra edición");

            int row = 0;
            addRow(form, lc, fc, row++, "ID",              tfId);
            addRow(form, lc, fc, row++, "Tipo",            cbTipo);
            addRow(form, lc, fc, row++, "Autor",           cbAutor);
            addRow(form, lc, fc, row++, "Año publicación", tfAnio);
            addRow(form, lc, fc, row++, "Editorial",       tfEditorial);
            addRow(form, lc, fc, row++, "Cantidad",        tfCantidad);
            addRow(form, lc, fc, row++, "Ubicación",       cbUbicacion);
            addRow(form, lc, fc, row,   "Edición",         tfEdicion);

            return form;
        }

        private void addRow(JPanel form, GridBagConstraints lc, GridBagConstraints fc,
                            int row, String label, JComponent field) {
            lc.gridy = row;
            fc.gridy = row;
            JLabel lbl = new JLabel(label);
            lbl.setFont(FONT_LABEL);
            lbl.setForeground(LABEL_CLR);
            lbl.setPreferredSize(new Dimension(115, 36));
            form.add(lbl, lc);
            form.add(field, fc);
        }

        // ── Footer / Button ───────────────────────────────────────
        private JPanel buildFooter() {
            JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
            footer.setOpaque(false);
            footer.setBorder(BorderFactory.createEmptyBorder(12, 32, 28, 32));

            // Limpiar button
            JButton btnClear = new JButton("Limpiar") {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    if (getModel().isRollover())
                        g2.setColor(new Color(0xF3F4F6));
                    else
                        g2.setColor(Color.WHITE);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g2.setColor(BORDER_CLR);
                    g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 10, 10);
                    super.paintComponent(g);
                }
            };
            styleOutlineButton(btnClear);
            btnClear.addActionListener(e -> clearForm());

            // Guardar button
            JButton btnSave = new JButton("Guardar") {
                private boolean hover = false;
                {
                    addMouseListener(new MouseAdapter() {
                        public void mouseEntered(MouseEvent e) { hover = true;  repaint(); }
                        public void mouseExited(MouseEvent e)  { hover = false; repaint(); }
                    });
                }
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    GradientPaint gp = new GradientPaint(0, 0,
                            hover ? ACCENT_DARK : ACCENT,
                            getWidth(), getHeight(),
                            hover ? ACCENT : new Color(0x3B82F6));
                    g2.setPaint(gp);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    super.paintComponent(g);
                }
            };
            styleFilledButton(btnSave);
            btnSave.addActionListener(e -> guardar());

            footer.add(btnClear);
            footer.add(btnSave);
            return footer;
        }

        // ── Actions ───────────────────────────────────────────────
        private void guardar() {
            String id = tfId.getText().trim();
            if (id.isEmpty()) {
                showError("El campo ID es obligatorio.");
                return;
            }
            JOptionPane.showMessageDialog(this,
                    "✔  Item guardado correctamente\n\nID: " + id +
                            "\nTipo: " + cbTipo.getSelectedItem() +
                            "\nAutor: " + cbAutor.getSelectedItem() +
                            "\nAño: " + tfAnio.getText().trim() +
                            "\nEditorial: " + tfEditorial.getText().trim() +
                            "\nCantidad: " + tfCantidad.getText().trim() +
                            "\nUbicación: " + cbUbicacion.getSelectedItem() +
                            "\nEdición: " + tfEdicion.getText().trim(),
                    "Guardado exitoso", JOptionPane.INFORMATION_MESSAGE);
        }

        private void clearForm() {
            tfId.setText(""); tfAnio.setText(""); tfEditorial.setText("");
            tfCantidad.setText(""); tfEdicion.setText("");
            cbTipo.setSelectedIndex(0); cbAutor.setSelectedIndex(0); cbUbicacion.setSelectedIndex(0);
        }

        private void showError(String msg) {
            JOptionPane.showMessageDialog(this, msg, "Error de validación", JOptionPane.WARNING_MESSAGE);
        }

        // ── Helpers ───────────────────────────────────────────────
        private JTextField styledField(String placeholder) {
            JTextField tf = new JTextField() {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(INPUT_BG);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    super.paintComponent(g);
                    if (getText().isEmpty() && !isFocusOwner()) {
                        g2.setColor(new Color(0xBBBBBB));
                        g2.setFont(FONT_INPUT);
                        FontMetrics fm = g2.getFontMetrics();
                        g2.drawString(placeholder, 10, (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                    }
                    g2.dispose();
                }
                @Override protected void paintBorder(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(isFocusOwner() ? ACCENT : BORDER_CLR);
                    g2.setStroke(new BasicStroke(isFocusOwner() ? 1.8f : 1.2f));
                    g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 8, 8);
                    g2.dispose();
                }
            };
            tf.setOpaque(false);
            tf.setFont(FONT_INPUT);
            tf.setForeground(LABEL_CLR);
            tf.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            tf.setPreferredSize(new Dimension(300, 36));
            tf.addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) { tf.repaint(); }
                public void focusLost(FocusEvent e)   { tf.repaint(); }
            });
            return tf;
        }

        private JComboBox<String> styledCombo(String[] items) {
            JComboBox<String> cb = new JComboBox<>(items) {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(INPUT_BG);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.dispose();
                    super.paintComponent(g);
                }
                @Override protected void paintBorder(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(BORDER_CLR);
                    g2.setStroke(new BasicStroke(1.2f));
                    g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 8, 8);
                    g2.dispose();
                }
            };
            cb.setOpaque(false);
            cb.setFont(FONT_INPUT);
            cb.setForeground(LABEL_CLR);
            cb.setBackground(INPUT_BG);
            cb.setPreferredSize(new Dimension(300, 36));
            cb.setRenderer(new DefaultListCellRenderer() {
                @Override public Component getListCellRendererComponent(JList<?> list, Object value,
                                                                        int index, boolean isSelected, boolean cellHasFocus) {
                    super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    setFont(FONT_INPUT);
                    setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
                    if (isSelected) { setBackground(new Color(0xEFF6FF)); setForeground(ACCENT_DARK); }
                    else            { setBackground(Color.WHITE); setForeground(LABEL_CLR); }
                    return this;
                }
            });
            return cb;
        }

        private void styleFilledButton(JButton btn) {
            btn.setFont(FONT_BTN);
            btn.setForeground(BTN_TEXT);
            btn.setOpaque(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 32, 10, 32));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.setPreferredSize(new Dimension(140, 42));
        }

        private void styleOutlineButton(JButton btn) {
            btn.setFont(FONT_BTN);
            btn.setForeground(LABEL_CLR);
            btn.setOpaque(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 32, 10, 32));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.setPreferredSize(new Dimension(120, 42));
        }

        // ── Shadow border ─────────────────────────────────────────
        static class ShadowBorder extends AbstractBorder {
            private static final int SHADOW = 8;
            @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                for (int i = 0; i < SHADOW; i++) {
                    float alpha = 0.04f * (SHADOW - i);
                    g2.setColor(new Color(0, 0, 0, Math.min(255, (int)(alpha * 255))));
                    g2.setStroke(new BasicStroke(1f));
                    g2.drawRoundRect(x + i, y + i, w - 2*i - 1, h - 2*i - 1, 20, 20);
                }
                g2.dispose();
            }
            @Override public Insets getBorderInsets(Component c) {
                return new Insets(SHADOW, SHADOW, SHADOW, SHADOW);
            }
        }

        // ── Main ──────────────────────────────────────────────────
        public static void main(String[] args) {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            SwingUtilities.invokeLater(items::new);
        }

}
