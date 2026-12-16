
## Reglas de negocio incluidas
- Máximo 3 membresías por cliente.
- Capacidad máxima: 10 Básicas, 8 Premium y 5 Personalizadas.
- Código automático MEM-0001, MEM-0002, etc.
- Estados: PENDIENTE, VIGENTE y FINALIZADA.
- La membresía es abstracta y las modalidades especializan el cálculo del precio.
- Las operaciones de interfaz pasan por Repository; los controladores no acceden al DAO.
- El precio guardado en BD es el precio base; el precio final (Básica x1, Premium x1.25, Personalizada x1.5) se calcula al mostrarlo.
- No se puede eliminar un cliente que tenga membresías asociadas.
