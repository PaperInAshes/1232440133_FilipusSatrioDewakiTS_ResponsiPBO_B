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
import javax.swing.table.DefaultTableModel;
import model.DosenInterface;
import view.DosenView;
/**
 *
 * @author Lab Informatika
 */
public class DosenController implements DosenInterface{
    DosenView view;
    Connection conn = koneksi.getConnection();
    DefaultTableModel model;
    public DosenController(DosenView view){
        this.view = view;
    }
    public void loadTable(){
        model = new DefaultTableModel();
        model.addColumn("Id");
        model.addColumn("Nama");
        model.addColumn("NIDN");
        try {
            String sql = "SELECT * FROM dosen";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nidn"),
                });
            }
            view.getTableDosen().setModel(model);
        } catch (Exception e) {
            System.out.println("EROR LOAD TABLE:" + e.getMessage());
        }
    }
    @Override
    public void insert(){
        try {
            String nama = view.getTxtnama().getText();
            String nidn = view.getCbnidn().getSelectedItem().toString();
            if (nama.isEmpty()|| nidn.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama dan NIDN tidak boleh kosong");
                return;
            }
            String sql = "INSERT INTO dosen (nama, nidn) VALUES (?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, nidn);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
            reset();
            loadTable();
        } catch (Exception e) {
            System.out.println("EROR INSERT:" + e.getMessage());
        }
    }
    @Override
    public void update(){
        try {
            int baris = view.getTableDosen().getSelectedRow();
            if (baris == -1) {
                JOptionPane.showMessageDialog(null, "Pilih data yang ingin di edit terlebih dahulu!");
                return;
            }
            int id = Integer.parseInt(view.getTableDosen().getValueAt(baris,0).toString());
            String sql = "UPDATE dosen SET nama=?, nidn=?, WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, view.getTxtnama().getText());
            ps.setString(2, view.getCbnidn().getSelectedItem().toString());
           
            ps.setInt(4, id);
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Data Berhasil di Update");
            reset();
            loadTable();
        } catch (Exception e) {
            System.out.println("EROR UPDATE:" + e.getMessage());
        }
    }
    @Override
    public void delete(){
        try {
            int baris = view.getTableDosen().getSelectedRow();
            if (baris == -1) {
                JOptionPane.showMessageDialog(null, "Pilih data yang ingin di hapus terlebih dahulu!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(null, "Yakin Menghapus Data Ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int id = Integer.parseInt(view.getTablDosen().getValueAt(baris,0).toString());
                String sql = "DELETE FROM dosen WHERE id=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, id);
                ps.executeUpdate();
                
                JOptionPane.showMessageDialog(null, "Data Berhasil di Hapus");
                reset();
                loadTable();
            }
        } catch (Exception e) {
            System.out.println("EROR UPDATE:" + e.getMessage());
        }
    }
    @Override
    public void search(){
        model = new DefaultTableModel();
        model.addColumn("Id");
        model.addColumn("Nama");
        model.addColumn("NIDN");
        try {
            String keyword = view.getTxtCari().getText();
            String sql = "SELECT * FROM dosen WHERE nama LIKE? OR nidn LIKE?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nidn"),
                });
            }
            view.getTableDosen().setModel(model);
        } catch (Exception e) {
            System.out.println("EROR SEARCH:" + e.getMessage());
        }
    }
    
    public void reset(){
        view.getTxtnama().setText("");
        view.getTxtCari().setText("");
        view.getCbnidn().setSelectedInndex(0);
    }
    
    public void isiField(int baris){
        view.getTxtnama().setText(view.getTableDosen().getValueAt(baris,1).toString());
        view.getCbnidn().setSelectedItem(view.getTableDosen().getValueAt(baris,2).toString());
    }
}

