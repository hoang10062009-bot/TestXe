package service;

import model.Xe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class XeServiceTest {

    private XeService service;

    @BeforeEach
    void setUp() {
        service = new XeService();
        service.them(new Xe("XE001", "Vios", "Toyota", 2020, 500f));
    }

    private Xe xeMoi(float giaBan) {
        return new Xe("XE001", "Camry", "Toyota", 2023, giaBan);
    }

    // ---------- Phần 2: Sửa xe, kỹ thuật biên / phân vùng tương đương cho giaBan [100, 5000] ----------

    @ParameterizedTest(name = "Sửa giá {0} -> hợp lệ")
    @CsvSource({"100", "101", "2500", "4999", "5000"})
    @DisplayName("Giá bán hợp lệ -> sửa thành công")
    void suaGiaHopLe(float gia) {
        assertTrue(service.sua("XE001", xeMoi(gia)));
        Xe xe = service.timTheoMa("XE001");
        assertEquals(gia, xe.getGiaBan());
        assertEquals("Camry", xe.getTenXe());
        assertEquals(2023, xe.getNamSanXuat());
    }

    @ParameterizedTest(name = "Sửa giá {0} -> không hợp lệ")
    @CsvSource({"-1", "0", "99", "99.9", "5000.1", "5001", "10000"})
    @DisplayName("Giá bán ngoài [100, 5000] -> exception, dữ liệu không đổi")
    void suaGiaKhongHopLe(float gia) {
        assertThrows(IllegalArgumentException.class, () -> service.sua("XE001", xeMoi(gia)));
        assertEquals(500f, service.timTheoMa("XE001").getGiaBan());
        assertEquals("Vios", service.timTheoMa("XE001").getTenXe());
    }

    @Test
    @DisplayName("Sửa với đối tượng null -> exception")
    void suaNull() {
        assertThrows(IllegalArgumentException.class, () -> service.sua("XE001", null));
    }

    // ---------- Validate: kiểm tra mã xe tồn tại khi sửa ----------

    @Test
    @DisplayName("Sửa xe có mã không tồn tại -> exception")
    void suaMaKhongTonTai() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.sua("XE999", xeMoi(800f)));
        assertTrue(ex.getMessage().contains("XE999"));
    }

    @Test
    @DisplayName("Sửa mã null -> exception")
    void suaMaNull() {
        assertThrows(IllegalArgumentException.class, () -> service.sua(null, xeMoi(800f)));
    }

    @Test
    @DisplayName("Mã tồn tại -> sửa thành công")
    void suaMaTonTai() {
        assertDoesNotThrow(() -> service.sua("XE001", xeMoi(800f)));
        assertEquals(800f, service.timTheoMa("XE001").getGiaBan());
    }
}
