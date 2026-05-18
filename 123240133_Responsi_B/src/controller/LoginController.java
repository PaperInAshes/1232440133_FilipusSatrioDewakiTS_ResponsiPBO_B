/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import Connection.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import view.LoginView;
import view.MenuView;
/**
 *
 * @author Lab Informatika
 */
public class LoginController {
    LoginView view;
    Connection conn = koneksi.getConnection();
    public LoginController(LoginView view){
        this.view = view;
    }
    
    public void Login(){
        try {
            String username = view.getTxtusrname().getText();
            String password = new String(view.getTxtpassword().getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Gaboleh kosong Boy");
                return;
            }
            String sql = "SELECT * FROM user WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString1, username);
            ps.setString(2, view.getCbnidn().getSelectedItem().toString());
        } catch (Exception e) {
        }
    }
}
