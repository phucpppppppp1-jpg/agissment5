package lec6_ary_mang;

import java.util.Scanner;

public class BT1 {

    public static void nhap(int a[], int n) {
        Scanner s = new Scanner(System.in);
        for (int i = 0; i < n; i++) {
            System.out.println(" nhap phan tu thu " + i + " : ");
            a[i] = s.nextInt();

        }
    }

    public static void xuat(int a[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]);
        }
    }

    public static void dao(int a[], int n) {

        for (int i = 0; i < n / 2; i++) {
            int temp = a[i];
            a[i] = a[n - 1 - i];
            a[n - 1 - i] = temp;
        }

    }

    public static void chan(int a[], int n) {
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                System.out.println(a[i]);
            }
        }
    }

    public static int tongthanhphan(int a[], int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 3 == 0 && a[i] % 5 == 0) {
                sum += a[i];
            }
        }
        return sum;
    }
    
        
    public static void tangdan(int mang[], int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (mang[i] > mang[j]) {
                    int temp = mang[i];
                    mang[i] = mang[j];
                    mang[j] = temp;
                }
            }
        }
    }

    public static void giamdan(int mang[], int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (mang[i] < mang[j]) {
                    int temp = mang[i];
                    mang[i] = mang[j];
                    mang[j] = temp;
                }
            }
        }
    }


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[100];
        nhap(a, n);
        System.out.println("phan tu cua mang la : ");

        xuat(a, n);
        System.out.println();
        System.out.println("sau khi dao mang : ");
        dao(a, n);
        xuat(a, n);
        System.out.println();
        System.out.println(" so chan trong mang ");
        chan(a, n);
        System.out.println();
        System.out.println(" tong cac thanh phan chia het cho 3 va 5 "+tongthanhphan(a,n));
        System.out.println();
        System.out.println(" mang tang ");
                tangdan(a,n);
                xuat(a,n);
        System.out.println();
        System.out.println("mang giam");
        giamdan(a,n);
        xuat(a,n);
    }
}
