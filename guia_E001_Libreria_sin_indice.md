# 📚 Guía de Descarga y Puesta en Marcha
## Proyecto `E001_Libreria`

En este documento voy a explicar cómo descargar el proyecto desde GitHub y ponerlo en marcha en un ordenador.

La idea es que cualquiera pueda seguir los pasos, aunque no haya utilizado nunca Git o la consola de comandos. No hace falta configurar ninguna cuenta ni subir modificaciones a GitHub: solamente descargar el proyecto y ejecutarlo.

---



## 📚 1. Antes de empezar

Antes de ponernos con la descarga, vamos a comprobar que tenemos instalados los dos programas que necesitamos.

| Programa | ¿Para qué sirve? |
|---|---|
| **Java (JDK 17 o superior)** | Es necesario para que la aplicación pueda arrancar. |
| **Git** | Lo utilizaremos para descargar el proyecto desde GitHub y mantenerlo actualizado. |

### ☕ Comprobar si tenemos Java instalado

Para comprobarlo:

1. Abrimos una ventana de **CMD**.
2. Escribimos el siguiente comando y pulsamos `Enter`:

   ```bash
   java -version
   ```

3. Si aparece un número de versión, por ejemplo 17 o 21, significa que Java ya está instalado.

Si no lo tenemos, podemos descargarlo desde [adoptium.net](https://adoptium.net/).

### 🔧 Comprobar si tenemos Git instalado

Podemos comprobarlo de dos formas:

- Abrimos CMD y escribimos `git --version`.
- Hacemos clic derecho en el Escritorio o dentro de una carpeta. Si aparece la opción **Open Git Bash here**, también significa que Git está instalado.

Si no lo tenemos, podemos descargarlo desde [git-scm.com/downloads](https://git-scm.com/downloads). Durante la instalación podemos dejar las opciones que vienen por defecto y pulsar **Next / Siguiente**.

### 💡 Algunos consejos para utilizar Git Bash

- Para pegar comandos, podemos utilizar `Shift + Insert` (`Ins + Mayús`) o hacer clic derecho y seleccionar **Paste**. En algunas configuraciones `Ctrl + V` no funciona.
- Si aparece una pantalla con muchos símbolos `~` a la izquierda, seguramente se ha abierto un editor de texto de la consola. Para salir sin guardar, pulsamos `Esc`, escribimos `:q!` y pulsamos `Enter`.
- Si queremos guardar y salir de ese editor, escribimos `:wq`.
- Antes de ejecutar un comando, conviene comprobar que no se haya pegado ningún número o texto por error.

---

## 📥 2. Descargar el proyecto desde GitHub

Ahora vamos a descargar el proyecto y guardarlo en nuestro ordenador.

1. Creamos una carpeta donde queramos guardar nuestros proyectos. Por ejemplo, podemos crear una llamada `Proyectos` en el Escritorio.
2. Entramos dentro de esa carpeta.
3. Hacemos clic derecho en un espacio vacío y seleccionamos **Open Git Bash here**. En Windows 11 puede aparecer dentro de **Mostrar más opciones**.
4. En la ventana que se abre, escribimos o pegamos este comando:

   ```bash
   git clone https://github.com/jura127/E001_Libreria.git
   ```

5. Pulsamos `Enter` y esperamos a que termine la descarga.

Cuando vuelva a aparecer el cursor, tendremos una carpeta llamada `E001_Libreria` con todos los archivos del proyecto.

---

## ⚙️ 3. Arrancar el proyecto

Una vez descargado, ya podemos poner en marcha la aplicación.

Tenemos dos formas de hacerlo. La **opción A** es la más rápida, porque no hace falta abrir ningún programa de programación.

### 🅰️ Opción A: arrancar desde la consola

1. Entramos en la carpeta que acabamos de descargar: `E001_Libreria`.
2. Hacemos clic derecho dentro de ella y seleccionamos **Open Git Bash here**. También podemos abrir una ventana de CMD en esa misma ruta.
3. Ejecutamos el comando que corresponda a nuestro sistema operativo.

**En Windows:**

```bash
./mvnw.cmd spring-boot:run
```

**En Mac o Linux:**

```bash
./mvnw spring-boot:run
```

4. La primera vez puede tardar entre 30 segundos y 1 minuto, ya que se tienen que descargar automáticamente las librerías necesarias de Spring.
5. Cuando aparezca un mensaje parecido al siguiente, sabremos que la aplicación se ha iniciado correctamente:

   ```text
   Started E001LibreriaApplication in X.XXX seconds
   ```

> **⚠️ Importante:** no debemos cerrar la ventana de la consola mientras estemos utilizando la aplicación.

### 🅱️ Opción B: arrancar desde un editor

También podemos abrir el proyecto desde **Eclipse**, **Spring Tool Suite** o **IntelliJ IDEA**.

1. Abrimos el editor que vayamos a utilizar.
2. Accedemos al menú superior:
   - En **Eclipse / Spring Tool Suite**: `File` → `Import...`
   - En **IntelliJ IDEA**: `File` → `Open...`
3. Si utilizamos Eclipse o Spring Tool Suite, seleccionamos `Maven` → `Existing Maven Projects` y pulsamos **Next**.
4. Pulsamos **Browse...**, buscamos la carpeta `E001_Libreria` que hemos descargado y la seleccionamos.
5. Pulsamos **Finish** y esperamos a que el editor termine de cargar las dependencias.
6. En el panel del proyecto, buscamos el archivo siguiendo esta ruta:

   ```text
   src/main/java
   └── com.ipartek
       └── E001LibreriaApplication.java
   ```

7. Hacemos clic derecho sobre `E001LibreriaApplication.java` y seleccionamos:

   `Run As` → `Spring Boot App`

---

## 🌐 4. Abrir la aplicación en el navegador

Cuando la consola indique que la aplicación se ha iniciado correctamente, ya podemos abrirla.

1. Abrimos el navegador que utilicemos normalmente (Chrome, Edge, Firefox, etc.).
2. Escribimos esta dirección en la barra superior:

   ```text
   http://localhost:8080
   ```

3. Pulsamos `Enter` y ya podremos navegar por la aplicación y probar sus funciones.

---

## ⏹️ 5. Detener la aplicación

Cuando terminemos de utilizar el proyecto, podemos detenerlo dependiendo de cómo lo hayamos arrancado.

- **Si hemos utilizado la consola (opción A):** hacemos clic dentro de la ventana y pulsamos `Ctrl + C`. Si aparece una confirmación, pulsamos `S` o `Y` y después `Enter`.
- **Si hemos utilizado el editor (opción B):** pulsamos el botón cuadrado rojo (**Stop**) que aparece en la pestaña `Console`, en la parte inferior.

---

## 🔄 6. Descargar cambios nuevos

Si más adelante actualizo el proyecto en GitHub, no hace falta borrar la carpeta ni volver a descargarlo desde el principio.

Para tener los últimos cambios en nuestro ordenador:

1. Entramos en la carpeta `E001_Libreria`.
2. Hacemos clic derecho dentro de ella y abrimos **Git Bash here**.
3. Escribimos el siguiente comando y pulsamos `Enter`:

   ```bash
   git pull origin main
   ```

4. Esperamos a que Git termine de descargar e integrar los cambios.

Así tendremos actualizada la copia del proyecto que tenemos en nuestro ordenador.

> **💡 A tener en cuenta:** `git pull` descarga los cambios de GitHub a nuestro ordenador. No sube modificaciones ni cambia el repositorio de GitHub.

---

## ✅ ¡Ya estaría!

Con estos pasos tendremos descargado y listo para ejecutar el proyecto `E001_Libreria`.

**Repositorio de GitHub:**

🔗 [E001_Libreria](https://github.com/jura127/E001_Libreria)

---

*Fin de la guía.*
