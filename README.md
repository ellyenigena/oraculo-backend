# 🔮 Oráculo Backend — V1

Motor de sessões oraculares dinâmicas.  
Primeira etapa: estrutura, sorteio e organização.

---

## 📦 Estrutura de Pacotes

```
src/main/java/com/oraculo
│
├── core/               → Abstrações e interfaces (ShuffleStrategy, ReadingEngine, AbstractCard)
├── deck/               → Deck (entidade, repository, service, controller)
├── card/               → Card (entidade, repository, service, controller)
├── spread/             → Spread + SpreadPosition (tiragens e suas posições)
├── reading/            → ReadingSession, ReadingLayer, DrawnCard, ReadingService, ShuffleEngine
│   └── dto/            → DrawRequestDTO, DrawResponseDTO, DrawnCardDTO, ReadingSettingsDTO
├── shared/             → Enums: SpreadType, PositionType, SessionStatus
└── config/             → GlobalExceptionHandler, DataInitializer
```

---

## 🚀 Como rodar

```bash
mvn spring-boot:run
```

A aplicação sobe em: **http://localhost:8080**  
Console H2 (banco): **http://localhost:8080/h2-console**  
→ JDBC URL: `jdbc:h2:mem:oraculodb` | User: `sa` | Senha: (vazia)

---

## 🗂️ Dados pré-carregados (ao iniciar)

| ID | Deck                | Cartas |
|----|---------------------|--------|
| 1  | Baralho Cigano      | 36     |
| 2  | Tarot Rider-Waite   | 22     |

| ID | Spread         | Tipo        |
|----|----------------|-------------|
| 1  | 3 Cartas       | Estruturada |
| 2  | Cruz Simples   | Estruturada |
| 3  | Tiragem Livre  | Livre       |

---

## 📡 Endpoints

### Decks
```
GET    /decks          → lista todos os baralhos
GET    /decks/{id}     → detalha um baralho
POST   /decks          → cadastra novo baralho
DELETE /decks/{id}     → remove baralho
```

### Cartas
```
GET    /decks/{deckId}/cards           → lista cartas do deck
GET    /decks/{deckId}/cards/{cardId}  → detalha carta
POST   /decks/{deckId}/cards           → cadastra carta
DELETE /decks/{deckId}/cards/{cardId}  → remove carta
```

### Tiragens
```
GET    /spreads        → lista tipos de tiragem
GET    /spreads/{id}   → detalha tiragem
POST   /spreads        → cadastra tiragem
```

### Leituras ⭐ (o mais importante)
```
POST   /readings/draw           → realiza o sorteio
GET    /readings/sessions       → lista sessões
GET    /readings/sessions/{id}  → detalha sessão
```

---

## 💡 Exemplos de uso

### Tiragem estruturada (3 Cartas com Baralho Cigano)
```json
POST /readings/draw
{
  "deckId": 1,
  "spreadId": 1
}
```

**Resposta:**
```json
{
  "sessionId": 1,
  "spread": "3 Cartas",
  "deck": "Baralho Cigano",
  "cards": [
    { "position": "Passado",  "card": "Navio",  "order": 1 },
    { "position": "Presente", "card": "Sol",    "order": 2 },
    { "position": "Futuro",   "card": "Trevo",  "order": 3 }
  ],
  "message": "Tiragem estruturada realizada com sucesso."
}
```

---

### Tiragem livre (5 cartas do Tarot)
```json
POST /readings/draw
{
  "deckId": 2,
  "drawCount": 5
}
```

---

### Com configurações (mostrar fundo do deck)
```json
POST /readings/draw
{
  "deckId": 1,
  "spreadId": 1,
  "settings": {
    "allowRepeats": false,
    "showDeckBottom": true,
    "continueSession": true
  }
}
```

---

### Continuar sessão existente
```json
POST /readings/draw
{
  "deckId": 1,
  "sessionId": 1,
  "drawCount": 2
}
```

---

## 🏗️ Arquitetura (fluxo da V1)

```
Controller
    ↓
ReadingService (cérebro)
    ↓
ShuffleEngine (embaralha e sorteia)
    ↓
Repository (salva a sessão)
    ↓
H2 (banco em memória)
```

---

## 🧩 POO aplicada no projeto

| Conceito          | Onde está                                      |
|-------------------|------------------------------------------------|
| Interface         | `ShuffleStrategy`, `ReadingEngine`             |
| Classe abstrata   | `AbstractCard`                                 |
| Herança           | `Card extends AbstractCard`                    |
| Encapsulamento    | Services isolam lógica dos Controllers         |
| Enum              | `SpreadType`, `PositionType`, `SessionStatus`  |
| Composição        | `ReadingSession` contém `ReadingSettings`      |
| Polimorfismo      | `ReadingService implements ReadingEngine`      |

---

## 📈 Camadas do sistema (expansão futura)

```
CAMADA 1 — Estrutura (V1 atual)
  deck, carta, tiragem, posição, sorteio

CAMADA 2 — Sessão avançada
  continuidade, histórico, múltiplas camadas

CAMADA 3 — Polaridade
  carta invertida (upright/reversed), luz/sombra

CAMADA 4 — Interpretação
  significados, combinações de cartas

CAMADA 5 — IA narrativa
  contexto emocional, interpretação automática
```
# oraculo-backend
