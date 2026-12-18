package cpusimulasyon;

public class Islem {

    String ad;
    int varisZamani;
    int calismaSuresi;
    int kalanSure;
    int beklemeSuresi;
    int bitisZamani;
    int donusSuresi;

    public Islem(String ad, int varisZamani, int calismaSuresi) {
        this.ad = ad;
        this.varisZamani = varisZamani;
        this.calismaSuresi = calismaSuresi;
        this.kalanSure = calismaSuresi;
        this.beklemeSuresi = 0;
        this.bitisZamani = 0;
        this.donusSuresi = 0;
    }
}