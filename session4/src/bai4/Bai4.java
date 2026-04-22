package bai4;

import java.util.Scanner;

public class Bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("nhap so phan tu cua mang");
        int n = scanner.nextInt();
        if (n == 0){
            System.out.println("mang khong co phan tu");
            return;
        }
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("nhap phan tu thu "+(i+1)+" ");
            a[i] = scanner.nextInt();
        }
        for (int i = 0; i < n-1; i++) {
            if (a[i] %2==0) continue;
            for (int j = i+1; j < n; j++) {
                if (a[j] % 2== 0){
                    int tmp = a[j];
                    a[j] = a[i];
                    a[i] = tmp;
                    break;
                }
            }
        }
        System.out.println("manng sau khi sap xep la:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]+"\t");
        }
    }
}
