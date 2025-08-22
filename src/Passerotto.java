public class Passerotto extends Animale implements Volante{
    @Override
    public void verso() {
        System.out.println("Cip cip");
    }

    @Override
    public void mangia() {
        System.out.println("Mangio semi");
    }
    @Override
    public void vola(){
        System.out.println("Sto volandoooo");
    }
}