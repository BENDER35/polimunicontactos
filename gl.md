# Didáutica: PolimuniContactos - Bable (Asturianu) (gl)

## Introdución
PolimuniContactos ye una aplicazión paezar para consultar los datos de contactu y los personaxes de referencia de la Policía Municipal de Muescòles. Este documento explica como usalo les dues versions: Windows .NET y Linux Java.

## Versión Windows (.NET)

### Préiguos
1. .NET 10.0 SDK o mayor
2. Visual Studio 2022 o VS Code con extensiones .NET

### Instalación
1. Clona o descarga el repositoriu
2. Navega al direutoriu `net/PolimuniContactos/`
3. Restaura les dependencies:
   ```
   dotnet restore
   ```
4. Compila l'aplicazión:
   ```
   dotnet build
   ```

### Eaxeutución
```
dotnet run --project PolimuniContactos
```
O executa l'arxivu compiláu directament de `bin/Debug/net10.0/PolimuniContactos.dll`.

### Usu
Ye que funchar, la aplicazión intentará coneixar cola API de datos. Si ye ye exitoso, mostarará:
- Teléfonos d'emerxencia y non-emerxencia
- Dirección de l'estación
- Emails de contactu
- Personaxes de referencia colos sos cargos

Si falla la coneixón, es mostrarán datos d'exemple paezar demoración.

## Versión Linux (Java)

### Préiguos
1. JDK 17 o mayor
2. Maven 3.9.0 o mayor

### Instalación
1. Clona o descarga el repositoriu
2. Navega al direutoriu `java/PolimuniContactos/`
3. Compila'l proyetcu:
   ```
   mvn compile
   ```

### Eaxeutución
```
mvn exec:java -Dexec.mainClass=com.polimuni.App
```

### Usu
Ye comportamientu idénticu a la versión Windows. La aplicazión amosará datos de contactu cola coneixón ye ye exitoso, o datos d'exemple si falla.

## Solución de Problemes

### Si la API ye ye disponible
- La aplicazión amosará automáticamente datos d'exemple
- Verifica la tu conexión d'internet
- URL por defectu: https://api.example.com/polimuni/police

### Personalización
- Modifica'l arquivu `App.java` paezar cambiar l'URL de la API
- Anexa nuevos campos colaos `JsonData` y `ReferencePerson` colos ye necesario

## Contacto
Paezar mayor información, consulte el README.md o abre un issue nel repositoriu.