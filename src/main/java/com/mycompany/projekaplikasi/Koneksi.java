package penyatu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    private static Connection penghubung;

    public static Connection getKoneksi() {

        try {

            String url = "jdbc:mysql://localhost/aplikasinetbeans";
            String user = "root";
            String password = "";

            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

            penghubung = DriverManager.getConnection(url, user, password);

            System.out.println("Koneksi Berhasil");

        } catch (SQLException e) {

            System.out.println("Koneksi Gagal");
            System.out.println(e);

        }

        return penghubung;
    }
}