package bai2;

import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("nhap so hang :");
        int hang = scanner.nextInt();
        System.out.println("nhap so cot :");
        int cot = scanner.nextInt();
        int a[][] = new int[hang][cot];
        System.out.println("nhap cac phan tu cua mang");
        for (int i = 0; i < hang; i++) {
            for (int j = 0; j < cot; j++) {
                System.out.printf("phan tu [%d][%d]",i,j);
                a[i][j] = scanner.nextInt();
            }
        }
        int tongChan = 0;
        int tongLe = 0;
        for (int i = 0; i < hang; i++) {
            for (int j = 0; j < cot; j++) {
                if (a[i][j] % 2 == 0) tongChan+=a[i][j];
                else tongLe += a[i][j];
            }
        }
        System.out.println("tong le la:"+tongLe);
        System.out.println("tong chan la:"+tongChan);
    }
}
