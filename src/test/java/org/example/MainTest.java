package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test
    @DisplayName("Ngoài biên dưới – năm 0 bị từ chối")
    void testNamNhuan_NgoaiBienDuoi_0() {
        assertThrows(IllegalArgumentException.class, () -> Main.laNamNhuan(0));
    }

    @Test
    @DisplayName("Biên dưới – năm 1 không nhuận")
    void testNamNhuan_BienDuoi_1() {
        assertFalse(Main.laNamNhuan(1));
    }

    @Test
    @DisplayName("Cận biên dưới – năm 2 không nhuận")
    void testNamNhuan_CanBienDuoi_2() {
        assertFalse(Main.laNamNhuan(2));
    }

    @Test
    @DisplayName("Cận biên trên – năm 9998 không nhuận")
    void testNamNhuan_CanBienTren_9998() {
        assertFalse(Main.laNamNhuan(9998));
    }

    @Test
    @DisplayName("Biên trên – năm 9999 không nhuận")
    void testNamNhuan_BienTren_9999() {
        assertFalse(Main.laNamNhuan(9999));
    }

    @Test
    @DisplayName("Ngoài biên trên – năm 10000 bị từ chối")
    void testNamNhuan_NgoaiBienTren_10000() {
        assertThrows(IllegalArgumentException.class, () -> Main.laNamNhuan(10000));
    }

    @Test
    @DisplayName("Năm nhuận đầu tiên – năm 4 là năm nhuận")
    void testNamNhuan_NamNhuanDauTien_4() {
        assertTrue(Main.laNamNhuan(4));
    }

    @Test
    @DisplayName("Chia hết cho 100 nhưng không chia hết cho 400 – năm 1900 không nhuận")
    void testNamNhuan_ChiaHetCho100NhungKhongCho400_1900() {
        assertFalse(Main.laNamNhuan(1900));
    }

    @Test
    @DisplayName("Chia hết cho 400 – năm 2000 là năm nhuận")
    void testNamNhuan_ChiaHetCho400_2000() {
        assertTrue(Main.laNamNhuan(2000));
    }

    @Test
    @DisplayName("Không chia hết cho 4 – năm 2023 không nhuận")
    void testNamNhuan_KhongChiaHetCho4_2023() {
        assertFalse(Main.laNamNhuan(2023));
    }

    @Test
    @DisplayName("Chia hết cho 4 nhưng không chia hết cho 100 – năm 2024 là năm nhuận")
    void testNamNhuan_ChiaHetCho4NhungKhongCho100_2024() {
        assertTrue(Main.laNamNhuan(2024));
    }
}
