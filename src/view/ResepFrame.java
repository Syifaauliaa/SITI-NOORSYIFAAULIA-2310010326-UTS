package view;

import controller.ResepController;
import model.Resep;

import util.ExportUtil;
import util.ImportUtil;   

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.sql.SQLException;
import java.util.List;

public class ResepFrame extends JFrame {

    private JTextField txtPencarian;
    private JList<Resep> lstResep;
    private DefaultListModel<Resep> listModel;

    private JTextField txtJudul;
    private JComboBox<String> cmbKategori;
    private JTextArea txtBahan;
    private JTextArea txtLangkah;

    private JButton btnTambah, btnEdit, btnHapus, btnClear;
    private JButton btnExportTxt, btnExportJson, btnExportPdf, btnImportTxt;

    private ResepController controller;

    public ResepFrame() {
        super("Aplikasi Resep Masakan — UTS + Modul");
        controller = new ResepController();
        initComponents();
        loadList();
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // ------------------------------------------------------------
        // HEADER
        // ------------------------------------------------------------
        JLabel lblTitle = new JLabel("APLIKASI RESEP MASAKAN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);

        // ------------------------------------------------------------
        // LEFT PANEL: SEARCH + LIST
        // ------------------------------------------------------------
        JPanel left = new JPanel(new BorderLayout(6, 6));
        left.setPreferredSize(new Dimension(320, 0));
        left.setBorder(BorderFactory.createTitledBorder("Daftar Resep"));

        JPanel pSearch = new JPanel(new BorderLayout(4, 4));
        txtPencarian = new JTextField();
        JButton btnCari = new JButton("Cari");

        pSearch.add(new JLabel("Pencarian:"), BorderLayout.WEST);
        pSearch.add(txtPencarian, BorderLayout.CENTER);
        pSearch.add(btnCari, BorderLayout.EAST);

        left.add(pSearch, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        lstResep = new JList<>(listModel);
        lstResep.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        left.add(new JScrollPane(lstResep), BorderLayout.CENTER);

        add(left, BorderLayout.WEST);

        // ------------------------------------------------------------
        // RIGHT PANEL: FORM
        // ------------------------------------------------------------
        JPanel right = new JPanel(new BorderLayout(6, 6));
        right.setBorder(BorderFactory.createTitledBorder("Form Resep"));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0; form.add(new JLabel("Judul:"), c);
        c.gridx = 1; txtJudul = new JTextField(30); form.add(txtJudul, c);

        c.gridx = 0; c.gridy = 1; form.add(new JLabel("Kategori:"), c);
        c.gridx = 1; cmbKategori = new JComboBox<>(new String[]{"Makanan", "Minuman", "Kue", "Lainnya"});
        form.add(cmbKategori, c);

        c.gridx = 0; c.gridy = 2; form.add(new JLabel("Bahan:"), c);
        c.gridx = 1; txtBahan = new JTextArea(6, 30); form.add(new JScrollPane(txtBahan), c);

        c.gridx = 0; c.gridy = 3; form.add(new JLabel("Langkah:"), c);
        c.gridx = 1; txtLangkah = new JTextArea(6, 30); form.add(new JScrollPane(txtLangkah), c);

        right.add(form, BorderLayout.CENTER);

        // ------------------------------------------------------------
        // BOTTOM BUTTONS
        // ------------------------------------------------------------
        JPanel pBottom = new JPanel(new GridLayout(2, 1, 6, 6));

        // CRUD BUTTONS
        JPanel pCrud = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnTambah = new JButton("Tambah");
        btnEdit = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnClear = new JButton("Bersihkan");

        pCrud.add(btnTambah);
        pCrud.add(btnEdit);
        pCrud.add(btnHapus);
        pCrud.add(btnClear);

        // EXPORT/IMPORT BUTTONS
        JPanel pFiles = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnImportTxt = new JButton("Import TXT");
        btnExportTxt = new JButton("Export TXT");
        btnExportJson = new JButton("Export JSON");
        btnExportPdf = new JButton("Export PDF");

        pFiles.add(btnImportTxt);
        pFiles.add(btnExportTxt);
        pFiles.add(btnExportJson);
        pFiles.add(btnExportPdf);

        pBottom.add(pCrud);
        pBottom.add(pFiles);

        right.add(pBottom, BorderLayout.SOUTH);

        add(right, BorderLayout.CENTER);

        // ------------------------------------------------------------
        // EVENT HANDLERS
        // ------------------------------------------------------------
        btnCari.addActionListener(e -> onSearch());
        txtPencarian.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                onSearch();
            }
        });

