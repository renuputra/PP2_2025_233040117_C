/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unpas.pp2_c_233040117.modul08.controller;

import id.ac.unpas.pp2_c_233040117.modul08.model.PersegiPanjangModel;
import id.ac.unpas.pp2_c_233040117.modul08.view.PersegiPanjangView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author acer
 */
public class PersegiPanjangController {
    //model dan view sebagai atribut kelas
    private PersegiPanjangModel model;
    private PersegiPanjangView view;
    
    public PersegiPanjangController(PersegiPanjangModel model, PersegiPanjangView view) {
        this.model = model;
        this.view = view;
        
        //menghubungkan tombol di view dengan logic di conntroller
        this.view.addHitungListener(new HitungListener());
    }
    
    class HitungListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                // 1. ambil data dari view
                double p = view.getPanjang();
                double l = view.getLebar();
                
                // 2. kirim data ke model
                model.setPanjang(p);
                model.setLebar(l);
                
                // 3. jalankan logika bisnis di model
                model.hitungLuas();
                model.hitungKeliling();
                
                // 4. ambil hasil dari model dan tampilkan kembali di view
                double hasil = model.getLuas();
                view.setHasilLuas(hasil);
                
                //
                
                
            } catch (NumberFormatException ex) {
                //handle jika user memasukan huruf
                view.tampilkanPesanError("Masukan angka yang valid!");
            }
        }
    }
    
}
