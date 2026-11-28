# Gra w kości

## Opis projektu

"Gra w kości" to aplikacja mobilna na system Android, stworzona w środowisku Android Studio. Umożliwia losowanie pięciu kości, wyświetlanie wylosowanych wyników oraz zdobywanie punktów za wartości, które wystąpiły co najmniej dwa razy.
Aplikacja zlicza punkty z każdego losowania i dodaje je do łącznego wyniku gry. Umożliwia również wyzerowanie zdobytych punktów i przywrócenie początkowego wyglądu kości.
Projekt został wykonany w języku Java, a interfejs użytkownika zaprojektowano w XML.

## Podgląd aplikacji

### Stan początkowy

![Stan początkowy](screenshots/stan_poczatkowy.png)

### Pierwsze losowanie

![Pierwsze losowanie](screenshots/stan_po_1_losowaniu.png)

### Kolejne losowanie

![Kolejne losowanie](screenshots/stan_kolejne_losowanie.png)

### Stan po resecie

![Stan po resecie](screenshots/stan_po_resecie.png)

## Funkcje aplikacji

- Losowanie pięciu kości.
- Wyświetlanie grafik odpowiadających wylosowanym wartościom.
- Przyznawanie punktów wyłącznie za wartości, które wystąpiły co najmniej dwa razy.
- Dodawanie punktów z kolejnych losowań do łącznego wyniku gry.
- Wyświetlanie wyniku bieżącego losowania.
- Wyświetlanie łącznego wyniku gry.
- Resetowanie wyników i przywracanie początkowych grafik kości.

## Technologie

- Android Studio
- Java
- XML
- Android SDK
- Git i GitHub

## Zasoby graficzne

Grafiki aplikacji znajdują się w katalogu `app/src/main/res/drawable/`.

- `question.jpg` – grafika początkowa kości.
- `k1.jpg` – grafika kości z jednym oczkiem.
- `k2.jpg` – grafika kości z dwoma oczkami.
- `k3.jpg` – grafika kości z trzema oczkami.
- `k4.jpg` – grafika kości z czterema oczkami.
- `k5.jpg` – grafika kości z pięcioma oczkami.
- `k6.jpg` – grafika kości z sześcioma oczkami.

## Zasady punktacji

Punkty przyznawane są wyłącznie za wartości, które wystąpiły na kościach co najmniej dwa razy.

Przykłady:
- Rzut: 2, 5, 2, 1, 5 – wynik: 14 punktów.
- Rzut: 3, 3, 3, 4, 6 – wynik: 9 punktów.
- Rzut: 1, 2, 3, 4, 5 – wynik: 0 punktów.

Punkty z każdego losowania są dodawane do całkowitego wyniku gry.

## Uruchomienie projektu

1. Sklonuj repozytorium lub pobierz projekt.
2. Otwórz projekt w Android Studio.
3. Poczekaj na zakończenie synchronizacji Gradle.
4. Uruchom aplikację na emulatorze lub urządzeniu z systemem Android.

## Autor

Kacper Boniecki
