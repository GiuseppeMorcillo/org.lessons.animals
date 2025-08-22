public class Main {

    // Metodi di supporto
    public static void faiVolare(Volante animale) {
        animale.vola();
    }

    public static void faiNuotare(Nuotante animale) {
        animale.nuota();
    }

    public static void main(String[] args) {
        // Creo gli animali
        Cane cane = new Cane();
        Passerotto passerotto = new Passerotto();
        Aquila aquila = new Aquila();
        Delfino delfino = new Delfino();

        // Provo i metodi base
        cane.dormi();
        passerotto.verso();
        delfino.mangia();

        System.out.println("-----");

        // Uso le interfacce
        faiVolare(passerotto);
        faiVolare(aquila);
        faiNuotare(delfino);
    }
}
