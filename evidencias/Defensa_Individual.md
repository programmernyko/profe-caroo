# Defensa Individual 

### 1. ¿Qué problema resuelve Spring Boot?
Elimina la configuración manual y tediosa que requería el Spring Framework tradicional (servidores, XML, dependencias). Con Spring Boot puedes levantar una aplicación web funcional en minutos, con un servidor Tomcat ya incluido, sin instalar nada aparte.

### 2. ¿Qué es una API?
Es un conjunto de reglas y puntos de entrada (endpoints) que permite que un programa se comunique con otro. En este taller, es la puerta de entrada para que cualquier sistema (navegador, app móvil, otro backend) consulte los productos o municipios sin necesidad de conocer el código Java interno.

### 3. ¿Qué es un endpoint?
Es una URL específica de la API asociada a una acción concreta. Por ejemplo `/municipios` es el endpoint para listar todos los municipios, y `/municipios/1` es el endpoint para consultar uno en particular.

### 4. ¿Qué hace un Controller?
Recibe las peticiones HTTP que llegan al servidor, decide qué lógica ejecutar según la ruta y el método (GET, POST, etc.), y devuelve una respuesta — en este caso, objetos Java convertidos automáticamente a JSON.

### 5. ¿Qué diferencia existe entre Java y Spring Boot?
Java es el lenguaje de programación: la sintaxis, las clases, los métodos. Spring Boot es un framework construido sobre Java que añade funcionalidades listas para usar (servidor web, manejo de peticiones HTTP, conversión a JSON) para que no tengas que programar todo eso desde cero.

### 6. ¿Qué es JSON?
Es un formato de texto para representar datos de forma estructurada (pares clave-valor), fácil de leer tanto por humanos como por máquinas. Es el formato estándar en el que las APIs REST devuelven información.

### 7. ¿Qué significa serializar?
Es el proceso de convertir un objeto de Java (como un `Municipio` en memoria) en una representación de texto, en este caso JSON, para poder enviarlo a través de la red. Spring Boot lo hace automáticamente detrás de escena.

### 8. ¿Qué significa GET?
Es un método HTTP que se usa para **solicitar/leer** información del servidor sin modificarla. Es de solo lectura.

### 9. ¿Qué función cumple Git?
Es un sistema de control de versiones: guarda un historial de todos los cambios hechos al código en tu computador, permitiendo volver atrás, comparar versiones o trabajar en paralelo sin perder trabajo.

### 10. ¿Qué diferencia existe entre Git y GitHub?
Git es la herramienta que funciona localmente en tu máquina. GitHub es un servicio en la nube que aloja repositorios de Git remotamente, permitiendo compartir el código, colaborar con otros y tener respaldo fuera de tu computador.

### 11. ¿Qué es un commit?
Es una "fotografía" del estado del proyecto en un momento dado, con un mensaje que describe qué cambió. Cada commit queda guardado en el historial de Git.

### 12. ¿Qué hace git push?
Envía los commits que tienes guardados localmente hacia el repositorio remoto (en GitHub), para que queden publicados y disponibles ahí.

### 13. ¿Qué significa origin?
Es el nombre por defecto (un alias) que Git le da a la URL del repositorio remoto al que apunta tu proyecto. En vez de escribir la URL completa cada vez, usas `origin`.

### 14. ¿Qué significa main?
Es el nombre de la rama (branch) principal del repositorio, donde normalmente vive la versión estable/definitiva del proyecto.

### 15. Explique el recorrido completo de GET /productos/2.
El cliente (navegador o Postman) envía una petición HTTP GET a `http://localhost:8080/productos/2`. Esa petición llega al servidor Tomcat embebido, que la pasa a Spring Boot. Spring Boot revisa sus rutas registradas y encuentra que coincide con el método `buscarProducto` del `ProductoController` (gracias a `@RequestMapping("/productos")` + `@GetMapping("/{id}")`). El valor `2` se captura mediante `@PathVariable Long id`. El método recorre la lista de productos, encuentra el que tiene `id = 2`, y lo retorna como objeto Java. Spring Boot serializa ese objeto `Producto` a formato JSON automáticamente, y el servidor envía esa respuesta JSON de vuelta al cliente.