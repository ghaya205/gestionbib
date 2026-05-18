package gestionbib.ui;

import gestionbib.Session;
import gestionbib.entites.*;
import gestionbib.gestions.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import java.util.Date;

public class MainFrame extends JFrame {

    // ── colours ──────────────────────────────────────────────
    private static final Color BG       = new Color(245, 240, 232);
    private static final Color DARK     = new Color(44,  36,  22);
    private static final Color MED      = new Color(61,  49,  32);
    private static final Color ACCENT   = new Color(200,144, 74);
    private static final Color WHITE    = Color.WHITE;
    private static final Color MUTED    = new Color(150,130,100);
    private static final Color SUCCESS  = new Color(220,255,220);
    private static final Color DANGER   = new Color(255,220,220);

    // ── data ─────────────────────────────────────────────────
    private final GestionLivres    gLivres    = new GestionLivres();
    private final GestionAdherents gAdherents = new GestionAdherents();
    private final GestionEmprunts  gEmprunts  = new GestionEmprunts();

    // ── panels ───────────────────────────────────────────────
    private JPanel cardPanel;
    private CardLayout cardLayout;

    public MainFrame() {
        setTitle("Gestion Bibliothèque");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(960, 660);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());

        showLoginDialog();

        buildUI();
        setVisible(true);
    }

    // ═══════════════════════════════════════════════════════
    //  LOGIN DIALOG
    // ═══════════════════════════════════════════════════════
    private void showLoginDialog() {
        JDialog dlg = new JDialog(this, "Connexion", true);
        dlg.setSize(380, 280);
        dlg.setLocationRelativeTo(null);
        dlg.setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(DARK);

        JPanel top = new JPanel();
        top.setBackground(DARK);
        top.setBorder(new EmptyBorder(24,0,8,0));
        JLabel title = new JLabel("Bibliothèque");
        title.setFont(new Font("Georgia", Font.PLAIN, 22));
        title.setForeground(BG);
        top.add(title);
        root.add(top, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(MED);
        form.setBorder(new EmptyBorder(20,30,20,30));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6,6,6,6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JTextField userField = styledField();
        JPasswordField passField = new JPasswordField();
        styleInput(passField);
        JLabel errLabel = new JLabel(" ");
        errLabel.setForeground(new Color(255,120,100));
        errLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        g.gridx=0; g.gridy=0; g.gridwidth=1;
        form.add(label("Utilisateur"), g);
        g.gridx=1; form.add(userField, g);
        g.gridx=0; g.gridy=1;
        form.add(label("Mot de passe"), g);
        g.gridx=1; form.add(passField, g);
        g.gridx=0; g.gridy=2; g.gridwidth=2;
        form.add(errLabel, g);

        JButton loginBtn = accentButton("Connexion");
        g.gridy=3;
        form.add(loginBtn, g);
        root.add(form, BorderLayout.CENTER);

        JLabel hint = new JLabel("admin / admin  par défaut", SwingConstants.CENTER);
        hint.setForeground(MUTED);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        hint.setBorder(new EmptyBorder(6,0,8,0));
        hint.setBackground(DARK); hint.setOpaque(true);
        root.add(hint, BorderLayout.SOUTH);

        dlg.setContentPane(root);

        loginBtn.addActionListener(e -> {
            String u = userField.getText().trim();
            String p = new String(passField.getPassword());
            if (u.equals(Session.UserName) && p.equals(Session.MDP)) {
                dlg.dispose();
            } else {
                errLabel.setText("Identifiants incorrects.");
                passField.setText("");
            }
        });

        passField.addActionListener(loginBtn.getActionListeners()[0]);

        dlg.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════
    //  MAIN UI
    // ═══════════════════════════════════════════════════════
    private void buildUI() {
        // ── header ──
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DARK);
        header.setBorder(new EmptyBorder(12,20,12,20));
        JLabel logo = new JLabel("📚  Gestion Bibliothèque");
        logo.setFont(new Font("Georgia", Font.PLAIN, 18));
        logo.setForeground(BG);
        header.add(logo, BorderLayout.WEST);
        JLabel userLbl = new JLabel("Connecté : " + Session.UserName);
        userLbl.setForeground(MUTED);
        userLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        header.add(userLbl, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ── sidebar ──
        JPanel sidebar = new JPanel();
        sidebar.setBackground(MED);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(175, 0));
        sidebar.setBorder(new EmptyBorder(20,0,20,0));

        cardLayout = new CardLayout();
        cardPanel  = new JPanel(cardLayout);
        cardPanel.setBackground(BG);

        String[][] navItems = {
            {"📖", "Livres"},
            {"👤", "Adhérents"},
            {"🔄", "Emprunts"}
        };

        JPanel[] pages = {
            buildLivresPage(),
            buildAdherentsPage(),
            buildEmpruntsPage()
        };

        for (int i = 0; i < navItems.length; i++) {
            cardPanel.add(pages[i], navItems[i][1]);
            JButton btn = navButton(navItems[i][0] + "  " + navItems[i][1]);
            final String card = navItems[i][1];
            final JButton b = btn;
            btn.addActionListener(e -> {
                cardLayout.show(cardPanel, card);
                for (Component c : sidebar.getComponents())
                    if (c instanceof JButton) ((JButton)c).setBackground(MED);
                b.setBackground(DARK);
            });
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(4));
        }

        // activate first
        ((JButton)sidebar.getComponent(0)).setBackground(DARK);

        add(sidebar,   BorderLayout.WEST);
        add(cardPanel, BorderLayout.CENTER);
    }

    // ═══════════════════════════════════════════════════════
    //  LIVRES PAGE
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel livresModel;

    private JPanel buildLivresPage() {
        JPanel p = page();

        // form
        JTextField titreF   = styledField();
        JTextField pagesF   = styledField();
        JTextArea  contenuF = new JTextArea(3,20);
        contenuF.setFont(new Font("SansSerif", Font.PLAIN, 13));
        contenuF.setBorder(fieldBorder());
        JCheckBox dispoF = new JCheckBox("Disponible");
        dispoF.setBackground(WHITE);
        dispoF.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JTextField idEditF = styledField(); idEditF.setEditable(false);
        idEditF.setBackground(new Color(240,235,225));

        JPanel form = formCard("Ajouter / Modifier un livre");
        form.setLayout(new GridBagLayout());
        form.setBorder(new CompoundBorder(form.getBorder(), new EmptyBorder(14,16,14,16)));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5,5,5,5);
        gc.anchor = GridBagConstraints.WEST;

        addRow(form, gc, 0, "Titre",    titreF);
        addRow(form, gc, 1, "Nb pages", pagesF);
        addRow(form, gc, 2, "Contenu",  new JScrollPane(contenuF));
        addRow(form, gc, 3, "Statut",   dispoF);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setBackground(WHITE);
        JButton addBtn  = accentButton("Ajouter");
        JButton modBtn  = smallButton("Modifier sélection");
        JButton delBtn  = dangerButton("Supprimer");
        btnRow.add(addBtn); btnRow.add(modBtn); btnRow.add(delBtn);
        gc.gridx=0; gc.gridy=4; gc.gridwidth=2; gc.fill=GridBagConstraints.HORIZONTAL;
        form.add(btnRow, gc);

        // table
        String[] cols = {"ID", "Titre", "Pages", "Contenu", "Dispo"};
        livresModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = styledTable(livresModel);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, form, new JScrollPane(table));
        split.setDividerLocation(230);
        split.setResizeWeight(0.35);
        split.setBorder(null);
        split.setBackground(BG);
        p.add(sectionTitle("Gestion des Livres"), BorderLayout.NORTH);
        p.add(split, BorderLayout.CENTER);

        // actions
        addBtn.addActionListener(e -> {
            try {
                String titre   = titreF.getText().trim();
                int    pages   = Integer.parseInt(pagesF.getText().trim());
                String contenu = contenuF.getText().trim();
                boolean dispo  = dispoF.isSelected();
                if (titre.isEmpty()) { showError("Le titre est obligatoire."); return; }
                Livre l = new Livre(pages, titre, contenu, dispo);
                gLivres.ajouter(l);
                livresModel.addRow(new Object[]{l.getId(), titre, pages, contenu, dispo ? "Oui" : "Non"});
                titreF.setText(""); pagesF.setText(""); contenuF.setText(""); dispoF.setSelected(true);
                showSuccess("Livre ajouté (ID " + l.getId() + ")");
            } catch (NumberFormatException ex) { showError("Nombre de pages invalide."); }
        });

        modBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { showError("Sélectionnez un livre dans la liste."); return; }
            int id = (int) livresModel.getValueAt(row, 0);
            Livre l = gLivres.chercher(id);
            if (l == null) return;
            titreF.setText(l.getTitre());
            pagesF.setText(String.valueOf(l.getNbPages()));
            contenuF.setText(l.getContenu());
            dispoF.setSelected(l.isDispo());

            JDialog dlg = editDialog("Modifier le livre ID " + id);
            JPanel dp = new JPanel(new GridBagLayout());
            dp.setBackground(WHITE);
            dp.setBorder(new EmptyBorder(16,16,8,16));
            GridBagConstraints dc = new GridBagConstraints();
            dc.insets = new Insets(5,5,5,5);
            dc.anchor = GridBagConstraints.WEST;
            JTextField dTitre   = styledField(); dTitre.setText(l.getTitre());
            JTextField dPages   = styledField(); dPages.setText(String.valueOf(l.getNbPages()));
            JTextArea  dContenu = new JTextArea(3,20); dContenu.setFont(new Font("SansSerif",Font.PLAIN,13));
            dContenu.setText(l.getContenu()); dContenu.setBorder(fieldBorder());
            JCheckBox  dDispo   = new JCheckBox("Disponible", l.isDispo()); dDispo.setBackground(WHITE);
            addRow(dp, dc, 0, "Titre",    dTitre);
            addRow(dp, dc, 1, "Nb pages", dPages);
            addRow(dp, dc, 2, "Contenu",  new JScrollPane(dContenu));
            addRow(dp, dc, 3, "Statut",   dDispo);
            JButton save = accentButton("Enregistrer");
            dc.gridx=0; dc.gridy=4; dc.gridwidth=2; dc.fill=GridBagConstraints.HORIZONTAL;
            dp.add(save, dc);
            dlg.add(dp);
            save.addActionListener(ev -> {
                try {
                    l.setTitre(dTitre.getText().trim());
                    l.setNbPages(Integer.parseInt(dPages.getText().trim()));
                    l.setContenu(dContenu.getText().trim());
                    l.setDispo(dDispo.isSelected());
                    gLivres.modifier(l);
                    livresModel.setValueAt(l.getTitre(), row, 1);
                    livresModel.setValueAt(l.getNbPages(), row, 2);
                    livresModel.setValueAt(l.getContenu(), row, 3);
                    livresModel.setValueAt(l.isDispo() ? "Oui" : "Non", row, 4);
                    dlg.dispose();
                    showSuccess("Livre modifié.");
                } catch (NumberFormatException ex) { showError("Nb pages invalide."); }
            });
            dlg.pack(); dlg.setVisible(true);
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { showError("Sélectionnez un livre."); return; }
            int id = (int) livresModel.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Supprimer le livre ID " + id + " ?",
                    "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                gLivres.supprimer(id);
                livresModel.removeRow(row);
                showSuccess("Livre supprimé.");
            }
        });

        return p;
    }

    // ═══════════════════════════════════════════════════════
    //  ADHERENTS PAGE
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel adherentsModel;

    private JPanel buildAdherentsPage() {
        JPanel p = page();

        JTextField nomF    = styledField();
        JTextField prenomF = styledField();
        JTextField ageF    = styledField();

        JPanel form = formCard("Ajouter un adhérent");
        form.setLayout(new GridBagLayout());
        form.setBorder(new CompoundBorder(form.getBorder(), new EmptyBorder(14,16,14,16)));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5,5,5,5); gc.anchor = GridBagConstraints.WEST;

        addRow(form, gc, 0, "Nom",    nomF);
        addRow(form, gc, 1, "Prénom", prenomF);
        addRow(form, gc, 2, "Âge",    ageF);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setBackground(WHITE);
        JButton addBtn = accentButton("Ajouter");
        JButton modBtn = smallButton("Modifier sélection");
        JButton delBtn = dangerButton("Supprimer");
        btnRow.add(addBtn); btnRow.add(modBtn); btnRow.add(delBtn);
        gc.gridx=0; gc.gridy=3; gc.gridwidth=2; gc.fill=GridBagConstraints.HORIZONTAL;
        form.add(btnRow, gc);

        String[] cols = {"ID", "Nom", "Prénom", "Âge"};
        adherentsModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = styledTable(adherentsModel);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, form, new JScrollPane(table));
        split.setDividerLocation(185);
        split.setResizeWeight(0.35);
        split.setBorder(null);
        p.add(sectionTitle("Gestion des Adhérents"), BorderLayout.NORTH);
        p.add(split, BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            try {
                String nom    = nomF.getText().trim();
                String prenom = prenomF.getText().trim();
                int    age    = Integer.parseInt(ageF.getText().trim());
                if (nom.isEmpty() || prenom.isEmpty()) { showError("Nom et prénom obligatoires."); return; }
                Adherent a = new Adherent(nom, prenom, age);
                gAdherents.ajouter(a);
                adherentsModel.addRow(new Object[]{a.getId(), nom, prenom, age});
                nomF.setText(""); prenomF.setText(""); ageF.setText("");
                showSuccess("Adhérent ajouté (ID " + a.getId() + ")");
            } catch (NumberFormatException ex) { showError("Âge invalide."); }
        });

        modBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { showError("Sélectionnez un adhérent."); return; }
            int id = (int) adherentsModel.getValueAt(row, 0);
            Adherent a = gAdherents.chercher(id);
            if (a == null) return;

            JDialog dlg = editDialog("Modifier l'adhérent ID " + id);
            JPanel dp = new JPanel(new GridBagLayout());
            dp.setBackground(WHITE); dp.setBorder(new EmptyBorder(16,16,8,16));
            GridBagConstraints dc = new GridBagConstraints();
            dc.insets = new Insets(5,5,5,5); dc.anchor = GridBagConstraints.WEST;
            JTextField dNom    = styledField(); dNom.setText(a.getNom());
            JTextField dPrenom = styledField(); dPrenom.setText(a.getPrenom());
            JTextField dAge    = styledField(); dAge.setText(String.valueOf(a.getAge()));
            addRow(dp, dc, 0, "Nom",    dNom);
            addRow(dp, dc, 1, "Prénom", dPrenom);
            addRow(dp, dc, 2, "Âge",    dAge);
            JButton save = accentButton("Enregistrer");
            dc.gridx=0; dc.gridy=3; dc.gridwidth=2; dc.fill=GridBagConstraints.HORIZONTAL;
            dp.add(save, dc);
            dlg.add(dp);
            save.addActionListener(ev -> {
                try {
                    a.setNom(dNom.getText().trim());
                    a.setPrenom(dPrenom.getText().trim());
                    a.setAge(Integer.parseInt(dAge.getText().trim()));
                    gAdherents.modifier(a);
                    adherentsModel.setValueAt(a.getNom(), row, 1);
                    adherentsModel.setValueAt(a.getPrenom(), row, 2);
                    adherentsModel.setValueAt(a.getAge(), row, 3);
                    dlg.dispose(); showSuccess("Adhérent modifié.");
                } catch (NumberFormatException ex) { showError("Âge invalide."); }
            });
            dlg.pack(); dlg.setVisible(true);
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { showError("Sélectionnez un adhérent."); return; }
            int id = (int) adherentsModel.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Supprimer l'adhérent ID " + id + " ?",
                    "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                gAdherents.supprimer(id);
                adherentsModel.removeRow(row);
                showSuccess("Adhérent supprimé.");
            }
        });

        return p;
    }

    // ═══════════════════════════════════════════════════════
    //  EMPRUNTS PAGE
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel empruntsModel;

    private JPanel buildEmpruntsPage() {
        JPanel p = page();

        JTextField adhIdF     = styledField();
        JTextField livIdF     = styledField();
        JTextField dateF      = styledField(); dateF.setText("yyyy-MM-dd");
        JTextField dateLimF   = styledField(); dateLimF.setText("yyyy-MM-dd");

        JPanel form = formCard("Créer un emprunt");
        form.setLayout(new GridBagLayout());
        form.setBorder(new CompoundBorder(form.getBorder(), new EmptyBorder(14,16,14,16)));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5,5,5,5); gc.anchor = GridBagConstraints.WEST;

        addRow(form, gc, 0, "ID Adhérent",    adhIdF);
        addRow(form, gc, 1, "ID Livre",        livIdF);
        addRow(form, gc, 2, "Date emprunt",    dateF);
        addRow(form, gc, 3, "Date limite",     dateLimF);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setBackground(WHITE);
        JButton addBtn = accentButton("Enregistrer emprunt");
        JButton retBtn = dangerButton("Enregistrer retour");
        btnRow.add(addBtn); btnRow.add(retBtn);
        gc.gridx=0; gc.gridy=4; gc.gridwidth=2; gc.fill=GridBagConstraints.HORIZONTAL;
        form.add(btnRow, gc);

        String[] cols = {"ID", "Adhérent", "Livre", "Date emprunt", "Date limite"};
        empruntsModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = styledTable(empruntsModel);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, form, new JScrollPane(table));
        split.setDividerLocation(215);
        split.setResizeWeight(0.35);
        split.setBorder(null);
        p.add(sectionTitle("Gestion des Emprunts"), BorderLayout.NORTH);
        p.add(split, BorderLayout.CENTER);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        addBtn.addActionListener(e -> {
            try {
                int adhId = Integer.parseInt(adhIdF.getText().trim());
                int livId = Integer.parseInt(livIdF.getText().trim());
                Adherent a = gAdherents.chercher(adhId);
                Livre    l = gLivres.chercher(livId);
                if (a == null) { showError("Adhérent ID " + adhId + " introuvable."); return; }
                if (l == null) { showError("Livre ID " + livId + " introuvable."); return; }
                if (!l.isDispo()) { showError("Ce livre n'est pas disponible."); return; }
                Date d  = sdf.parse(dateF.getText().trim());
                Date dl = sdf.parse(dateLimF.getText().trim());
                Emprunt em = new Emprunt(a, l, d, dl);
                gEmprunts.ajouter(em);
                l.setDispo(false);
                // update table row for this livre
                for (int row = 0; row < livresModel.getRowCount(); row++) {
                    if ((int)livresModel.getValueAt(row, 0) == livId)
                        livresModel.setValueAt("Non", row, 4);
                }
                empruntsModel.addRow(new Object[]{em.getId(), a.getNom()+" "+a.getPrenom(), l.getTitre(), dateF.getText().trim(), dateLimF.getText().trim()});
                adhIdF.setText(""); livIdF.setText(""); dateF.setText("yyyy-MM-dd"); dateLimF.setText("yyyy-MM-dd");
                showSuccess("Emprunt enregistré (ID " + em.getId() + ")");
            } catch (ParseException ex) { showError("Format de date invalide (yyyy-MM-dd)."); }
              catch (NumberFormatException ex) { showError("ID invalide."); }
        });

        retBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { showError("Sélectionnez un emprunt dans la liste."); return; }
            int id = (int) empruntsModel.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Enregistrer le retour de l'emprunt ID " + id + " ?",
                    "Confirmation retour", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                Emprunt em = gEmprunts.chercher(id);
                if (em != null && em.getLivre() != null) {
                    em.getLivre().setDispo(true);
                    int livId2 = em.getLivre().getId();
                    for (int r = 0; r < livresModel.getRowCount(); r++) {
                        if ((int)livresModel.getValueAt(r, 0) == livId2)
                            livresModel.setValueAt("Oui", r, 4);
                    }
                }
                gEmprunts.supprimer(id);
                empruntsModel.removeRow(row);
                showSuccess("Retour enregistré.");
            }
        });

        return p;
    }

    // ═══════════════════════════════════════════════════════
    //  HELPERS
    // ═══════════════════════════════════════════════════════
    private JPanel page() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(20,20,20,20));
        return p;
    }

    private JLabel sectionTitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Georgia", Font.PLAIN, 20));
        l.setForeground(DARK);
        l.setBorder(new MatteBorder(0, 0, 1, 0, ACCENT));
        return l;
    }

    private JPanel formCard(String title) {
        JPanel card = new JPanel();
        card.setBackground(WHITE);
        card.setBorder(new CompoundBorder(
            new MatteBorder(0, 3, 0, 0, ACCENT),
            new EmptyBorder(0, 0, 0, 0)
        ));
        return card;
    }

    private void addRow(JPanel p, GridBagConstraints gc, int row, String labelText, JComponent field) {
        gc.gridx = 0; gc.gridy = row; gc.gridwidth = 1; gc.fill = GridBagConstraints.NONE;
        gc.weightx = 0;
        JLabel l = new JLabel(labelText);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        l.setForeground(MUTED);
        p.add(l, gc);
        gc.gridx = 1; gc.fill = GridBagConstraints.HORIZONTAL; gc.weightx = 1;
        p.add(field, gc);
    }

    private JTextField styledField() {
        JTextField f = new JTextField(18);
        styleInput(f);
        return f;
    }

    private void styleInput(JComponent c) {
        c.setFont(new Font("SansSerif", Font.PLAIN, 13));
        c.setBorder(fieldBorder());
        c.setBackground(new Color(252,249,244));
    }

    private Border fieldBorder() {
        return new CompoundBorder(
            new LineBorder(new Color(200,185,160), 1, true),
            new EmptyBorder(5, 8, 5, 8)
        );
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        l.setForeground(BG);
        return l;
    }

    private JButton accentButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(ACCENT);
        b.setForeground(DARK);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBorder(new EmptyBorder(8, 18, 8, 18));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton smallButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(220,210,190));
        b.setForeground(DARK);
        b.setFont(new Font("SansSerif", Font.PLAIN, 12));
        b.setBorder(new EmptyBorder(7, 14, 7, 14));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton dangerButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(200,80,60));
        b.setForeground(WHITE);
        b.setFont(new Font("SansSerif", Font.PLAIN, 12));
        b.setBorder(new EmptyBorder(7, 14, 7, 14));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton navButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(MED);
        b.setForeground(new Color(200,185,160));
        b.setFont(new Font("SansSerif", Font.PLAIN, 14));
        b.setBorder(new EmptyBorder(14, 20, 14, 20));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        return b;
    }

    private JTable styledTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setRowHeight(28);
        t.setGridColor(new Color(220,210,195));
        t.setSelectionBackground(new Color(200,144,74,80));
        t.setSelectionForeground(DARK);
        t.setShowVerticalLines(false);
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(230,222,208));
        t.getTableHeader().setForeground(DARK);
        t.getTableHeader().setBorder(new MatteBorder(0, 0, 1, 0, ACCENT));
        t.setIntercellSpacing(new Dimension(10, 0));
        t.setBorder(null);
        return t;
    }

    private JDialog editDialog(String title) {
        JDialog dlg = new JDialog(this, title, true);
        dlg.setLayout(new BorderLayout());
        dlg.setMinimumSize(new Dimension(380, 200));
        dlg.setLocationRelativeTo(this);
        return dlg;
    }

    private void showSuccess(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
