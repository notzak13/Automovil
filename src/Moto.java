package negocio;

public class Moto extends Vehiculo {
    private int altura;
    private String encendido;

    public Moto(String marca, String modelo, int anio, Propietario propietario, int altura, String encendido) {
        super(marca, modelo, anio, propietario);
        this.altura = altura;
        this.encendido = encendido;
    }

    public int getAltura() {
        return altura;
    }

    public String getEncendido() {
        return encendido;
    }

    public void setEncendido(String encendido) {
        this.encendido = encendido;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return super.toString() +
                "altura: " + altura +
                "\nencendido: " + encendido + "\n";
    }

    @Override
    public int matricular() {
        return 50;
    }
}