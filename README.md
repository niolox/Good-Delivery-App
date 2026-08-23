# Lieferservice Android App (Lieferando / Wolt Äquivalent)

Eine vollständige, moderne und responsive Lieferdienst-Anwendung für Android mit Jetpack Compose, Kotlin, Material Design 3 und simuliertem reaktiven API-Layer.

---

## 📱 Features & Screens

### 1. 🍽️ Restaurant-Liste (Route `/`)
- **Übersichtliche Restaurant-Karten** mit Food-Hero-Bildern, Qualitätsbewertungen (⭐ 4.8), Lieferzeiten (25–35 Min), Liefergebühren und Küchen-Tags.
- **Echtzeit-Suchfeld** filtert direkt nach Restaurantname, Küche oder Menügerichten.
- **Horizontale Filter-Chips** nach Küchenart (Alle, Pizza & Italienisch, Burger & American, Sushi & Japanisch, Asiatisch, Döner, Mexikanisch, Desserts).
- **Lade- & Leerzustände** mit intuitiver Benutzerführung.

### 2. 📖 Restaurant-Detail & Speisekarte (Route `/restaurant/:id`)
- **Restaurant-Header** mit Hero-Banner, Adresse, Öffnungszeiten, Bewertung und Mindestbestellwert.
- **Kategorie-Tabs** (Beliebt, Pizza, Burger, Vorspeisen, Desserts, Getränke usw.).
- **Detaillierte Speisekarte** mit Preisen in Euro (€), Beschreibungen und Ernährungs-Badges (🌱 Veggie, 🔥 Scharf, ★ Beliebt).
- **Direktes Hinzufügen / Mengensteuerung** (+ / - Stepper) für jedes Gericht.

### 3. 🛒 Warenkorb (Modal BottomSheet & Floating Action Bar)
- **Single-Restaurant-Regel**: Der Warenkorb enthält immer nur Artikel eines einzelnen Restaurants. Beim Versuch, Speisen eines anderen Restaurants hinzuzufügen, erscheint ein Bestätigungsdialog (*"Warenkorb leeren und neues Restaurant wählen?"*).
- **Mengenverwaltung**: Artikel erhöhen, verringern, löschen oder gesamten Warenkorb leeren.
- **Mindestbestellwert-Prüfung** mit dynamischem Hinweisbalken.
- **Trinkgeld-Auswahl** für den Kurier (+1 €, +2 €, +3 €).
- **Floating Cart Bar**: Schwebender Action-Balken mit Artikelanzahl und Gesamtsumme.

### 4. 💳 Checkout (Route `/checkout`)
- **Lieferadresse-Formular** (Name, Straße, Hausnummer, PLZ, Stadt, Etage/Hinweis, Telefonnummer) inklusive Feldvalidierung.
- **Lieferzeit-Auswahl** (*Schnellstmöglich ca. 25–35 Min*, *in 45 Min*, *in 60 Min*).
- **Zahlungsmethode-Radioauswahl** (*Kreditkarte / Apple Pay*, *PayPal*, *Klarna Sofort*, *Barzahlung*).
- **Detaillierte Kostenaufstellung** mit Zwischensumme, Liefergebühr, Trinkgeld und Gesamtsumme.
- **Simulierter Checkout-Lauf** mit 450ms Server-Latenz.

### 5. 🛵 Live Bestell-Tracking (Route `/order/:id`)
- **Status-Stepper mit 5 Phasen**:
  1. *Bestellung eingegangen* (Pending)
  2. *Vom Restaurant bestätigt* (Accepted)
  3. *In Zubereitung* (Preparing)
  4. *Kurier ist unterwegs* (Delivering)
  5. *Erfolgreich geliefert* (Delivered)
- **Live-Countdown-Timer** für die voraussichtliche Ankunftszeit (sekundengenau).
- **Automatischer Fortschritt**: Der Status schaltet alle 10 Sekunden automatisch einen Schritt weiter.
- **Kurier- & Support-Schnellaktionen** sowie Bestelldetails-Akkordeon.

---

## 🛠️ Technische Architektur
- **UI:** Jetpack Compose & Material Design 3
- **Navigation:** Navigation Compose mit typsicheren Routen
- **State Management:** MVVM mit `DeliveryViewModel`, `StateFlow` und reaktiven `combine`-Flows
- **API & Daten:** `DeliveryApiService` mit künstlicher Latenz (300–500ms) und reaktiver Bestellsynchronisation
- **Mock-Daten:** 7 vielseitige Restaurants mit je 10–14 detaillierten Gerichten
