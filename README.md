# 🧠 AI Projekt – Kalkulator Zdrowia (BMI & BMR)

Prosta aplikacja webowa zbudowana w oparciu o **Spring Boot**, służąca do obliczania:
- wskaźnika **BMI**
- dziennego zapotrzebowania kalorycznego (**BMR / TDEE**)

---

## 🚀 Stack technologiczny

### Backend
- Java 17+
- Spring Boot 4.x
- Spring Security (Basic Auth)

### Dane
- JPA / Hibernate
- PostgreSQL

### Frontend
- Thymeleaf
- HTML5
- CSS3

### Narzędzia
- Maven
- Lombok
- ModelMapper

---

## 🛠️ Jak uruchomić projekt na innym urządzeniu?

### Wymagania wstępne
- Zainstalowane **JDK 17 lub nowsze**
- Zainstalowany **PostgreSQL**
- **Maven** (lub użycie dołączonego `mvnw`)

---

## 🗄️ Konfiguracja bazy danych

1. Uruchom serwer PostgreSQL
2. Utwórz nową bazę danych:
   ```sql
   CREATE DATABASE aiprojekt;

Otwórz plik src/main/resources/application.properties

    spring.datasource.username=twoja_nazwa_uzytkownika
    spring.datasource.password=twoje_haslo;

## Kompilacja i uruchomienie

W terminalu, w głównym folderze projektu, wykonaj:

    ./mvnw clean install
    ./mvnw spring-boot:run

## Dane do logowania

Aplikacja posiada wbudowany mechanizm inicjalizacji danych. Przy pierwszym starcie tworzony
jest użytkownik:

    Login:admin
    Hasło:admin123

📖 Dokumentacja Funkcjonalna

## Endpointy

    / - Dashboard (wymaga logowania). Wybór między kalkulatorami.
    /bmi - Formularz i wynik obliczeń BMI.
    /calories - Formularz i wynik zapotrzebowania kalorycznego.
    /login - Standardowy formularz logowania Spring Security.

## Logika Obliczeń

- BMI: Wykorzystuje wzór masa / wzrost^2. Wynik jest klasyfikowany (niedowaga, norma, itd.).
- BMR: Wykorzystuje wzór Mifflina-St Jeora, uwzględniając płeć, wagę, wzrost oraz wiek.
- TDEE: Wynik BMR jest mnożony przez współczynnik aktywności fizycznej (PAL).

🏗️ Struktura Projektu

    src/main/java/.../config
    └── Konfiguracja Spring Security i ModelMappera

    src/main/java/.../controller
    └── Obsługa żądań HTTP i nawigacja

    src/main/java/.../service
    └── Logika biznesowa i algorytmy obliczeniowe

    src/main/resources/templates
    └── Widoki Thymeleaf (HTML)

    src/main/resources/static
    └── Pliki CSS i zasoby statyczne