package org.evideojuego.clases.articulos;

import java.util.ArrayList;
import java.util.List;

public class Proveedor {
    private String codigo;
    private String nombre_empresa;
    private String contacto;
    private String telefono;
    private String correo;
    private String direccion;
    private List<String> videojuegos;

    public Proveedor() {
    }

    public Proveedor(String codigo, String nombre_empresa, String contacto, String telefono, String correo, String direccion, List<String> videojuegos) {
        this.codigo = codigo;
        this.nombre_empresa = nombre_empresa;
        this.contacto = contacto;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.videojuegos = videojuegos != null ? videojuegos : new ArrayList<>();
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre_empresa() {
        return nombre_empresa;
    }

    public void setNombre_empresa(String nombre_empresa) {
        this.nombre_empresa = nombre_empresa;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<String> getVideojuegos() {
        return videojuegos;
    }

    public void setVideojuegos(List<String> videojuegos) {
        this.videojuegos = videojuegos;
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "codigo='" + codigo + '\'' +
                ", nombre_empresa='" + nombre_empresa + '\'' +
                ", contacto='" + contacto + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", direccion='" + direccion + '\'' +
                ", videojuegos=" + videojuegos +
                '}';
    }
}
