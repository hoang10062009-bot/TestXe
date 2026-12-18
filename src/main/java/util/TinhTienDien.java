package util;

public class TinhTienDien {

    /**
     * Xác định đơn giá điện theo số kWh tiêu thụ (số nguyên):
     *  0 <= kWh <= 50   -> 1800
     *  51 <= kWh <= 100 -> 2000
     *  kWh > 100        -> 2500
     *  kWh < 0          -> IllegalArgumentException
     */
    public static int tinhDonGia(int soKwh) {
        if (soKwh < 0) {
            throw new IllegalArgumentException("Số kWh không được âm");
        }
        if (soKwh <= 50) {
            return 1800;
        }
        if (soKwh <= 100) {
            return 2000;
        }
        return 2500;
    }
}
