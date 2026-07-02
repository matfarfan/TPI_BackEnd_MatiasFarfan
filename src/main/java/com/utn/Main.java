package com.utn;

import com.utn.entities.*;


import com.utn.enums.Rol;
import com.utn.enums.FormaPago;
import com.utn.enums.Estado;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import com.utn.util.JPAUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Locale;

import com.utn.repository.CategoriaRepository;
import com.utn.repository.ProductoRepository;
import com.utn.repository.UsuarioRepository;
import com.utn.repository.PedidoRepository;

import jakarta.persistence.EntityManager;



public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    // Creamos los repositorios una sola vez para reutilizarlos en todo el menú.
    private static final CategoriaRepository categoriaRepository = new CategoriaRepository();
    private static final ProductoRepository productoRepository = new ProductoRepository();
    private static final UsuarioRepository usuarioRepository = new UsuarioRepository();
    private static final PedidoRepository pedidoRepository = new PedidoRepository();

    public static void main(String[] args) {
        try {
            mostrarMenuPrincipal();
            System.out.println("Programa finalizado correctamente.");
        } finally {
            JPAUtil.close();
        }
    }

    private static void mostrarMenuPrincipal() {
        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("MENÚ PRINCIPAL");
            System.out.println("==============================");
            System.out.println("1. Gestión de Categorías");
            System.out.println("2. Gestión de Productos");
            System.out.println("3. Gestión de Usuarios");
            System.out.println("4. Gestión de Pedidos");
            System.out.println("5. Reportes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    mostrarMenuCategorias();
                    break;
                case 2:
                    mostrarMenuProductos();
                    break;
                case 3:
                    mostrarMenuUsuarios();
                    break;
                case 4:
                    mostrarMenuPedidos();
                    break;
                case 5:
                    mostrarMenuReportes();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 0);
    }

    private static void mostrarMenuCategorias() {
        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("GESTIÓN DE CATEGORÍAS");
            System.out.println("==============================");
            System.out.println("1. Alta");
            System.out.println("2. Modificar");
            System.out.println("3. Baja lógica");
            System.out.println("4. Listar activos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    altaCategoria();
                    break;
                case 2:
                    modificarCategoria();
                    break;
                case 3:
                    bajaCategoria();
                    break;
                case 4:
                    listarCategorias();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 0);
    }

    private static void mostrarMenuProductos() {
        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("GESTIÓN DE PRODUCTOS");
            System.out.println("==============================");
            System.out.println("1. Alta");
            System.out.println("2. Modificar");
            System.out.println("3. Baja lógica");
            System.out.println("4. Listar activos");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    altaProducto();
                    break;
                case 2:
                    modificarProducto();
                    break;
                case 3:
                    bajaProducto();
                    break;
                case 4:
                    listarProductos();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 0);
    }

    private static void mostrarMenuUsuarios() {
        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("GESTIÓN DE USUARIOS");
            System.out.println("==============================");
            System.out.println("1. Alta");
            System.out.println("2. Modificar");
            System.out.println("3. Baja lógica");
            System.out.println("4. Listar activos");
            System.out.println("5. Buscar por mail");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    altaUsuario();
                    break;
                case 2:
                    modificarUsuario();
                    break;
                case 3:
                    bajaUsuario();
                    break;
                case 4:
                    listarUsuarios();
                    break;
                case 5:
                    buscarUsuarioPorMail();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 0);
    }

    private static void mostrarMenuPedidos() {

        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("GESTIÓN DE PEDIDOS");
            System.out.println("==============================");
            System.out.println("1. Alta Pedido");
            System.out.println("2. Modificar Estado");
            System.out.println("3. Baja Pedido");
            System.out.println("4. Listar Pedidos");
            System.out.println("5. Buscar por Usuario");
            System.out.println("6. Buscar por Estado");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    altaPedido();
                    break;

                case 2:
                    modificarEstadoPedido();
                    break;

                case 3:
                    bajaPedido();
                    break;

                case 4:
                    listarPedidos();
                    break;

                case 5:
                    buscarPedidosPorUsuario();
                    break;

                case 6:
                    buscarPedidosPorEstado();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private static void mostrarMenuReportes() {
        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("REPORTES");
            System.out.println("==============================");
            System.out.println("1. Productos por categoría");
            System.out.println("2. Pedidos por usuario");
            System.out.println("3. Pedidos por estado");
            System.out.println("4. Total facturado");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    reporteProductosPorCategoria();
                    break;
                case 2:
                    reportePedidosPorUsuario();
                    break;
                case 3:
                    reportePedidosPorEstado();
                    break;
                case 4:
                    reporteTotalFacturado();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    //Permite crear una nueva categoría desde la consola.
    //La consigna pide solicitar nombre y descripción.
    //Si el nombre está vacío, se informa el error y no se guarda.
    private static void altaCategoria() {
        System.out.println("\n--- Alta de Categoría ---");

        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("Error: el nombre no puede estar vacío. La categoría no fue guardada.");
            return;
        }

        System.out.print("Ingrese descripción: ");
        String descripcion = scanner.nextLine().trim();

        Categoria categoria = Categoria.builder()
                .eliminado(false)
                .createdAt(LocalDateTime.now())
                .nombre(nombre)
                .descripcion(descripcion)
                .build();

        Categoria categoriaGuardada = categoriaRepository.guardar(categoria);

        System.out.println("Categoría creada correctamente.");
        System.out.println("ID generado: " + categoriaGuardada.getId());
    }

    //Muestra todas las categorías activas = que no fue dada de baja lógica.
    private static void listarCategorias() {

        System.out.println("\n--- Categorías activas ---");

        //Pedimos al repositorio todas las categorías activas.
        List<Categoria> categorias =
                categoriaRepository.listarActivos();

        //Si la lista está vacía, informamos y salimos.
        if (categorias.isEmpty()) {

            System.out.println(
                    "No hay categorías activas registradas."
            );

            return;
        }

        //Recorremos la lista y mostramos los datos principales.
        for (Categoria categoria : categorias) {

            System.out.println(
                    "ID: " + categoria.getId()
                            + " | Nombre: " + categoria.getNombre()
                            + " | Descripción: " + categoria.getDescripcion()
            );
        }
    }

    //Permite modificar una categoría existente.
    //Primero lista las categorías activas, luego pide el ID.
    //Si el usuario deja un campo vacío, conserva el valor anterior.
    private static void modificarCategoria() {
        System.out.println("\n--- Modificar Categoría ---");

        listarCategorias();

        System.out.print("Ingrese el ID de la categoría a modificar: ");
        Long id = leerLong();

        Optional<Categoria> categoriaOptional =
                categoriaRepository.buscarPorId(id);

        //Verificamos que la categoría exista y que siga activa.
        //Una categoría con eliminado = true ya no debe poder modificarse.
        if (categoriaOptional.isEmpty()
                || categoriaOptional.get().isEliminado()) {

            System.out.println("Error: no existe una categoría activa con ese ID.");
            return;
        }

        Categoria categoria = categoriaOptional.get();

        System.out.println("Valores actuales:");
        System.out.println("Nombre: " + categoria.getNombre());
        System.out.println("Descripción: " + categoria.getDescripcion());

        System.out.print("Nuevo nombre (Enter para conservar): ");
        String nuevoNombre = scanner.nextLine().trim();

        if (!nuevoNombre.isEmpty()) {
            categoria.setNombre(nuevoNombre);
        }

        System.out.print("Nueva descripción (Enter para conservar): ");
        String nuevaDescripcion = scanner.nextLine().trim();

        if (!nuevaDescripcion.isEmpty()) {
            categoria.setDescripcion(nuevaDescripcion);
        }

        categoriaRepository.guardar(categoria);

        System.out.println("Categoría modificada correctamente.");
    }

    //Realiza la baja lógica de una categoría.
    //No elimina el registro de la base de datos, solo lo marca como eliminado.
    private static void bajaCategoria() {
        System.out.println("\n--- Baja lógica de Categoría ---");

        listarCategorias();

        System.out.print("Ingrese el ID de la categoría a dar de baja: ");
        Long id = leerLong();

        Optional<Categoria> categoriaOptional =
                categoriaRepository.buscarPorId(id);

        // Verificamos que exista y que todavía esté activa.
        if (categoriaOptional.isEmpty()
                || categoriaOptional.get().isEliminado()) {

            System.out.println("Error: no existe una categoría activa con ese ID.");
            return;
        }

        Categoria categoria = categoriaOptional.get();
        String nombreCategoria = categoria.getNombre();

        boolean eliminada = categoriaRepository.eliminarLogico(id);

        if (eliminada) {
            System.out.println("Categoría dada de baja correctamente: " + nombreCategoria);
        } else {
            System.out.println("Error: no se pudo dar de baja la categoría.");
        }
    }

    // Permite crear un producto y asociarlo a una categoría activa.
    private static void altaProducto() {
        System.out.println("\n--- Alta de Producto ---");

        List<Categoria> categorias = categoriaRepository.listarActivos();

        if (categorias.isEmpty()) {
            System.out.println("No hay categorías activas. Debe crear una categoría primero.");
            return;
        }

        listarCategorias();

        System.out.print("Ingrese el ID de la categoría: ");
        Long categoriaId = leerLong();

        Optional<Categoria> categoriaOptional =
                categoriaRepository.buscarPorId(categoriaId);

        if (categoriaOptional.isEmpty()
                || categoriaOptional.get().isEliminado()) {

            System.out.println("Error: no existe una categoría activa con ese ID.");
            return;
        }

        Categoria categoria = categoriaOptional.get();

        System.out.print("Ingrese nombre del producto: ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("Error: el nombre no puede estar vacío. El producto no fue guardado.");
            return;
        }

        System.out.print("Ingrese descripción: ");
        String descripcion = scanner.nextLine().trim();

        System.out.print("Ingrese precio: ");
        Double precio = leerDouble();

        while (precio <= 0) {
            System.out.print("Error: el precio debe ser mayor a 0. Ingrese nuevamente: ");
            precio = leerDouble();
        }

        System.out.print("Ingrese stock: ");
        int stock = leerEntero();

        while (stock < 0) {
            System.out.print("Error: el stock no puede ser negativo. Ingrese nuevamente: ");
            stock = leerEntero();
        }

        System.out.print("Ingrese imagen (Enter para usar sin-imagen.jpg): ");
        String imagen = scanner.nextLine().trim();

        if (imagen.isEmpty()) {
            imagen = "sin-imagen.jpg";
        }

        System.out.print("¿Está disponible? (S/N, Enter para S): ");
        String disponibleTexto = scanner.nextLine().trim();

        Boolean disponible = true;

        if (disponibleTexto.equalsIgnoreCase("N")) {
            disponible = false;
        }

        Producto producto = Producto.builder()
                .eliminado(false)
                .createdAt(LocalDateTime.now())
                .nombre(nombre)
                .descripcion(descripcion)
                .precio(precio)
                .stock(stock)
                .imagen(imagen)
                .disponible(disponible)
                .build();

        Producto productoGuardado = productoRepository.guardarEnCategoria(
                categoriaId,
                producto
        );

        System.out.println("Producto creado correctamente.");
        System.out.println("ID generado: " + productoGuardado.getId());
        System.out.println("Categoría asignada: " + categoria.getNombre());
    }

    //Muestra todos los productos activos.
    //Activo significa que no fue dado de baja lógica.
    private static void listarProductos() {

        System.out.println("\n--- Productos activos ---");

        List<Producto> productos = productoRepository.listarActivos();

        if (productos.isEmpty()) {
            System.out.println("No hay productos activos registrados.");
            return;
        }

        List<Categoria> categorias = categoriaRepository.listarActivos();

        for (Producto producto : productos) {

            String nombreCategoria = "Sin categoría";

            for (Categoria categoria : categorias) {

                List<Producto> productosDeCategoria =
                        productoRepository.buscarPorCategoria(categoria.getId());

                for (Producto productoCategoria : productosDeCategoria) {
                    if (productoCategoria.getId().equals(producto.getId())) {
                        nombreCategoria = categoria.getNombre();
                        break;
                    }
                }

                if (!nombreCategoria.equals("Sin categoría")) {
                    break;
                }
            }

            System.out.println(
                    "ID: " + producto.getId()
                            + " | Nombre: " + producto.getNombre()
                            + " | Precio: $" + producto.getPrecio()
                            + " | Stock: " + producto.getStock()
                            + " | Disponible: " + producto.getDisponible()
                            + " | Categoría: " + nombreCategoria
            );
        }
    }

    //Permite modificar un producto existente.
    //Primero lista los productos activos y luego pide el ID.
    //Si el usuario deja un campo vacío, conserva el valor anterior.
    private static void modificarProducto() {
        System.out.println("\n--- Modificar Producto ---");

        listarProductos();

        System.out.print("Ingrese el ID del producto a modificar: ");
        Long id = leerLong();

        Optional<Producto> productoOptional =
                productoRepository.buscarPorId(id);

        //Verificamos que el producto exista y que todavía esté activo.
        if (productoOptional.isEmpty()
                || productoOptional.get().isEliminado()) {

            System.out.println("Error: no existe un producto activo con ese ID.");
            return;
        }

        Producto producto = productoOptional.get();

        System.out.println("Valores actuales:");
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio: $" + producto.getPrecio());
        System.out.println("Stock: " + producto.getStock());

        System.out.print("Nuevo nombre (Enter para conservar): ");
        String nuevoNombre = scanner.nextLine().trim();

        if (!nuevoNombre.isEmpty()) {
            producto.setNombre(nuevoNombre);
        }

        System.out.print("Nuevo precio (Enter para conservar): ");
        String nuevoPrecioTexto = scanner.nextLine().trim();

        if (!nuevoPrecioTexto.isEmpty()) {
            try {
                Double nuevoPrecio = Double.parseDouble(nuevoPrecioTexto);

                if (nuevoPrecio <= 0) {
                    System.out.println("Error: el precio debe ser mayor a 0. No se modificó el producto.");
                    return;
                }

                producto.setPrecio(nuevoPrecio);

            } catch (NumberFormatException e) {
                System.out.println("Error: el precio ingresado no es válido. No se modificó el producto.");
                return;
            }
        }

        System.out.print("Nuevo stock (Enter para conservar): ");
        String nuevoStockTexto = scanner.nextLine().trim();

        if (!nuevoStockTexto.isEmpty()) {
            try {
                int nuevoStock = Integer.parseInt(nuevoStockTexto);

                if (nuevoStock < 0) {
                    System.out.println("Error: el stock no puede ser negativo. No se modificó el producto.");
                    return;
                }

                producto.setStock(nuevoStock);

            } catch (NumberFormatException e) {
                System.out.println("Error: el stock ingresado no es válido. No se modificó el producto.");
                return;
            }
        }

        productoRepository.guardar(producto);

        System.out.println("Producto modificado correctamente.");
    }

    //Realiza la baja lógica de un producto.
    //No elimina el producto de la base de datos, solo lo marca como eliminado.
    private static void bajaProducto() {
        System.out.println("\n--- Baja lógica de Producto ---");

        listarProductos();

        System.out.print("Ingrese el ID del producto a dar de baja: ");
        Long id = leerLong();

        Optional<Producto> productoOptional =
                productoRepository.buscarPorId(id);

        //Verificamos que el producto exista y que todavía esté activo.
        if (productoOptional.isEmpty()
                || productoOptional.get().isEliminado()) {

            System.out.println("Error: no existe un producto activo con ese ID.");
            return;
        }

        Producto producto = productoOptional.get();
        String nombreProducto = producto.getNombre();

        boolean eliminado = productoRepository.eliminarLogico(id);

        if (eliminado) {
            System.out.println("Producto dado de baja correctamente: " + nombreProducto);
        } else {
            System.out.println("Error: no se pudo dar de baja el producto.");
        }
    }

    //Lista los productos activos que pertenecen a una categoría específica.
    //La búsqueda real se hace en ProductoRepository usando JPQL.
    private static void productosPorCategoria() {

        System.out.println("\n--- Productos por Categoría ---");

        //Primero mostramos las categorías activas para que el usuario pueda elegir.
        listarCategorias();

        System.out.print("Ingrese el ID de la categoría: ");
        Long categoriaId = leerLong();

        Optional<Categoria> categoriaOptional =
                categoriaRepository.buscarPorId(categoriaId);

        //Verificamos que la categoría exista y que siga activa.
        if (categoriaOptional.isEmpty()
                || categoriaOptional.get().isEliminado()) {

            System.out.println("Error: no existe una categoría activa con ese ID.");
            return;
        }

        Categoria categoria = categoriaOptional.get();

        //Pedimos al repositorio de productos que filtre por categoría.
        List<Producto> productos =
                productoRepository.buscarPorCategoria(categoriaId);

        System.out.println(
                "\nProductos activos de la categoría: "
                        + categoria.getNombre()
        );

        if (productos.isEmpty()) {
            System.out.println("No hay productos activos para esta categoría.");
            return;
        }

        for (Producto producto : productos) {
            System.out.println(
                    "ID: " + producto.getId()
                            + " | Nombre: " + producto.getNombre()
                            + " | Precio: $" + producto.getPrecio()
                            + " | Stock: " + producto.getStock()
            );
        }
    }

    private static void altaUsuario() {
        System.out.println("\n--- Alta de Usuario ---");

        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Ingrese apellido: ");
        String apellido = scanner.nextLine().trim();

        System.out.print("Ingrese mail: ");
        String mail = scanner.nextLine().trim();

        Optional<Usuario> usuarioExistente = usuarioRepository.buscarPorMail(mail);

        if (usuarioExistente.isPresent()) {
            System.out.println("Error: ya existe un usuario activo con ese mail.");
            return;
        }

        System.out.print("Ingrese celular: ");
        String celular = scanner.nextLine().trim();

        System.out.print("Ingrese contraseña: ");
        String contrasenia = scanner.nextLine().trim();

        System.out.println("Seleccione rol:");
        System.out.println("1. ADMIN");
        System.out.println("2. USUARIO");
        System.out.print("Opción: ");

        int opcionRol = leerEntero();

        Rol rol;

        if (opcionRol == 1) {
            rol = Rol.ADMIN;
        } else if (opcionRol == 2) {
            rol = Rol.USUARIO;
        } else {
            System.out.println("Error: rol inválido. El usuario no fue guardado.");
            return;
        }

        Usuario usuario = Usuario.builder()
                .eliminado(false)
                .createdAt(LocalDateTime.now())
                .nombre(nombre)
                .apellido(apellido)
                .mail(mail)
                .celular(celular)
                .contrasenia(contrasenia)
                .rol(rol)
                .build();

        Usuario usuarioGuardado = usuarioRepository.guardar(usuario);

        System.out.println("Usuario creado correctamente.");
        System.out.println("ID generado: " + usuarioGuardado.getId());
    }

    private static void listarUsuarios() {
        System.out.println("\n--- Usuarios activos ---");

        List<Usuario> usuarios = usuarioRepository.listarActivos();

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios activos registrados.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println(
                    "ID: " + usuario.getId()
                            + " | Nombre: " + usuario.getNombre() + " " + usuario.getApellido()
                            + " | Mail: " + usuario.getMail()
                            + " | Rol: " + usuario.getRol()
            );
        }
    }

    private static void modificarUsuario() {
        System.out.println("\n--- Modificar Usuario ---");

        listarUsuarios();

        System.out.print("Ingrese el ID del usuario a modificar: ");
        Long id = leerLong();

        Optional<Usuario> usuarioOptional =
                usuarioRepository.buscarPorId(id);

        if (usuarioOptional.isEmpty()
                || usuarioOptional.get().isEliminado()) {

            System.out.println("Error: no existe un usuario activo con ese ID.");
            return;
        }

        Usuario usuario = usuarioOptional.get();

        System.out.println("Valores actuales:");
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Apellido: " + usuario.getApellido());
        System.out.println("Mail: " + usuario.getMail());
        System.out.println("Celular: " + usuario.getCelular());
        System.out.println("Rol: " + usuario.getRol());

        System.out.print("Nuevo nombre (Enter para conservar): ");
        String nuevoNombre = scanner.nextLine().trim();

        if (!nuevoNombre.isEmpty()) {
            usuario.setNombre(nuevoNombre);
        }

        System.out.print("Nuevo apellido (Enter para conservar): ");
        String nuevoApellido = scanner.nextLine().trim();

        if (!nuevoApellido.isEmpty()) {
            usuario.setApellido(nuevoApellido);
        }

        System.out.print("Nuevo mail (Enter para conservar): ");
        String nuevoMail = scanner.nextLine().trim();

        if (!nuevoMail.isEmpty()
                && !nuevoMail.equalsIgnoreCase(usuario.getMail())) {

            Optional<Usuario> usuarioConEseMail =
                    usuarioRepository.buscarPorMail(nuevoMail);

            if (usuarioConEseMail.isPresent()
                    && !usuarioConEseMail.get().getId().equals(usuario.getId())) {

                System.out.println("Error: ya existe otro usuario activo con ese mail. No se modificó el usuario.");
                return;
            }

            usuario.setMail(nuevoMail);
        }

        System.out.print("Nuevo celular (Enter para conservar): ");
        String nuevoCelular = scanner.nextLine().trim();

        if (!nuevoCelular.isEmpty()) {
            usuario.setCelular(nuevoCelular);
        }

        System.out.print("Nueva contraseña (Enter para conservar): ");
        String nuevaContrasenia = scanner.nextLine().trim();

        if (!nuevaContrasenia.isEmpty()) {
            usuario.setContrasenia(nuevaContrasenia);
        }

        usuarioRepository.guardar(usuario);

        System.out.println("Usuario modificado correctamente.");
    }

    private static void bajaUsuario() {
        System.out.println("\n--- Baja de Usuario ---");

        listarUsuarios();

        System.out.print("Ingrese el ID del usuario a eliminar: ");
        Long id = leerLong();

        Optional<Usuario> usuarioOptional =
                usuarioRepository.buscarPorId(id);

        if (usuarioOptional.isEmpty()
                || usuarioOptional.get().isEliminado()) {

            System.out.println("Error: no existe un usuario activo con ese ID.");
            return;
        }

        Usuario usuario = usuarioOptional.get();

        usuarioRepository.eliminarLogico(id);

        System.out.println("Usuario dado de baja correctamente: "
                + usuario.getNombre() + " "
                + usuario.getApellido());
    }

    private static void buscarUsuarioPorMail() {
        System.out.println("\n--- Buscar Usuario por Mail ---");

        System.out.print("Ingrese mail: ");
        String mail = scanner.nextLine().trim();

        Optional<Usuario> usuarioOptional =
                usuarioRepository.buscarPorMail(mail);

        if (usuarioOptional.isEmpty()) {
            System.out.println("No existe un usuario activo con ese mail.");
            return;
        }

        Usuario usuario = usuarioOptional.get();

        System.out.println("Usuario encontrado:");
        System.out.println("ID: " + usuario.getId());
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Apellido: " + usuario.getApellido());
        System.out.println("Mail: " + usuario.getMail());
        System.out.println("Celular: " + usuario.getCelular());
        System.out.println("Rol: " + usuario.getRol());
    }

    private static void altaPedido() {
        System.out.println("\n--- Alta de Pedido ---");

        List<Usuario> usuarios = usuarioRepository.listarActivos();

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios activos. Debe crear un usuario primero.");
            return;
        }

        System.out.println("\n--- Usuarios activos ---");
        for (Usuario usuario : usuarios) {
            System.out.println("ID: " + usuario.getId()
                    + " | " + usuario.getNombre() + " " + usuario.getApellido()
                    + " | Mail: " + usuario.getMail());
        }

        System.out.print("Ingrese el ID del usuario: ");
        Long idUsuario = leerLong();

        Optional<Usuario> usuarioOptional = usuarioRepository.buscarPorId(idUsuario);

        if (usuarioOptional.isEmpty() || usuarioOptional.get().isEliminado()) {
            System.out.println("Error: no existe un usuario activo con ese ID.");
            return;
        }

        System.out.println("\nSeleccione forma de pago:");
        System.out.println("1. TARJETA");
        System.out.println("2. TRANSFERENCIA");
        System.out.println("3. EFECTIVO");
        System.out.print("Opción: ");

        int opcionPago = leerEntero();
        FormaPago formaPago;

        if (opcionPago == 1) {
            formaPago = FormaPago.TARJETA;
        } else if (opcionPago == 2) {
            formaPago = FormaPago.TRANSFERENCIA;
        } else if (opcionPago == 3) {
            formaPago = FormaPago.EFECTIVO;
        } else {
            System.out.println("Error: forma de pago inválida.");
            return;
        }

        Map<Long, Integer> productosSeleccionados = new LinkedHashMap<>();
        String continuar;

        do {
            System.out.println("\n--- Productos activos y disponibles ---");

            List<Producto> productos = productoRepository.listarActivos();
            boolean hayDisponibles = false;

            for (Producto producto : productos) {
                if (Boolean.TRUE.equals(producto.getDisponible())) {
                    hayDisponibles = true;
                    System.out.println("ID: " + producto.getId()
                            + " | Nombre: " + producto.getNombre()
                            + " | Precio: $" + producto.getPrecio()
                            + " | Stock: " + producto.getStock());
                }
            }

            if (!hayDisponibles) {
                System.out.println("No hay productos activos y disponibles.");
                return;
            }

            System.out.print("Ingrese ID del producto: ");
            Long idProducto = leerLong();

            Optional<Producto> productoOptional = productoRepository.buscarPorId(idProducto);

            if (productoOptional.isEmpty() || productoOptional.get().isEliminado()) {
                System.out.println("Error: no existe un producto activo con ese ID.");
            } else {
                Producto producto = productoOptional.get();

                if (!Boolean.TRUE.equals(producto.getDisponible())) {
                    System.out.println("Error: el producto no está disponible.");
                } else {
                    System.out.print("Ingrese cantidad: ");
                    int cantidad = leerEntero();

                    if (cantidad <= 0) {
                        System.out.println("Error: la cantidad debe ser mayor a 0.");
                    } else {
                        int cantidadActual = productosSeleccionados.getOrDefault(idProducto, 0);
                        int cantidadTotal = cantidadActual + cantidad;

                        if (producto.getStock() < cantidadTotal) {
                            System.out.println("Error: stock insuficiente. Stock disponible: " + producto.getStock());
                        } else {
                            productosSeleccionados.put(idProducto, cantidadTotal);
                            System.out.println("Producto agregado al pedido.");
                        }
                    }
                }
            }

            System.out.print("¿Desea agregar otro producto? (S/N): ");
            continuar = scanner.nextLine().trim();

        } while (continuar.equalsIgnoreCase("S"));

        if (productosSeleccionados.isEmpty()) {
            System.out.println("Error: el pedido debe tener al menos un detalle.");
            return;
        }

        EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager();

        try {
            em.getTransaction().begin();

            Usuario usuarioGestionado = em.find(Usuario.class, idUsuario);

            if (usuarioGestionado == null || usuarioGestionado.isEliminado()) {
                throw new RuntimeException("Usuario inválido.");
            }

            Pedido pedido = Pedido.builder()
                    .fecha(LocalDate.now())
                    .estado(Estado.PENDIENTE)
                    .total(0.0)
                    .formaPago(formaPago)
                    .detalles(new HashSet<>())
                    .build();

            for (Map.Entry<Long, Integer> entry : productosSeleccionados.entrySet()) {
                Long idProducto = entry.getKey();
                Integer cantidad = entry.getValue();

                Producto productoGestionado = em.find(Producto.class, idProducto);

                if (productoGestionado == null || productoGestionado.isEliminado()) {
                    throw new RuntimeException("Producto inválido.");
                }

                if (!Boolean.TRUE.equals(productoGestionado.getDisponible())) {
                    throw new RuntimeException("Producto no disponible.");
                }

                if (productoGestionado.getStock() < cantidad) {
                    throw new RuntimeException("Stock insuficiente.");
                }

                pedido.addDetallePedido(cantidad, productoGestionado);
                productoGestionado.setStock(productoGestionado.getStock() - cantidad);
            }

            pedido.calcularTotal();

            usuarioGestionado.agregarPedido(pedido);

            em.persist(pedido);

            em.getTransaction().commit();

            System.out.println("\nPedido creado correctamente.");
            System.out.println("ID generado: " + pedido.getId());
            System.out.println("Fecha: " + pedido.getFecha());
            System.out.println("Usuario: " + usuarioGestionado.getNombre() + " " + usuarioGestionado.getApellido());
            System.out.println("Forma de pago: " + pedido.getFormaPago());
            System.out.println("Estado: " + pedido.getEstado());
            System.out.println("Total: $" + pedido.getTotal());

            System.out.println("\nDetalle:");
            for (DetallePedido detalle : pedido.getDetalles()) {
                System.out.println("- " + detalle.getProducto().getNombre()
                        + " | Cantidad: " + detalle.getCantidad()
                        + " | Subtotal: $" + detalle.getSubtotal());
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            System.out.println("Error al crear el pedido. No se guardó ningún cambio.");
            System.out.println("Detalle: " + e.getMessage());

        } finally {
            em.close();
        }
    }

    private static void modificarEstadoPedido() {
        System.out.println("\n--- Modificar Estado de Pedido ---");

        listarPedidos();

        System.out.print("Ingrese el ID del pedido: ");
        Long id = leerLong();

        Optional<Pedido> pedidoOptional = pedidoRepository.buscarPorId(id);

        if (pedidoOptional.isEmpty() || pedidoOptional.get().isEliminado()) {
            System.out.println("Error: no existe un pedido activo con ese ID.");
            return;
        }

        Pedido pedido = pedidoOptional.get();

        System.out.println("Estado actual: " + pedido.getEstado());

        System.out.println("Seleccione nuevo estado:");
        System.out.println("1. PENDIENTE");
        System.out.println("2. CONFIRMADO");
        System.out.println("3. TERMINADO");
        System.out.println("4. CANCELADO");
        System.out.print("Opción: ");

        int opcion = leerEntero();

        Estado nuevoEstado;

        if (opcion == 1) {
            nuevoEstado = Estado.PENDIENTE;
        } else if (opcion == 2) {
            nuevoEstado = Estado.CONFIRMADO;
        } else if (opcion == 3) {
            nuevoEstado = Estado.TERMINADO;
        } else if (opcion == 4) {
            nuevoEstado = Estado.CANCELADO;
        } else {
            System.out.println("Error: estado inválido.");
            return;
        }

        pedido.setEstado(nuevoEstado);

        pedidoRepository.guardar(pedido);

        System.out.println("Estado del pedido modificado correctamente.");
        System.out.println("Pedido ID: " + pedido.getId());
        System.out.println("Nuevo estado: " + pedido.getEstado());
    }

    private static void bajaPedido() {
        System.out.println("\n--- Baja de Pedido ---");

        listarPedidos();

        System.out.print("Ingrese el ID del pedido a dar de baja: ");
        Long id = leerLong();

        Optional<Pedido> pedidoOptional = pedidoRepository.buscarPorId(id);

        if (pedidoOptional.isEmpty() || pedidoOptional.get().isEliminado()) {
            System.out.println("Error: no existe un pedido activo con ese ID.");
            return;
        }

        Pedido pedido = pedidoOptional.get();

        boolean eliminado = pedidoRepository.eliminarLogico(id);

        if (!eliminado) {
            System.out.println("Error: no se pudo dar de baja el pedido.");
            return;
        }

        System.out.println("Pedido dado de baja correctamente.");
        System.out.println("ID: " + pedido.getId());
        System.out.println("Total: $" + pedido.getTotal());
    }

    private static void listarPedidos() {
        System.out.println("\n--- Listado de Pedidos ---");

        List<Pedido> pedidos = pedidoRepository.listarActivos();

        if (pedidos.isEmpty()) {
            System.out.println("No existen pedidos activos.");
            return;
        }

        List<Usuario> usuarios = usuarioRepository.listarActivos();

        for (Pedido pedido : pedidos) {

            String nombreUsuario = "Sin usuario";

            for (Usuario usuario : usuarios) {

                List<Pedido> pedidosDelUsuario =
                        pedidoRepository.buscarPorUsuario(usuario.getId());

                for (Pedido pedidoUsuario : pedidosDelUsuario) {
                    if (pedidoUsuario.getId().equals(pedido.getId())) {
                        nombreUsuario = usuario.getNombre() + " " + usuario.getApellido();
                        break;
                    }
                }

                if (!nombreUsuario.equals("Sin usuario")) {
                    break;
                }
            }

            System.out.println("-----------------------------------");
            System.out.println("ID Pedido: " + pedido.getId());
            System.out.println("Fecha: " + pedido.getFecha());
            System.out.println("Usuario: " + nombreUsuario);
            System.out.println("Forma de Pago: " + pedido.getFormaPago());
            System.out.println("Estado: " + pedido.getEstado());
            System.out.println("Total: $" + pedido.getTotal());
        }
    }

    private static void buscarPedidosPorUsuario() {
        System.out.println("\n--- Pedidos por Usuario ---");

        List<Usuario> usuarios = usuarioRepository.listarActivos();

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios activos registrados.");
            return;
        }

        System.out.println("\n--- Usuarios activos ---");
        for (Usuario usuario : usuarios) {
            System.out.println("ID: " + usuario.getId()
                    + " | " + usuario.getNombre() + " " + usuario.getApellido()
                    + " | Mail: " + usuario.getMail());
        }

        System.out.print("Ingrese el ID del usuario: ");
        Long idUsuario = leerLong();

        Optional<Usuario> usuarioOptional = usuarioRepository.buscarPorId(idUsuario);

        if (usuarioOptional.isEmpty() || usuarioOptional.get().isEliminado()) {
            System.out.println("Error: no existe un usuario activo con ese ID.");
            return;
        }

        Usuario usuario = usuarioOptional.get();

        List<Pedido> pedidos = pedidoRepository.buscarPorUsuario(idUsuario);

        if (pedidos.isEmpty()) {
            System.out.println("El usuario seleccionado no tiene pedidos activos.");
            return;
        }

        System.out.println("\nPedidos activos de "
                + usuario.getNombre() + " "
                + usuario.getApellido() + ":");

        for (Pedido pedido : pedidos) {
            System.out.println("-----------------------------------");
            System.out.println("ID Pedido: " + pedido.getId());
            System.out.println("Fecha: " + pedido.getFecha());
            System.out.println("Estado: " + pedido.getEstado());
            System.out.println("Forma de Pago: " + pedido.getFormaPago());
            System.out.println("Total: $" + pedido.getTotal());
        }
    }

    private static void buscarPedidosPorEstado() {
        System.out.println("\n--- Pedidos por Estado ---");

        System.out.println("Seleccione estado:");
        System.out.println("1. PENDIENTE");
        System.out.println("2. CONFIRMADO");
        System.out.println("3. TERMINADO");
        System.out.println("4. CANCELADO");
        System.out.print("Opción: ");

        int opcion = leerEntero();

        Estado estado;

        if (opcion == 1) {
            estado = Estado.PENDIENTE;
        } else if (opcion == 2) {
            estado = Estado.CONFIRMADO;
        } else if (opcion == 3) {
            estado = Estado.TERMINADO;
        } else if (opcion == 4) {
            estado = Estado.CANCELADO;
        } else {
            System.out.println("Error: estado inválido.");
            return;
        }

        List<Pedido> pedidos = pedidoRepository.buscarPorEstado(estado);

        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos activos con estado " + estado + ".");
            return;
        }

        System.out.println("\nPedidos con estado " + estado + ":");

        for (Pedido pedido : pedidos) {
            System.out.println("-----------------------------------");
            System.out.println("ID Pedido: " + pedido.getId());
            System.out.println("Fecha: " + pedido.getFecha());
            System.out.println("Total: $" + pedido.getTotal());
        }
    }

    private static void reporteProductosPorCategoria() {
        System.out.println("\n--- Reporte: Productos por Categoría ---");

        List<Categoria> categorias = categoriaRepository.listarActivos();

        if (categorias.isEmpty()) {
            System.out.println("No hay categorías activas registradas.");
            return;
        }

        System.out.println("\n--- Categorías activas ---");
        for (Categoria categoria : categorias) {
            System.out.println("ID: " + categoria.getId()
                    + " | Nombre: " + categoria.getNombre());
        }

        System.out.print("Ingrese el ID de la categoría: ");
        Long idCategoria = leerLong();

        Optional<Categoria> categoriaOptional =
                categoriaRepository.buscarPorId(idCategoria);

        if (categoriaOptional.isEmpty()
                || categoriaOptional.get().isEliminado()) {
            System.out.println("Error: no existe una categoría activa con ese ID.");
            return;
        }

        List<Producto> productos =
                productoRepository.buscarPorCategoria(idCategoria);

        if (productos.isEmpty()) {
            System.out.println("No hay productos activos en esa categoría.");
            return;
        }

        System.out.println("\nProductos de la categoría: "
                + categoriaOptional.get().getNombre());

        for (Producto producto : productos) {
            System.out.println("-----------------------------------");
            System.out.println("ID: " + producto.getId());
            System.out.println("Nombre: " + producto.getNombre());
            System.out.println("Precio: $" + producto.getPrecio());
            System.out.println("Stock: " + producto.getStock());
        }
    }

    private static void reportePedidosPorUsuario() {
        System.out.println("\n--- Reporte: Pedidos por Usuario ---");

        List<Usuario> usuarios = usuarioRepository.listarActivos();

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios activos registrados.");
            return;
        }

        System.out.println("\n--- Usuarios activos ---");
        for (Usuario usuario : usuarios) {
            System.out.println("ID: " + usuario.getId()
                    + " | " + usuario.getNombre() + " " + usuario.getApellido()
                    + " | Mail: " + usuario.getMail());
        }

        System.out.print("Ingrese el ID del usuario: ");
        Long idUsuario = leerLong();

        Optional<Usuario> usuarioOptional =
                usuarioRepository.buscarPorId(idUsuario);

        if (usuarioOptional.isEmpty()
                || usuarioOptional.get().isEliminado()) {

            System.out.println("Error: no existe un usuario activo con ese ID.");
            return;
        }

        List<Pedido> pedidos =
                pedidoRepository.buscarPorUsuario(idUsuario);

        if (pedidos.isEmpty()) {
            System.out.println("El usuario seleccionado no tiene pedidos activos.");
            return;
        }

        System.out.println("\nPedidos de "
                + usuarioOptional.get().getNombre()
                + " "
                + usuarioOptional.get().getApellido());

        for (Pedido pedido : pedidos) {

            System.out.println("-----------------------------------");
            System.out.println("ID Pedido: " + pedido.getId());
            System.out.println("Fecha: " + pedido.getFecha());
            System.out.println("Estado: " + pedido.getEstado());
            System.out.println("Forma de Pago: " + pedido.getFormaPago());
            System.out.println("Total: $" + pedido.getTotal());
        }
    }

    private static void reportePedidosPorEstado() {
        System.out.println("\n--- Reporte: Pedidos por Estado ---");

        System.out.println("Seleccione estado:");
        System.out.println("1. PENDIENTE");
        System.out.println("2. CONFIRMADO");
        System.out.println("3. TERMINADO");
        System.out.println("4. CANCELADO");
        System.out.print("Opción: ");

        int opcion = leerEntero();

        Estado estado;

        if (opcion == 1) {
            estado = Estado.PENDIENTE;
        } else if (opcion == 2) {
            estado = Estado.CONFIRMADO;
        } else if (opcion == 3) {
            estado = Estado.TERMINADO;
        } else if (opcion == 4) {
            estado = Estado.CANCELADO;
        } else {
            System.out.println("Error: estado inválido.");
            return;
        }

        List<Pedido> pedidos = pedidoRepository.buscarPorEstado(estado);

        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos activos con estado " + estado + ".");
            return;
        }

        List<Usuario> usuarios = usuarioRepository.listarActivos();

        System.out.println("\nPedidos con estado " + estado + ":");

        for (Pedido pedido : pedidos) {
            String nombreUsuario = "Sin usuario";

            for (Usuario usuario : usuarios) {
                List<Pedido> pedidosDelUsuario =
                        pedidoRepository.buscarPorUsuario(usuario.getId());

                for (Pedido pedidoUsuario : pedidosDelUsuario) {
                    if (pedidoUsuario.getId().equals(pedido.getId())) {
                        nombreUsuario = usuario.getNombre() + " " + usuario.getApellido();
                        break;
                    }
                }

                if (!nombreUsuario.equals("Sin usuario")) {
                    break;
                }
            }

            System.out.println("-----------------------------------");
            System.out.println("ID Pedido: " + pedido.getId());
            System.out.println("Fecha: " + pedido.getFecha());
            System.out.println("Usuario: " + nombreUsuario);
            System.out.println("Total: $" + pedido.getTotal());
        }
    }

    private static void reporteTotalFacturado() {
        System.out.println("\n--- Reporte: Total Facturado ---");

        List<Pedido> pedidosTerminados =
                pedidoRepository.buscarPorEstado(Estado.TERMINADO);

        double totalFacturado = pedidosTerminados.stream()
                .mapToDouble(pedido -> pedido.getTotal() != null ? pedido.getTotal() : 0.0)
                .sum();

        System.out.println("Total facturado: "
                + String.format(Locale.US, "$%.2f", totalFacturado));
    }


    //Lee un número entero.
    //Si el usuario escribe texto u otro valor inválido, vuelve a pedirlo.
    private static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Debe ingresar un número válido: ");
            scanner.nextLine();
        }

        int numero = scanner.nextInt();
        scanner.nextLine(); //Limpia el salto de línea pendiente.
        return numero;
    }

    //Lee un número Long.
    //Lo usamos para IDs, porque los IDs de las entidades son Long.
    private static Long leerLong() {
        while (!scanner.hasNextLong()) {
            System.out.print("Debe ingresar un ID válido: ");
            scanner.nextLine();
        }

        Long numero = scanner.nextLong();
        scanner.nextLine(); //Limpia el salto de línea pendiente.
        return numero;
    }

    //Lee un número decimal.
    //Lo usamos para ingresar precios.
    private static Double leerDouble() {

        while (!scanner.hasNextDouble()) {
            System.out.print("Debe ingresar un número válido: ");
            scanner.nextLine();
        }

        Double numero = scanner.nextDouble();
        scanner.nextLine(); //Limpia el salto de línea pendiente.

        return numero;
    }


}