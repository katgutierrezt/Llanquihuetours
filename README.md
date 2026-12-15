[README.md.txt](https://github.com/user-attachments/files/34603182/README.md.txt)
![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Semana 8 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** [Katalina Gutierrez]
- **Sección:** [Escribe aquí tu sección]
- **Carrera:** Analista Programador Computacional
- **Sede:** [Online]

Aplicación desarrollada en **Java** utilizando **Apache NetBeans** para gestionar entidades operativas de la agencia turística **Llanquihue Tour**, aplicando interfaces, herencia, polimorfismo (`instanceof`), colecciones dinámicas (`List` / `ArrayList`) e interfaz gráfica con Swing (`JFrame`).

## Estructura del Proyecto

* `app`: Clase principal (`Main.java`) encargada de coordinar la ejecución y el flujo de prueba.
* `model`: Jerarquía de entidades y contrato (`Registrable`, `Direccion`, `Persona`, `Empleado`, `GuiaTuristico`, `Vehiculo`).
* `service`: Lógica de negocio y gestión de colecciones (`GestorEntidades`, `gestorPersonal`).
* `ui`: Interfaz gráfica con `JFrame` para el ingreso y visualización de entidades.

## Características Implementadas

* Implementación de la interfaz `Registrable` con métodos de resumen (`obtenerResumenTexto()` y `mostrarResumen()`).
* Almacenamiento polimórfico de entidades en `GestorEntidades` y validación de tipos en tiempo de ejecución mediante `instanceof`.
* Validaciones en constructores y *setters* para datos obligatorios y capacidades.
* Interfaz visual en Swing (`JFrame`) integrada con el gestor de entidades.

## Ejecución del Proyecto

1. Abre el proyecto **LlanquihueTours** en **Apache NetBeans**.
2. Verifica que no existan errores de compilación en los paquetes `model`, `service`, `ui` y `app`.
3. Ejecuta `app.Main` (clic derecho sobre `Main.java` > **Run File** o botón **Run** del proyecto).
