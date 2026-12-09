# Guía Didáctica: PolimuniContactos - Español (es_ES)

## Introducción
PolimuniContactos es una aplicación diseñada para consultar los datos de contacto y las personas de referencia de la Policía Municipal de Mostoles. Este documento explica cómo usar ambas versiones (Windows .NET y Linux Java).

## Versión Windows (.NET)

### Requisitos previos
1. .NET 10.0 SDK o superior
2. Visual Studio 2022 o VS Code con extensiones .NET

### Instalación
1. Clona o descarga el repositorio
2. Navega al directorio `net/PolimuniContactos/`
3. Restaura las dependencias:
   ```
   dotnet restore
   ```
4. Compila la aplicación:
   ```
   dotnet build
   ```

### Ejecución
```
dotnet run --project PolimuniContactos
```
O ejecuta el archivo compilado directamente desde `bin/Debug/net10.0/PolimuniContactos.dll`.

### Uso
Al ejecutarse, la aplicación intentará conectar con la fuente de datos API. Si la conexión es exitosa, mostrará:
- Teléfonos de emergencia y no emergencia
- Dirección de la estación
- Emails de contacto
- Personas de referencia con sus cargos

Si falla la conexión, se mostrarán datos de ejemplo para demostración.

## Versión Linux (Java)

### Requisitos previos
1. JDK 17 o superior
2. Maven 3.9.0 o superior

### Instalación
1. Clona o descarga el repositorio
2. Navega al directorio `java/PolimuniContactos/`
3. Compila el proyecto:
   ```
   mvn compile
   ```

### Ejecución
```
mvn exec:java -Dexec.mainClass=com.polimuni.App
```

### Uso
El funcionamiento es idéntico a la versión Windows. La aplicación mostrará los datos de contacto si la conexión es exitosa, o datos de ejemplo si falla.

## Solución de Problemas

### Si la API no está disponible
- La aplicación incluirá automáticamente datos de ejemplo
- Verifica tu conexión a internet
- La URL por defecto es: https://api.example.com/polimuni/police

### Personalización
- Modifica el archivo `App.java` para cambiar la URL de la API
- Añade nuevos campos a las clases `JsonData` y `ReferencePerson` si es necesario

## Contacto
Para más información, consulta el README.md o abre un issue en el repositorio.