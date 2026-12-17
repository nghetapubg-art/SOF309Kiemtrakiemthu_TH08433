package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @ParameterizedTest
    @CsvSource({"1,false", "4,true", "1900,false", "2000,true",
                "2023,false", "2024,true", "9999,false"})
    void kiemTraNamTrongKhoang(int nam, boolean mongDoi) {
        assertEquals(mongDoi, Main.laNamNhuan(nam));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 10000})
    void tuChoiNamNgoaiKhoang(int nam) {
        assertThrows(IllegalArgumentException.class, () -> Main.laNamNhuan(nam));
    }
}
