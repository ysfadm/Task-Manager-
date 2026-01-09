# Task Manager API

Basit bir Spring Boot To-Do backend'i. In-memory (volatile) saklama ile temel CRUD uç noktalarını sağlar.

## Gereksinimler
- Java 17
- Maven 3.8+

## Çalıştırma
```bash
mvn spring-boot:run
```

## HTTP Uç Noktaları
- `GET /tasks` — tüm görevleri listele
- `GET /tasks/{id}` — tek görevi getir
- `POST /tasks` — yeni görev oluştur
  - Örnek gövde:
  ```json
  {"title":"alışveriş","description":"süt al","status":"PENDING"}
  ```
- `PUT /tasks/{id}` — görevi güncelle
- `DELETE /tasks/{id}` — görevi sil

## Notlar
- `status` alanı: `PENDING`, `IN_PROGRESS`, `DONE`
- Veri kalıcı değildir; uygulama yeniden başlatıldığında temizlenir.
- Validation: `title` boş olamaz.
