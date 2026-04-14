package modelo;

public class Persona {
    private String nombre;
    private int edad;
    private double peso;
    private double estatura;
    private double imc;

    public Persona(String nombre, int edad, double peso, double estatura) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.estatura = estatura;
        this.imc = calcularIMC();
    }

    // Lógica de Negocio: Cálculo del IMC
    private double calcularIMC() {
        return peso / Math.pow(estatura, 2);
    }

    public String getClasificacion() {
        if (imc < 18.5) return "Bajo peso";
        if (imc < 24.9) return "Normal";
        if (imc < 29.9) return "Sobrepeso";
        return "Obesidad";
    }

    // Getters y Setters (Encapsulamiento)
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getPeso() { return peso; }
    public double getEstatura() { return estatura; }
    public double getImc() { return imc; }
}
