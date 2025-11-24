# MiPresentacionApp

## 1. Descripción general
Esta aplicación es un pequeño sistema de comunicación ambientado en el universo de Warhammer 40k, como si fueses un empleado del *Adeptus Administratum*.  
Ha sido desarrollada como práctica para la asignatura de **Programación Multimedia y Dispositivos Móviles (PMDM)**.

El objetivo principal es trabajar con múltiples *Activities*, pasar datos entre ellas y gestionar almacenamiento local de información.

## 2. Estructura del proyecto y flujo entre Activities
El proyecto está formado por varias pantallas (Activities) enlazadas entre sí:

- **MainActivity** → Pantalla inicial. Contiene un botón que lleva a la presentación.
- **PresentacionActivity** → Pantalla de bienvenida al empleado imperial, con texto y botón para ir al formulario.
- **FormularioActivity** → Pantalla principal del formulario donde el usuario puede escribir un mensaje, elegir un destinatario y enviarlo.
- **CorreosActivity** → Muestra los correos guardados en memoria. Desde aquí se pueden eliminar con una pulsación larga.

El flujo principal es:  
`MainActivity → PresentacionActivity → FormularioActivity → CorreosActivity`  
Además, se puede volver atrás con el botón “Volver” en cada pantalla.

## 3. Paso de datos entre Activities
El paso de datos se realiza con **Intents y extras**.  
Desde la *PresentacionActivity* se envían datos sugeridos (asunto, email o mensaje) al *FormularioActivity*, y este los muestra en sus campos.

También se usa el paso de datos desde *FormularioActivity* hacia *CorreosActivity* para mostrar un resumen del último correo enviado (aunque no se cambia automáticamente de pantalla).

## 4. Persistencia de datos
Los correos enviados se guardan localmente mediante una clase auxiliar llamada **EmailStore**, que usa **SharedPreferences**.  
Cada correo guardado incluye:
- Destinatario (`to`)
- Asunto (`subject`)
- Mensaje (`message`)

Desde *CorreosActivity* se muestran todos los correos almacenados, y se pueden **borrar manteniendo pulsado** sobre uno.  
Se muestra también un pequeño aviso en la parte superior para que el usuario sepa cómo hacerlo.

## 5. Diseño y personalización
La aplicación utiliza un diseño basado en **ConstraintLayout**, con una paleta de colores personalizada definida en `colors.xml` y `themes.xml`:

- Rojo principal (`#B33951` / `#A4243B`)
- Fondo gris claro (`#EAEAEA`)
- Botones en azul grisáceo (`#698599`)

También se ha personalizado el estilo de los botones mediante un *style* llamado `AppButtonStyle` aplicado a todo el tema.

## 6. Ejecución del proyecto
Para ejecutar la aplicación:

1. Conectar un dispositivo Android con modo desarrollador activado o usar el emulador de Android Studio.
2. Asegurarse de que el SDK está configurado y que el dispositivo aparece en la consola con `adb devices`.
3. Ejecutar desde Android Studio con **Run > Run 'app'**.

## 7. Mejoras añadidas respecto a los requisitos
Además de los puntos obligatorios, se han incluido varios extras personales:

- **Mensajes aleatorios**: en todas las pantallas aparece una frase distinta en la parte inferior elegida al azar desde un `string-array`.
- **Sistema de almacenamiento de correos** persistente entre sesiones.
- **Posibilidad de borrar correos** con una pulsación larga.
- **Validación de email** mediante `Patterns.EMAIL_ADDRESS`.
- **Textos y estética ambientados en el universo Warhammer 40k** para darle personalidad.
- **Corrección visual y colores personalizados** en todos los layouts.
- **Toasts informativos** en cada acción (enviar, borrar, etc.).
- Compatibilidad completa con tildes y formato español.

## 8. Capturas de pantalla

1. Pantalla principal (MainActivity)
   ![Captura_Main_Activity.png](imagenes/Captura_Main_Activity.png)
2. Pantalla de presentación con su botón de acceso
   ![Captura_Pantalla_Presentacion.png](imagenes/Captura_Pantalla_Presentacion.png)
3. Formulario/Formulario con el desplegable de correos
   ![Captura_Frmulario_Desplegable.png](imagenes/Captura_Formulario_Desplegable.png)
   ![Captura_Frmulario_Desplegable_2.png](imagenes/Captura_Formulario_Desplegable_2.png)
4. Mensaje de confirmación tras enviar un correo
   ![Captura_Confirmacion_Mensaje_enviado.png](imagenes/Captura_Confirmacion_Mensaje_enviado.png)
5. Lista de correos guardados con mensaje superior
   ![Captura_Correos_Guardados.png](imagenes/Captura_Correos_Guardados.png)
6. Ejemplo de borrado de correo (manteniendo pulsado)
   ![Captura_Correo_Eliminado.png](imagenes/Captura_Correo_Eliminado.png)
---

**Autor:** Damián Carrillo Arjones
**Curso:** 2º DAM — Programación Multimedia y Dispositivos Móviles  
**Proyecto:** MiPresentacionApp  
