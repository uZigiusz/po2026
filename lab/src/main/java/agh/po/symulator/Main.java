package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        // 1. Create individual components
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło sportowe", 12.5, 1200.0, "Sachs", "Performance");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia 6-biegowa", 45.0, 4500.0, "ZF", "6HP", 6, sprzeglo);
        Silnik silnik = new Silnik("Silnik 2.0 Turbo", 140.0, 12000.0, "VW", "EA888", 7000);
        Pozycja start = new Pozycja(0.0, 0.0);

        // 2. Assemble the complete Car object
        Samochod auto = new Samochod("KR 1234A", "Golf GTI", 250.0, 1150.0, silnik, skrzynia, start);

        System.out.println("Model: " + auto.getModel() + " (" + auto.getNrRejest() + ")");
        System.out.println("Całkowita waga auta: " + auto.getWaga() + " kg");

        // 3. Start the engine
        auto.wlacz();
        System.out.println("Silnik włączony: " + auto.isStanWlaczenia() + " | Obroty: " + auto.getSilnik().getObroty());

        // 4. Press clutch, shift to 1st gear, release clutch
        auto.getSkrzynia().getSprzeglo().wcisnij();
        auto.getSkrzynia().zwiekszBieg();
        auto.getSkrzynia().getSprzeglo().zwolnij();
        System.out.println("Aktualny bieg: " + auto.getSkrzynia().getAktBieg()
                + " | Przełożenie: " + auto.getSkrzynia().getAktPrzelozenie());

        // 5. Increase RPM and drive toward target position
        auto.getSilnik().zwiekszObroty();
        auto.getSilnik().zwiekszObroty();
        System.out.println("Prędkość przed ruszeniem: " + auto.getAktPredkosc());

        Pozycja cel = new Pozycja(6.0, 8.0);
        auto.jedzDo(cel);

        // 6. Shut down the car
        auto.wylacz();
        System.out.println("Po wyłączeniu -> Silnik: " + auto.isStanWlaczenia()
                + " | Obroty: " + auto.getSilnik().getObroty()
                + " | Bieg: " + auto.getSkrzynia().getAktBieg());
    }
}