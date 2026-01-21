/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec6_arry_mang;

import java.util.Scanner;

public class arry1 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("vui long nhap n ");
        int n = s.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = 2 * i;
            System.out.println(numbers[i]);

        }
    }
}
