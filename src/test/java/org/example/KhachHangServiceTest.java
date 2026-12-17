package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KhachHangServiceTest {
    private KhachHangService service;

    @BeforeEach
    void setUp() {
        service = new KhachHangService();
    }

    @Test
    @DisplayName("Ngoài biên dưới (-1 điểm)")
    void testThem_NgoaiBienDuoi() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, -1, "Bạc"));
    }

    @Test
    @DisplayName("Biên dưới (0 điểm)")
    void testThem_BienDuoi() {
        KhachHang kh = new KhachHang("KH01", "Nguyễn An", 20, 0, "Bạc");
        service.them(kh);
        assertEquals(List.of(kh), service.getDanhSach());
    }

    @Test
    @DisplayName("Cận biên dưới (1 điểm)")
    void testThem_CanBienDuoi() {
        KhachHang kh = new KhachHang("KH01", "Nguyễn An", 20, 1, "Bạc");
        service.them(kh);
        assertEquals(List.of(kh), service.getDanhSach());
    }

    @Test
    @DisplayName("Cận biên trên (9999 điểm)")
    void testThem_CanBienTren() {
        KhachHang kh = new KhachHang("KH01", "Nguyễn An", 20, 9999, "Bạc");
        service.them(kh);
        assertEquals(List.of(kh), service.getDanhSach());
    }

    @Test
    @DisplayName("Biên trên (10000 điểm)")
    void testThem_BienTren() {
        KhachHang kh = new KhachHang("KH01", "Nguyễn An", 20, 10000, "Bạc");
        service.them(kh);
        assertEquals(List.of(kh), service.getDanhSach());
    }

    @Test
    @DisplayName("Ngoài biên trên (10001 điểm)")
    void testThem_NgoaiBienTren() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, 10001, "Bạc"));
    }

    @Test
    @DisplayName("Phân vùng hợp lệ (5000 điểm)")
    void testThem_PhanVungHopLe() {
        KhachHang kh = new KhachHang("KH01", "Nguyễn An", 20, 5000, "Bạc");
        service.them(kh);
        assertEquals(List.of(kh), service.getDanhSach());
    }

    @Test
    @DisplayName("Phân vùng điểm âm (-500 điểm)")
    void testThem_PhanVungAm() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, -500, "Bạc"));
    }

    @Test
    @DisplayName("Phân vùng vượt 10000 (15000 điểm)")
    void testThem_PhanVungVuotMuc() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, 15000, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi mã khách hàng là null")
    void testValidate_MaKHNull() {
        kiemTraTuChoi(new KhachHang(null, "Nguyễn An", 20, 500, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi mã khách hàng rỗng")
    void testValidate_MaKHTrong() {
        kiemTraTuChoi(new KhachHang("", "Nguyễn An", 20, 500, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi mã khách hàng chỉ chứa khoảng trắng")
    void testValidate_MaKHKhoangTrang() {
        kiemTraTuChoi(new KhachHang("   ", "Nguyễn An", 20, 500, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi họ tên là null")
    void testValidate_HoTenNull() {
        kiemTraTuChoi(new KhachHang("KH01", null, 20, 500, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi họ tên rỗng")
    void testValidate_HoTenTrong() {
        kiemTraTuChoi(new KhachHang("KH01", "", 20, 500, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi họ tên chỉ chứa khoảng trắng")
    void testValidate_HoTenKhoangTrang() {
        kiemTraTuChoi(new KhachHang("KH01", "   ", 20, 500, "Bạc"));
    }

    @Test
    @DisplayName("Từ chối khi hạng thành viên là null")
    void testValidate_HangThanhVienNull() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, 500, null));
    }

    @Test
    @DisplayName("Từ chối khi hạng thành viên rỗng")
    void testValidate_HangThanhVienTrong() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, 500, ""));
    }

    @Test
    @DisplayName("Từ chối khi hạng thành viên chỉ chứa khoảng trắng")
    void testValidate_HangThanhVienKhoangTrang() {
        kiemTraTuChoi(new KhachHang("KH01", "Nguyễn An", 20, 500, "   "));
    }

    @Test
    @DisplayName("Từ chối khách hàng null")
    void testValidate_KhachHangNull() {
        kiemTraTuChoi(null);
    }

    private void kiemTraTuChoi(KhachHang kh) {
        assertThrows(IllegalArgumentException.class, () -> service.them(kh));
        assertTrue(service.getDanhSach().isEmpty());
    }
}
