/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unpas.pp2_c_233040117.modul09;

import javax.swing.*;
import java.awt.*;
import java.io.*;

/**
 *
 * @author acer
 */
public class AplikasiFileIO extends JFrame{
    
    //komponen UI
    private JTextArea textArea;
    private JButton btnOpenText, btnSaveText;
    private JButton btnSaveBinary, btnLoadBinary;
    private JFileChooser fileChooser;
    
    
public AplikasiFileIO() {
    super("Tutorial file IO & exception handling");
    setSize(600, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    
    //inisialisasi komponen
    textArea = new JTextArea();
    textArea.setFont(new Font("Monospaced", Font.PLAIN,14));
    fileChooser = new JFileChooser();
    
    //panel tombol
    JPanel buttonPanel = new JPanel();
    btnOpenText = new JButton("buka text");
    btnSaveText = new JButton("simpan text");
    btnSaveBinary = new JButton("simpan config (binary)");
    btnLoadBinary = new JButton("muat config (binary)");
    
    buttonPanel.add(btnOpenText);
    buttonPanel.add(btnSaveText);
    buttonPanel.add(btnSaveBinary);
    buttonPanel.add(btnLoadBinary);
    
    //layout
    add(new JScrollPane(textArea), BorderLayout.CENTER);
    add(buttonPanel, BorderLayout.SOUTH);
    
    // ---event handling---
    
    // 1. membaca file text (text stream)
    btnOpenText.addActionListener(e -> bukaFileTeks());
    
    // 2. menulis file text (text stream)
    btnSaveText.addActionListener(e -> simpanFileTeks());
    
    // 3. menulis file binary (binary stream)
    btnSaveBinary.addActionListener(e -> simpanConfigBinary());
    
    // 4. membaca file binary (byte stream)
    btnLoadBinary.addActionListener(e -> muatConfigBinary());
}

private void bukaFileTeks() {
    if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
        File file = fileChooser.getSelectedFile();
        BufferedReader reader = null; //deklarasi di luar try agar bisa diakses di finally
        
        try {
            //membuka stream
            reader = new BufferedReader(new FileReader(file));
            textArea.setText(""); // kosongkan area
            
            String line;
            // baca baris demi baris
            while ((line = reader.readLine()) != null) {
                textArea.append(line + "\n");
            }
            
            JOptionPane.showMessageDialog(this, "File berhasil dimuat!");
            
        } catch (FileNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "file tidak ditemukan: " + ex.getMessage());
        } catch (IOException ex) {
            JOptionPane.showConfirmDialog(this, "gagal membaca file: " + ex.getMessage());
        } finally {
            //blok finally: selalu dijalankan untuk menutup resource
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }

}
}

private void simpanFileTeks() {
    if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
        File file = fileChooser.getSelectedFile();
        
        //try-with-resources otomatis menutup stream tanpa blok finally manual
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "file berhasil disimpan");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "gagal menyimpan file: " + ex.getMessage());
        }
    }
}

public void simpanConfigBinary () {
    try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("config.bin"))) {
        //kita simpan ukuran font saat ini (integer)
        int fontSize = textArea.getFont().getSize();
        dos.writeInt(fontSize);
        
        JOptionPane.showMessageDialog(this, "ukuran font (" + fontSize + ") disimpan ke config.bin");
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "gagal menyimpan binary: " + ex.getMessage());
    }
}

private void muatConfigBinary() {
    try (DataInputStream dis = new DataInputStream(new FileInputStream("config.bin"))) {
        //membaca data integer mentah
        int fontSize = dis.readInt();
        
        //terapkan ke aplikasi
       textArea.setFont(new Font("Monospaced", Font.PLAIN, fontSize));
       JOptionPane.showMessageDialog(this, "font diubah menjadi ukuran: " + fontSize);
    } catch (FileNotFoundException ex) {
        JOptionPane.showMessageDialog(this, "file config.bin belum !");
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this, "gagal membaca binary: " + ex.getMessage());
    }
}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        new AplikasiFileIO().setVisible(true);
    });
}
    
}
