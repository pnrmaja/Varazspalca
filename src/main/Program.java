package main;

public class Program {

    public static void main(String[] args) {

        Varazspalca p1 = new Varazspalca("Sárkányszív húr", 28.5, "Tölgy", 0);
        Varazspalca p2 = new Varazspalca("Főnix toll", 30.0, "Bükk", 10);

        System.out.println(p1.allapot());
        System.out.println(p2.allapot());
        System.out.println(p1.varazsol());
        System.out.println(p2.varazsol());
        System.out.println("p1 és p2 egyforma? " + p1.egyforma(p2));

        /* tesztek */
        haHiba(!(p1.getToltet() == 8), "Hiba: rossz a töltet csökkenés");

        for (int i = 0; i < 8; i++) {
            p1.varazsol();
        }

        haHiba(!(p1.getToltet() == 0), "Hiba: nem lett 0 a töltet");
        haHiba(!(p1.varazsol().equals("Nincs több töltet.")), "Hiba: rossz üzenet ha elfogy");
        haHiba(!(p2.getMag().equals("Főnix toll")), "Hiba: rossz mag");
        haHiba(!(p2.getAnyag().equals("Bükk")), "Hiba: rossz anyag");
        haHiba(!(p2.getToltet() == 5), "Hiba: a p2 töltete nem 5");
        haHiba(!(p2.getMag().equals("Unikornisszőr")), "Hiba: a mag nem Unikornisszőr");
        haHiba(!(p1.getAnyag().equals("Kőris")), "Hiba: az anyag nem Kőris");
        haHiba(!(p1.getHossz() == 50.0), "Hiba: a hossz nem 50.0");
        haHiba(p1.egyforma(p2), "Hiba: a két pálca nem egyforma, mégis annak jelölte");
    }

    public static void haHiba(boolean feltetel, String uzenet) {
        if (feltetel) {
            System.out.println(uzenet);
        }
    }
}