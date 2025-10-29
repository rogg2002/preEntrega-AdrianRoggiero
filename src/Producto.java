public class Producto {
  private int id;
  private String nombre;
  private double precio;
  private int stock;

  // Constructor principal
  public Producto(int id, String nombre, double precio, int stock) {
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
  }

  // Constructor simplificado ( solo con nombre)
  public Producto(String nombre) {
    this.nombre = nombre;
    this.precio = 0.0;
    this.stock = 0;
  }

  // Getters y Setters
  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public int getStock() {
    return stock;
  }

  public void setStock(int stock) {
    this.stock = stock;
  }

  @Override
  public String toString() {
    return "ID: " + id +
        " | " + nombre +
        " | Precio: $" + String.format("%.2f", precio) +
        " | Stock: " + stock;
  }
}


