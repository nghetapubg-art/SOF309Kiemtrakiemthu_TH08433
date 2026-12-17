package org.example;

import java.util.ArrayList;
import java.util.List;

public class KhachHangService {
    private final List<KhachHang> danhSach = new ArrayList<>();

    public void them(KhachHang kh) {
        if (kh == null || trong(kh.maKH()) || trong(kh.hoTen()) || trong(kh.hangThanhVien())) {
            throw new IllegalArgumentException("Thông tin khách hàng không được để trống");
        }
        if (kh.diemTichLuy() < 0 || kh.diemTichLuy() > 10000) {
            throw new IllegalArgumentException("Điểm tích lũy phải từ 0 đến 10000");
        }
        danhSach.add(kh);
    }

    private boolean trong(String giaTri) {
        return giaTri == null || giaTri.isBlank();
    }

    public List<KhachHang> getDanhSach() {
        return List.copyOf(danhSach);
    }
}
