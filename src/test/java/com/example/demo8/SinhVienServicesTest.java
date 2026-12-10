package com.example.demo8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServicesTest {
private SinhVienServices sinhVien;
@BeforeEach
    public void setup(){
    sinhVien = new SinhVienServices();
    sinhVien.themSV(new SinhVien("123","Dat",18,9.0f,3,"SOFRWARE"));

}
@Test
    public void suaHS_HL(){
    SinhVien Moi = new SinhVien("123","Dat",18,9.0f,4,"SOFRWARE");
}
@Test
    public void suaHS_bien_0(){
    SinhVien Moi = new SinhVien("123","Dat",18,0,4,"SOFRWARE");
}
@Test
    public void suaHS_bien_1(){
    SinhVien Moi = new SinhVien("123","Dat",18,1,4,"SOFRWARE");
}
@Test
    public void suaHS_bien_9(){
    SinhVien Moi = new SinhVien("123","Dat",18,9,4,"SOFRWARE");
}
@Test
    public void suaHS_bien_10(){
    SinhVien Moi = new SinhVien("123","Dat",18,10,4,"SOFRWARE");
}
@Test
    public void suaHSKHL_ma_trong(){
    SinhVien Moi = new SinhVien("","Dat",18,10,4,"SOFRWARE");
    assertThrows(IllegalArgumentException.class, () -> sinhVien.suaSV(Moi));
}
@Test
    public void suaHSKHL_tenSV_trong(){
    SinhVien Moi = new SinhVien("123","",18,10,4,"SOFRWARE");
    assertThrows(IllegalArgumentException.class, () -> sinhVien.suaSV(Moi));
}

@Test
    public void suaHSKHL_chuyenNganh(){
    SinhVien Moi = new SinhVien("123","Dat",18,10,4,"");
    assertThrows(IllegalArgumentException.class, () -> sinhVien.suaSV(Moi));
}
}