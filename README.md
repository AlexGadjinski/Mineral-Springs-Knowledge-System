> ⚠️ **Project Status: In Development**
>
> This project is currently a **work in progress**. Features are being actively developed and refined as part of a knowledge-based system for Bulgarian mineral springs.

# ♨️ Mineral Springs Knowledge System

The **Mineral Springs Knowledge System** is a RESTful backend service built with **Spring Boot** that provides structured knowledge about mineral springs in Bulgaria.

It serves as a **centralised, file-based knowledge base** that can be consumed by various frontend applications — from interactive maps to expert consultation tools.

---

# 🔧 Core Functionalities

## 1. Knowledge Base

- All knowledge is stored in **YAML files** under `resources/knowledge/`.
- Data is **loaded into memory at application startup** — no database required.
- Easily extensible:
    - Add new springs
    - Add minerals
    - Add diseases
    - Add regions

Simply create a new **YAML file** and restart the application.

---

## 2. REST API

The service provides **read-only access** to all knowledge resources.

### Example Endpoints

**List all mineral springs**

```bash
GET /api/v1/springs
```

**Get details about a specific spring**

```bash
GET /api/v1/springs/{id}
```

**Reference data**

```bash
GET /api/regions
GET /api/minerals
GET /api/diseases
```

All endpoints return **JSON** and are designed for easy integration with any frontend client.

---

## 3. Inference Engine & Recommendations

The system includes a **custom rule-based inference engine** (no external rules engine) that evaluates user queries and returns **personalised spring recommendations**.

---

### Recommendation Request

Send a **GET request** to `/api/v1/recommendations` with any combination of the following **query parameters**:

| Parameter | Type | Description                                      |
|-----------|------|--------------------------------------------------|
| `diseaseId` | string | ID of a disease (e.g. `arthritis`)               |
| `mineralIds` | list of strings | List of mineral IDs (e.g. `sulfur`, `magnesium`) |
| `regionId` | string | ID of a region (e.g. `rila-pirin`)               |
| `minTemperature` | integer | Minimum desired water temperature (°C)           |
| `maxTemperature` | integer | Maximum desired water temperature (°C)           |
| `minMineralization` | number | Minimum mineralisation (g/l)               |
| `maxMineralization` | number | Maximum mineralisation (g/l)               |

All parameters are **optional** — the inference engine will only apply the criteria that are present in the request.

---

# 🔗 Integration with Client Applications

This service is designed to be consumed by **any frontend application**, such as:

- An **interactive map** displaying mineral springs with filtering options
- An **expert consultation tool** recommending springs based on symptoms
- An **educational platform** for studying Bulgarian balneology
- A **tourist information system** presenting spa destinations

The API is **fully decoupled from clients**, allowing multiple frontends to reuse the same knowledge base.

---

# 📁 Tech Stack

- **Java 21**
- **Spring Boot 4.x**
- **Spring Web (REST API)**
- **Jackson** (YAML parsing)
- **Maven** (project management)
