AC OpenStreetMap (Android + Java + Fragments)

Este proyecto demuestra el uso de Fragments en Android (Java) integrando la API de OpenStreetMap mediante OSMDroid. La UI se divide en dos fragments: formulario (superior) y mapa (inferior). Al tocar el mapa, el formulario se completa con la coordenada y permite guardar un marcador; al pulsar el marcador, se muestra la información guardada.

Tech stack
- Android SDK (Java)
- Fragments (FragmentContainerView + FragmentManager)
- OSMDroid (org.osmdroid:osmdroid-android)
- ConstraintLayout

Estructura de la app
- MainActivity controla la navegación y comunicación entre fragments.
- ui/FormFragment contiene el formulario: título, descripción, latitud, longitud y botón guardar.
- ui/MapFragment contiene el MapView de OSMDroid y gestiona toques y marcadores.

Flujo funcional
1. Usuario toca el mapa (tap simple).
2. MapFragment obtiene GeoPoint y notifica a MainActivity vía OnMapTapListener.
3. MainActivity pasa lat/lon al FormFragment (setCoordinates).
4. Usuario completa título/descripcion y pulsa "Guardar marcador".
5. FormFragment informa a MainActivity vía OnSaveMarkerListener.
6. MainActivity llama addMarker en MapFragment para dibujar el marcador.
7. Al pulsar el marcador en el mapa, se muestra su InfoWindow con título y descripción.

Persistencia
- Los marcadores se mantienen en memoria durante la sesión dentro de MapFragment (lista interna). Para persistencia duradera, se puede extender a Room/SharedPreferences.

Permisos y configuración
- AndroidManifest.xml incluye INTERNET, ACCESS_NETWORK_STATE y permisos de ubicación. OSMDroid define osmdroid.basePath y osmdroid.cachePath.
- Si se usan capas que requieren ubicación en tiempo real, gestionar permisos en runtime.

Cómo ejecutar
1. Abrir el proyecto en Android Studio (Giraffe o superior).
2. Sincronizar Gradle. Asegúrate de tener compileSdk 36 y Java 11.
3. Ejecutar en emulador/dispositivo con internet.

Guía de evidencias (capturas)
- Diseño UI armónico con UX: pantalla mostrando formulario arriba (inputs y botón) y mapa abajo.
- Utilización de la API de OpenStreetMap: mapa OSMDroid visible con teselas OSM.
- Ejecución de la APP: app corriendo en dispositivo/emulador.
- Código principal: capturas de MainActivity.java, FormFragment.java, MapFragment.java, y activity_main.xml.

Documentación del uso de Fragments
- activity_main.xml define dos FragmentContainerView para alojar FormFragment (arriba) y MapFragment (abajo).
- MainActivity inserta los fragments con FragmentTransaction#replace al iniciar.
- Comunicación entre fragments:
  - MapFragment expone OnMapTapListener; MainActivity implementa la interfaz y pasa coordenadas al FormFragment.
  - FormFragment expone OnSaveMarkerListener; MainActivity recibe los datos y delega en MapFragment#addMarker.
- Ventaja: bajo acoplamiento entre fragments, coordinación centralizada en la Activity.

Buenas prácticas aplicadas
- Separación de responsabilidades entre UI (formulario) y mapa.
- Callbacks tipados para comunicación.
- OSMDroid configurado con cache path en manifest.

Toma de capturas sugeridas
1. UI general (formulario + mapa) sin marcadores.
2. Tap en mapa con formulario autocompletado (lat/lon rellenadas).
3. Marcador guardado visible.
4. InfoWindow del marcador abierto con título y descripción.
5. Código fuente abierto en Android Studio (archivos clave).

Publicación en GitHub
```
# En la carpeta del proyecto
git init
git add .
git commit -m "App OSM: fragments (form/map), flujo de marcadores"
# Crear repo en GitHub y vincular
git remote add origin https://github.com/<usuario>/AC_OpenStreetMap.git
git branch -M main
git push -u origin main
```

Notas
- Coordenadas iniciales centradas en Bogotá (4.7110, -74.0721). Ajustar según necesidad.
- Si se requiere soporte de tema oscuro/ligero, puede extenderse en themes.xml.

