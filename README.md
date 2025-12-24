# 🚀 Redis Cache - Spring Boot Örnek Projesi

Redis kullanarak önbellekleme (caching) yapan basit bir Spring Boot uygulaması.

---

## 📋 İçindekiler

- [Redis Nedir?](#-redis-nedir)
- [Teknolojiler](#-teknolojiler)
- [Kurulum](#-kurulum)
- [API Endpoints](#-api-endpoints)
- [Cache Anotasyonları](#-cache-anotasyonları)

---

## 🔴 Redis Nedir?

**Redis** (Remote Dictionary Server), açık kaynaklı, bellek içi (in-memory) çalışan bir veri yapısı deposudur.

### Temel Özellikleri:
| Özellik | Açıklama |
|---------|----------|
| ⚡ Hızlı | Verileri RAM'de tuttuğu için çok hızlıdır |
| 📦 Key-Value | Anahtar-değer yapısında veri saklar |
| 🔄 Persistence | Verileri diske yazabilir |
| 📊 Veri Yapıları | String, List, Set, Hash, Sorted Set destekler |

### Ne İçin Kullanılır?
- ✅ **Caching** - Veritabanı sorgularını önbellekleme
- ✅ **Session Store** - Kullanıcı oturumlarını saklama
- ✅ **Message Queue** - Mesaj kuyruğu olarak
- ✅ **Rate Limiting** - İstek sınırlama

---

## 🛠 Teknolojiler

| Teknoloji | Versiyon |
|-----------|----------|
| Java | 21 |
| Spring Boot | 4.0.1 |
| Redis | Latest |
| PostgreSQL | Latest |
| Gradle | - |
| Lombok | - |

---

## 🚀 Kurulum

### 1. Docker ile Redis ve PostgreSQL Başlatma

```bash
docker-compose up -d
```

Bu komut şunları başlatır:
- **Redis** → `localhost:6379`
- **PostgreSQL** → `localhost:5432`
- **Adminer** → `localhost:8001`

### 2. Uygulamayı Çalıştırma

```bash
./gradlew bootRun
```

Uygulama `http://localhost:8080` adresinde çalışacaktır.

---

## 📡 API Endpoints

| Method | Endpoint | Açıklama |
|--------|----------|----------|
| `POST` | `/api/v1/users/create` | Yeni kullanıcı oluştur |
| `GET` | `/api/v1/users/all` | Tüm kullanıcıları getir |
| `GET` | `/api/v1/users/get-user-by-id/{id}` | ID ile kullanıcı getir |
| `PUT` | `/api/v1/users/update` | Kullanıcı güncelle |
| `DELETE` | `/api/v1/users/delete?id={id}` | Kullanıcı sil |

### Örnek İstekler

**Kullanıcı Oluşturma:**
```json
POST /api/v1/users/create
{
    "username": "mehmet",
    "password": "123456"
}
```

**Kullanıcı Güncelleme:**
```json
PUT /api/v1/users/update
{
    "id": 1,
    "username": "mehmet_yeni",
    "password": "654321"
}
```

---

## 🏷 Cache Anotasyonları

Spring Cache ile Redis entegrasyonunda kullanılan 3 temel anotasyon:

### 1. `@Cacheable`
Metod sonucunu önbelleğe alır. Aynı parametrelerle tekrar çağrıldığında veritabanına gitmez.

```java
@Cacheable(value = "users", key = "#root.methodName")
public List<User> getUsers() {
    return userRepository.findAll();
}
```

### 2. `@CachePut`
Her çağrıda metodu çalıştırır ve sonucu önbelleğe yazar. Güncelleme işlemlerinde kullanılır.

```java
@CachePut(cacheNames = "user_id", key = "'getUserById'+#dto.id()")
public User updateUser(UpdateUserDto dto) {
    // güncelleme işlemi
}
```

### 3. `@CacheEvict`
Önbellekten veri siler. Silme veya oluşturma işlemlerinde eski cache'i temizler.

```java
@CacheEvict(value = {"users", "user_id"}, allEntries = true)
public User createUser(CreateUserDto dto) {
    // oluşturma işlemi
}
```

---

## 📁 Proje Yapısı

```
src/main/java/com/mehmetberkan/redismedium/
├── config/
│   └── RedisConfig.java      # Redis konfigürasyonu
├── controller/
│   └── UserController.java   # REST API endpoint'leri
├── dto/
│   ├── CreateUserDto.java    # Kullanıcı oluşturma DTO
│   └── UpdateUserDto.java    # Kullanıcı güncelleme DTO
├── entity/
│   └── User.java             # Kullanıcı entity
├── repository/
│   └── UserRepository.java   # JPA repository
├── service/
│   └── UserService.java      # İş mantığı + Cache işlemleri
└── RedisMediumApplication.java
```

---

## ⚙️ Konfigürasyon

`application.yml` dosyasındaki önemli ayarlar:

```yaml
spring:
  data:
    redis:
      host: redis
      port: 6379
      timeout: 10000ms
  cache:
    type: redis
    redis:
      time-to-live: 30        # Cache süresi (saniye)
      cache-null-values: false
```

---

## 👤 Geliştirici

**Mehmet Berkan Akbulut**

---

## 📝 Lisans

Bu proje eğitim amaçlıdır.