        lstResep.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) populateFormFromSelection();
        });

        btnTambah.addActionListener(e -> onAdd());
        btnEdit.addActionListener(e -> onEdit());
        btnHapus.addActionListener(e -> onDelete());
        btnClear.addActionListener(e -> clearForm());

        btnExportTxt.addActionListener(e -> onExportTxt());
        btnImportTxt.addActionListener(e -> onImportTxt());
        btnExportJson.addActionListener(e -> onExportJson());
        btnExportPdf.addActionListener(e -> onExportPdf());
    }

    // ------------------------------------------------------------
    // LOAD DATA LIST
    // ------------------------------------------------------------
    private void loadList() {
        listModel.clear();
        try {
            for (Resep r : controller.getAll()) listModel.addElement(r);
        } catch (Exception ex) {
            showError("Gagal load data: " + ex.getMessage());
        }
    }

    // ------------------------------------------------------------
    // SEARCH
    // ------------------------------------------------------------
    private void onSearch() {
        String k = txtPencarian.getText().trim();
        listModel.clear();
        try {
            for (Resep r : controller.search(k)) listModel.addElement(r);
        } catch (SQLException ex) {
            showError("Gagal mencari: " + ex.getMessage());
        }
    }

    // ------------------------------------------------------------
    // FILL FORM FROM LIST
    // ------------------------------------------------------------
    private void populateFormFromSelection() {
        Resep sel = lstResep.getSelectedValue();
        if (sel == null) return;

        txtJudul.setText(sel.getJudul());
        cmbKategori.setSelectedItem(sel.getKategori());
        txtBahan.setText(sel.getBahan());
        txtLangkah.setText(sel.getLangkah());
    }

    // ------------------------------------------------------------
    // ADD
    // ------------------------------------------------------------
    private void onAdd() {
        try {
            controller.add(
                    txtJudul.getText(),
                    (String) cmbKategori.getSelectedItem(),
                    txtBahan.getText(),
                    txtLangkah.getText()
            );

            loadList();
            clearForm();
            JOptionPane.showMessageDialog(this, "Resep berhasil ditambahkan.");
        } catch (Exception ex) {
            showError("Gagal tambah: " + ex.getMessage());
        }
    }

    // ------------------------------------------------------------
    // UPDATE
    // ------------------------------------------------------------
    private void onEdit() {
        Resep sel = lstResep.getSelectedValue();
        if (sel == null) {
            showError("Pilih resep!");
            return;
        }

        try {
            controller.update(
                    sel.getId(),
                    txtJudul.getText(),
                    (String) cmbKategori.getSelectedItem(),
                    txtBahan.getText(),
                    txtLangkah.getText()
            );

            loadList();
            clearForm();
            JOptionPane.showMessageDialog(this, "Resep berhasil diperbarui.");
        } catch (Exception ex) {
            showError("Gagal update: " + ex.getMessage());
        }
    }

    // ------------------------------------------------------------
    // DELETE
    // ------------------------------------------------------------
    private void onDelete() {
        Resep sel = lstResep.getSelectedValue();
        if (sel == null) {
            showError("Pilih resep!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Hapus resep dipilih?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            controller.delete(sel.getId());
            loadList();
            clearForm();
            JOptionPane.showMessageDialog(this, "Resep dihapus.");
        } catch (Exception ex) {
            showError("Gagal hapus: " + ex.getMessage());
        }
    }

    // ------------------------------------------------------------
    // CLEAR
    // ------------------------------------------------------------
    private void clearForm() {
        txtJudul.setText("");
        cmbKategori.setSelectedIndex(0);
        txtBahan.setText("");
        txtLangkah.setText("");
        lstResep.clearSelection();
    }

    // ------------------------------------------------------------
    // EXPORT TXT
    // ------------------------------------------------------------
    private void onExportTxt() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Simpan TXT");

        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();

            if (!f.getName().toLowerCase().endsWith(".txt"))
                f = new File(f.getAbsolutePath() + ".txt");

            try {
                ExportUtil.exportToTxt(controller.getAll(), f);
                JOptionPane.showMessageDialog(this, "Export TXT berhasil.");
            } catch (Exception ex) {
                showError("Gagal export TXT: " + ex.getMessage());
            }
        }
    }

    // ------------------------------------------------------------
    // IMPORT TXT
    // ------------------------------------------------------------
    private void onImportTxt() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Pilih File TXT");

        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();

            try {
                List<Resep> imported = ImportUtil.importFromTxt(f);

                int added = 0;
                for (Resep r : imported) {
                    try {
                        controller.add(r.getJudul(), r.getKategori(), r.getBahan(), r.getLangkah());
                        added++;
                    } catch (Exception ignore) {}
                }

                loadList();
                JOptionPane.showMessageDialog(this, "Import selesai. Data ditambah: " + added);

            } catch (Exception ex) {
                showError("Gagal import TXT: " + ex.getMessage());
            }
        }
    }

    // ------------------------------------------------------------
    // EXPORT JSON
    // ------------------------------------------------------------
    private void onExportJson() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Simpan JSON");

        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();

            if (!f.getName().toLowerCase().endsWith(".json"))
                f = new File(f.getAbsolutePath() + ".json");

            try {
                ExportUtil.exportToJson(controller.getAll(), f);
                JOptionPane.showMessageDialog(this, "Export JSON berhasil.");
            } catch (Exception ex) {
                showError("Gagal export JSON: " + ex.getMessage());
            }
        }
    }

    // ------------------------------------------------------------
    // EXPORT PDF
    // ------------------------------------------------------------
    private void onExportPdf() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Simpan PDF");

        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();

            if (!f.getName().toLowerCase().endsWith(".pdf"))
                f = new File(f.getAbsolutePath() + ".pdf");

            try {
                ExportUtil.exportToPdf(controller.getAll(), f);
                JOptionPane.showMessageDialog(this, "Export PDF berhasil.");
            } catch (Exception ex) {
                showError("Gagal export PDF: " + ex.getMessage());
            }
        }
    }

    // ------------------------------------------------------------
    // ERROR MESSAGE
    // ------------------------------------------------------------
    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

}
