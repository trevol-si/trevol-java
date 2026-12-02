# Código generado

**No edites `src/main/java/si/trevol/generado/`**: `sdks/generar.sh` la borra y la vuelve a escribir entera. La capa propia (cliente,
reintentos, errores, paginación, webhooks) vive fuera de esa carpeta.

| | |
|---|---|
| Generador | OpenAPI Generator 7.26.0 (`java`) |
| Especificación | `especificacion/openapi.sdk.enums-abiertos.json` (variante 3.0.3 de `docs/api/openapi.json`, versión de la API 2026-11-28) |
| sha256 de la especificación | `8dd23b082e679dbba5918852b43c85320d36a978106a627027c946be31c0af2b` |
| Configuración | `openapi-generator.yaml` |

Regenerar (desde el monorepo de Trevol): `sdks/generar.sh java`. Comprobar que lo del repositorio es lo que sale de la
especificación: `sdks/generar.sh --comprobar java`.
