/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec6_arry_mang;

import java.util.Scanner;
import java.util.Arrays;

public class arraywithfor {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        double[] numbers = new double[7];

        System.out.print("Nhap so ngay (toi da 7): ");
        int n = s.nextInt();

        double tong = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap nhiet do ngay " + (i + 1) + ": ");
            numbers[i] = s.nextDouble();
            tong += numbers[i];
        }

        double trungBinh = tong / n;

        System.out.println("Nhiet do cac ngay da nhap:");
        for (int i = 0; i < n; i++) {
            System.out.println("Ngay " + (i + 1) + ": " + numbers[i]);
        }

        System.out.println("Nhiet do trung binh: " + trungBinh);

        // Đếm số ngày trên nhiệt độ trung bình
        int dem = 0;
        for (int i = 0; i < n; i++) {
            if (numbers[i] > trungBinh) {
                dem++;
            }
        }
        System.out.println("Co " + dem + " ngay tren nhiet do trung binh");

        
        Arrays.sort(numbers);

        System.out.println("Hai ngay lanh nhat: " + numbers[0] + ", " + numbers[1]);
        System.out.println("Hai ngay nong nhat: " + numbers[n - 1] + ", " + numbers[n - 2]);
    }
}
