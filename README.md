# PolimuniContactos - Script de Contactos Policiales

## Descripción
Aplicaciones para buscar datos de contacto y personas de referencia de la Policía Municipal de Mostoles.

## Estructura del Proyecto

### Versión Windows (.NET)
- Ubicación: `./net/PolimuniContactos/`
- Requiere: .NET 10.0 SDK
- Ejecutar: `dotnet run` o usar el ejecutable generado

### Versión Linux (Java)
- Ubicación: `./java/PolimuniContactos/`
- Requiere: JDK 17 o superior, Maven 3.9+
- Compilar: `mvn compile`
- Ejecutar: `mvn exec:java -Dexec.mainClass=com.polimuni.App`

## Funcionalidades
- Obtener datos de contacto de la Policía Municipal de Mostoles
- Listar personas de referencia con sus cargos y datos
- Mostrar datos de ejemplo en caso de fallo de conexión
- Formato de salida compatible con consola

## Datos de Ejemplo (mostrados cuando no hay conexión)
- Teléfono de emergencia: 092
- Teléfono no emergencias: 91 249 70 00
- Email: policia.mostoles@madrid.es
- Dirección: Calle García de Paredes, 28941 Mostoles

Personas de referencia de ejemplo:
- Inspector Jefe José Martínez - Jefe de Policía Municipal de Mostoles
- Subinspectora María López - Subdirectora de Relaciones con la Ciudadanía

## Licenciamiento
Software educativo para consulta de datos públicos.