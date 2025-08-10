# Exercise 3 - Basic Netflix-like Movie Consultation System

## 📌 Objective
In this exercise, you will build a **basic Netflix-like system** that allows movie consultation and implements a set of microservices using **MVC architecture** combined with **REST**.

The system stores movies along with detailed information about their directors, actors, and casting, supporting features such as movie searches by director, actor, or nationality.

---

## 🛠 Tools & Requirements
- **Java**
- **Spark Java**
- **Velocity** (template engine, if views are needed)
- **SQL2o**
- **MySQL** (or any compatible database engine)
- **MVC** pattern
- Environment configured according to the previous parts of the TP

---

## 🗄 Database Model

### Tables

**DIRECTOR**  
| Field  | Type     | Description                |
|--------|----------|----------------------------|
| nombre | PK, varchar | Director's name         |
| nacion | varchar | Director's nationality      |
| fnac   | date    | Director's date of birth    |

**MOVIE**  
| Field    | Type     | Description                 |
|----------|----------|-----------------------------|
| titulo   | PK, varchar | Movie title               |
| año      | int     | Release year                 |
| nacion   | varchar | Movie nationality            |
| idioma   | varchar | Language                     |
| color    | boolean | Whether the movie is in color or B/W |
| resumen  | text    | Summary or synopsis          |
| nombre   | FK, varchar | Director's name (ref DIRECTOR) |

**ACTOR**  
| Field  | Type     | Description                 |
|--------|----------|-----------------------------|
| nombre | PK, varchar | Actor's name              |
| nacion | varchar | Actor's nationality          |

**CAST** (`REPARTO`)  
| Field   | Type     | Description                |
|---------|----------|----------------------------|
| titulo  | PK, varchar | Movie title (ref MOVIE)  |
| nombre  | PK, varchar | Actor's name (ref ACTOR) |
| personaje | varchar | Character name in the movie |

---

## 📋 Implemented Features
### Movie & Casting Services
1. **Show all movies from a given director**  
2. **List all movies in which a given actor has worked**  
3. **Get the nationalities of actors that a given director has directed**

### User & Recommendations Services
4. **Insert a predefined list of users into the database**  
5. **Whenever a movie is watched, register it for that user**  
6. **List recommended movies** based on:
   - Nationality of previously watched movies
   - Actors involved
   - Directors of previously watched movies  
   *(Recommendation algorithm can be implemented as preferred)*

---

## 🚀 How to Run
1. **Clone the repository**
   ```bash
   git clone https://github.com/username/repo-name.git
