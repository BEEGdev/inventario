# 📦 API de Gestión de Inventario

API REST simple para gestionar productos con Spring Boot y H2.

## 🚀 Ejecutar
```bash
./mvnw spring-boot:run
```

Servidor en: **http://localhost:8080**

## 🗄️ H2 Console

- URL: http://localhost:8080/h2-console
- JDBC: `jdbc:h2:mem:testdb`
- User: `sa`
- Pass: *(vacío)*

## 📋 Endpoints

### GET `/products` - Listar todos
```bash
curl http://localhost:8080/products
```

**Respuesta:**
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "price": 999.99,
    "quantity": 10
  },
  {
    "id": 2,
    "name": "Mouse",
    "price": 25.50,
    "quantity": 50
  }
]
```

---

### GET `/products/{name}` - Buscar por nombre
```bash
curl http://localhost:8080/products/Laptop
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "name": "Laptop",
  "price": 999.99,
  "quantity": 10
}
```

**Respuesta (404 Not Found):**
```json
"Producto no encontrado: Laptop"
```

---

### POST `/products` - Crear
```bash
curl -X POST http://localhost:8080/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Teclado","price":45.99,"quantity":20}'
```

**Respuesta (200 OK):**
```json
{
  "id": 6,
  "name": "Teclado",
  "price": 45.99,
  "quantity": 20
}
```

**Respuesta (400 Bad Request):**
```json
"El precio no puede ser negativo"
```

---

### PUT `/products/{name}` - Actualizar
```bash
curl -X PUT http://localhost:8080/products/Laptop \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop Gaming","price":1299.99,"quantity":5}'
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "name": "Laptop Gaming",
  "price": 1299.99,
  "quantity": 5
}
```

**Respuesta (404 Not Found):**
```json
"Producto no encontrado: Laptop"
```

---

### DELETE `/products/{id}` - Eliminar
```bash
curl -X DELETE http://localhost:8080/products/1
```

**Respuesta (200 OK):**
```
(sin contenido)
```

**Respuesta (404 Not Found):**
```json
"Producto no encontrado con id: 1"
```

---

## ✅ Validaciones

- Precio: no puede ser nulo o negativo
- Cantidad: no puede ser nula o negativa  
- Nombre: no puede ser nulo o vacío

## 📊 Datos Iniciales

Se cargan automáticamente 5 productos al arrancar:
- Laptop ($999.99)
- Mouse ($25.50)
- Teclado ($45.99)
- Monitor ($299.99)
- Webcam ($79.99)

## 🎯 Códigos HTTP

- `200` OK - Operación exitosa
- `400` Bad Request - Validación fallida
- `404` Not Found - Producto no encontrado
- `500` Internal Server Error - Error inesperado