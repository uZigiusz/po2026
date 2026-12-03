package agh.po.symulator;

public class Samochod {
    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;
    private double wagaWlasna;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    private static final double A = 0.02; // stała do wzoru V = A * obroty * przełożenie

    public Samochod(String nrRejest, String model, double predkoscMax, double wagaWlasna,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.wagaWlasna = wagaWlasna;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
    }

    public void wlacz() {
        this.stanWlaczenia = true;
        this.silnik.uruchom();
    }

    public void wylacz() {
        this.stanWlaczenia = false;
        this.silnik.zatrzymaj();
        this.skrzynia.wyzerujBieg();
    }

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0) {
            return 0.0;
        }
        double v = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        return Math.min(v, predkoscMax);
    }

    public void jedzDo(Pozycja cel) {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0) {
            System.out.println("Nie można ruszyć: uruchom silnik i wrzuć bieg.");
            return;
        }

        double dt = 0.1; // krok czasowy symulacji
        while (aktualnaPozycja.getX() != cel.getX() || aktualnaPozycja.getY() != cel.getY()) {
            double v = getAktPredkosc();
            if (v <= 0) {
                System.out.println("Prędkość wynosi 0 — zatrzymuję przejazd.");
                break;
            }
            aktualnaPozycja.przemiesc(dt, v, cel);
            System.out.println("Pozycja: " + aktualnaPozycja.getPozycja() + " | V = " + getAktPredkosc());
        }
    }

    public double getWaga() {
        return wagaWlasna + silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public boolean isStanWlaczenia() {
        return stanWlaczenia;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public String getModel() {
        return model;
    }

    public double getPredkoscMax() {
        return predkoscMax;
    }
}