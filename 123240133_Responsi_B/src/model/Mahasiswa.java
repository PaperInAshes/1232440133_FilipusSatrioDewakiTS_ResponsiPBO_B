/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Mahasiswa {
    private int id;
    private String nama;
    private String nim;
    private String angkatan;
    public Mahasiswa(){}
    public Mahasiswa(String nama, String nim, String angkatan){
        this.nama = nama;
        this.nim = nim;
        this.angkatan = angkatan;
    }
    public Mahasiswa(int id, String nama, String nim, String angkatan){
        this.id = id;
        this.nama = nama;
        this.nim = nim;
        this.angkatan = angkatan;
    }
    public int getid(){return id;}
    public void setid(int id){this.id =id;}
    public String getnama(){return nama;}
    public void setnama(String nama){this.nama = nama;}
    public String getnim(){return nim;}
    public void setnim(String nim){this.nim = nim;}
    public String getangkatan(){return angkatan;}
    public void setangkatan(String angkatan){this.angkatan = angkatan;}
}
