package util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class TinhTienDienTest {

    // Phân vùng tương đương + giá trị biên: (số kWh, đơn giá mong đợi)
    @ParameterizedTest(name = "{0} kWh -> {1}")
    @CsvSource({
            // vùng 0..50 (biên 0, 1, 49, 50)
            "0, 1800",
            "1, 1800",
            "25, 1800",
            "49, 1800",
            "50, 1800",
            // vùng 51..100 (biên 51, 52, 99, 100)
            "51, 2000",
            "52, 2000",
            "75, 2000",
            "99, 2000",
            "100, 2000",
            // vùng > 100 (biên 101, 102)
            "101, 2500",
            "102, 2500",
            "1000, 2500",
            "100000, 2500"
    })
    @DisplayName("Số kWh hợp lệ -> đúng đơn giá")
    void donGiaHopLe(int kwh, int expected) {
        assertEquals(expected, TinhTienDien.tinhDonGia(kwh));
    }

    // Vùng không hợp lệ: kWh < 0
    @ParameterizedTest(name = "{0} kWh -> exception")
    @CsvSource({"-1", "-2", "-50", "-1000"})
    @DisplayName("Số kWh âm -> IllegalArgumentException")
    void kwhAm(int kwh) {
        assertThrows(IllegalArgumentException.class, () -> TinhTienDien.tinhDonGia(kwh));
    }

    @Test
    @DisplayName("Biên Integer.MIN_VALUE -> exception")
    void kwhNhoNhat() {
        assertThrows(IllegalArgumentException.class, () -> TinhTienDien.tinhDonGia(Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("Biên Integer.MAX_VALUE -> 2500")
    void kwhLonNhat() {
        assertEquals(2500, TinhTienDien.tinhDonGia(Integer.MAX_VALUE));
    }
}
