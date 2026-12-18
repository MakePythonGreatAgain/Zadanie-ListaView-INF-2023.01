package com.example.myapplication;

import java.util.ArrayList;

public class Notatka {
    String Notatka;
    String Temat;


    @Override
    public String toString() {
        return "Temat: " +
                Temat + '\n' +
                "Notatka: " + Notatka
                ;
    }

    public Notatka(String notatka, String temat) {
        Notatka = notatka;
        Temat = temat;
    }

    public String getNotatka() {
        return Notatka;
    }

    public void setNotatka(String notatka) {
        Notatka = notatka;
    }

    public String getTemat() {
        return Temat;
    }

    public void setTemat(String temat) {
        Temat = temat;
    }
}
