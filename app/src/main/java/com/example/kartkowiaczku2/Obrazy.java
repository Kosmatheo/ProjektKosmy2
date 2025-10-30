package com.example.kartkowiaczku2;

public class Obrazy {
    private String podpowiedz;
    private int obraz;
    private boolean czyZnikniete;

    public Obrazy(String podpowiedz, int obraz, boolean czyZnikniete) {
        this.podpowiedz = podpowiedz;
        this.obraz = obraz;
        this.czyZnikniete = czyZnikniete;
    }

    public String getPodpowiedz() {
        return podpowiedz;
    }

    public void setPodpowiedz(String podpowiedz) {
        this.podpowiedz = podpowiedz;
    }

    public int getObraz() {
        return obraz;
    }

    public void setObraz(int obraz) {
        this.obraz = obraz;
    }

    public boolean isCzyZnikniete() {
        return czyZnikniete;
    }

    public void setCzyZnikniete(boolean czyZnikniete) {
        this.czyZnikniete = czyZnikniete;
    }
}
