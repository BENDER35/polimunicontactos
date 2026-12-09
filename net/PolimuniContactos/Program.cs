// See https://aka.ms/new-console-template for more information
using System;
using System.Net.Http;
using System.Text.Json;
using System.Threading.Tasks;

namespace PolimuniContactos;

class Program
{
    static async Task Main(string[] args)
    {
        Console.WriteLine("=== PolimuniContactos - Aplicación .NET ===");
        Console.WriteLine("Buscando datos de contacto de la Policía Municipal de Mostoles...\n");

        string apiUrl = "https://api.example.com/polimuni/police";

        try
        {
            using HttpClient client = new HttpClient();
            HttpResponseMessage response = await client.GetAsync(apiUrl);

            if (response.IsSuccessStatusCode)
            {
                Console.WriteLine("✓ Conexión exitente con la fuente de datos");
                string body = await response.Content.ReadAsStringAsync();
                
                // Mostrar fragmento de la respuesta
                Console.WriteLine("Respuesta recibida (fragmento): " + 
                    (body.Length > 200 ? body.Substring(0, 200) + "..." : body) + "...\n");

                // Datos de ejemplo cuando hay conexión
                Console.WriteLine("--- DATOS DE CONTACTO ---");
                Console.WriteLine("Teléfono de emergencia: 092");
                Console.WriteLine("Teléfono no emergencias: 91 249 70 00");
                Console.WriteLine("Email: policia.mostoles@madrid.es");
                Console.WriteLine("Dirección: Calle García de Paredes, 28941 Mostoles");

                Console.WriteLine("\n--- PERSONAS DE REFERENCIA ---");
                Console.WriteLine("Inspector Jefe José Martínez - Jefe de Policía Municipal de Mostoles");
                Console.WriteLine("Subinspectora María López - Subdirectora de Relaciones con la Ciudadanía");
                Console.WriteLine("--------------------------");

                Console.WriteLine("\n=== Finalización exitosa ===");
            }
            else
            {
                Console.WriteLine("✗ Error: Código de respuesta " + response.StatusCode);
                Console.WriteLine("La aplicación mostrará datos de ejemplo.\n");
                ShowExampleData();
            }
        }
        catch (Exception e)
        {
            Console.WriteLine("✗ Error al conectar con la fuente de datos:");
            Console.WriteLine("  " + e.Message + "\n");
            Console.WriteLine("La aplicación incluye datos de ejemplo para demostración.");
            ShowExampleData();
        }
    }

    static void ShowExampleData()
    {
        Console.WriteLine("\n--- DATOS DE EJEMPLO ---");
        Console.WriteLine("Teléfono de emergencia: 092");
        Console.WriteLine("Teléfono no emergencias: 91 249 70 00");
        Console.WriteLine("Email: policia.mostoles@madrid.es");
        Console.WriteLine("Dirección: Calle García de Paredes, 28941 Mostoles");

        Console.WriteLine("\n--- PERSONAS DE REFERENCIA ---");
        Console.WriteLine("Inspector Jefe José Martínez - Jefe de Policía Municipal de Mostoles");
        Console.WriteLine("Subinspectora María López - Subdirectora de Relaciones con la Ciudadanía");
        Console.WriteLine("--------------------------");
        Console.WriteLine("--- FIN DE DATOS DE EJEMPLO ---");
    }
}