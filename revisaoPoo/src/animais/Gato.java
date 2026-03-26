package animais;

public class Gato extends Animal{
    public Gato(String nome) {
        super(nome);
    }

    @Override
    public void emitirSom() {
        IO.println("miau");
    }
}
