
# Gra w kości

**Aplikacja mobilna symulująca grę w kości**, wykonana w środowisku **Android Studio** z wykorzystaniem języka **Java** oraz **XML**.

---

## Opis projektu

Aplikacja umożliwia losowanie pięciu kości, automatyczne naliczanie punktów oraz sumowanie wyników kolejnych rzutów.

## Funkcjonalności

- **Losowanie pięciu kości** o wartościach od 1 do 6.
- **Wyświetlanie grafik** odpowiadających wylosowanym wartościom.
- **Automatyczne obliczanie punktów** za każde losowanie.
- **Sumowanie zdobytych punktów** w ramach jednej gry.
- **Resetowanie wyników** oraz przywracanie początkowych grafik kości.

## Zasady punktacji

Punkty przyznawane są za wartości, które wystąpiły **co najmniej dwa razy**. Liczby występujące tylko raz nie są punktowane.

**Przykład losowania:**

| Wylosowane kości | Obliczenie punktów | Wynik |
|:---:|:---:|:---:|
| 2, 5, 2, 1, 5 | 2 + 2 + 5 + 5 | **14 punktów** |

## Wykorzystane technologie

| Technologia | Zastosowanie |
|---|---|
| **Java** | Logika aplikacji |
| **XML** | Projektowanie interfejsu użytkownika |
| **Android Studio** | Środowisko programistyczne |
| **LinearLayout** | Organizacja elementów interfejsu |

## Wygląd aplikacji

Interfejs został wykonany zgodnie z wymaganiami zadania.

**Zastosowana kolorystyka:**

- Tło aplikacji: `#F5F5DC`
- Nagłówek: `#A52A2A`
- Przyciski: `#D2691E`
- Tekst nagłówka: `#FFFFFF`
- Tło obrazów kości: `#FFFFFF`

## Uruchomienie aplikacji

1. Sklonuj repozytorium:

   ```bash
   git clone LINK_DO_REPOZYTORIUM
   ```

2. Otwórz projekt w **Android Studio**.
3. Poczekaj na synchronizację Gradle.
4. Uruchom emulator Androida lub podłącz urządzenie.
5. Kliknij przycisk **Run**, aby uruchomić aplikację.

## Zrzuty ekranu

Zrzuty ekranu przedstawiają najważniejsze etapy działania aplikacji:

1. **Stan początkowy**

<img width="250" alt="Stan początkowy" src="https://github.com/user-attachments/assets/09346fc8-f32d-478a-a6fc-30c4a104d5df" />

2. **Pierwsze losowanie**

<img width="250" alt="Pierwsze losowanie" src="https://github.com/user-attachments/assets/7257a1d3-f691-4f4d-861b-0ac70c103a22" />

3. **Kolejne losowania**

<img width="250" alt="Kolejne losowania" src="https://github.com/user-attachments/assets/413acd79-5d45-438f-bcd6-5637ca6d387e" />

4. **Reset wyniku**

<img width="250" alt="Reset wyniku" src="https://github.com/user-attachments/assets/2cd4e77a-de7f-46b1-b9bb-9a7d95afad31" />

## Autor

**Szymon Górski**

---

*Projekt wykonany w ramach zadania z programowania aplikacji mobilnych.*
