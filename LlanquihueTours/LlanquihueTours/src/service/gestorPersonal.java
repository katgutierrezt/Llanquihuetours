/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Direccion;
import model.Empleado;
/**
 *
 * @author katae;
 */
public class gestorPersonal {
    private final List<Empleado> empleados = new ArrayList<>();

    public void cargarDesdeArchivo(String rutaArchivo) {
        empleados.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int fila = 0;
            while ((linea = br.readLine()) != null) {
                fila++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length < 8) {
                    System.out.println("Fila " + fila + " omitida: faltan datos.");
                    continue;
                }
                try {
                    String rut = partes[0].trim();
                    String nombre = partes[1].trim();
                    String correo = partes[2].trim();
                    String calle = partes[3].trim();
                    int numero = Integer.parseInt(partes[4].trim());
                    String ciudad = partes[5].trim();
                    String cargo = partes[6].trim();
                    double sueldo = Double.parseDouble(partes[7].trim());

                    Direccion dir = new Direccion(calle, numero, ciudad);
                    Empleado emp = new Empleado(rut, nombre, correo, dir, cargo, sueldo);
                    empleados.add(emp);
                } catch (NumberFormatException e) {
                    System.out.println("Fila " + fila + " omitida: numero o sueldo invalido.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Fila " + fila + " omitida: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo '" + rutaArchivo + "': " + e.getMessage());
        }
    }

    public void mostrarTodos() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados cargados.");
            return;
        }
        for (Empleado emp : empleados) {
            System.out.println(emp);
        }
    }

    public void buscarPorTexto(String criterio) {
        if (criterio == null || criterio.trim().isEmpty()) {
            System.out.println("Ingresa un criterio de busqueda.");
            return;
        }
        String filtro = criterio.trim().toLowerCase();
        boolean encontrado = false;
        for (Empleado emp : empleados) {
            if (emp.getNombre().toLowerCase().contains(filtro)
                    || emp.getCargo().toLowerCase().contains(filtro)
                    || emp.getDireccion().getCiudad().toLowerCase().contains(filtro)) {
                System.out.println(emp);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron coincidencias para: " + criterio);
        }
    }
}
