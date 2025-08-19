package aula1;

public class Principal {
    public static void main(String[] args) {
        Carro c1 = new Carro();
        c1.modelo = "Civic";
        c1.ano = 2025;
        c1.marca = "Honda";

        System.out.println(c1.modelo + " - " + c1.marca);
        c1.acelerar();
    }
}
