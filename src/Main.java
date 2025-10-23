import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.lang.ProcessBuilder;

public class Main {

  public static void main(String[] args) {

    Scanner entrada = new Scanner(System.in);

    // Creo un array inicial de productos relacionados con la depilacion

    ArrayList<Producto> productosDB = new ArrayList<>(List.of(
        new Producto("Cera depilatoria"),
        new Producto("Crema depilatoria"),
        new Producto("Aceite post depilación"),
        new Producto("Esmalte de uñas rojo"),
        new Producto("Esmalte de uñas transparente"),
        new Producto("Limpiador de uñas"),
        new Producto("Exfoliante de pies"),
        new Producto("Crema hidratante manos y pies")
    ));

    // Menu
    int opcionUsuario = 0;

    System.out.println("Bienvenido a la app de compras 🛒");

    label:
    while (true) {

      System.out.println("""
          Elija opción:
          0- Fin
          1- Crear producto
          2- Listar productos
          3- Buscar por nombre
          4- Editar producto
          5- Borrar producto
          """);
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
          System.out.println("Hasta la próxima 👋");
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
    System.out.println("🛠️  CREAR NUEVO PRODUCTO");
    System.out.println("==========================\n");
    System.out.print("📝 Ingrese el nombre del producto: ");
    String nombre = entrada.nextLine().trim();

    if (nombre.isEmpty()) {
      System.out.println("\n⚠️  El nombre no puede estar vacío.");
    } else {
      productos.add(new Producto(nombre));
      System.out.println("\n✅ Producto \"" + nombre + "\" agregado con éxito.");
    }

    System.out.println("\n==========================");
    pausa();
  }



  // 2- LISTAR PRODUCTOS

  public static void listarProductos(ArrayList<Producto> productos) {
    System.out.println("📦 LISTA DE PRODUCTOS");
    System.out.println("======================\n");

    if (productos.isEmpty()) {
      System.out.println("⚠️  No hay productos cargados.\n");
    } else {
      for (int i = 0; i < productos.size(); i++) {
        System.out.printf("%2d️⃣  %s%n", (i + 1), productos.get(i).getNombre());
      }
    }

    System.out.println("\n======================");
    pausa();
  }



  // 3- BUSCAR POR NOMBRE

  public static void buscarProductoPorNombre(ArrayList<Producto> productos) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("🔎 Ingrese término de búsqueda:");
    String busqueda = entrada.nextLine();
    ArrayList<Producto> productosEncontrados = new ArrayList<>();

    for (Producto producto : productos) {
      if (estaIncluido(producto.getNombre(), busqueda)) {
        productosEncontrados.add(producto);
      }
    }

    if (productosEncontrados.isEmpty()) {
      System.out.println("\n⚠️  No se encontraron productos que coincidan con \"" + busqueda + "\".");
      pausa();
    } else {
      listarProductos(productosEncontrados);
    }
  }

  // 4- EDITAR PRODUCTO (buscando por texto)

  public static void editarProducto(ArrayList<Producto> productos) {
    if (productos.isEmpty()) {
      System.out.println("⚠️  No hay productos para editar.");
      pausa();
      return;
    }

    Scanner entrada = new Scanner(System.in);
    System.out.println("✏️  EDITAR PRODUCTO");
    System.out.println("--------------------");
    System.out.print("Ingrese parte del nombre del producto a editar: ");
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

    int indiceSeleccionado = obtenerIdProducto(encontrados);
    if (indiceSeleccionado == -1) return;

    Producto productoSeleccionado = encontrados.get(indiceSeleccionado);
    System.out.print("\nIngrese nuevo nombre (ENTER para cancelar): ");
    String nuevoNombre = entrada.nextLine().trim();

    if (nuevoNombre.isEmpty()) {
      System.out.println("\n⛔ Edición cancelada.");
    } else {
      productoSeleccionado.setNombre(nuevoNombre);
      System.out.println("\n✅ Producto actualizado: " + nuevoNombre);
    }

    pausa();
  }



  // 5- BORRAR PRODUCTO (buscando por texto)

  public static void borrarProducto(ArrayList<Producto> productos) {
    if (productos.isEmpty()) {
      System.out.println("⚠️  No hay productos para borrar.");
      pausa();
      return;
    }

    Scanner entrada = new Scanner(System.in);
    System.out.println("🗑️  ELIMINAR PRODUCTO");
    System.out.println("----------------------");
    System.out.print("Ingrese parte del nombre del producto a borrar: ");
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

    int indiceSeleccionado = obtenerIdProducto(encontrados);
    if (indiceSeleccionado == -1) return;

    Producto productoSeleccionado = encontrados.get(indiceSeleccionado);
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



  // Selección por índice
  //  OBTENER ID DE PRODUCTO (por nombre)

  public static int obtenerIdProducto(ArrayList<Producto> lista) {
    Scanner entrada = new Scanner(System.in);

    // Si solo hay uno, lo selecciona automáticamente, si hay mas me permite elegir entre los que encuentra coincidencias
    if (lista.size() == 1) {
      System.out.println("\nSe encontró un solo producto: " + lista.get(0).getNombre());
      System.out.println("Seleccionado automáticamente.");
      return 0;
    }

    System.out.println("\nSeleccione el producto por número (0 para cancelar):\n");
    for (int i = 0; i < lista.size(); i++) {
      System.out.printf("%2d) %s%n", i + 1, lista.get(i).getNombre());
    }

    while (true) {
      System.out.print("\nIngrese número: ");
      String input = entrada.nextLine().trim();
      int num;
      try {
        num = Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.println("⚠️  Ingrese un número válido.");
        continue;
      }

      if (num == 0) {
        System.out.println("Operación cancelada.");
        pausa();
        return -1;
      }

      if (num < 1 || num > lista.size()) {
        System.out.println("⚠️  Número fuera de rango. Intente nuevamente.");
        continue;
      }

      return num - 1;
    }
  }

  // FUNCIONES AUXILIARES
  public static boolean estaIncluido(String nombreCompleto, String nombreParcial) {
    String nombreCompletoFormateado = formatoBusqueda(nombreCompleto);
    return nombreCompletoFormateado.contains(formatoBusqueda(nombreParcial));
  }

  public static String formatoBusqueda(String texto) {
    return texto.trim().toLowerCase();
  }

  // Pausa
  public static void pausa() {
    Scanner entrada = new Scanner(System.in);
    System.out.println("\nPresione ENTER para continuar");
    entrada.nextLine();
    for (int i = 0; i < 60; i++) System.out.println();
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
      for (int i = 0; i < 60; i++) System.out.println();
    }
  }
}
