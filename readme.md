# System Zarządzania Studentami (SMS)

Aplikacja do zarządzania danymi studentów z graficznym interfejsem użytkownika (GUI) i bazą danych SQLite.

## Funkcjonalności

- Dodawanie nowych studentów
- Usuwanie studentów
- Aktualizacja danych studentów
- Wyświetlanie wszystkich studentów
- Obliczanie średniej ocen
- Walidacja danych wejściowych
- Trwałe przechowywanie danych w bazie SQLite
- Automatyczne tworzenie bazy danych, kiedy nie istnieje

## Użytkowanie

### Dodawanie studenta

1. Wypełnij pola: **Student ID**, **Name**, **Age**, **Grade**
2. Kliknij **"Add Student"**
3. Walidacja:
    - ID i Name nie mogą być puste
    - Age musi być > 0
    - Grade musi być w zakresie 0-100

### Usuwanie studenta

1. Wpisz **Student ID** studenta do usunięcia
2. Kliknij **"Remove Student"**

### Aktualizacja danych studenta

1. Wypełnij **Student ID** oraz nowe dane (wszystkie dane muszą być wypełnione)
2. Kliknij **"Update Student"**

### Wyświetlanie wszystkich studentów

- Kliknij **"Display All Students"**
- Lista pojawi się w obszarze tekstowym na dole

### Obliczanie średniej ocen

- Kliknij **"Calculate Average"**
- Średnia wszystkich ocen pojawi się na dole
- ## Kompilacja i uruchomienie (wymagane intellij dla pewnosci)

#### Krok 1: Otwórz projekt
1. Uruchom **IntelliJ IDEA**
2. **File → Open**
3. Wybierz folder projektu **SMS**
4. Poczekaj aż IntelliJ zaindeksuje projekt

#### Krok 2: Skonfiguruj bibliotekę SQLite
1. **File → Project Structure** (Ctrl + Alt + Shift + S)
2. Wybierz **Modules** → zakładka **Dependencies**
3. Kliknij **+** (plus) → **JARs or directories**
4. Przejdź do folderu `lib/` w projekcie
5. Wybierz plik `sqlite-jdbc-3.51.1.0.jar`
6. Kliknij **OK** → **Apply** → **OK**

#### Krok 3: Uruchom aplikację
1. Otwórz plik **Main.java** w edytorze
2. Znajdź **zielony trójkąt** obok `public static void main`
3. Kliknij **Run 'Main.main()'**

4. Okno GUI powinno się otworzyć automatycznie
