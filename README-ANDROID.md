# Aventura Kids · App Android (WebView)

Contenedor nativo de tu PWA. La app carga tu servidor (`server.mjs`), por lo que
la interfaz, la API `/api/...`, el service worker y `localStorage` funcionan igual
que en el navegador. El servidor valida que `Origin` coincida con `Host`, y esto se
cumple porque el WebView abre la URL real del servidor.

## 1. Abrir en Android Studio
1. `File > Open` y selecciona la carpeta `AventuraKidsAndroid`.
2. Espera el *Gradle Sync*. Si Android Studio ofrece actualizar AGP/Gradle/Kotlin, acepta.
   (Probado en configuración: AGP 8.7.3 · Gradle 8.9 · Kotlin 2.0.21 · JDK 17 · minSdk 24 · targetSdk 35).

## 2. Configurar la URL de tu app web (`gradle.properties`)
| Propiedad | Uso | Valor por defecto |
|---|---|---|
| `AK_BASE_URL_DEBUG` | Pruebas | `http://10.0.2.2:8080/` (emulador → tu PC) |
| `AK_BASE_URL_RELEASE` | Producción | `https://TU-DOMINIO.com/` (**debe ser HTTPS**) |

Para probar en local:
- En tu proyecto web arranca `npm start` (puerto 8080).
- Emulador: no cambies nada. Celular real: pon la IP de tu PC en `AK_BASE_URL_DEBUG`
  y en tu `.env` usa `HOST=0.0.0.0`.

## 3. Ejecutar
Botón ▶ Run (variante `debug`).

## 4. Generar versión para publicar
`Build > Generate Signed App Bundle / APK` → crea tu keystore → `release`.
Antes, despliega `server.mjs` en un servicio con HTTPS y pon esa URL en `AK_BASE_URL_RELEASE`.
Guarda tu keystore fuera del repositorio (`*.jks` ya está en `.gitignore`).

## Notas
- Sin conexión: tras la primera carga, el service worker sirve la interfaz; si nunca se cargó, se muestra una pantalla con botón "Reintentar".
- Los enlaces a otros dominios se abren en el navegador del teléfono.
- Para Google Play: es una app dirigida a niños, así que revisa la política "Familias" y tu política de privacidad.
