# Elocuencias

Elocuencias es una aplicación Android para descubrir y escuchar podcasts, explorar canales y consultar sus episodios.

El proyecto se desarrolló en un periodo acotado de **tres meses**. Fui el único desarrollador y me encargué de todas las etapas: desde el planteamiento inicial hasta el diseño, el desarrollo, las pruebas y la publicación en Google Play.

[Ver Elocuencias en Google Play](https://play.google.com/store/apps/details?id=org.dpg.flow_elocuencias_app)

## Un recorrido por la aplicación

Se puede empezar como invitado o iniciar sesión. El registro se realiza desde la web de Elocuencias. Una vez dentro, la pantalla principal reúne podcasts recientes, recomendaciones y categorías, con opciones para buscar episodios y filtrar por categoría.

![Pantalla principal de podcasts](docs/screenshots/podcasts.png)

Al abrir un episodio se muestra su información, los comentarios y los controles de reproducción. Si tiene un vídeo asociado, se puede alternar entre escucharlo y verlo; el minirreproductor permite seguir controlando la reproducción al moverse por la aplicación.

![Ficha y controles de reproducción de un podcast](docs/screenshots/detalle-podcast.png)

La sección de canales permite buscar y consultar cada canal, junto con sus podcasts.

![Listado de canales](docs/screenshots/canales.png)

Desde el perfil se accede a las opciones de cuenta, ayuda y cierre de sesión. Los usuarios con sesión iniciada también pueden publicar comentarios; algunas acciones piden iniciar sesión si se está usando la app como invitado. La sección E-Learning está presente, aunque en esta versión todavía figura como una función en construcción. La aplicación incluye espacios publicitarios.

## Diseño y organización del trabajo

La distribución y el aspecto de las pantallas siguieron las pautas de diseño establecidas por mi responsable directo, procurando mantener una línea visual coherente en toda la aplicación.

Organicé el trabajo con metodología **Agile** y sprints semanales. Al ser un proyecto unipersonal, las iteraciones cortas me ayudaron a priorizar tareas, avanzar de forma incremental y revisar el progreso durante los tres meses.

## Cómo está construida

El código está organizado por funcionalidades —podcasts, canales, categorías, comentarios y usuarios— y separa las responsabilidades en capas de presentación, dominio y datos. En la presentación, los Fragments se apoyan en ViewModels para preparar y exponer el estado de cada pantalla. El dominio reúne los modelos, contratos de repositorio y casos de uso; la capa de datos implementa esos contratos y coordina las fuentes remotas y locales. Los mappers transforman las respuestas de WordPress en modelos de dominio y entidades locales.

Este diseño combina **MVVM** con los patrones **Repository** y **Data Source**. Las operaciones asíncronas se gestionan con coroutines y los estados de interfaz se observan mediante `LiveData` o `StateFlow`. **Koin** se ocupa de la inyección de dependencias y **AndroidX Navigation** de los destinos y el paso de argumentos entre pantallas.

## Comunicación con WordPress

La app se conecta con WordPress mediante su **API REST sobre HTTPS**. Utiliza Retrofit para realizar las solicitudes y Gson para convertir las respuestas JSON. La integración permite consultar podcasts, canales, categorías y recursos multimedia, incluida la información necesaria para reproducir los episodios. Las consultas de contenido admiten paginación cuando corresponde.

También se pueden consultar los comentarios de un episodio y publicar comentarios con una sesión iniciada. Para la autenticación, la app obtiene un token JWT al iniciar sesión y lo utiliza al consultar la información del perfil. El registro, en cambio, se abre en la web de Elocuencias.

## Tecnologías y datos

- **Persistencia local:** Room guarda podcasts, canales y las marcas de actualización de la caché. Los datos se consultan localmente y se actualizan desde el servidor cuando caduca la caché: el plazo configurado es de 15 minutos para podcasts y una hora para canales. La búsqueda de podcasts también consulta los datos locales.
- **Audio y vídeo:** Android `MediaPlayer` reproduce el audio y el reproductor integrado de YouTube muestra los vídeos asociados.
- **Interfaz:** Kotlin, Fragments, layouts XML, View Binding, RecyclerView y componentes de Material Design.
- **Imágenes y publicidad:** Coil para cargar imágenes y Google AdMob para los espacios publicitarios.
- **Herramientas de construcción:** Gradle Kotlin DSL, Android Gradle Plugin 8.11.1, Kotlin 2.2.20, KSP y Java 21. El proyecto configura `minSdk 28` y `targetSdk 36`.

## Valoración final

El plazo de tres meses cubría el recorrido desde el planteamiento hasta la publicación; no incluía una fase posterior para pulir exhaustivamente la aplicación ni resolver todos los problemas que pudieran aparecer. Por eso, la versión publicada se entiende mejor como un **MVP**: una primera versión con las funciones principales, pero con margen de mejora.

El proyecto se realizó antes del auge de la automatización del desarrollo mediante IA y de herramientas como Claude Code. En aquel momento utilicé herramientas de IA más primitivas como apoyo para resolver problemas de lógica; no generaban código, así que la implementación la desarrollé manualmente.
