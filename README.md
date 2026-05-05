# Tic-Tac-D'oh

Implementación interactiva en consola del clásico Tres en Raya (Tic-Tac-Toe). Este proyecto demuestra la aplicación de principios de Arquitectura Limpia y la separación estricta entre la lógica de negocio y la interfaz de usuario.

### Funcionalidades

* **Motor de Juego Independiente:** Lógica de turnos, evaluación de tablero y condiciones de victoria totalmente desacopladas de la vista.
* **Validación Robusta:** Entrada de coordenadas segura mediante expresiones regulares (Regex) y prevención de movimientos no válidos.
* **Interfaz de Consola Avanzada:** Experiencia de usuario dinámica utilizando códigos de escape ANSI para limpieza de pantalla, renderizado a color y mensajes de estado.
* **Gestión Segura de Estados:** Prevención de *NullPointerExceptions* y manejo de entradas inválidas utilizando `Optional`.

### Tecnologías y Conceptos Aplicados

* **Java 17+:** Uso de `Records` para inmutabilidad, `Optional` y expresiones Switch.
* **POO Avanzada:** Encapsulamiento, validación en constructores e inyección de dependencias simple.
* **Arquitectura Limpia (Clean Architecture):** Separación de responsabilidades (SoC) aislando el dominio (`Board`, `Match`) de la presentación (`GameUI`).
* **Clean Code:** Funciones pequeñas, nombres descriptivos y flujos de control claros.

### Instalación
  
1. Clona el repositorio:
   ```bash
   git clone git@github.com:urmendizx/TicTacDoh.git
   ```

2. Compila y ejecuta:
   ```bash
   javac *.java
   java TicTacDoh
   ```
