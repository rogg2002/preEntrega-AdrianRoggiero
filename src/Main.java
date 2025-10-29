import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.lang.ProcessBuilder;

public class Main {

  public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

    // Creo un array inicial de productos relacionados con estética

    ArrayList<Producto> productosDB = new ArrayList<>(List.of(
        new Producto(1, "Cera depilatoria", 2500, 10),
        new Producto(2, "Crema depilatoria", 3200, 5),
        new Producto(3, "Aceite post depilación", 1800, 8),
        new Producto(4, "Esmalte de uñas rojo", 950, 20),
        new Producto(5, "Esmalte de uñas transparente", 900, 15),
        new Producto(6, "Limpiador de uñas", 1100, 12),
        new Producto(7, "Exfoliante de pies", 2800, 6),
        new Producto(8, "Crema hidratante manos y pies", 3100, 9)
    ));


    //Menu

    int opcionUsuario = 0;
    System.out.println("\n🎉 Bienvenido a la APP de Compras 🛒\n");

    label:
    while (true) {
      System.out.println("--------------------------------------------------");
      System.out.println("                 📋 MENÚ PRINCIPAL");
      System.out.println("--------------------------------------------------");
      System.out.println("0️⃣  Fin");
      System.out.println("1️⃣  Crear producto");
      System.out.println("2️⃣  Listar productos");
      System.out.println("3️⃣  Buscar por nombre");
      System.out.println("4️⃣  Editar producto");
      System.out.println("5️⃣  Borrar producto");
      System.out.println("--------------------------------------------------");
      System.out.print("Ingrese una opción: ");

      String entradaUsuario = entrada.nextLine();
      try {
        opcionUsuario = Integer.parseInt(entradaUsuario);
      } catch (NumberFormatException e) {
        System.out.println("\n⚠️  Opción inválida. Ingrese un número del 0 al 5.");
        pausa();
        continue;
      }

      // Utilizo un switch para llamar a cada metodo

      switch (opcionUsuario) {
        case 1 -> {
          limpiarConsola();
          crearProducto(productosDB);
        }
        case 2 -> {
          limpiarConsola();
          listarProductos(productosDB);
        }
        case 3 -> {
          limpiarConsola();
          buscarProductoPorNombre(productosDB);
        }
        case 4 -> {
          limpiarConsola();
          editarProducto(productosDB);
        }
        case 5 -> {
          limpiarConsola();
          borrarProducto(productosDB);
        }
        case 0 -> {
          System.out.println("\n👋 Hasta la próxima!");
          break label;
        }
        default -> {
          System.out.println("⚠️  Opción inválida.");
          pausa();
        }
      }
    }
  }


  // 1- CREAR PRODUCTO

  public static void crearProducto(ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("\n🛠️  CREAR NUEVO PRODUCTO");
    System.out.println("================================\n");

    System.out.print("📝 Ingrese el nombre del producto: ");
    String nombre = entrada.nextLine().trim();

    if (nombre.isEmpty()) {
      System.out.println("\n⚠️  El nombre no puede estar vacío.");
      pausa();
      return;
    }

    System.out.print("💲 Ingrese el precio: ");
    double precio = leerDoubleSeguro(entrada);

    System.out.print("📦 Ingrese el stock: ");
    int stock = leerEnteroSeguro(entrada);

    int nuevoId = productos.isEmpty() ? 1 : productos.get(productos.size() - 1).getId() + 1;

    productos.add(new Producto(nuevoId, nombre, precio, stock));
    System.out.println("\n✅ Producto \"" + nombre + "\" agregado con éxito.\n");

    pausa();
  }


  // 2- LISTAR PRODUCTOS

  public static void listarProductos(ArrayList<Producto> productos) {
    System.out.println("\n📦 LISTA DE PRODUCTOS");
    System.out.println("--------------------------------------------------");
    System.out.printf("%-5s %-30s %-10s %-6s%n", "ID", "Nombre", "Precio", "Stock");
    System.out.println("--------------------------------------------------");

    if (productos.isEmpty()) {
      System.out.println("⚠️  No hay productos cargados.");
    } else {
      for (Producto p : productos) {
        System.out.printf("%-5d %-30s $%-9.2f %-6d%n", p.getId(), p.getNombre(), p.getPrecio(), p.getStock());
      }
    }

    System.out.println("--------------------------------------------------");
    pausa();
  }


  // 3- BUSCAR POR NOMBRE

  public static void buscarProductoPorNombre(ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("\n🔎 BÚSQUEDA DE PRODUCTO");
    System.out.print("Ingrese término de búsqueda: ");
    String busqueda = entrada.nextLine();
    ArrayList<Producto> productosEncontrados = new ArrayList<>();

    for (Producto producto : productos) {
      if (estaIncluido(producto.getNombre(), busqueda)) {
        productosEncontrados.add(producto);
      }
    }

    if (productosEncontrados.isEmpty()) {
      System.out.println("\n⚠️  No se encontraron productos que coincidan con \"" + busqueda + "\".");
    } else {
      listarProductos(productosEncontrados);
    }
  }


  // 4- EDITAR PRODUCTO

  public static void editarProducto(ArrayList<Producto> productos) {
    if (productos.isEmpty()) {
      System.out.println("\n⚠️  No hay productos para editar.");
      pausa();
      return;
    }

    Scanner entrada = new Scanner(System.in);
    System.out.println("\n✏️  EDITAR PRODUCTO");
    System.out.print("Ingrese busqueda o presione Enter para seleccionar por ID: ");
    String busqueda = entrada.nextLine().trim();

    ArrayList<Producto> encontrados = new ArrayList<>();
    for (Producto p : productos) {
      if (estaIncluido(p.getNombre(), busqueda)) {
        encontrados.add(p);
      }
    }

    if (encontrados.isEmpty()) {
      System.out.println("\n⚠️  No se encontraron productos que coincidan con \"" + busqueda + "\".");
      pausa();
      return;
    }

    System.out.println("\nProductos encontrados:");
    System.out.printf("%-5s %-30s %-10s %-6s%n", "ID", "Nombre", "Precio", "Stock");
    for (Producto p : encontrados) {
      System.out.printf("%-5d %-30s $%-9.2f %-6d%n", p.getId(), p.getNombre(), p.getPrecio(), p.getStock());
    }

    System.out.print("\nIngrese el ID del producto a editar (0 para cancelar): ");
    int idSeleccionado = leerIdSeleccionado(entrada, encontrados);
    if (idSeleccionado == 0) return;

    Producto productoSeleccionado = null;
    for (Producto p : encontrados) {
      if (p.getId() == idSeleccionado) {
        productoSeleccionado = p;
        break;
      }
    }

    System.out.println("\nProducto actual: " + productoSeleccionado);
    System.out.print("Nuevo nombre (ENTER para mantener): ");
    String nuevoNombre = entrada.nextLine().trim();
    if (!nuevoNombre.isEmpty()) productoSeleccionado.setNombre(nuevoNombre);

    System.out.print("Nuevo precio (ENTER para mantener): ");
    String nuevoPrecio = entrada.nextLine().trim();
    if (!nuevoPrecio.isEmpty()) productoSeleccionado.setPrecio(Double.parseDouble(nuevoPrecio));

    System.out.print("Nuevo stock (ENTER para mantener): ");
    String nuevoStock = entrada.nextLine().trim();
    if (!nuevoStock.isEmpty()) productoSeleccionado.setStock(Integer.parseInt(nuevoStock));

    System.out.println("\n✅ Producto actualizado: " + productoSeleccionado);
    pausa();
  }


  // 5- BORRAR PRODUCTO

  public static void borrarProducto(ArrayList<Producto> productos) {
    if (productos.isEmpty()) {
      System.out.println("\n⚠️  No hay productos para borrar.");
      pausa();
      return;
    }

    Scanner entrada = new Scanner(System.in);
    System.out.println("\n🗑️  ELIMINAR PRODUCTO");
    System.out.print("Ingrese nombre del producto o presione Enter para seleccionar por ID: ");
    String busqueda = entrada.nextLine().trim();

    ArrayList<Producto> encontrados = new ArrayList<>();
    for (Producto p : productos) {
      if (estaIncluido(p.getNombre(), busqueda)) {
        encontrados.add(p);
      }
    }

    if (encontrados.isEmpty()) {
      System.out.println("\n⚠️  No se encontraron productos que coincidan con \"" + busqueda + "\".");
      pausa();
      return;
    }

    System.out.println("\nProductos encontrados:");
    System.out.printf("%-5s %-30s %-10s %-6s%n", "ID", "Nombre", "Precio", "Stock");
    for (Producto p : encontrados) {
      System.out.printf("%-5d %-30s $%-9.2f %-6d%n", p.getId(), p.getNombre(), p.getPrecio(), p.getStock());
    }

    System.out.print("\nIngrese el ID del producto a borrar (0 para cancelar): ");
    int idSeleccionado = leerIdSeleccionado(entrada, encontrados);
    if (idSeleccionado == 0) return;

    Producto productoSeleccionado = null;
    for (Producto p : encontrados) {
      if (p.getId() == idSeleccionado) {
        productoSeleccionado = p;
        break;
      }
    }

    System.out.print("\n¿Confirma eliminar \"" + productoSeleccionado.getNombre() + "\"? (s/n): ");
    String confirm = entrada.nextLine().trim().toLowerCase();

    if (confirm.equals("s") || confirm.equals("si")) {
      productos.remove(productoSeleccionado);
      System.out.println("\n✅ Producto eliminado correctamente.");
    } else {
      System.out.println("\n⛔ Eliminación cancelada.");
    }

    pausa();
  }




  // Método auxiliar para leer ID válido de lista
  public static int leerIdSeleccionado(Scanner entrada, ArrayList<Producto> lista) {
    int idSeleccionado;
    while (true) {
      String input = entrada.nextLine().trim();
      try {
        idSeleccionado = Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.print("⚠️  Ingrese un número válido: ");
        continue;
      }

      if (idSeleccionado == 0) {
        System.out.println("Operación cancelada.");
        pausa();
        return 0;
      }

      boolean existe = false;
      for (Producto p : lista) {
        if (p.getId() == idSeleccionado) {
          existe = true;
          break;
        }
      }
      if (!existe) {
        System.out.print("⚠️  ID no encontrado en los resultados, intente nuevamente: ");
      } else {
        break;
      }
    }
    return idSeleccionado;
  }

  // AUXILIARES
  public static boolean estaIncluido(String nombreCompleto, String nombreParcial) {
    String nombreCompletoFormateado = nombreCompleto.trim().toLowerCase();
    return nombreCompletoFormateado.contains(nombreParcial.trim().toLowerCase());
  }

  public static void pausa() {
    Scanner entrada = new Scanner(System.in);
    System.out.println("\nPresione ENTER para continuar...");
    entrada.nextLine();
    for (int i = 0; i < 3; i++) System.out.println(); // menos líneas para limpiar
  }


  // Limpiar Consola ( para IJ usa un for para crear una barrida que simula un cls de consola)

  public static void limpiarConsola() {
    try {
      String sistema = System.getProperty("os.name");
      if (sistema.contains("Windows")) {
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
      } else {
        System.out.print("\033[H\033[2J");
        System.out.flush();
      }
    } catch (Exception e) {
      for (int i = 0; i < 3; i++) System.out.println();
    }
  }



  public static double leerDoubleSeguro(Scanner entrada) {
    while (true) {
      String input = entrada.nextLine().trim();
      try {
        return Double.parseDouble(input);
      } catch (NumberFormatException e) {
        System.out.print("⚠️  Ingrese un número válido: ");
      }
    }
  }

  public static int leerEnteroSeguro(Scanner entrada) {
    while (true) {
      String input = entrada.nextLine().trim();
      try {
        return Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.print("⚠️  Ingrese un número entero válido: ");
      }
    }
  }


}
