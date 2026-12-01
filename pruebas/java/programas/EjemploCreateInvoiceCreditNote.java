// Generado por sdks/herramientas/fragmentos.mjs: el fragmento de la documentación, apuntando a Prism. No editar.
package programas;

import si.trevol.Trevol;
import si.trevol.generado.model.InvoiceCreditNoteInput;

public class EjemploCreateInvoiceCreditNote {
    public static void main(String[] args) throws Exception {
        Trevol trevol = Trevol.builder().apiKey(System.getenv("TREVOL_API_KEY")).baseUrl(System.getenv("TREVOL_PRISM_URL")).maxRetries(0).build(); // tvl_test_… → trevol.environment() == TEST

        InvoiceCreditNoteInput entrada = InvoiceCreditNoteInput.fromJson("""
            {
              "external_id": "DEV-2026-000045",
              "lines": [
                {
                  "line": 1,
                  "quantity": "1"
                }
              ],
              "description": "Una unidad llegó dañada"
            }
            """);
        var resultado = trevol.invoices().createInvoiceCreditNote("inv_3f0c1a2b3f0c1a2b3f0c1a2b3f0c1a2b", entrada)
                // .idempotencyKey("VENTA-2026-000123") // opcional: si falta, el SDK pone una y la repite en los reintentos
                .execute();
        System.out.println(resultado);
    }
}
