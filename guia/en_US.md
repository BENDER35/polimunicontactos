# Educational Guide: PolimuniContactos - English (en_US)

## Introduction
PolimuniContactos is an application designed to query contact data and reference persons from the Municipal Police of Mostoles. This document explains how to use both the Windows .NET and Linux Java versions.

## Windows .NET Version

### Prerequisites
1. .NET 10.0 SDK or later
2. Visual Studio 2022 or VS Code with .NET extensions

### Installation
1. Clone or download the repository
2. Navigate to the `net/PolimuniContactos/` directory
3. Restore dependencies:
   ```
   dotnet restore
   ```
4. Build the application:
   ```
   dotnet build
   ```

### Execution
```
dotnet run --project PolimuniContactos
```
Or execute the compiled file directly from `bin/Debug/net10.0/PolimuniContactos.dll`.

### Usage
When running, the application will attempt to connect to the data API. If successful, it will display:
- Emergency and non-emergency phone numbers
- Station address
- Contact emails
- Reference persons with their positions

If the connection fails, sample data will be displayed for demonstration purposes.

## Linux Java Version

### Prerequisites
1. JDK 17 or later
2. Maven 3.9.0 or later

### Installation
1. Clone or download the repository
2. Navigate to the `java/PolimuniContactos/` directory
3. Build the project:
   ```
   mvn compile
   ```

### Execution
```
mvn exec:java -Dexec.mainClass=com.polimuni.App
```

### Usage
The behavior is identical to the Windows version. The application will display contact data if the connection is successful, or sample data if it fails.

## Troubleshooting

### If the API is unavailable
- The application will automatically include sample data
- Check your internet connection
- Default URL: https://api.example.com/polimuni/police

### Customization
- Modify `App.java` to change the API URL
- Add new fields to the `JsonData` and `ReferencePerson` classes if needed

## Contact
For more information, check the README.md or open an issue in the repository.