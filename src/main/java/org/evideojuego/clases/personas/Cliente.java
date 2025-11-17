package org.evideojuego.clases.personas;


public class Cliente extends Persona {

    private Integer id;
    private Integer telefono;
    private String gmail;

    public Cliente() {
    }

    public Cliente(Integer id, String name, String apellico, Integer edad, Integer telefono, String gmail) {
        super(name, apellico, edad);
        this.id = id;
        this.telefono = telefono;
        this.gmail = gmail;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }


    @Override
    public String toString() {
        return
                "name='" + name + "-" +
                ", apellico='" + apellico + '-' +
                ", edad=" + edad +
                '}';
    }
}
