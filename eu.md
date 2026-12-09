# Didaktibidea: PolimuniContactos - Euskara (eu)

## Aurkezpenak
PolimuniContactos aplikazio polizialeko kontaktu datos eta aztertzaile zatiak bilatzeko egokia da. Hauener documento expleatzen du `.NET Windows eta Linux Java` versions konti Operationalizatzen.

## .NET Windows-ko Leskaria

### Aurkitzeneginak
1. .NET 10.0 SDK edogehena
2. Visual Studio 2022 edo VS Code .NET aldaketak

### Installation
1. Klona edo descarga el repolixotarioa
2. `.net/PolimuniContactos/` loturaNavigatoran
3. Adiskideak pasahitze:
   ```
   dotnet restore
   ```
4. Aplikazioak buildatuz:
   ```
   dotnet build
   ```

### Emazalera
```
dotnet run --project PolimuniContactos
```
OsBerean buildatua direktagoak joatea:
```
bin/Debug/net10.0/PolimuniContactos.dll
```

### Gametzea
Ezkertan egon behar bada, aplikazioa API data-sourcetik konexión ireki avisituko du. Ariketaren bueltan:
- Emergency eta non-emergency telefonoak
- Etxea ingurumenak
- Kontaktua emails
- Aztertzaileak zatien zientzien concordian

Konekzioan ezezkuntzako badu, demorektarako adibestenDatos erakusten dira.

## Linux Java-ko Leskaria

### Aurkitzeneginak
1. JDK 17 edogehena
2. Maven 3.9.0 edo gehiene

### Installation
1. Klona edo descarga el repolixotarioa
2. `java/PolimuniContactos/` loturaNavigatoran
3. Proiektu buildatuz:
   ```
   mvn compile
   ```

### Emazalera
```
mvn exec:java -Dexec.mainClass=com.polimuni.App
```

### Gametzea
Baina Windows-ko leskarian zehatzago, aplikazioa konexión azaltuta data-azkenak erakutsi dudan, edo bestektik datakExample-tak.

## Trobulaketa

### API-ak ez balioztean
- Aplikazioa emaitzak emazteko agertuko du sample datak
- Internet konexioa jarraitu
- Data-sourcearen URL oharra: https://api.example.com/polimuni/police

### Personalizazioa
- `App.java`aldaketa gero API URL-a galtzea
- `JsonData` eta `ReferencePerson` klaseetan berriField-a gehitzea

## Kontaktoak
Hautagarriak Orletea buruz, README.md-ak ikasi edo repolixotariko issue-a agertzea.