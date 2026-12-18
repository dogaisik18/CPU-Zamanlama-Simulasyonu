package cpusimulasyon;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;

public class Zamanlayıcı {

   
    public static void sifirla(ArrayList<Islem> islemler) {
        for (Islem i : islemler) {
            i.kalanSure = i.calismaSuresi;
            i.beklemeSuresi = 0;
            i.bitisZamani = 0;
            i.donusSuresi = 0;
        }
    }


    public static void fcfs(ArrayList<Islem> islemler) {

        sifirla(islemler);

        islemler.sort(
            Comparator.comparingInt(i -> i.varisZamani)
        );

        int zaman = 0;

        for (Islem i : islemler) {

            zaman = Math.max(zaman, i.varisZamani);

            i.beklemeSuresi = zaman - i.varisZamani;

            zaman += i.calismaSuresi;

            i.bitisZamani = zaman;
            i.donusSuresi = zaman - i.varisZamani;
            i.kalanSure = 0;
        }
    }

   
    public static void sjf(ArrayList<Islem> islemler) {

        sifirla(islemler);

        int zaman = 0;
        int tamamlanan = 0;

        while (tamamlanan < islemler.size()) {

            Islem secilen = null;

            for (Islem i : islemler) {

                if (i.varisZamani <= zaman && i.kalanSure > 0) {

                    if (secilen == null ||
                        i.calismaSuresi < secilen.calismaSuresi) {

                        secilen = i;
                    }
                }
            }

            if (secilen == null) {
                zaman++;
                continue;
            }

            secilen.beklemeSuresi =
                zaman - secilen.varisZamani;

            zaman += secilen.calismaSuresi;

            secilen.bitisZamani = zaman;
            secilen.donusSuresi =
                zaman - secilen.varisZamani;

            secilen.kalanSure = 0;

            tamamlanan++;
        }
    }


    public static void roundRobin(
            ArrayList<Islem> islemler, int quantum) {

        if (quantum <= 0) {
            throw new IllegalArgumentException(
                "Quantum pozitif olmalıdır."
            );
        }

        sifirla(islemler);

        islemler.sort(
            Comparator.comparingInt(i -> i.varisZamani)
        );

        Queue<Islem> kuyruk = new LinkedList<>();

        int zaman = 0;
        int index = 0;

        while (index < islemler.size() || !kuyruk.isEmpty()) {

            if (kuyruk.isEmpty()) {
                zaman = Math.max(
                    zaman, islemler.get(index).varisZamani
                );
            }

            while (index < islemler.size() &&
                   islemler.get(index).varisZamani <= zaman) {

                kuyruk.add(islemler.get(index));
                index++;
            }

            Islem i = kuyruk.poll();

            int sure = Math.min(quantum, i.kalanSure);

            zaman += sure;
            i.kalanSure -= sure;

            while (index < islemler.size() &&
                   islemler.get(index).varisZamani <= zaman) {

                kuyruk.add(islemler.get(index));
                index++;
            }

            if (i.kalanSure > 0) {
                kuyruk.add(i);
            } else {
                i.bitisZamani = zaman;
                i.donusSuresi = zaman - i.varisZamani;

                i.beklemeSuresi =
                    i.donusSuresi - i.calismaSuresi;
            }
        }
    }
}