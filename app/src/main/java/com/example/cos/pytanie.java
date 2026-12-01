package com.example.cos;

public class pytanie {
    private String trescPytania;
    private String[] odpowiedzi;
    private int poprawna;
    private boolean czyPoprawnieOdpowiedziano;

    public String getTrescPytania() {
        return trescPytania;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public int getPoprawna() {
        return poprawna;
    }

    public boolean isCzyPoprawnieOdpowiedziano() {
        return czyPoprawnieOdpowiedziano;
    }

    public pytanie(String trescPytania,
                   String odpA, String odpB, String odpC, String odpD,
                   int poprawna) {
        this.trescPytania = trescPytania;
        odpowiedzi = new String[]{
          odpA,
          odpB,
          odpC,
          odpD
        };
        this.poprawna = poprawna;
        czyPoprawnieOdpowiedziano = false;


    }
}
