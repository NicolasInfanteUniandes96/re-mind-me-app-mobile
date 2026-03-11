# Re-Mind Me (Mobile)

Prototipo academico de alta fidelidad para Android Studio, orientado a UX/UI.

## Motivo del proyecto
Los usuarios utilizan la aplicación de alarmas como una herramienta de
recordatorio y organización, pero cuando la alarma suena no recuerdan el
contexto ni la acción asociada, lo que genera confusión, frustración y pérdida
de control sobre su tiempo.
- que se debe hacer,
- por que se creo la alarma,
- que tan urgente es.

Re-Mind Me propone una experiencia de alarma con mas contexto, urgencia e intencion visual.

## Alcance actual
Este proyecto esta hecho como prototipo no funcional:
- 3 pantallas mobile
  - Mis alarmas
  - Nueva alarma
  - Alarma activa
- Navegacion basica entre Activities
- Maquetacion XML y estilos globales
- Datos estaticos y textos mock

## Fuera de alcance
No incluye:
- backend
- base de datos
- notificaciones reales
- AlarmManager
- Room
- Firebase
- persistencia

## Requisitos
- Android Studio (recomendado version reciente)
- SDK de Android instalado
- Gradle JDK configurado en Android Studio

## Como levantar el proyecto
1. Abrir la carpeta del proyecto en Android Studio.
2. Esperar `Gradle Sync`.
3. Verificar `Gradle JDK` en:
   - `Settings > Build, Execution, Deployment > Build Tools > Gradle`
4. Ejecutar en emulador o dispositivo Android:
   - boton `Run` (triangulo verde)

## Generar APK
### Debug APK (para pruebas)
1. `Build > Build Bundle(s) / APK(s) > Build APK(s)`
2. Salida:
   - `app/build/outputs/apk/debug/app-debug.apk`

### APK firmada (release)
1. `Build > Generate Signed Bundle / APK...`
2. Elegir `APK`
3. Seleccionar/crear keystore
4. Elegir variante `release`
5. Salida tipica:
   - `app/build/outputs/apk/release/`

## Nota de compatibilidad
Si quieres instalar en mas dispositivos, usa un `minSdk` compatible (ej. 24+).
