/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unpas.pp2_c_233040117.modul08.view;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author acer
 */
public class PersegiPanjangView extends JFrame {
    //komponen UI sebagai atribut
    private JTextField txtPanjang = new JTextField(10);
    private JTextField txtLebar = new JTextField(10);
    private JLabel lblHasilLuas = new JLabel("-");
    private JLabel lblHasilKeliling = new JLabel("-");
    private JButton btnHitung = new JButton("Hitung ");
    private JButton btnreset = new JButton("reset");
    
    public PersegiPanjangView() {
        //inisialisasi UI
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(350, 250);
        this.setLayout(new GridLayout(5, 2, 10, 10)); // Grid 4 baris
        this.setTitle("MVC Kalkulator");
        
        this.add(new JLabel("Panjang"));
        this.add(txtPanjang);
        this.add(new JLabel("Lebar"));
        this.add(txtLebar);
        this.add(new JLabel("Hasil Luas"));
        this.add(lblHasilLuas);
        this.add(new JLabel("Hasil Keliling")); 
        this.add(lblHasilKeliling);
        this.add(new JLabel("")); 
        this.add(btnHitung);
    }
    
    //mengambil nilai panjang daru textField
    public double getPanjang() {
        return Double.parseDouble(txtPanjang.getText());
    }
    
    //mengambil nilai lebar dari textfield
    public double getLebar() {
        return Double.parseDouble(txtLebar.getText());
    }
    
    //menampilkan hasil ke label
    public void setHasilLuas(double hasil) {
        lblHasilLuas.setText(String.valueOf(hasil));
    }
    
    public void setHasilKeliling(double hasil) {
        lblHasilKeliling.setText(String.valueOf(hasil));
    }
    
    //menampilkan pesan error (jika inpit bukan angka)
    public void tampilkanPesanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan);
    }
    
    //mendaftarkan listener untuk tombol (Controller yang akan memberikan aksinya)
    public void addHitungListener(ActionListener listener) {
        btnHitung.addActionListener(listener);
    }
    
}
