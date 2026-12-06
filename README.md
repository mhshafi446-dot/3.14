# 3.14 — Personal Learning Platform

A Java 21 / Spring Boot application for a private, single-user study workspace. It serves its own frontend and REST API from the same server, with an H2 file database and PDF file storage.

> **Important:** This is a Spring Boot server application. GitHub Pages cannot run it. GitHub Actions in this repository builds a runnable JAR; run that JAR locally or deploy it to a Java/Docker host with persistent storage.

## Included in this starter

- Password-protected login (one private user, configured through environment variables)
- Dashboard with subject, book, lesson and study-time summaries
- Create and delete subjects, including language subjects
- Create and delete topics
- Add YouTube videos and playlists to a topic
- Embedded YouTube IFrame player with playlist controls, direct jump-to-position, previous/next, current position, and watched markers
- Optional YouTube Data API v3 key in browser settings for retrieving playlist titles
- Lesson-specific text notes saved to the database
- PDF attachments on lessons and a separate PDF book shelf
- Automatic visible-tab timer; pauses when the tab is hidden and logs time in short batches
- Subject-specific study records and daily/weekly/monthly/yearly analytics charts
- Moscow-only clock (`Europe/Moscow`)
- Built-in function plotter and scientific calculator
- Persistent H2 database and PDF files under `DATA_DIR`
- GitHub Actions workflow that builds the executable JAR

## Requirements

- Java 21 (Java 17 is the minimum supported by the selected Spring Boot version)
- Maven 3.6.3 or newer
- Network access on the first Maven build so Maven can download dependencies

For Garuda Linux / Arch Linux:

```bash
sudo pacman -S jdk21-openjdk maven
java -version
mvn -version
```

## Run locally on Garuda Linux

1. Extract this project.
2. Open a terminal in the extracted `314-springboot` folder.
3. Run:

```bash
./run-local.sh
```

The script asks you to create a password (at least 12 characters). The default username is `student`.

4. Open Firefox at:

```text
http://localhost:8080
```

Log in with username `student` and the password you entered.

The first launch creates default Mathematics, Physics, Chemistry, Russian and English sections.

## Alternative: build and run the JAR manually

```bash
mkdir -p data
export APP_USERNAME=student
read -rsp 'Create a password (12+ characters): ' APP_PASSWORD
printf '\n'
export APP_PASSWORD
mvn clean package
java -jar target/314.jar
```

Then open `http://localhost:8080`.

## Database and PDF storage

By default, records are stored in `./data/314db.mv.db` and uploaded PDFs are stored under `./data/files/`.

Set `DATA_DIR` to a writable persistent directory when hosting the application. Back up the entire `data` directory, including the H2 database and `files` folder. For a consistent backup, stop the application before copying the database files.

Do not commit `data/`, passwords, `.env` files, API keys or private PDFs to GitHub.

## Docker

The Dockerfile uses a multi-stage build: it compiles the JAR with Maven, then runs it on a Java 21 runtime image.

For Docker Compose:

```bash
cp .env.example .env
# Edit .env and set a private APP_PASSWORD with at least 12 characters.
docker compose up --build
```

Or use Docker directly:

```bash
docker build -t 314-learning .
docker run --name 314-learning \
  -p 8080:8080 \
  -e APP_USERNAME=student \
  -e APP_PASSWORD='REPLACE_WITH_A_LONG_RANDOM_PASSWORD' \
  -e DATA_DIR=/app/data \
  -v "$(pwd)/data:/app/data" \
  314-learning
```

For a public deployment, use a Java/Docker hosting service that supports environment variables and a persistent disk/volume. Configure HTTPS at the host or reverse proxy. Do not expose a temporary container filesystem as the only place holding your data.

## GitHub repository setup

Upload the **contents** of this project into the root of `mhshafi446-dot/3.14`, preserving hidden folders such as `.github/workflows/`.

For a local clone, from the folder containing the extracted project:

```bash
git clone https://github.com/mhshafi446-dot/3.14.git 3.14-repo
cp -a 314-springboot/. 3.14-repo/
cd 3.14-repo
# Remove the old static site entrypoint/workflow if they are still present.
rm -f index.html .github/workflows/static.yml
git add -A
git commit -m "Build 3.14 as a Spring Boot application"
git push origin main
```

The included `.github/workflows/build.yml` builds and uploads `target/314.jar` on pushes and pull requests. It does **not** deploy to GitHub Pages, because Pages cannot run the Spring Boot server. If the repository still contains an old Pages deployment workflow such as `.github/workflows/static.yml`, remove it for this Java application. Keep the repository as the source-code home.

## YouTube playlist notes

- Add a playlist using a YouTube URL containing `list=PLAYLIST_ID`.
- The IFrame API can load a playlist at a zero-based index. The UI accepts normal one-based lesson numbers and converts them internally.
- If the iframe API returns playlist IDs, the sidebar can build numbered lesson entries.
- If the browser has a restricted YouTube Data API v3 key configured in Settings, the app can also retrieve the actual playlist titles and IDs (including additional pages).
- Direct jump by lesson number does not require a Data API key. It still depends on YouTube permitting the selected video to be embedded and played.

To create an API key, use Google Cloud Console, enable YouTube Data API v3, then restrict the key to the deployed site's HTTP referrer and to that API. Do not use an unrestricted key. For local testing, include `http://localhost:8080/*` only if required.

## Security and scope

This starter is designed for one private user, not a public multi-user school platform. It uses Spring Security form login, CSRF protection for write requests, a 12-character minimum password, safe PDF filename handling, a 25 MB PDF limit and H2 file persistence. Use HTTPS and a persistent storage volume before exposing it to the public internet.

The graph lab is a lightweight function plotter, not a computer algebra system. The calculator is a basic scientific calculator. Desmos is not enabled by default; its official integration requires a Desmos API key.

## Known limitations / next steps

- No cloud account system or multi-device synchronization yet.
- H2 is suitable for a personal single-instance setup; PostgreSQL would be a better database for a larger public deployment.
- PDF attachments and books are stored on the server disk; a host without persistent storage will lose them on redeploy/restart.
- YouTube playback is subject to YouTube's embedding restrictions, availability and the playlist owner's settings.
- A manual backup/restore interface for the full database plus uploaded files is still a future enhancement; for now, back up the complete `DATA_DIR` while the server is stopped.
