/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Dosen {
    private int id;
    private String nama;
    private String nidn;
    public Dosen(){}
    public Dosen(String nama, String nidn){
        this.nama = nama;
        this.nidn = nidn;
    }
    public Dosen(int id, String nama, String nidn){
        this.id = id;
        this.nama = nama;
        this.nidn = nidn;
    }
    public int getid(){return id;}
    public void setid(int id){this.id =id;}
    public String getnama(){return nama;}
    public void setnama(String nama){this.nama = nama;}
    public String getnidn(){return nidn;}
    public void setnidn(String nidn){this.nidn = nidn;}
}
