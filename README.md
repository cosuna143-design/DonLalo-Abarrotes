# DonLalo - Abarrotes

Sistema de gestión para una tienda de abarrotes, hecho en Java (Swing) con
NetBeans y PostgreSQL. Proyecto personal desarrollado como práctica,
aplicando principios SOLID y buenas prácticas de clean code.

## Módulos

| Módulo     | Estado         |
|------------|----------------|
| Productos  | Funcional      |
| Ventas     | Funcional      |
| Clientes   | Funcional      |
| Reportes   | Funcional      |
| Inventario | En desarrollo  |

## Arquitectura

El proyecto está organizado en capas para separar responsabilidades:

```
donlalo/
├── modelo/    -> Clases de datos puras (Producto, Cliente, Venta...)
├── dao/       -> Acceso a la base de datos, un DAO por entidad
│                 (interfaz + implementación PostgreSQL)
├── service/   -> Reglas de negocio y validaciones
├── util/      -> Utilidades compartidas (conexión a la BD)
└── *.java     -> Formularios Swing (JFrame), solo se encargan de la UI
```

Cada capa depende de la de abajo a través de **interfaces**, no de clases
concretas (Principio de Inversión de Dependencias). Por ejemplo,
`ProductoService` recibe un `ProductoDAO` por su constructor, así que en
las pruebas unitarias se le puede dar una implementación falsa en memoria
sin necesitar una base de datos real.

## Principios SOLID aplicados

- **S**ingle Responsibility: cada clase tiene un solo motivo de cambio
  (el modelo solo guarda datos, el DAO solo habla con la BD, el Service
  solo valida reglas de negocio, el formulario solo maneja la interfaz).
- **O**pen/Closed: se pueden agregar nuevos DAO (por ejemplo, para otra
  base de datos) sin modificar el código que ya usa la interfaz.
- **L**iskov Substitution: cualquier implementación de `ProductoDAO`
  (real o falsa) puede sustituir a otra sin romper `ProductoService`.
- **I**nterface Segregation: cada DAO expone solo los métodos que su
  entidad necesita, no una interfaz genérica gigante.
- **D**ependency Inversion: los Service dependen de interfaces DAO, no de
  las clases `*Impl`, y reciben esa dependencia por constructor.

## Base de datos

Motor: PostgreSQL. Ejecutar los scripts de la carpeta `sql/` en orden si
la base de datos se crea desde cero. La tabla `clientes` (`sql/clientes.sql`)
es necesaria para el módulo de Clientes.

## Pruebas unitarias

Ubicadas en `test/donlalo/service/`, usando JUnit 4. Prueban las reglas de
negocio de `ProductoService` y `VentaService` con DAO falsos en memoria
(no requieren conexión a la base de datos para correr).

Para ejecutarlas en NetBeans: clic derecho en el proyecto → Test.

## Pendientes

- Módulo de Inventario (tabla `movimientos_inventario` ya creada en BD).
- Módulo de Reportes.
- Mover las credenciales de la base de datos fuera del código fuente
  (por ejemplo, a un archivo `.properties` que no se suba al repositorio).
