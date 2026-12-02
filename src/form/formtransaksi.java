package form;
 
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
 
public class formtransaksi extends javax.swing.JDialog {
 
    Connection conn;
    PreparedStatement ps;
    ResultSet rs;
 
    DefaultTableModel modelBarang;
    DefaultTableModel modelCart;
 
    int stok = 0;
    int harga = 0;
 
    ArrayList<Integer> cartId       = new ArrayList<>();
    ArrayList<Integer> cartQty      = new ArrayList<>();
    ArrayList<Integer> cartSubtotal = new ArrayList<>();
 
    public formtransaksi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
 
        conn = KelasKoneksi.koneksiDB();
        setLocationRelativeTo(null);
 
        // FIX 1: set field read-only saat form dibuka
        txtid.setEditable(false);
        txtnama.setEditable(false);
        txtsubtotal.setEditable(false);
 
        loadBarang();
    }
 
    // ================= LOAD BARANG =================
    private void loadBarang() {
        modelBarang = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabel tidak bisa diedit langsung
            }
        };
        modelBarang.addColumn("KATEGORI");
        modelBarang.addColumn("ID ITEM");
        modelBarang.addColumn("NAMA");
        modelBarang.addColumn("STOK");
        modelBarang.addColumn("HARGA");
 
        try {
            String keyword = txtcari.getText().trim();
 
            String sql =
                "SELECT k.nama_kategori AS kategori, " +
                "i.id_item, " +
                "i.nama_item, " +
                "s.jumlah AS stok, " +
                "i.harga " +
                "FROM kategori k " +
                "JOIN item i ON k.id_kategori = i.id_kategori " +
                "JOIN stok s ON s.id_item = i.id_item " +
                // FIX 6: filter search jika ada keyword
                (keyword.isEmpty() ? "" : "WHERE i.nama_item LIKE ? OR k.nama_kategori LIKE ? ");
 
            ps = conn.prepareStatement(sql);
 
            if (!keyword.isEmpty()) {
                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");
            }
 
            rs = ps.executeQuery();
 
            while (rs.next()) {
                modelBarang.addRow(new Object[]{
                    rs.getString("kategori"),
                    rs.getInt("id_item"),
                    rs.getString("nama_item"),
                    rs.getInt("stok"),
                    rs.getInt("harga")
                });
            }
 
            tbl.setModel(modelBarang);
 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Load barang error: " + e.getMessage());
        }
    }
 
    // ================= HITUNG SUBTOTAL =================
    private void hitungSubtotal() {
        try {
            String inputQty = txtqty.getText().trim();
            if (inputQty.isEmpty()) {
                txtsubtotal.setText("0");
                return;
            }
 
            int qty = Integer.parseInt(inputQty);
 
            if (qty <= 0) {
                txtsubtotal.setText("0");
                return;
            }
 
            if (qty > stok) {
                JOptionPane.showMessageDialog(this, "Stok tidak cukup! Stok tersedia: " + stok);
                txtsubtotal.setText("0");
                return;
            }
 
            int sub = qty * harga;
            txtsubtotal.setText(String.valueOf(sub));
 
        } catch (NumberFormatException e) {
            txtsubtotal.setText("0");
        }
    }
 
    // ================= CLEAR FORM =================
    private void clearForm() {
        txtid.setText("");
        txtnama.setText("");
        txtqty.setText("");
        txtsubtotal.setText("");
        stok  = 0;
        harga = 0;
    }
 
    // ================= LOAD CART =================
    private void loadCart() {
        modelCart = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modelCart.addColumn("ITEM");
        modelCart.addColumn("QTY");
        modelCart.addColumn("SUBTOTAL");
 
        try {
            for (int i = 0; i < cartId.size(); i++) {
                String sql = "SELECT nama_item FROM item WHERE id_item=?";
                ps = conn.prepareStatement(sql);
                ps.setInt(1, cartId.get(i));
                rs = ps.executeQuery();
 
                if (rs.next()) {
                    modelCart.addRow(new Object[]{
                        rs.getString("nama_item"),
                        cartQty.get(i),
                        cartSubtotal.get(i)
                    });
                }
            }
            tblcart.setModel(modelCart);
 
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal load cart: " + e.getMessage());
        }
    }
 
    // ================= HITUNG TOTAL CART =================
    private int hitungTotal() {
        int total = 0;
        for (int sub : cartSubtotal) {
            total += sub;
        }
        return total;
    }
 
    // ================= CLEAR CART =================
    private void clearCart() {
        cartId.clear();
        cartQty.clear();
        cartSubtotal.clear();
        loadCart();
    }
   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        list1 = new java.awt.List();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        label1 = new java.awt.Label();
        label2 = new java.awt.Label();
        label3 = new java.awt.Label();
        label4 = new java.awt.Label();
        label5 = new java.awt.Label();
        txtnama = new javax.swing.JTextField();
        txtcari = new javax.swing.JTextField();
        txtsubtotal = new javax.swing.JTextField();
        txtid = new javax.swing.JTextField();
        txtqty = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl = new javax.swing.JTable();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0));
        btnaddcart = new javax.swing.JButton();
        btncancel = new javax.swing.JButton();
        label6 = new java.awt.Label();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblcart = new javax.swing.JTable();
        btnbayar = new javax.swing.JButton();
        btncancelbayar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("FORM TRANSAKSI PENJUALAN");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(261, 261, 261))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(0, 204, 204));

        label1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        label1.setText("ID ITEM");

        label2.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        label2.setText("NAMA ITEM");

        label3.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        label3.setText("QTY");

        label4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        label4.setForeground(new java.awt.Color(255, 0, 51));
        label4.setText("SEARCH");

        label5.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        label5.setText("Sub Total");

        txtnama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnamaActionPerformed(evt);
            }
        });

        txtcari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcariActionPerformed(evt);
            }
        });

        txtsubtotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsubtotalActionPerformed(evt);
            }
        });

        txtid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtidActionPerformed(evt);
            }
        });

        txtqty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtqtyActionPerformed(evt);
            }
        });

        tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "KATEGORI", "ID ITEM", "NAMA ITEM", "JML STOK", "HARGA"
            }
        ));
        tbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl);

        btnaddcart.setText("ADD TO CART");
        btnaddcart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddcartActionPerformed(evt);
            }
        });

        btncancel.setForeground(new java.awt.Color(255, 0, 51));
        btncancel.setText("CANCEL");
        btncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelActionPerformed(evt);
            }
        });

        label6.setFont(new java.awt.Font("Dialog", 3, 24)); // NOI18N
        label6.setText("CART");

        tblcart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ITEM", "QUANTITY", "SUB TOTAL"
            }
        ));
        jScrollPane2.setViewportView(tblcart);

        btnbayar.setText("BAYAR");
        btnbayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbayarActionPerformed(evt);
            }
        });

        btncancelbayar.setForeground(new java.awt.Color(255, 0, 0));
        btncancelbayar.setText("CANCEL BAYAR");
        btncancelbayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelbayarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtqty, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtnama, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtcari, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                    .addComponent(txtsubtotal))
                .addGap(125, 125, 125))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(label6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 648, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btncancelbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(filler1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnaddcart, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btncancel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(20, 20, 20)
                                .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtnama, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(19, 19, 19)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtqty, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtcari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(43, 43, 43)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtsubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(96, 96, 96)
                                .addComponent(filler1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addComponent(btnaddcart, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(btncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(32, 32, 32))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24)))
                .addComponent(label6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btncancelbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnamaActionPerformed

    private void txtcariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcariActionPerformed

    private void txtsubtotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsubtotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsubtotalActionPerformed

    private void txtidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtidActionPerformed

    private void txtqtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtqtyActionPerformed
        hitungSubtotal();
    }//GEN-LAST:event_txtqtyActionPerformed

    private void btncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelActionPerformed
         clearForm();
        loadBarang();
    }//GEN-LAST:event_btncancelActionPerformed

    private void btnbayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbayarActionPerformed
        if (cartId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart masih kosong!");
            return;
        }
 
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Total: Rp " + hitungTotal() + "\nLanjutkan pembayaran?",
            "Konfirmasi Bayar",
            JOptionPane.YES_NO_OPTION
        );
 
        if (konfirmasi != JOptionPane.YES_OPTION) return;
 
        try {
            conn.setAutoCommit(false); // pakai transaksi DB agar aman
 
            // 1. Insert ke tabel transaksi
            String sqlTransaksi = "INSERT INTO transaksi(tanggal, username, total) VALUES(NOW(),?,?)";
            ps = conn.prepareStatement(sqlTransaksi, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, home.role);
            ps.setInt(2, hitungTotal());
            ps.executeUpdate();
 
            // 2. Ambil ID transaksi yang baru dibuat
            rs = ps.getGeneratedKeys();
            if (!rs.next()) {
                throw new SQLException("Gagal mendapatkan ID transaksi.");
            }
            int idTransaksi = rs.getInt(1);
 
            // 3. Insert detail transaksi & update stok
            for (int i = 0; i < cartId.size(); i++) {
                // Insert detail
                String sqlDetail =
    "INSERT INTO detail_transaksi(id_transaksi, id_item, jumlah, subtotal) " +
    "VALUES(?,?,?,?)";
                PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                psDetail.setInt(1, idTransaksi);
                psDetail.setInt(2, cartId.get(i));
                psDetail.setInt(3, cartQty.get(i));
                psDetail.setInt(4, cartSubtotal.get(i));
                psDetail.executeUpdate();
 
                // Update stok barang
                String sqlStok = "UPDATE stok SET jumlah = jumlah - ? WHERE id_item = ?";
                PreparedStatement psStok = conn.prepareStatement(sqlStok);
                psStok.setInt(1, cartQty.get(i));
                psStok.setInt(2, cartId.get(i));
                psStok.executeUpdate();
            }
 
            conn.commit(); // simpan semua perubahan
 
            JOptionPane.showMessageDialog(this,
                "Pembayaran berhasil!\nTotal: Rp " + hitungTotal());
 
            // Bersihkan cart & reload tabel
            clearCart();
            clearForm();
            loadBarang();
 
        } catch (SQLException e) {
            try {
                conn.rollback(); // batalkan jika ada error
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            JOptionPane.showMessageDialog(this, "Gagal bayar: " + e.getMessage());
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_btnbayarActionPerformed

    private void btnaddcartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddcartActionPerformed
            if (txtid.getText().isEmpty() || txtqty.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih item & isi qty terlebih dahulu!");
            return;
        }
 
        int qty;
        try {
            qty = Integer.parseInt(txtqty.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "QTY harus berupa angka!");
            return;
        }
 
        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "QTY harus lebih dari 0!");
            return;
        }
 
        if (qty > stok) {
            JOptionPane.showMessageDialog(this, "Stok tidak cukup! Stok tersedia: " + stok);
            return;
        }
 
        int id  = Integer.parseInt(txtid.getText());
        int sub = qty * harga;
 
        cartId.add(id);
        cartQty.add(qty);
        cartSubtotal.add(sub);
 
        loadCart();
        clearForm();
        // FIX 3: reload tabel setelah add to cart
        loadBarang();

    }//GEN-LAST:event_btnaddcartActionPerformed

    private void tblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMouseClicked
      int row = tbl.getSelectedRow();
 
        txtid.setText(tbl.getValueAt(row, 1).toString());
        txtnama.setText(tbl.getValueAt(row, 2).toString());
 
        stok  = Integer.parseInt(tbl.getValueAt(row, 3).toString());
        harga = Integer.parseInt(tbl.getValueAt(row, 4).toString());
 
        txtqty.setText("");
        txtsubtotal.setText("");
    }//GEN-LAST:event_tblMouseClicked

    private void btncancelbayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelbayarActionPerformed
      if (cartId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart sudah kosong.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin membatalkan semua item di cart?",
            "Cancel Bayar",
            JOptionPane.YES_NO_OPTION
        );
        if (konfirmasi == JOptionPane.YES_OPTION) {
            clearCart();
            clearForm();
        }
    }//GEN-LAST:event_btncancelbayarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(formtransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(formtransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(formtransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(formtransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                formtransaksi dialog = new formtransaksi(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnaddcart;
    private javax.swing.JButton btnbayar;
    private javax.swing.JButton btncancel;
    private javax.swing.JButton btncancelbayar;
    private javax.swing.Box.Filler filler1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private java.awt.Label label1;
    private java.awt.Label label2;
    private java.awt.Label label3;
    private java.awt.Label label4;
    private java.awt.Label label5;
    private java.awt.Label label6;
    private java.awt.List list1;
    private javax.swing.JTable tbl;
    private javax.swing.JTable tblcart;
    private javax.swing.JTextField txtcari;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtnama;
    private javax.swing.JTextField txtqty;
    private javax.swing.JTextField txtsubtotal;
    // End of variables declaration//GEN-END:variables
}
