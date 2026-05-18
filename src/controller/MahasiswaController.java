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
import model.MahasiswaInterface;
import view.MahasiswaView;
/**
 *
 * @author Lab Informatika
 */
public class MahasiswaController implements MahasiswaInterface{
    MahasiswaView view;
    Connection conn = koneksi.getConnection();
    DefaultTableModel model;
    public MahasiswaController(MahasiswaView view){
        this.view = view;
    }
    public void loadTable(){
        model = new DefaultTableModel();
        model.addColumn("Id");
        model.addColumn("Nama");
        model.addColumn("NIM");
        model.addColumn("Angkatan");
        try {
            String sql = "SELECT * FROM mahasiswa";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nim"),
                    rs.getString("angkatan")
                });
            }
            view.getTableMahasiswa().setModel(model);
        } catch (Exception e) {
            System.out.println("EROR LOAD TABLE:" + e.getMessage());
        }
    }
    @Override
    public void insert(){
        try {
            String nama = view.getTxtnama().getText();
            String nim = view.getCbnim().getSelectedItem().toString();
            String angkatan = view.getTxtangkatan().getText();
            if (nama.isEmpty()|| nim.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nama dan NIM tidak boleh kosong");
                return;
            }
            String sql = "INSERT INTO mahasiswa (nama, nim, angkatan) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, nim);
            ps.setString(3, angkatan);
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
            int baris = view.getTableMahasiswa().getSelectedRow();
            if (baris == -1) {
                JOptionPane.showMessageDialog(null, "Pilih data yang ingin di edit terlebih dahulu!");
                return;
            }
            int id = Integer.parseInt(view.getTableMahasiswa().getValueAt(baris,0).toString());
            String sql = "UPDATE mahasiswa SET nama=?, nim=?, angkatan=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, view.getTxtnama().getText());
            ps.setString(2, view.getCbnim().getSelectedItem().toString());
            ps.setString(3, view.getTxtangkatan().getText());
           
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
            int baris = view.getTableMahasiswa().getSelectedRow();
            if (baris == -1) {
                JOptionPane.showMessageDialog(null, "Pilih data yang ingin di hapus terlebih dahulu!");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(null, "Yakin Menghapus Data Ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                int id = Integer.parseInt(view.getTablMahasiswa().getValueAt(baris,0).toString());
                String sql = "DELETE FROM mahasiswa WHERE id=?";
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
        model.addColumn("NIM");
        model.addColumn("Angkatan");
        try {
            String keyword = view.getTxtCari().getText();
            String sql = "SELECT * FROM mahasiswa WHERE nama LIKE? OR nim LIKE?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nim"),
                    rs.getString("angkatan")
                });
            }
            view.getTableMahasiswa().setModel(model);
        } catch (Exception e) {
            System.out.println("EROR SEARCH:" + e.getMessage());
        }
    }
    
    public void reset(){
        view.getTxtnama().setText("");
        view.getTxtangkatan().setText("");
        view.getTxtCari().setText("");
        view.getCbnim().setSelectedInndex(0);
    }
    
    public void isiField(int baris){
        view.getTxtnama().setText(view.getTableMahasiswa().getValueAt(baris,1).toString());
        view.getCbnim().setSelectedItem(view.getTableMahasiswa().getValueAt(baris,2).toString());
        view.getTxtangkatan().setText(view.getTableMahasiswa().getValueAt(baris,3).toString());
    }
}

