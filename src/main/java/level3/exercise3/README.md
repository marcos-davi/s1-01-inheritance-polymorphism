# Proyecto de Consolidación: Fleet & Logistics Hub

**Paquete:** `level3.exercise3`  
**Objetivo:** Consolidar la arquitectura de 3 capas, herencia, polimorfismo, encapsulación y principios SOLID/DRY/KISS en Java.

---

## Arquitectura General

La aplicación debe dividirse estrictamente en tres capas independientes:

1. **Capa 1 — Modelo de Dominio:** Entidades (`Shipment`, sus 5 subclases y `Driver`). Contienen estado, reglas de cálculo y protección de invariantes.
2. **Capa 2 — Lógica de Negocio (`LogisticsManager`):** Coordina la flota de conductores y envíos. **Prohibido** el uso de `Scanner` o `System.out.println`.
3. **Capa 3 — Presentación (`Main`):** Interfaz interactiva de consola con lectura segura y gestión de menú.

---

## Capa 1: Modelo de Dominio

### 1. Clase abstracta `Shipment`

* **Atributos:**
  * `private final String trackingCode`
  * `private String destination` *(opcional)*
  * `private double shippingCost`
  * `private int estimatedDays`
* **Constructor:**
  * `public Shipment(String trackingCode)`
* **Métodos:**
  * *Getters* públicos para todos los atributos (`getTrackingCode()`, `getDestination()`, `getShippingCost()`, `getEstimatedDays()`).
  * `public void setDestination(String destination)`
  * *Setters* protegidos (`protected void setShippingCost(double shippingCost)` y `protected void setEstimatedDays(int estimatedDays)`) para que únicamente las subclases puedan establecer los valores calculados.
* **Métodos abstractos:**
  * `public abstract double calculateShippingCost();`
  * `public abstract int calculateEstimatedDays();`

### 2. Las 5 subclases concretas de `Shipment`

Cada subclase debe:
* Declarar todos los importes, recargos y días como constantes `private static final`.
* Invocar `setShippingCost(calculateShippingCost())` y `setEstimatedDays(calculateEstimatedDays())` dentro de su constructor.
* Comparar los `String` con `equalsIgnoreCase` colocando el literal delante (ej. `"International".equalsIgnoreCase(weightCategory)`).

| Subclase                | Atributos propios (`private final`)                     | Coste base (`€`) | Recargos de coste (`€`)                                                              | Días base | Ajuste de días                             |
|:------------------------|:--------------------------------------------------------|:----------------:|:-------------------------------------------------------------------------------------|:---------:|:-------------------------------------------|
| **`StandardParcel`**    | `weightCategory` (`String`), `isFragile` (`boolean`)              |      `12.0`      | `+8.0` si `weightCategory` es `"International"`; `+5.0` si `isFragile` es `true`               |    `3`    | `+4` si `weightCategory` es `"International"`        |
| **`ExpressEnvelope`**   | `city` (`String`), `urgentMorning` (`boolean`)          |      `18.0`      | `+10.0` si `city` es `"Madrid"` o `"Barcelona"`; `+7.0` si `urgentMorning` es `true` |    `1`    | `0` (sin cambios)                          |
| **`RefrigeratedCargo`** | `cargoType` (`String`), `deepFreeze` (`boolean`)        |      `95.0`      | `+40.0` si `cargoType` es `"Pharma"`; `+25.0` si `deepFreeze` es `true`              |    `2`    | `+1` si `deepFreeze` es `true`             |
| **`HeavyPallet`**       | `weightCategory` (`String`)                             |     `140.0`      | `+65.0` si `weightCategory` es `"Overweight"`                                        |    `4`    | `+2` si `weightCategory` es `"Overweight"` |
| **`VehicleTransport`**  | `vehicleType` (`String`), `enclosedTrailer` (`boolean`) |     `250.0`      | `+90.0` si `vehicleType` es `"Luxury"`; `+60.0` si `enclosedTrailer` es `true`       |    `5`    | `-1` si `enclosedTrailer` es `true`        |

### 3. Clase `Driver`

* **Atributos (`private final`):**
  * `name` (`String`)
  * `licenseId` (`String`)
  * `assignedShipments` (`List<Shipment>`, inicializada como `new ArrayList<>()`)
* **Constructor:**
  * `public Driver(String name, String licenseId)`
* **Métodos:**
  * `public String getName()`
  * `public String getLicenseId()`
  * `public List<Shipment> getAssignedShipments()` *(debe devolver `Collections.unmodifiableList(assignedShipments)` para proteger la encapsulación)*
  * `public void addShipment(Shipment shipment)` *(ignora `null` o envíos cuyo `trackingCode` ya exista en este conductor)*
  * `public boolean removeShipment(String trackingCode)` *(elimina por `trackingCode` ignorando mayúsculas/minúsculas usando `removeIf`)*

---

## Capa 2: Lógica de Negocio (`LogisticsManager`)

* **Estado interno:** `private final List<Driver> drivers = new ArrayList<>();`
* **Métodos públicos requeridos:**
  1. `public boolean addDriver(String name, String licenseId)` — Valida que no haya nulos/vacíos ni `licenseId` duplicado.
  2. `public boolean removeDriver(String licenseId)` — Elimina al conductor si existe.
  3. `public boolean assignShipmentToDriver(String licenseId, Shipment shipment)` — Asigna el envío al conductor validando que él `trackingCode` no exista en ningún conductor de la flota.
  4. `public boolean removeShipmentFromDriver(String licenseId, String trackingCode)` — Elimina el envío del conductor indicado.
  5. `public List<Shipment> getShipmentsByDriver(String licenseId)` — Devuelve `null` si el conductor no existe, o su lista de envíos asignados.
  6. `public int calculateShipmentDays(String licenseId, String trackingCode)` — Devuelve los días estimados de entrega, o `-1` si no existe el conductor o el envío.
  7. `public double calculateShipmentCost(String licenseId, String trackingCode)` — Devuelve el coste total en euros, o `-1.0` si no existe el conductor o el envío.
  8. `public boolean hasDriver(String licenseId)` — Indica si existe un conductor con ese identificador.

---

## Capa 3: Presentación (`Main`)

Implementa un menú interactivo en bucle `do-while` con lectura segura de enteros (`readInt` capturando `NumberFormatException`) y cadenas obligatorias (`readRequiredInput`, `readLicenseId`, `readTrackingCode`).

### Opciones del Menú

```text
--- FLEET & LOGISTICS HUB MENU ---
1. Register driver
2. Remove driver
3. Assign shipment to a driver
4. Remove shipment from a driver
5. Show all shipments by driver
6. Calculate shipment estimated delivery (days)
7. Calculate shipment total cost (€)
0. Exit
```

---

## Flujo de Commits Recomendado

1. `feat(domain): implement Shipment hierarchy and Driver model`
2. `feat(service): implement LogisticsManager business logic layer`
3. `feat(ui): implement interactive console menu in Main`