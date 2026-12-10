package com.example.demo8;

public class KiemTraDoTuoi {
    public boolean checkTuoi(int tuoi) {
        if (tuoi < 18 || tuoi > 60) {
            throw new IllegalArgumentException("Tuoi ko hop le");
        }
        return true;
    }
}
