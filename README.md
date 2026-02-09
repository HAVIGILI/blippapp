# BlippStore - Android Prototyp

En Android-prototyp för Blipply's grossist- och kreditmodul. Appen demonstrerar ett fungerande användarflöde för handlare att bläddra i produktkatalog, lägga beställningar och välja betalningsmetod.

## Användarflöde

1. **Login** - Handlare anger sitt namn för att logga in
2. **Catalog** - Bläddra genom grossist-produkter med RecyclerView
3. **Cart** - Lägg till/ta bort produkter från varukorg
4. **Checkout** - Välj betalningsmetod (3 alternativ)
5. **Order Summary** - Bekräftelse med orderdetaljer och kreditlevillkor

## Arkitektur

### Lagdelning

```
Presentation Layer (UI)
  ├── Activities (Login, Catalog, Cart, Checkout, OrderSummary)
  ├── Adapters (ProductAdapter)
  └── Layouts (XML)
         ↓
Business Logic Layer
  ├── CartRepository
  ├── SessionManager
  └── Models (CartItem)
         ↓
Data Layer
  ├── ProductRepository (mock data)
  ├── OrderRepository (order storage)
  └── Models (Product, Order, PaymentMethod)
```

### Paketstruktur

```
com.example.blippstore
├── MainActivity
├── core/
│   ├── model/
│   │   ├── Product.java
│   │   ├── Order.java
│   │   ├── PaymentMethod.java
│   │   └── CartItem.java
│   ├── repository/
│   │   ├── ProductRepository.java
│   │   └── OrderRepository.java
│   ├── cart/
│   │   └── CartRepository.java
│   └── SessionManager.java
└── ui/
    ├── auth/ → LoginActivity.java
    ├── catalog/ → CatalogActivity.java, ProductAdapter.java
    ├── cart/ → CartActivity.java
    ├── checkout/ → CheckoutActivity.java
    └── order/ → OrderSummaryActivity.java
```

## Funktioner

### ✅ Implementerat

- Autentisering (SharedPreferences)
- Produktkatalog med RecyclerView
- Varukorg (add/remove/clear)
- 3 betalningsmetoder
- Orderbekräftelse med kreditlevillkor
- Responsiv design med ScrollView
- Svenska språket
- SEK-valutor

### ❌ Ej implementerat

- Persistent orderlagring
- Kreditkontroll
- Produktsökning
- Orderhistorik
- Real API-integration

## Mockad data

### 8 Produkter (SEK)

- Ris (25kg): 2 950 SEK
- Mjölk (50L): 2 150 SEK
- Socker (20kg): 2 650 SEK
- Olja (20L): 3 650 SEK
- Potatis (25kg): 450 SEK
- Vetemjöl (50kg): 1 950 SEK
- Salt (10kg): 6 500 SEK
- Pasta (20kg): 4 850 SEK

### Betalningsmetoder

1. **Förskottsbetalning** - Betala innan leverans
2. **Kredit** - Betala senare (upp till 50% av ordervärdet)
3. **Betalning på plats** - Betala när varan levereras

## Bygga & köra

### Krav

- Android Studio
- JDK 11+
- Android SDK 24-36

### Instruktioner

1. Öppna projektet i Android Studio
2. Synkronisera Gradle: `File → Sync Now`
3. Kör appen: `Shift + F10`

## Designbeslut

### Prioriteringar från kravspec

1. ✅ Inloggad merchant kan bläddra katalog
2. ✅ Skapa order med en eller flera produkter
3. ✅ Välja betalningsmetod vid checkout
4. ✅ Ordersammanfattning med betalning, kredit och status

### Antaganden

- En handlare per session
- Varukorg per session (ej persistent)
- Kredit max 50% av ordervärdet
- Orderstatus alltid "Väntande"

## AI-assistans

Denna prototyp utvecklades främst med hjälp av vscode agent (auto, claude haiku 4.5) som 
kodassistent. Men Android Studio användes också för testkörningar och kodning.

### Hur Claude användes

- Arkitektur-design och paketstruktur
- Activity och Layout-implementering
- Model och Repository-klasserna
- RecyclerView Adapter
- RadioGroup-problemlösning
- Kodrefactoring och namngivning

### Ändringar från initiala förslag

- **RadioGroup fix** - Togs bort CardView inuti RadioGroup
- **Default selection** - Removed för aktivt val
- **Naming** - Standardiserat till priceSEK, totalSEK
- **Produkter** - Svenska grossistvaror istället för generiska

### Egna beslut

- Design och funktionalitet
- Val av 8 svenska produkter
- SEK som valuta

## Nästa steg (om utveckling fortsätter)

1. Database (Room) för persistent lagring
2. Lagersaldo
3. Produktfilter/sök
4. Äkta inloggning

## Tekniska detaljer

### Dependencies

- AndroidX AppCompat
- Material Design
- RecyclerView
- CardView

### Build

- compileSdk: 36
- minSdk: 24
- targetSdk: 36
- Java 11

## Git-historia

```
Commit 1: feat: Implement product catalog with RecyclerView
Commit 2: feat: Add checkout flow with payment selection
commit 3: feat: Add Counter of products added to cart
Commit 4: docs: Add comprehensive README
```

Se `git log` för detaljer.

---

**Prototyp för Blipply AB** | Februari 2026
