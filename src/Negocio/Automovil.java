package Negocio;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Automovil extends Vehiculo {
    private String tipo;
    private String traccion;
    public Automovil(String marca, String modelo, int anio, Propietario duenio, String tipo, String traccion) {
        super(marca, modelo, anio, duenio);
        this.tipo = tipo;
        this.traccion = traccion;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }
    public String getTipo() {
        return tipo;
    }
    public String getTraccion() {
        return traccion;
    }
    @Override
    public String toString(){
        return super.toString()+"\nEs un: Automovil\nTipo: "+tipo+"\nTraccion: "+traccion;
    }
    @Override
    public int matricular(){
        GregorianCalendar gc = new GregorianCalendar();
        int anio = gc.get(Calendar.YEAR);
        int base = 400;
        int descuento = (anio-getAnio())*20;
        int pagar = base - descuento;
        if (pagar>=20){
            return pagar;
        }return 20;
    }
}