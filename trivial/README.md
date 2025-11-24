# Trivial de JavaScript

Este es un sencillo proyecto de quiz o trivial sobre JavaScript, creado únicamente con HTML, CSS y JavaScript moderno (ES6+), sin dependencias de frameworks o librerías externas.

## Cómo Ejecutar Localmente

La forma más sencilla de probar el quiz es abrir el archivo `index.html` directamente en tu navegador web.

1.  Clona o descarga este repositorio.
2.  Navega a la carpeta del proyecto.
3.  Haz doble clic en el archivo `index.html`.

El navegador cargará el juego y utilizará los datos de las preguntas que están embebidos directamente en el archivo `app.js`. No se necesita un servidor web para que funcione de esta manera.

## Cómo Usar con `questions.json` (Servidor Local)

Para que el quiz cargue las preguntas desde el archivo externo `questions.json`, necesitas servir los archivos desde un servidor web local. Esto es necesario porque los navegadores modernos restringen las solicitudes `fetch()` a archivos locales por razones de seguridad (política de CORS).

Puedes usar cualquier servidor local. Una opción popular es `http-server` a través de Node.js.

1.  **Instala Node.js**: Si no lo tienes, descárgalo desde [nodejs.org](https://nodejs.org/).

2.  **Instala `http-server`**: Abre tu terminal o línea de comandos y ejecuta:
    ```sh
    npm install -g http-server
    ```

3.  **Inicia el servidor**: Navega a la carpeta de este proyecto en tu terminal y ejecuta:
    ```sh
    http-server
    ```

4.  **Abre el quiz en tu navegador**: La terminal te mostrará una dirección local, generalmente `http://127.0.0.1:8080`. Abre esa URL en tu navegador.

Al acceder de esta forma, el script `app.js` intentará cargar `questions.json`. Si tiene éxito, usará esas preguntas. Si falla (por ejemplo, si el archivo no se encuentra o hay un error de red), recurrirá automáticamente a las preguntas embebidas para garantizar que el quiz siempre funcione.
