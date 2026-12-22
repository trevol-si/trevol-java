# Código generado

**No edites `src/main/java/si/trevol/generado/`**: `sdks/generar.sh` la borra y la vuelve a escribir entera. La capa propia (cliente,
reintentos, errores, paginación, webhooks) vive fuera de esa carpeta.

| | |
|---|---|
| Generador | OpenAPI Generator 7.26.0 (`java`) |
| Especificación | `especificacion/openapi.sdk.enums-abiertos.json` (variante 3.0.3 de `docs/api/openapi.json`, versión de la API 2026-11-28) |
| sha256 de la especificación | `ec5e5aa39401de6442668af28cdaabefe1f5025cdef6e1a59af21316c66bb165` |
| Configuración | `openapi-generator.yaml` |

Regenerar (desde el monorepo de Trevol): `sdks/generar.sh java`. Comprobar que lo del repositorio es lo que sale de la
especificación: `sdks/generar.sh --comprobar java`.
