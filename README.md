# RegistroContactos

Aplicación Android de dos pantallas hecha con Java y layouts XML.

1. Abre esta carpeta en Android Studio con **File > Open**. Sincroniza Gradle con el JDK integrado y el SDK de Android 35.
2. Selecciona un emulador o un teléfono con Android 6.0 o posterior y pulsa **Run**.
3. Pulsa **Revisar datos** con el formulario vacío. Prueba también con un correo sin arroba y un teléfono de 7 dígitos.
4. Ingresa un ejemplo ficticio como **Ana López**, **ana@example.com**, **98765432** y la categoría **Estudio**. Pulsa **Revisar datos**.
5. Pulsa **Volver** y comprueba que el formulario conserva lo escrito y la lista sigue vacía. Abre otra vez la confirmación y pulsa **Confirmar**. El registro aparece en el RecyclerView.
6. Abre **View > Tool Windows > Logcat** y filtra con `tag:RegistroContactos`. Repite la navegación para ver los eventos de ambas actividades.

La lista vive en un ViewModel, por lo que se conserva al girar la pantalla y se pierde si Android finaliza el proceso.

## Evidencias para la entrega

En el emulador, usa **Take Screenshot** para capturar el formulario con un error visible, la pantalla de confirmación y el contacto en la lista. Captura también Logcat con el filtro activo. Guarda las imágenes en una carpeta `evidencias` y adjúntalas junto al enlace del repositorio.

Para publicar desde Android Studio, usa **Git > GitHub > Share Project on GitHub**. Elige **RegistroContactos** como nombre del repositorio y agrega las capturas con un commit y un push. Comparte la URL del repositorio con el docente y verifica que pueda abrirla.
