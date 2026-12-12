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

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`net/PolimuniContactos/PolimuniContactos.csproj`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/polimunicontactos.cmd` / `windows/polimunicontactos.ps1`, o el proyecto .NET: `net/PolimuniContactos/PolimuniContactos.csproj` | `powershell -ExecutionPolicy Bypass -File windows\polimunicontactos.ps1 --list` · `windows\polimunicontactos.cmd` |
| Android (APK) | `android/polimunicontactos.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/polimunicontactos.sh` | `bash termux/polimunicontactos.sh --install` · `bash termux/polimunicontactos.sh --list` · `bash termux/polimunicontactos.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/polimunicontactos · GitLab: https://gitlab.com/BENDER_5000/polimunicontactos
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->
