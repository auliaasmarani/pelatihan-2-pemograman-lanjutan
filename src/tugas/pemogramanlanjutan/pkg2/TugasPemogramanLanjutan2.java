/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas.pemogramanlanjutan.pkg2;

/**
 *
 * @author USERR
 */
import java.util.Scanner;
public class TugasPemogramanLanjutan2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       String data[][] = {{"ABDUL", "085646668991", "Kediri"},{"KUSNO", "085646668992", "Trenggalek"},{"PONIRI", "085646668999", "Bojonegoro"}};
       //menampilkan judu tabel
       System.out.println("NAMA\t ALAMAT\t TELEPON");
       System.out.println("________________________________");
       //perulangan untuk membaca setiap baris pda array data
       for (int a = 0; a<data.length; a++){
           String nama = data[a][0];
           String alamat = data[a][2];
           String telepon = data[a][1];
           
           //menampilkan nama dan spasi
           System.out.print(nama);
           for (int i = nama.length(); i < 10; i++){
               System.out.print(" ");
           }
           //menampilkan alamat dan spasi
           System.out.print(alamat);
           for (int i = alamat.length(); i < 15; i++){
               System.out.print(" ");
           }
           System.out.println(telepon);
       }
    }
    
}
