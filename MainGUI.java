import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class MainGUI extends JFrame
{
    void tampilkanMenu()
    {
        cbMenu.removeAllItems();
        String kategori = cbKategori.getSelectedItem().toString();
        for (Menu m : daftarMenu)
        {
            if (m.getKategori().equals(kategori))
            {
                cbMenu.addItem(m);
            }
        }
    }

    void proses()
    {

        // ===== METODE PEMBAYARAN =====
        Pembayaran pembayaran;
        String metode = cbPembayaran.getSelectedItem().toString();

        if (metode.equals("Tunai"))
        {
            pembayaran = new Tunai();
        }
        else if (metode.equals("E-Wallet"))
        {
            pembayaran = new Ewallet();
        }
        else
        {
            pembayaran = new Transfer();
        }

        // ===== HITUNG TOTAL =====
        int totalBayar = pembayaran.hitungTotal(total);

        int uangBayar;
        if (metode.equals("Tunai"))
        {
            uangBayar = Integer.parseInt(tfUang.getText());
        }
        else
        {
            uangBayar = totalBayar;
        }

        int kembalian = uangBayar - totalBayar;

        // ===== AMBIL DATA INPUT =====
        String kasir = tfKasir.getText();
        String pelanggan = tfPelanggan.getText();
        String tipe = cbTipe.getSelectedItem().toString();
        String meja = tipe.equals("Dine In") ? tfMeja.getText() : "-";

        // ===== CETAK STRUK KE TEXTAREA =====
        taStruk.setText("");
        taStruk.append("========== STRUK PEMBAYARAN ==========\n");
        taStruk.append("Kasir     : " + kasir + "\n");
        taStruk.append("Pelanggan : " + pelanggan + "\n");
        taStruk.append("Tipe      : " + tipe + "\n");

        if (tipe.equals("Dine In"))
        {
            taStruk.append("No Meja   : " + meja + "\n");
        }

        taStruk.append("\nPesanan:\n");
        for (Menu m : pesanan)
        {
            taStruk.append("- " + m.getNama() + " Rp." + m.getHarga() + "\n");
        }

        taStruk.append("\n-----------------------------------\n");
        taStruk.append("Total     : Rp." + totalBayar + "\n");
        taStruk.append("Pembayaran: " + metode + "\n");
        taStruk.append("Bayar     : Rp." + uangBayar + "\n");
        taStruk.append("Kembali   : Rp." + kembalian + "\n");
        taStruk.append("======================================\n");

        // ===== SIMPAN KE FILE =====
        simpanFile(kasir, pelanggan, tipe, meja, pesanan, totalBayar, metode, uangBayar, kembalian);
    }


    void simpanFile(String kasir, String pelanggan, String tipe, String meja, ArrayList<Menu> pesanan, int total, String metode, int bayar, int kembali)
    {
        try
        {
            FileWriter fw = new FileWriter("Transaksi.txt", true);

            fw.write("=====================================\n");
            fw.write("======= TRANSAKSI RUMAH MAKAN =======\n");
            fw.write("=====================================\n");
            fw.write("Kasir      : " + kasir + "\n");
            fw.write("Pelanggan  : " + pelanggan + "\n");
            fw.write("Tipe       : " + tipe + "\n");

            if (tipe.equals("Dine In"))
            {
                fw.write("No Meja    : " + meja + "\n");
            }

            fw.write("\nPesanan:\n");
            for (Menu m : pesanan)
            {
                fw.write("- " + m.getNama() + " Rp." + m.getHarga() + "\n");
            }

            fw.write("\nTotal      : Rp." + total + "\n");
            fw.write("Pembayaran : " + metode + "\n");
            fw.write("Bayar      : Rp." + bayar + "\n");
            fw.write("Kembalian  : Rp." + kembali + "\n");
            fw.write("=====================================\n\n");

            fw.close();

        }
        catch (IOException e)
        {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan transaksi");
        }
    }

    JFrame frame;
    JTextField tfKasir, tfPelanggan, tfMeja, tfUang;
    JComboBox<String> cbTipe, cbKategori, cbPembayaran;
    JComboBox<Menu> cbMenu;
    JTextArea taStruk;
    JButton btnTambah, btnBayar;
    ArrayList<Menu> pesanan = new ArrayList<>();
    int total = 0;

    Menu[] daftarMenu =
    {
        new Menu("Ayam Bakar\t", 18000, "Makanan"),
        new Menu("Ayam Geprek\t", 15000, "Makanan"),
        new Menu("Ayam Goreng\t", 12000, "Makanan"),
        new Menu("Ayam Penyet\t", 15000, "Makanan"),
        new Menu("Ayam Balado\t", 15000, "Makanan"),
        new Menu("Ayam Krispi\t", 18000, "Makanan"),
        new Menu("Ikan Bakar\t", 15000, "Makanan"),
        new Menu("Ikan Goreng\t", 17000, "Makanan"),
        new Menu("Bebek Goreng\t", 23000, "Makanan"),
        new Menu("Bebek Panggang\t", 28000, "Makanan"),

        new Menu("Es Teh\t\t", 5000, "Minuman"),
        new Menu("Air Mineral\t", 5000, "Minuman"),
        new Menu("Es Susu\t\t", 7000, "Minuman"),
        new Menu("Es Jeruk\t\t", 8000, "Minuman"),
        new Menu("Kopi Hitam\t", 10000, "Minuman"),
        new Menu("Jus Pepaya\t", 15000, "Minuman"),
        new Menu("Jus Alpokat\t", 15000, "Minuman"),
        new Menu("Jus Tomat\t", 15000, "Minuman"),
        new Menu("Jus Mangga\t", 15000, "Minuman"),
        new Menu("Jus Apel\t", 15000, "Minuman")
    };

    public MainGUI()
    {
        setTitle("Sistem Manajemen Rumah Makan");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(0, 2, 5, 5));
        tfKasir = new JTextField();
        tfPelanggan = new JTextField();
        tfMeja = new JTextField();
        tfUang = new JTextField();
        cbTipe = new JComboBox<>(new String[]{"Dine In", "Take Away"});
        cbKategori = new JComboBox<>(new String[]{"Makanan", "Minuman"});
        cbPembayaran = new JComboBox<>(new String[]{"Tunai", "E-Wallet", "Transfer"});
        cbMenu = new JComboBox<>();
        btnTambah = new JButton("Tambah Menu");
        btnBayar = new JButton("Bayar");

        panelInput.add(new JLabel("Nama Kasir"));
        panelInput.add(tfKasir);
        panelInput.add(new JLabel("Nama Pelanggan"));
        panelInput.add(tfPelanggan);
        panelInput.add(new JLabel("Tipe Pesanan"));
        panelInput.add(cbTipe);
        panelInput.add(new JLabel("Nomor Meja"));
        panelInput.add(tfMeja);
        panelInput.add(new JLabel("Kategori"));
        panelInput.add(cbKategori);
        panelInput.add(new JLabel("Menu"));
        panelInput.add(cbMenu);
        panelInput.add(btnTambah);
        panelInput.add(new JLabel(""));
        panelInput.add(new JLabel("Metode Pembayaran"));
        panelInput.add(cbPembayaran);
        panelInput.add(new JLabel("Uang Bayar"));
        panelInput.add(tfUang);
        panelInput.add(btnBayar);

        taStruk = new JTextArea();
        taStruk.setEditable(false);
        taStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(taStruk);
        add(panelInput, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        tampilkanMenu();
        cbKategori.addActionListener(e -> tampilkanMenu());

        cbTipe.addActionListener(e ->
        {
            if (cbTipe.getSelectedIndex() == 0)
            {
                tfMeja.setEditable(true);
            }
            else
            {
                tfMeja.setText("");
                tfMeja.setEditable(false);
            }
        });

        cbPembayaran.addActionListener(e ->
        {
            if (cbPembayaran.getSelectedItem().equals("Tunai"))
            {
                tfUang.setEditable(true);
                tfUang.setText("");
            }
            else
            {
                tfUang.setEditable(false);
                tfUang.setText(String.valueOf(total));
            }
        });

        btnTambah.addActionListener(e ->
        {
            Menu m = (Menu) cbMenu.getSelectedItem();
            pesanan.add(m);
            total += m.getHarga();

            String[] lines = taStruk.getText().split("\n");
            StringBuilder struk = new StringBuilder();
            for (String line : lines) {
                if (!line.startsWith("Total:")) { // hapus baris total sebelumnya
                    struk.append(line).append("\n");
                }
            }

            struk.append(m).append("\n");

            struk.append("Total: Rp." + total + "\n\n");

            taStruk.setText(struk.toString()); // update taStruk
        });

        btnBayar.addActionListener(e -> proses());
        setVisible(true);
    }
}
