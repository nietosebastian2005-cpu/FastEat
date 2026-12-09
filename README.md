# FastEat - Pedidos Anticipados para Cafetería

## 1. Datos del Proyecto
- **Aplicación:** FastEat
- **PRD Seleccionado:** PRD 4: FastEat - Pedidos Anticipados para Cafetería
- **Estudiante:** Sebastián Nieto Meza
- **Periodo Escolar:** Agosto - Diciembre 2026

## 2. Visión General y Roles
Sistema móvil de pedidos digitales sin filas para las cafeterías del campus universitario. Permite a los estudiantes consultar platillos disponibles, armar su carrito validando proximidad al campus y recibir alertas cuando su orden está lista.
- **Estudiante / Cliente:** Explora el menú en tiempo real, arma pedidos, valida proximidad GPS y recibe notificaciones de entrega.
- **Personal de Cafetería:** Visualiza comandas entrantes en tiempo real y actualiza su estatus (`recibido` → `preparando` → `listo` → `entregado`).

## 3. Matriz de Requisitos Técnicos
| Módulo / Componente | Tecnología Implementada | Descripción |
| :--- | :--- | :--- |
| **Autenticación** | Login por Rol Institucional | Acceso diferenciado para Estudiante y Personal de Cocina. |
| **Persistencia NoSQL** | Cloud Firestore | Sincronización en tiempo real de colecciones `menu_items` y `ordenes`. |
| **Ubicación / GPS** | Google Play Services Location | Geofencing nativo con validación de radio menor a 3 km del campus. |
| **Notificaciones** | Firebase Cloud Messaging + NotificationCompat | Alerta prioritaria al cambiar el estatus de la orden a `listo`. |
| **Arquitectura** | MVVM en Java | Separación en `model`, `repository`, `viewmodel`, `ui` y `util`. |

## 4. Demostración Visual
![Captura de pantalla 2026-12-07 120940.png](../../OneDrive/Im%C3%A1genes/Screenshots/Captura%20de%20pantalla%202026-12-07%20120940.png)
![Captura de pantalla 2026-12-07 141629.png](../../OneDrive/Im%C3%A1genes/Screenshots/Captura%20de%20pantalla%202026-12-07%20141629.png)
![Captura de pantalla 2026-12-07 160335.png](../../OneDrive/Im%C3%A1genes/Screenshots/Captura%20de%20pantalla%202026-12-07%20160335.png)
![Captura de pantalla 2026-12-07 160357.png](../../OneDrive/Im%C3%A1genes/Screenshots/Captura%20de%20pantalla%202026-12-07%20160357.png)

## 5. Instrucciones de Compilación y Ejecución
1. **Prerrequisitos:** Android Studio Ladybug o superior, JDK 17, Android SDK 26+ (Android 8.0) y archivo `google-services.json` en `app/`.
2. Clonar el repositorio:
   ```bash
   git clone [https://github.com/TU_USUARIO/FastEat.git](https://github.com/TU_USUARIO/FastEat.git)

## 🍽️ Gestión del Menú: Cómo agregar nuevos platillos en Firebase

El catálogo de alimentos de **FastEat** se sincroniza en tiempo real desde **Cloud Firestore**. Para registrar un nuevo platillo sin modificar el código fuente de la aplicación, sigue estos pasos:

1. Ingresa a [Firebase Console](https://console.firebase.google.com/) y selecciona el proyecto vinculado a **FastEat**.
2. En el menú lateral izquierdo, ve a **Compilación → Firestore Database**.
3. En la pestaña **Datos**, selecciona la colección **`menu_items`** (si aún no existe, haz clic en **Iniciar colección** y nómbrala `menu_items`).
4. Haz clic en **Agregar documento**, asigna un ID personalizado (por ejemplo, `item_5`) o selecciona **ID automático**, y agrega los siguientes campos respetando exactamente los nombres y tipos de dato:

| Campo | Tipo en Firestore | Ejemplo de valor | Descripción |
| :--- | :--- | :--- | :--- |
| `id` | `string` | `"item_5"` | Identificador único del platillo (debe coincidir con el ID del documento). |
| `nombre` | `string` | `"Chilaquiles Rojos con Pollo"` | Nombre visible en el menú digital. |
| `descripcion` | `string` | `"Totopos con salsa roja, crema, queso y pollo"` | Ingredientes o detalle breve del platillo. |
| `precio` | `number` | `55` | Costo unitario en pesos mexicanos (MXN). |
| `imagenUrl` | `string` | `"https://ejemplo.com/chilaquiles.jpg"` | Enlace directo a la imagen (dejar vacío `""` si no se usa URL externa). |
| `disponible` | `boolean` | `true` | Define si el platillo está activo (`true`) o agotado (`false`). |
| `categoria` | `string` | `"Desayunos"` | Clasificación del alimento (ej. `Desayunos`, `Comidas`, `Bebidas`). |

5. Haz clic en **Guardar**. El nuevo platillo aparecerá de forma automática en la pantalla de menú de los estudiantes.

![img.png](img.png)