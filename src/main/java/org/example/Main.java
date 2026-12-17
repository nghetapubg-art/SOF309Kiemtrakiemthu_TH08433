package org.example;

public class Main {
    public static boolean laNamNhuan(int nam) {
        if (nam < 1 || nam > 9999) {
            throw new IllegalArgumentException("Năm phải từ 1 đến 9999");
        }
        return nam % 400 == 0 || (nam % 4 == 0 && nam % 100 != 0);
    }

    public static void main(String[] args) {
        System.out.println("2024 là năm nhuận: " + laNamNhuan(2024));
    }
}
