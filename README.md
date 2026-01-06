# Ctrl+Alt+Quest

Una app desktop gamificada que convierte el uso de tu PC en una aventura RPG. Registra actividades, gana XP, completa misiones y derrota jefes.

## Tecnologías
- Backend: Spring Boot, JPA/Hibernate, H2 DB (local)
- Frontend: JavaFX (para UI interactiva y visualmente atractiva)
- Monitoreo: JNA para procesos de sistema
- Seguridad: Spring Security (login local)

## Setup
1. Clona el repo.
2. Abre en VS Code o IntelliJ.
3. Ejecuta `mvn clean install` para dependencias.
4. Exporta las credenciales de la base de datos:
   ```bash
   export DB_USER=tu_usuario
   export DB_PASSWORD=tu_password
   ```
5. (Opcional) Si usas perfiles de Spring, crea `src/main/resources/application-local.properties`
   con tus valores locales y activa el perfil `local` al ejecutar la app.
6. Lanza la app con `mvn spring-boot:run` o desde IDE.

## Pendiente
- Implementar monitoreo dinámico.
- UI con animaciones (e.g., progress bars animadas, pop-ups para misiones).
- Integración completa con BDD.

Para más, ve el documento original.
