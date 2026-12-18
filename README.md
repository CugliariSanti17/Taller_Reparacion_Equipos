# Sistema de Gestión para Taller de Reparación de Equipos

Aplicación de escritorio desarrollada en **Java** (POO + **Java Swing**) con persistencia en **MySQL mediante JDBC**, manteniendo además compatibilidad dual con la ejecución de pruebas y consultas por **consola** sobre las colecciones en memoria de la clase `Taller`.

---

## Características Principales

* **Gestión ABM con borrado lógico:** Alta, modificación y cambio de estado (activo/inactivo) para **Clientes**, **Técnicos** y **Repuestos**, con cuadros de diálogo de confirmación.
* **Ciclo de vida estricto de Órdenes:**
  `INGRESADA` $\rightarrow$ `PRESUPUESTADA` $\rightarrow$ `APROBADA` $\rightarrow$ `ENTREGADA` (con posibilidad de pasar a `CANCELADA` desde cualquier estado no final).
* **Presupuestos e integridad histórica:**
  * Cálculo automático de materiales, mano de obra (polimorfismo mediante `ModalidadReparacion`: Estándar $\$12.000$/h vs. Garantía $\$0$ con comprobante) y total general.
  * Los precios unitarios quedan **congelados** en `detalle_presupuesto` al momento de presupuestar; cambios posteriores en el catálogo no alteran presupuestos ya emitidos.
* **Control atómico de stock y transacciones JDBC:**
  * Presupuestar no descuenta stock; **aprobar** valida y descuenta el stock de forma atómica (`setAutoCommit(false)`, `commit()`, `rollback()`).
  * **Cancelar** desde `APROBADA` restituye exactamente el stock previamente descontado y registra el motivo (`MotivoCancelacion`) y la fecha en la tabla `cancelacion`.
* **Sincronización Memoria–BD (`CargadorBD`):** Hidratación completa del objeto `Taller` desde MySQL mediante `CargadorBD.cargarTodo(Taller)` y recuperación ante errores SQL con `rollBackTaller()`.
* **Interfaz gráfica (`PanelOrdenes` y `VerPresupuesto`):**
  * Filtros combinables por **N° de Orden (ID)**, **Serie del equipo**, **Cliente** y **Estado** (incluyendo el atajo `"Pendientes (Aprob. / Entrega)"`).
  * Informe condicional de trabajos entregados (`ENTREGADA`) mostrando cantidad y suma de importes presupuestados (valor presupuestado, no dinero cobrado).
  * Ventana modal `VerPresupuesto` con resumen general y detalle desglosado de repuestos.

---

## Requisitos Previos

* **Java JDK** 17 o superior (compatible con NetBeans IDE).
* **MySQL Server** 8
* **MySQL Connector/J** (driver JDBC) agregado a las librerías del proyecto.

---

## Configuración de la Base de Datos

1. Crear la base de datos en MySQL y ejecutar el script SQL con las tablas del esquema:
   * `cliente`
   * `tecnico`
   * `repuesto`
   * `equipo`
   * `orden`
   * `presupuesto`
   * `detalle_presupuesto`
   * `cancelacion`
2. Verificar las credenciales de conexión (URL, usuario y contraseña) en la clase `Conexion` dentro del paquete `taller_reparacion_conexion_bd`.

---

## Estructura General del Proyecto

* `taller_reparacion`: Modelo de dominio y reglas de negocio (`Taller`, `Orden`, `Presupuesto`, `DetallePresupuesto`, `Cliente`, `Tecnico`, `Repuesto`, `Equipo`, `ModalidadReparacion`, `EstadoOrden`, `MotivoCancelacion`, etc.).
* `taller_reparacion_conexion_bd`: Gestión de conexión JDBC (`Conexion`) y sincronización entre MySQL y la memoria (`CargadorBD`).
* `taller_reparacion_vista`: Interfaz gráfica en Java Swing (`FormularioBase`, `PanelOrdenes`, `VerPresupuesto` y paneles de gestión de entidades).

---

## Modos de Ejecución

### 1. Modo Interfaz Gráfica (GUI)
Ejecutar la ventana principal del proyecto desde el IDE (NetBeans). Al iniciar, `CargadorBD.cargarTodo(taller)` cargará los datos desde MySQL y permitirá operar desde los paneles visuales.

### 2. Modo Consola (Consultas Requeridas y Pruebas en `main`)

> ⚠️ **IMPORTANTE – Ejecución de pruebas y consultas por consola en `main`:**
>
> * **Descomentar y ejecutar de a una:** Tanto las **consultas requeridas por consola** como las **consultas de prueba por consola** ubicadas en el método `main` deben **descomentarse y ejecutarse una por una**. Ejecutar varios bloques en simultáneo puede provocar errores de estado o conflictos entre operaciones sobre las mismas entidades.
> * **Actualizar las fechas antes de ejecutar:** Es **fundamental editar las fechas** en las consultas de prueba antes de correrlas. El sistema aplica validaciones estrictas de cronología (**ninguna fecha puede ser anterior a la fecha del estado actual de la orden**); si se dejan fechas desactualizadas o incoherentes respecto de la fecha actual o del estado previo, la operación será rechazada por las validaciones del dominio.

---

## Reglas de Negocio Clave

* Identificadores únicos y cadenas de texto no vacías ni compuestas solo por espacios.
* Cantidades, stock y horas estimadas deben ser enteros positivos ($> 0$).
* Clientes, técnicos y repuestos inactivos no pueden participar en órdenes nuevas, pero sus registros históricos siguen siendo consultables.
* Un equipo no puede tener más de una orden abierta en simultáneo.
* Las órdenes en estado `ENTREGADA` o `CANCELADA` son estados finales y no admiten modificaciones ni nuevas cancelaciones.