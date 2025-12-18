package Negocio;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Motocicleta extends Vehiculo {
    private double altura;
    private String encendido;

    public Motocicleta(String marca, String modelo, int anio, Propietario duenio, double altura, String encendido) {
        super(marca, modelo, anio, duenio);
        this.altura = altura;
        this.encendido = encendido;
    }

    public double getAltura() {
        return altura;
    }

    public String getEncendido() {
        return encendido;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setEncendido(String encendido) {
        this.encendido = encendido;
    }

    @Override
    public String toString() {
        return super.toString() + "\nEs una: Moto\nAltura: " + altura + "\nEncendido: " + encendido;
    }

    public int matricular() {
        GregorianCalendar gc = new GregorianCalendar();
        int anio = gc.get(Calendar.YEAR);
        int base = 300;
        int descuento = (anio - getAnio()) * 15;
        int pagar = base - descuento;
        if (pagar >= 20) {
            return pagar;
        }return 15;
    }

}

