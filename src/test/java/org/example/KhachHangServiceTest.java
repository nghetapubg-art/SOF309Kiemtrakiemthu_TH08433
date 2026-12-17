package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KhachHangServiceTest {
    private final KhachHangService service = new KhachHangService();

    private KhachHang taoKhachHang(int diem) {
        return new KhachHang("KH01", "Nguyễn An", 20, diem, "Bạc");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 5000, 9999, 10000})
    void themDiemHopLe(int diem) {
        KhachHang kh = taoKhachHang(diem);
        service.them(kh);
        assertEquals(List.of(kh), service.getDanhSach());
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 10001})
    void tuChoiDiemNgoaiKhoang(int diem) {
        kiemTraTuChoi(taoKhachHang(diem));
    }

    @ParameterizedTest
    @CsvSource({
        ",An,Bạc", "'',An,Bạc", "'  ',An,Bạc",
        "KH01,,Bạc", "KH01,'',Bạc", "KH01,'  ',Bạc",
        "KH01,An,", "KH01,An,''", "KH01,An,'  '"
    })
    void tuChoiTruongTrong(String ma, String ten, String hang) {
        kiemTraTuChoi(new KhachHang(ma, ten, 20, 500, hang));
    }

    @Test
    void tuChoiKhachHangNull() {
        kiemTraTuChoi(null);
    }

    private void kiemTraTuChoi(KhachHang kh) {
        assertThrows(IllegalArgumentException.class, () -> service.them(kh));
        assertTrue(service.getDanhSach().isEmpty());
    }
}
