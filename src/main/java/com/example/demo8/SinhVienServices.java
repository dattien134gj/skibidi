package com.example.demo8;

import java.util.ArrayList;
import java.util.List;

public class SinhVienServices {
    private List<SinhVien> sinhVienList = new ArrayList<>();
    public void themSV(SinhVien sv){
        if(sv == null){
            throw new IllegalArgumentException("Loi");
        } else if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty()||
                sv.getTenSV()== null || sv.getTenSV().trim().isEmpty()||
                sv.getchuyenNganh()== null || sv.getchuyenNganh().trim().isEmpty()
        ) {
    throw  new IllegalArgumentException("ko dc de trong truong");
        }
        if( sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10 ){
    throw new IllegalArgumentException("trong trung binh");
        }
        sinhVienList.add(sv);

    }
    public boolean suaSV(SinhVien svMoi){
    if(svMoi == null){
        throw  new IllegalArgumentException("ko dc de trong truong");
    }
        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()||
                svMoi.getTenSV()==null || svMoi.getTenSV().trim().isEmpty() ||
                svMoi.getchuyenNganh()==null || svMoi.getchuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Sinh vien ko duoc de trong");

        }
        if (svMoi.getDiemTrungBinh() <0.0f || svMoi.getDiemTrungBinh() > 10.0f){
            throw new IllegalArgumentException("diem phai tu 1 - 10");
        }
    for (SinhVien sv : sinhVienList){
if (sv.getMaSV().equals(svMoi.getMaSV())){
    sv.setTenSV(svMoi.getTenSV());
    sv.setchuyenNganh(svMoi.getchuyenNganh());
    sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
    sv.setKyHoc(svMoi.getKyHoc());
    sv.setTuoi(svMoi.getTuoi());
    return true;
}
    }
    throw  new IllegalArgumentException("Sinh vien trong");
    }

}
