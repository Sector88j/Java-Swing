package org.evideojuego.clases.articulos;

public class Videojuego {
   private String codigo;
   private String titulo;
   private String plataforma;
   private String genero;
   private Integer Anio;
   private double Precio;
   private String Estado;

   public Videojuego() {
   }

   public Videojuego(String codigo, String titulo, String plataforma, String genero, Integer anio, double precio, String estado) {
      this.codigo = codigo;
      this.titulo = titulo;
      this.plataforma = plataforma;
      this.genero = genero;
      Anio = anio;
      Precio = precio;
      Estado = estado;
   }

   public String getCodigo() {
      return codigo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   public String getTitulo() {
      return titulo;
   }

   public void setTitulo(String titulo) {
      this.titulo = titulo;
   }

   public String getPlataforma() {
      return plataforma;
   }

   public void setPlataforma(String plataforma) {
      this.plataforma = plataforma;
   }

   public String getGenero() {
      return genero;
   }

   public void setGenero(String genero) {
      this.genero = genero;
   }

   public Integer getAnio() {
      return Anio;
   }

   public void setAnio(Integer anio) {
      Anio = anio;
   }

   public double getPrecio() {
      return Precio;
   }

   public void setPrecio(double precio) {
      Precio = precio;
   }

   public String getEstado() {
      return Estado;
   }

   public void setEstado(String estado) {
      Estado = estado;
   }

   @Override
   public String toString() {
      return
              "codigo='" + codigo  +
              ", titulo='" + titulo + "}" ;
   }
}
