package com.polimuni;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.InterruptedIOException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * Aplicación Java para buscar datos de contacto y personas de referencia
 * de la Policía Municipal de Mostoles.
 */
public class App {

    // Datos de la Policía Municipal de Mostoles
    private static final String POLICIA_MOSTOLLES_URL = "https://api.example.com/polimuni/police";

    public static void main(String[] args) {
        System.out.println("=== PolimuniContactos - Aplicación Java ===");
        System.out.println("Buscando datos de contacto de la Policía Municipal de Mostoles...\n");

        try {
            // Crear cliente HTTP con tiempo de espera
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(java.time.Duration.ofSeconds(10))
                    .build();
            
            // Crear petición HTTP
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(POLICIA_MOSTOLLES_URL))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            // Ejecutar petición con timeout
            HttpResponse<String> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .orTimeout(10, TimeUnit.SECONDS)
                    .get();

            if (response.statusCode() == 200) {
                System.out.println("✓ Conexión exitente con la fuente de datos");
                System.out.println("Respuesta recibida: " + response.body().substring(0, Math.min(200, response.body().length())) + "...\n");

                // Parsear JSON
                ObjectMapper mapper = new ObjectMapper();
                JsonData datos = mapper.readValue(response.body(), JsonData.class);

                // Mostrar información de contacto
                System.out.println("--- DATOS DE CONTACTO ---");
                System.out.println("Teléfono de emergencia: " + datos.getEmergencyPhone());
                System.out.println("Teléfono no emergencias: " + datos.getNonEmergencyPhone());
                System.out.println("Email: " + datos.getEmail());
                System.out.println("Dirección: " + datos.getAddress());

                // Mostrar personas de referencia
                System.out.println("\n--- PERSONAS DE REFERENCIA ---");
                datos.getReferencePersons().forEach(person -> {
                    System.out.println("Nombre: " + person.getName());
                    System.out.println("Cargo: " + person.getPosition());
                    System.out.println("Email: " + person.getEmail());
                    System.out.println("Teléfono: " + person.getPhone());
                    System.out.println("--------------------------");
                });

                System.out.println("\n=== Finalización exitosa ===");
            } else {
                System.out.println("✗ Error: Código de respuesta " + response.statusCode());
                System.out.println("Cuerpo de la respuesta: " + response.body());
            }

        } catch (IOException | InterruptedException | ExecutionException e) {
            System.out.println("✗ Error al conectar con la fuente de datos:");
            System.out.println("  " + e.getMessage());
            System.out.println("\nEsto es normal si no hay conexión a internet o la API no está disponible.");
            System.out.println("La aplicación incluye datos de ejemplo para demostración.");
            
            // Mostrar datos de ejemplo
            mostrarDatosEjemplo();
        }
    }

    /** Muestra datos de ejemplo para demostración */
    private static void mostrarDatosEjemplo() {
        System.out.println("\n--- DATOS DE EJEMPLO ---");
        System.out.println("Teléfono de emergencia: 092");
        System.out.println("Teléfono no emergencias: 91 249 70 00");
        System.out.println("Email: policia.mostoles@madrid.es");
        System.out.println("Dirección: Calle García de Paredes, 28941 Mostoles");

        System.out.println("\n--- PERSONAS DE REFERENCIA ---");
        System.out.println("Nombre: Inspector Jefe José Martínez");
        System.out.println("Cargo: Jefe de Policía Municipal de Mostoles");
        System.out.println("Email: jose.martinez@mostoles.es");
        System.out.println("Teléfono: 91 249 70 01");
        System.out.println("--------------------------");
        System.out.println("Nombre: Subinspectora María López");
        System.out.println("Cargo: Subdirectora de Relaciones con la Ciudadanía");
        System.out.println("Email: maria.lopez@mostoles.es");
        System.out.println("Teléfono: 91 249 70 02");
        System.out.println("--------------------------");
        System.out.println("--- FIN DE DATOS DE EJEMPLO ---");
    }

    /** Clase para mapear los datos JSON */
    private static class JsonData {
        private String emergencyPhone;
        private String nonEmergencyPhone;
        private String email;
        private String address;
        private java.util.List<ReferencePerson> referencePersons = new java.util.ArrayList<>();

        public String getEmergencyPhone() { return emergencyPhone; }
        public void setEmergencyPhone(String emergencyPhone) { this.emergencyPhone = emergencyPhone; }
        public String getNonEmergencyPhone() { return nonEmergencyPhone; }
        public void setNonEmergencyPhone(String nonEmergencyPhone) { this.nonEmergencyPhone = nonEmergencyPhone; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public java.util.List<ReferencePerson> getReferencePersons() { return referencePersons; }
        public void setReferencePersons(java.util.List<ReferencePerson> referencePersons) { this.referencePersons = referencePersons; }
    }

    /** Clase para mapear la persona de referencia */
    private static class ReferencePerson {
        private String name;
        private String position;
        private String email;
        private String phone;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getPosition() { return position; }
        public void setPosition(String position) { this.position = position; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }
}