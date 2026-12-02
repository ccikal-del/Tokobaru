package form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KelasKoneksi {

    private static Connection konDB = null;

    public static Connection koneksiDB() {
        try {
            if (konDB == null || konDB.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                String url = "jdbc:mysql://localhost:3306/toko_cikal";
                String user = "root";
                String pass = "";

                konDB = DriverManager.getConnection(url, user, pass);

                System.out.println("Koneksi berhasil!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL tidak ditemukan!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Koneksi database gagal!");
            e.printStackTrace();
        }

        return konDB;
    }
}