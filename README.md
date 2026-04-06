# 🏥 API de Pacientes - Guía de uso con Postman

Este documento describe paso a paso cómo consumir el CRUD de pacientes usando Postman.

---

## 🚀 Requisitos

* Tener instalado Postman
* Tener la API corriendo en local o servidor

Ejemplo base URL:

```
http://localhost:8080/api/paciente
```

---

## 📌 Endpoints disponibles

| Método | Endpoint           | Descripción                 |
| ------ |--------------------| --------------------------- |
| GET    | /api/paciente/     | Obtener todos los pacientes |
| GET    | /api/paciente/{id} | Obtener paciente por ID     |
| POST   | /api/paciente      | Crear paciente              |
| PUT    | /api/paciente/{id} | Actualizar paciente         |
| DELETE | /api/paciente/{id} | Eliminar paciente           |

---

## 🧪 1. Obtener todos los pacientes

### 🔹 Método: GET

```
GET http://localhost:8080/api/paciente
```

## 🔍 2. Obtener paciente por ID

### 🔹 Método: GET

```
GET http://localhost:8080/api/paciente/1
```

### 📥 Respuesta esperada

```json
{
  "id": 1,
  "nombre": "Juan",
  "apellido": "Perez",
  "edad": 30
}
```

---

## ➕ 3. Crear paciente

### 🔹 Método: POST

```
POST http://localhost:8080/api/paciente
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "nombre": "Juan",
  "apellidos": "Pérez López From Postman",
  "fechaDeNacimiento": "1995-08-15",
  "genero": "M",
  "active": true,
  "numeroDeSeguridad": "NS-2026"
}
```
---

## ✏️ 4. Actualizar paciente

### 🔹 Método: PUT

```
PUT http://localhost:8080/api/paciente/1
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "nombre": "Juan",
  "apellidos": "Pérez López From Postman Updated",
  "fechaDeNacimiento": "1995-08-15",
  "genero": "M",
  "active": true,
  "numeroDeSeguridad": "NS-2026"
}
```
---

## ❌ 5. Eliminar paciente

### 🔹 Método: DELETE

```
DELETE http://localhost:8080/api/paciente/1
```

### 📥 Respuesta esperada

```
204 No Content
```
---

# 🏥 API de Doctor - Guía de uso con Postman

Este documento describe paso a paso cómo consumir el CRUD de doctor usando Postman.

---

Ejemplo base URL:

```
http://localhost:8080/api/doctor
```

---

## 📌 Endpoints disponibles

| Método | Endpoint           | Descripción                 |
| ------ |--------------------| --------------------------- |
| GET    | /api/doctor/     | Obtener todos los doctors |
| GET    | /api/doctor/{id} | Obtener doctor por ID     |
| POST   | /api/doctor      | Crear doctor              |
| PUT    | /api/doctor/{id} | Actualizar doctor         |
| DELETE | /api/doctor/{id} | Eliminar doctor           |

---

## 🧪 1. Obtener todos los doctors

### 🔹 Método: GET

```
GET http://localhost:8080/api/doctor
```

## 🔍 2. Obtener doctor por ID

### 🔹 Método: GET

```
GET http://localhost:8080/api/doctor/1
```


---

## ➕ 3. Crear doctor

### 🔹 Método: POST

```
POST http://localhost:8080/api/doctor
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "doctorId": 1,
  "nombre": "Juan from Postman",
  "apellido": "Pérez from Postman",
  "genero": "M",
  "active": true,
  "cedulaProfesional": "12345678",
  "especialidadId": 1
}
```
---

## ✏️ 4. Actualizar doctor

### 🔹 Método: PUT

```
PUT http://localhost:8080/api/doctor/1
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "doctorId": 1,
  "nombre": "Juan from Postman updated",
  "apellido": "Pérez from Postman",
  "genero": "M",
  "active": true,
  "cedulaProfesional": "12345678",
  "especialidadId": 1
}
```
---

## ❌ 5. Eliminar doctor

### 🔹 Método: DELETE

```
DELETE http://localhost:8080/api/doctor/1
```

### 📥 Respuesta esperada

```
204 No Content
```
---


# 🏥 API de especialidad - Guía de uso con Postman

Este documento describe paso a paso cómo consumir el CRUD de especialidad usando Postman.

---

Ejemplo base URL:

```
http://localhost:8080/api/especialidad
```

---

## 📌 Endpoints disponibles

| Método | Endpoint           | Descripción                      |
| ------ |--------------------|----------------------------------|
| GET    | /api/especialidad/     | Obtener todos los especialidades |
| GET    | /api/especialidad/{id} | Obtener especialidad por ID            |
| POST   | /api/especialidad      | Crear especialidad                     |
| PUT    | /api/especialidad/{id} | Actualizar especialidad                |
| DELETE | /api/especialidad/{id} | Eliminar especialidad                  |

---

## 🧪 1. Obtener todos los especialidad

### 🔹 Método: GET

```
GET http://localhost:8080/api/especialidad
```

## 🔍 2. Obtener especialidad por ID

### 🔹 Método: GET

```
GET http://localhost:8080/api/especialidad/1
```


---

## ➕ 3. Crear especialidad

### 🔹 Método: POST

```
POST http://localhost:8080/api/especialidad
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "nombreEspecialidad": "Cardiologia from postman"

}
```
---

## ✏️ 4. Actualizar especialidad

### 🔹 Método: PUT

```
PUT http://localhost:8080/api/especialidad/1
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "nombreEspecialidad": "Cardiologia from postman"

}
```
---

## ❌ 5. Eliminar doctor

### 🔹 Método: DELETE

```
DELETE http://localhost:8080/api/doctor/1
```

### 📥 Respuesta esperada

```
204 No Content
```


# 🏥 API de Cita - Guía de uso con Postman

Este documento describe paso a paso cómo consumir el CRUD de especialidad usando Postman.

---

Ejemplo base URL:

```
http://localhost:8080/api/citas
```

---

## 📌 Endpoints disponibles

| Método | Endpoint           | Descripción                      |
| ------ |--------------------|----------------------------------|
| GET    | /api/cita/     | Obtener todos los citas |
| GET    | /api/cita/{id} | Obtener cita por ID            |
| POST   | /api/cita      | Crear cita                     |
| PUT    | /api/cita/{id} | Actualizar cita                |
| DELETE | /api/cita/{id} | Eliminar cita                  |

---

## 🧪 1. Obtener todos los cita

### 🔹 Método: GET

```
GET http://localhost:8080/api/citas
```

## 🔍 2. Obtener cita por ID

### 🔹 Método: GET

```
GET http://localhost:8080/api/citas/1
```


---

## ➕ 3. Crear cita

### 🔹 Método: POST

```
POST http://localhost:8080/api/citas
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "citaInicio": "2026-04-10T15:30",
  "addMinutes": 30,
  "pacienteId": 1,
  "doctorId": 1
}
```
---

## ✏️ 4. Actualizar cita

### 🔹 Método: PUT

```
PUT http://localhost:8080/api/citas/1
```

### 🔹 Headers

```
Content-Type: application/json
```

### 🔹 Body (JSON)

```json
{
  "citaInicio": "2026-04-10T15:30",
  "addMinutes": 30,
  "pacienteId": 1,
  "doctorId": 1
}
```
---

## ❌ 5. Eliminar cita

### 🔹 Método: DELETE

```
DELETE http://localhost:8080/api/citas/1
```

### 📥 Respuesta esperada

```
204 No Content
```



## 👨‍💻 Autor

Oswaldo Casique Arzate
