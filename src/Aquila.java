public class Aquila extends Animale implements Volante {
    @Override
    public void verso() {
        System.out.println("Screeech");
    }

    @Override
    public void mangia() {
        System.out.println("Mangio carne");
    }
    @Override
    public void vola(){
        System.out.println("Sto volandoooo");
    }
}
