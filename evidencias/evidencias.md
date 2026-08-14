**Evidencia 4**

*@RestController:* marca la clase como controlador que devuelve datos (no vistas HTML) directamente en el cuerpo de la respuesta.

*@GetMapping("/productos"):* asocia peticiones GET a esa ruta con este método.

----------------------------------------------------------------------------------------------------------------------------------------------
**Evidencia 6**

*Ubicación y Paquete (package co.edu.sena.inventario.model):*
Organizamos la clase dentro del paquete model (Modelo). En la arquitectura MVC (Modelo-Vista-Controlador), este paquete representa la capa de datos de nuestra aplicación.

*Atributos y Encapsulamiento (private):*
Definimos los atributos del producto agropecuario (como Bulto de Papa, Abono Orgánico, Cántara de Leche, etc.):

id (Long): Identificador único numérico del producto.

nombre (String): Nombre del producto agropecuario.

precio (Double): Precio decimal del producto.

cantidad (Integer): Unidades disponibles en stock.

Aplicamos el principio de encapsulamiento declarándolos como private, lo que impide que otras clases modifiquen estos datos de forma directa.

*Constructor:*
Nos permite instanciar (crear) un objeto Producto pasando todos sus datos iniciales de una sola vez.

*Métodos Getters y Setters:*
Los Getters sirven para consultar o leer los valores del producto de forma segura.

Los Setters permiten actualizar los valores (como cambiar el precio o la cantidad) cuando sea necesario.
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------
**Evidencia 9**

*Explicación Modelo-Municipio.java*
-Es una clase Java normal (POCO/POJO), sin ninguna anotación de Spring — no necesita nada especial, porque Spring solo la va a usar como "molde de datos".

-Los atributos son private: nadie fuera de la clase puede modificarlos directamente (encapsulamiento).

-El constructor obliga a que cada Municipio se cree ya con sus datos completos.

-Los métodos get...() son los que le permiten a Spring (por detrás, usando una librería llamada Jackson) leer los valores y convertirlos a JSON. Sin estos getters, el JSON saldría vacío {}.

*Explicacion controller-Municipiocontroller.java*

-@RestController: le dice a Spring "esta clase responde peticiones HTTP y devuelve datos (JSON), no páginas HTML".

-@RequestMapping("/municipios"): es el prefijo común para todos los endpoints de esta clase. Por eso los métodos de abajo no repiten /municipios.

-List.of(...): crea una lista fija (no editable) en memoria con 3 municipios — cumple el mínimo pedido.

-@GetMapping (sin nada más) en listarMunicipios(): responde a GET /municipios y devuelve toda la lista. Spring convierte automáticamente esa List<Municipio> en un arreglo JSON.

-@GetMapping("/{id}") en buscarMunicipio(): {id} es una variable de ruta; @PathVariable Long id captura lo que el usuario escriba ahí (ej. /municipios/2 → id = 2) y lo convierte a Long.

-El for recorre la lista comparando cada municipio.getId() con el id recibido; si coincide, retorna ese objeto (Spring lo serializa a JSON automáticamente).

-Si no encuentra nada, retorna null — en un proyecto real esto debería devolver un 404 en vez de null, pero para este taller es aceptable tal como se hizo con Producto.