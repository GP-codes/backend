# FriendBook

A full-stack social feed application built with Spring Boot, MySQL, and vanilla HTML/CSS/JS. Users can create accounts, log in, publish and manage posts, comment on threads, follow other users, and view their profile stats and post history.

## Tech Stack
* **Backend:** Java, Spring Boot (REST API)
* **Database:** MySQL (relational schema: Users, Posts, Comments, Followers)
* **Frontend:** HTML, CSS, vanilla JavaScript (`localStorage` for client session state)

## Features
* **Auth & Navigation:** Account signup, login, logout, and persistent active user sessions across pages.
* **Feed & Posts:** Create, read, edit, and delete posts dynamically backed by MySQL.
* **Comments & Likes:** Add replies to posts and toggle liked post state locally.
* **Followers & Profiles:** Follow other users and view dynamic follower/following counts, lists, and user-specific posts on `profile.html`.

## How to Run Locally
1. **Configure MySQL:** Create a local MySQL database and update `src/main/resources/application.properties` with your own local database URL and credentials (do not commit real credentials).
2. **Start the Backend:** Run the Spring Boot application (defaults to `http://localhost:8080`).
3. **Open the Frontend:** Open `login.html` or `signup.html` in your browser (or serve the static files with Live Server). Create a new test account to try out the feed and profile pages.

## Known Limitations
This is a prototype / learning build, and a few areas are intentionally noted for future hardening:
* **Password Handling & Auth:** Passwords are currently stored in plain text in the database, and login verification is performed on the client side via `GET /users`. Moving to a backend `POST /login` endpoint with BCrypt hashing is the next planned security upgrade.
* **Post Ownership:** Edit and Delete controls are visible on all posts and are not yet strictly enforced by user ID on the backend.
* **Local Session State:** Active user sessions (`friendbookUserId`) and liked posts (`friendbookLikedPosts`) are stored in `localStorage` rather than HTTP-only cookies or JWTs.
* **UI Polish:** Some minor static UI elements and placeholder fallbacks may still exist while transitioning fully to dynamic data.

## Screenshots
*(Optional: add 2–3 screenshots of `feed.html` and `profile.html` here once uploaded to your repo)*
