
FROM eclipse-temurin:27-jdk
WORKDIR /app
EXPOSE 8080
CMD ["sh", "-c", "prev=$(find src/main -type f -printf '%T@ %p\\n' 2>/dev/null | sha1sum | cut -d' ' -f1); while true; do cur=$(find src/main -type f -printf '%T@ %p\\n' 2>/dev/null | sha1sum | cut -d' ' -f1); if [ \"$cur\" != \"$prev\" ]; then ./gradlew -q classes; prev=$cur; fi; sleep 1; done & exec ./gradlew bootRun"]

# CMD ["sh", "-c", "./gradlew compileJava --continuous -q & ./gradlew bootRun"]


# Dev image: JDK only (needed to compile). Source code is mounted by compose.yaml.
FROM eclipse-temurin:27-jdk AS springboot
WORKDIR /app
EXPOSE 8080

# CMD ["sh", "-c", "./gradlew compileJava --continuous -q & ./gradlew bootRun"]

CMD ["sh", "-c", "prev=$(find src/main -type f -printf '%T@ %p\\n' 2>/dev/null | sha1sum | cut -d' ' -f1); while true; do cur=$(find src/main -type f -printf '%T@ %p\\n' 2>/dev/null | sha1sum | cut -d' ' -f1); if [ \"$cur\" != \"$prev\" ]; then ./gradlew -q classes; prev=$cur; fi; sleep 1; done & exec ./gradlew bootRun"]

# Dev image: Node.js only (needed to run Vue.js). Source code is mounted by compose.yaml.
FROM node:25.9.0-alpine AS vuejs
WORKDIR /app
EXPOSE 5173

CMD ["sh", "-c", "npm install && npm run dev -- --host=0.0.0.0"]
