# TECHLY — Android mobile-first starter

Proyecto Android nativo en Kotlin + Jetpack Compose. No utiliza Floot y puede editarse desde un teléfono mediante GitHub en el navegador o un editor móvil.

## Cómo compilar sin Android Studio en el teléfono

1. Crea un repositorio nuevo en GitHub llamado `TECHLY`.
2. Sube el contenido completo de esta carpeta a la rama `main`.
3. Abre la pestaña **Actions** del repositorio.
4. Ejecuta **Build TECHLY APK** con **Run workflow**, o espera a que termine el flujo tras subir cambios.
5. Abre la ejecución completada y descarga el artefacto `TECHLY-debug-apk`.
6. Descomprime el artefacto y abre `app-debug.apk` en tu Android para instalarlo.

GitHub Actions compila el APK en la nube. En el teléfono solo necesitas editar/subir código, descargar el APK e instalarlo. GitHub puede pedir habilitar Actions para el repositorio.

## Requisitos de compilación en la nube

- JDK 17
- Gradle 8.9
- Android SDK Platform 35
- Android Gradle Plugin 8.7.3

## Estado actual

- Kotlin + Jetpack Compose + Material 3.
- Navegación funcional entre Inicio, Videos, Comunidades, Crear y Perfil.
- Inicio con publicaciones de demostración.
- Las vistas de imagen y video son marcadores visuales; no reproducen medios.
- Videos no tienen autoplay en Inicio.
- Repositorio local de demostración, preparado para sustituirse por Supabase.

## Próxima etapa

1. Estado de interfaz y ViewModels.
2. Supabase Auth y perfiles.
3. Publicaciones reales y almacenamiento multimedia.
4. Feed mixto.
5. Comunidades públicas y privadas.
6. Videos verticales con Android Media3.

No agregues claves secretas de Supabase al repositorio. Para producción, usa variables/secretos y políticas RLS.
