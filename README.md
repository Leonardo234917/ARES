# ARES AI - Android demo

Proyecto Android nativo (Kotlin) para generar una APK de prueba. Incluye una pantalla sencilla, servicio de micrófono en primer plano, detección experimental de la palabra "Ares" mediante el reconocedor de Android y respuestas habladas con Android Text-to-Speech.

**Limitaciones de esta versión:** no está conectada a un modelo de IA por Internet; las respuestas son de demostración. La voz masculina depende de que el motor de voz instalado en el teléfono ofrezca una voz masculina en español; Android no garantiza esa opción. El reconocimiento continuo depende del servicio de reconocimiento instalado y puede detenerse por restricciones del fabricante/Android. El servicio muestra una notificación persistente mientras el micrófono está activo.

## Generar la APK sin instalar Android Studio

1. Sube el contenido de esta carpeta a un repositorio de GitHub (por ejemplo, `ARES-Android`).
2. Abre la pestaña **Actions** del repositorio y selecciona **Build ARES APK**.
3. Pulsa **Run workflow** (si no se ejecutó automáticamente al subir los archivos).
4. Cuando el trabajo termine en verde, abre la ejecución y descarga el artefacto **ARES-debug-apk**.
5. Descomprime el artefacto en el teléfono e instala `app-debug.apk`. Android puede pedir permiso para instalar aplicaciones desde el navegador/gestor de archivos.

## Requisitos

- Android 8.0 (API 26) o superior.
- Permiso de micrófono y notificaciones.
- Servicio de reconocimiento de voz de Android disponible.
