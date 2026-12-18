[README.md.txt](https://github.com/user-attachments/files/34603182/README.md.txt)
![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** [Katalina Gutierrez]
- **Sección:** [Escribe aquí tu sección]
- **Carrera:** Analista Programador Computacional
- **Sede:** [Online]

 Aplicación desarrollada en **Java** utilizando **Apache NetBeans** para gestionar entidades operativas de la agencia turística, integrando programación orientada a objetos, lectura de archivos CSV e interfaz gráfica en Swing.

## Estructura del Proyecto

* `app`: Clase principal (`Main.java`) encargada de coordinar la carga inicial, el flujo de prueba en consola (búsqueda y listados) y el lanzamiento de la interfaz gráfica.
* `model`: Jerarquía de entidades y contrato (`Registrable`, `Direccion`, `Persona`, `Empleado`, `GuiaTuristico`, `Vehiculo`).
* `service`: Lógica de negocio, gestión de colecciones y lectura de datos (`GestorEntidades`, `gestorPersonal`).
* `uu`: Interfaz gráfica con `JFrame` (`vrntanaLlanquihue.java`) para la visualización y registro de entidades.
* `empleados.csv`: Archivo de datos utilizado para cargar el personal de la agencia al iniciar el sistema.

## Características Implementadas

* Implementación de la interfaz `Registrable` con métodos de resumen polimórfico.
* Almacenamiento y gestión de entidades en `GestorEntidades` y personal en `gestorPersonal` (incluyendo carga desde `empleados.csv` y búsqueda por texto).
* Validaciones en constructores, `setters` y cuadros de entrada para datos obligatorios.
* Interfaz visual en Swing (`vrntanaLlanquihue`) conectada directamente con los gestores del proyecto:
  * **Listar / Mostrar:** despliega el resumen actualizado de entidades en el área de texto.
  * **Registrar:** permite ingresar nuevas personas (RUT, nombre y correo) mediante cuadros de diálogo y actualiza la vista al instante.

## Ejecución del Proyecto

1. Abre el proyecto **LlanquihueTours** en **Apache NetBeans**.
2. Asegúrate de que el archivo `empleados.csv` esté en la raíz del proyecto y realiza un **Clean and Build**.
3. Ejecuta `app.Main` (clic derecho sobre `Main.java` > **Run File** o botón **Run** del proyecto).
4. Revisa la salida en consola y utiliza los botones **Listar / Mostrar** y **Registrar** en la ventana **Llanquihue Tour - EFT**.

