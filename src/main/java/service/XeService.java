package service;

import model.Xe;

import java.util.ArrayList;
import java.util.List;

public class XeService {

    public static final float GIA_MIN = 100;    // triệu
    public static final float GIA_MAX = 5000;   // triệu

    private final List<Xe> danhSach = new ArrayList<>();

    public void them(Xe xe) {
        if (xe == null) {
            throw new IllegalArgumentException("Xe không được null");
        }
        validateGiaBan(xe.getGiaBan());
        danhSach.add(xe);
    }

    public Xe timTheoMa(String maXe) {
        for (Xe xe : danhSach) {
            if (xe.getMaXe() != null && xe.getMaXe().equals(maXe)) {
                return xe;
            }
        }
        return null;
    }

    /** Validate: giá bán phải trong khoảng [100, 5000] triệu. */
    public void validateGiaBan(float giaBan) {
        if (giaBan < GIA_MIN || giaBan > GIA_MAX) {
            throw new IllegalArgumentException("Giá bán phải từ 100 đến 5000 triệu");
        }
    }

    /**
     * Sửa 1 đối tượng xe theo mã xe.
     * - xeMoi null hoặc giá bán ngoài [100, 5000] -> IllegalArgumentException
     * - Mã xe không tồn tại -> IllegalArgumentException
     * Trả về true nếu sửa thành công.
     */
    public boolean sua(String maXe, Xe xeMoi) {
        if (xeMoi == null) {
            throw new IllegalArgumentException("Xe mới không được null");
        }
        Xe cu = timTheoMa(maXe);
        if (cu == null) {
            throw new IllegalArgumentException("Mã xe không tồn tại: " + maXe);
        }
        validateGiaBan(xeMoi.getGiaBan());
        cu.setTenXe(xeMoi.getTenXe());
        cu.setHangXe(xeMoi.getHangXe());
        cu.setNamSanXuat(xeMoi.getNamSanXuat());
        cu.setGiaBan(xeMoi.getGiaBan());
        return true;
    }
}
