# Проект: Transport Company Management System

## 1.1 Стартиране на приложението

Приложението е конзолно Java приложение.
### Стъпки:

1. Стартира се PostgreSQL базата (чрез Docker)
2. Стартира се Main класът
3. Появява се главното меню

Навигацията става чрез въвеждане на номер.

## 1.2 Управление на компании (Companies)

Функционалности:

- Създаване на компания
- Показване на всички компании
- Редакция на име
- Изтриване (само ако няма служители)
- Сортиране по:
    1. име
    2. приход

## 1.3 Управление на служители (Employees)

Функционалности:

- Създаване на служител
- Преглед на всички служители
- Сортиране по:
    1. заплата
    2. роля
- Редакция на име
- Изтриване (само ако принадлежи на компанията)

Поддържани роли: DRIVER, DISPATCHER, MECHANIC, MANAGER (case-insensitive)

## 1.4 Управление на клиенти (Clients)

Функционалности:

- Създаване на клиент към компания
- Преглед на всички клиенти
- Маркиране като платил
- Изтриване

## 1.5 Управление на превози (Transport)

Функционалности:

- Създаване на превоз
- Преглед на всички превози
- Сортиране по дестинация
- Филтриране по дестинация
- Маркиране като платен
- Изтриване
- Експорт във файл
- Зареждане от файл

Валидира се:
1. компанията да съществува
2. шофьорът да съществува
3. датата на пристигане да не е преди датата на тръгване

## 1.6 Управление на превозни средства (Vehicles)

Функционалности:

- Създаване
- Преглед
- Редакция
- Изтриване

Типове превозни средства: BUS, TRUCK, TANKER, VAN (case-insensitive)

## 1.7 Справки (Reports)

Системата поддържа:

- Общ брой превози
- Общ приход (само платени)
- Брой превози по шофьор
- Приходи по шофьор
- Приход за компания за период

## 2.1 Архитектура

Проектът използва слоеста архитектура:

UI (Menu)
↓
Service
↓
Repository
↓
Database (Hibernate / PostgreSQL)

## 2.2 DTO слой (Data Transfer Objects)

Използва се за:

- входни данни от потребителя
- валидация
- разделяне на UI от Entity логиката

Примери:

- CompanyCreateRequest
- EmployeeCreateRequest
- TransportCreateRequest

Всички DTO използват Jakarta Validation.

## 2.3 Entity слой

Съдържа JPA ентитети:

- Company
- Employee
- Client
- Transport
- Vehicle

Релации:

- Company → Employees (ManyToOne)
- Company → Transports (ManyToOne)
- Company → Vehicles (ManyToOne)
- Employee → Transport (ManyToOne)

## 2.4 Repository слой

Всеки entity има собствен repository:

- CompanyRepository
- EmployeeRepository
- TransportRepository
- VehicleRepository
- ClientRepository

Repository-тата:

- отварят Hibernate сесии
- изпълняват CRUD операции
- съдържат HQL заявки за справки и сортиране

## 2.5 Service слой (Business Logic)

Service класовете:

- валидират DTO обектите
- проверяват бизнес правила
- координират repository операции

Пример: TransportService.createTransport() проверява: съществуване на компания; съществуване на шофьор; валидност на датите

## 2.6 Валидация

Използва се централен клас: ValidationHelper
Той използва jakarta.validation; събира всички грешки; хвърля IllegalArgumentException с обобщено съобщение

## 2.7 Работа с файлове

TransportFileService:

- експортира превози във CSV файл
- чете превози от файл
- използва java.nio.file

Формат: id;from;to;departure;arrival;price;paid;driverId;companyId

# 3. Ипозлвани технологии 

## 3.1 Основни технологии

- Java
- PostgreSQL
- Hibernate ORM
- Gradle
- Docker (за BD)

## 3.2 Библиотеки

- hibernate-core
- jakarta.persistence
- jakarta.validation
- hibernate-validator
- Lombok

## 3.3 Инструменти

- IntelliJ IDEA
- Docker Compose
- Gradle Wrapper