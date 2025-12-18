package Negocio;
public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private Propietario duenio;
    public Vehiculo(String marca, String modelo, int anio, Propietario duenio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.duenio = duenio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public void setDuenio(Propietario duenio) {
        this.duenio = duenio;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public int getAnio() {
        return anio;
    }
    public Propietario getDuenio() {
        return duenio;
    }
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    @Override
    public String toString(){
        return "\nMarca: "+marca+"\nModelo: "+modelo+"\nAnio: "+anio+"\nPropietario: "+duenio.getNombre();
    }

    public abstract int matricular();
}
