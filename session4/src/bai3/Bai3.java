package bai3;

import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("nhap so phan tu cua mang:");
        int n = scanner.nextInt();
        int[] a = new  int[n];
        System.out.println("nhap gia tri cho mang:");
        for (int i = 0; i < n; i++) {
            System.out.println("nhap phan tu thu:"+(i+1));
            a[i] = scanner.nextInt();
        }

        for (int i = 0; i < n; i++) {

            int maxI = i;
            for (int j = i+1; j < n; j++) {
                if (a[maxI] < a[j]) maxI = j;
            }

            int tmp = a[maxI];
            a[maxI] = a[i];
            a[i] = tmp;

        }

        System.out.println("mang sau khi sap xep:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]+"\t");
        }
        System.out.println();
        System.out.println("nhap so can tim:");
        int x = scanner.nextInt();
        boolean check = false;
        for (int i = 0; i < n; i++) {

            if (a[i] == x){
                System.out.print(i+"\t");
                check = true;
            }

        }
        if (!check) System.out.println("so can tim khong ton tai");
        System.out.println();
        int low = 0;
        int hight = n-1;
        int cnt = 0;

        while (low<=hight){
            int mid = (hight+low)/2;
            if (a[mid] == x){
                while (mid>=0&&a[mid] == x){
                    --mid;
                    ++cnt;
                }
                if (cnt == 1) ++mid;
                while (mid<=n-1&&a[mid] == x){
                    System.out.print(mid+"\t");
                    ++mid;
                }
                break;
            }
            else {
                if (a[mid] > x){
                    low = mid+1;
                }else {
                    hight = mid-1;
                }
            }
        }
        if (cnt == 0) System.out.println("so can tim khong ton tai");
    }
}
