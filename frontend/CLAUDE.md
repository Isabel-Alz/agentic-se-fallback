# Frontend Architektur

Diese Datei dokumentiert die Architektur und Entwicklungsrichtlinien für das Calvin Frontend.

## Architekturüberblick

Das Calvin Frontend ist eine **React SPA** mit **TypeScript**, **Vite** und **React Query**. Die Architektur folgt einer **Feature-basierten Struktur** mit klarer Layer-Trennung.

## Struktur

```
src/
├── components/      # Feature-Komponenten (booking/, calendar/, location/) + ui/ (shadcn/ui)
├── hooks/           # Custom React Hooks (kapseln React Query)
├── contexts/        # React Context für globalen Client State
├── routes/          # Route-Definitionen und Page Components
├── lib/             # Business Logic & API Layer (pure functions)
└── types/           # TypeScript Type Definitions
```

**Abhängigkeitsregel:** Components → Hooks → lib/ → types/

## Layer-Regeln

### Components (Presentation Layer)
Funktionale Komponenten mit expliziten Props Interfaces. **Named Exports** statt Default Exports. Keine Business Logic → verwende Custom Hooks. Absolute Imports mit `@/` Prefix.

### Hooks (Hook Layer)
Präfix **immer** mit `use`. Kapseln React Query Logik (Queries, Mutations, Cache Invalidierung). Exportiere aus `hooks/index.ts`.

### lib/ (Business Logic Layer)
**Keine React-spezifischen Imports** (Pure Functions). API-Calls, Validation, Error Handling. Klare Type Definitions für Inputs & Outputs.

### types/ (Type Layer)
`interface` für Objekt-Shapes. `type` für Unions, Intersections, Mapped Types. Exportiere aus `types/index.ts`.

## Technologie-Stack

**Core:** React 19, TypeScript, Vite, React Router v6

**State Management:**
- **Server State**: TanStack Query v5 (React Query) - Caching, Invalidierung, Background Refetching
- **Client State**: React Context - UI State, User Präferenzen

**UI & Styling:**
- **Tailwind CSS v4**: Utility-first CSS Framework
- **shadcn/ui**: Komponentenbibliothek (Radix UI + Tailwind)
- `class-variance-authority` (CVA): Type-safe Variant Management
- `clsx` + `tailwind-merge`: Conditional Class Merging (via `cn()` helper)
- `lucide-react`: Icon Library

**Utilities:** `date-fns` (Date/Time), `react-day-picker` (Calendar)

**Testing:** Playwright (E2E), ESLint (Linting)

## Implementierungsrichtlinien

### Components
Props Interface immer explizit definieren. Pure Functions ohne Side Effects (außer Event Handler). Business Logic gehört nicht in Components.

### Custom Hooks
Kapseln React Query Logik. Akzeptieren `options` Parameter für Flexibilität. Invalidieren Cache nach Mutations.

### API Layer (lib/)
Pure Functions ohne React-Dependencies. Input Validation vor API-Calls. Error Handling mit klaren Fehlermeldungen. Type-safe Inputs und Outputs.

### React Context
Context + Provider + Custom Hook in einer Datei. Custom Hook validiert Context Verfügbarkeit. Nur für wirklich globalen Client State. Für Server State: React Query verwenden.

### Routing
Nested Routes mit React Router v6. Layout Components mit `<Outlet />`. Route Components Suffix: `*Route` (z.B. `BookingDetailRoute`). Route-Definitionen in `routes/` organisieren.

### Styling
Bevorzuge Tailwind Utilities über Custom CSS. Verwende `cn()` Helper für conditional classes. Component Variants mit CVA definieren. Custom CSS nur für komplexe Animationen oder globale Styles.

### shadcn/ui Components
Basis: Radix UI (accessible, unstyled). Styling: Tailwind CSS. Location: `components/ui/`. Installation: `npx shadcn@latest add <component>`. Nicht modifizieren nach Installation (außer Variants).

### React Query Best Practices
Query Keys als Array mit hierarchischer Struktur. Factory Functions für konsistente Query Keys. Cache Invalidierung nach Mutations für UI Refresh. Konfiguriere `staleTime` für Performance Tuning.

## Path Aliases

Absolute Imports mit `@/` Prefix. Konfiguration in `tsconfig.json` mit `baseUrl` und `paths`. Verwende `@/components/`, `@/hooks/`, `@/lib/`, `@/types/`. Keine relativen Imports wie `../../../`.

## Error Handling

API Layer: Try-Catch mit klaren Error Messages. Components: React Query `onError` für User Feedback. Fallback: Generische Fehlermeldung bei unbekannten Errors. Validation im API Layer vor dem Request.

## Performance

Code Splitting: Lazy Loading für Routes. Memoization: `useMemo`/`useCallback` nur bei teuren Berechnungen. React Query Caching: Konfiguriere `staleTime` für weniger Refetches. Bundle Size Monitoring.

## Checkliste für neue Features

- [ ] Types in `types/` definiert und aus `types/index.ts` exportiert
- [ ] API Functions in `lib/` (Pure Functions, kein React)
- [ ] Custom Hooks in `hooks/` (kapseln React Query Logik)
- [ ] Components in `components/<feature>/`
- [ ] Named Exports für Components und Hooks
- [ ] Props Interfaces explizit definiert
- [ ] Absolute Imports mit `@/` verwendet
- [ ] Error Handling in API Layer + UI
- [ ] React Query Cache Invalidierung nach Mutations
- [ ] Tailwind CSS für Styling
- [ ] TypeScript strict mode (kein `any`)
- [ ] E2E Test für kritischen Flow (Playwright)

## Naming Konventionen

- **Components**: PascalCase (`BookingCard`, `RoomList`)
- **Hooks**: camelCase mit `use` Prefix (`useCreateBooking`, `useCurrentUser`)
- **Types/Interfaces**: PascalCase (`Booking`, `CreateBookingInput`)
- **Functions**: camelCase (`createBooking`, `formatDateTime`)
- **Files**: kebab-case (`use-create-booking.ts`, `booking-card.tsx`)

## File Organization

Feature-Ordner: `index.ts` (Barrel export), `feature-component.tsx` (Main), `feature-detail.tsx` (Sub-components), `feature-utils.ts` (Helpers).

## Imports Reihenfolge

1. External libraries (React, React Query, etc.)
2. Internal modules mit `@/` (absolute imports)
3. Relative imports (nur wenn nötig)
4. Styles (falls separate CSS)

## Ressourcen

- [React Documentation](https://react.dev)
- [TanStack Query (React Query)](https://tanstack.com/query/latest)
- [React Router v6](https://reactrouter.com)
- [Tailwind CSS](https://tailwindcss.com)
- [shadcn/ui](https://ui.shadcn.com)
- [TypeScript Handbook](https://www.typescriptlang.org/docs/handbook/intro.html)
- [Playwright](https://playwright.dev)
