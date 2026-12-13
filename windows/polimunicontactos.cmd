@echo off
rem Lanzador Windows para PolimuniContactos - Script de Contactos Policiales (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0polimunicontactos.ps1" %*
exit /b %ERRORLEVEL%
