public class Delfino extends Animale implements Nuotante{
    @Override
    public void verso() {
        System.out.println("Click click");
    }

    @Override
    public void mangia() {
        System.out.println("Mangio pesce");
    }
     @Override
    public void nuota(){
        System.out.println("Sto nuotando!!!");
    }
}