AAPI REST para la Gestión de Tópicos

Esta API REST, construida con Spring Boot, permite llevar a cabo operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre tópicos, e incluye características de autenticación y almacenamiento de datos.

📌⬤
**Operaciones CRUD completas** para la gestión de temas.
**Validaciones de datos** conforme a las reglas de negocio establecidas.
**Persistencia** utilizando una base de datos H2 embebida.
**Autenticación básica** implementada con Spring Security.
**Arquitectura limpia** que sigue las mejores prácticas de REST.
**Manejo adecuado de errores** para una mejor experiencia de usuario.

🛠 ⬤
**Java 11 o superior**
**Spring Boot 2.7.x**
**Spring Data JPA**
**Base de datos H2**
**Spring Security**
**Lombok** (opcional, para reducir la repetición de código)
**Spring Validation**

🚀 ⬤
**JDK 11 o superior**
**Maven 3.8+**
**IDE de tu elección** (IntelliJ, Eclipse, VS Code, etc.)

 Instrucciones para la Configuración

1. **Clona el repositorio:**

  bash
   git clone [url-del-repositorio]
   

2. **Configura las propiedades de la aplicación** en `src/main/resources/application.properties`:

   ```properties
   spring.h2.console.enabled=true
   spring.datasource.url=jdbc:h2:mem:testdb
   spring.datasource.driverClassName=org.h2.Driver
   spring.datasource.username=sa
   spring.datasource.password=password
   ```

3. **Ejecuta la aplicación:**

   ```bash
   mvn spring-boot:run
   ```

4. **Acceso a la API**: La API utiliza autenticación HTTP básica. Para acceder a los endpoints protegidos, incluye las siguientes credenciales en tus solicitudes:

   - **Usuario**: user
   - **Contraseña**: password

Con esta configuración, podrás gestionar tópicos de manera eficiente y segura.
