
FROM eclipse-temurin:27-jdk
WORKDIR /app
EXPOSE 8080
CMD ["sh", "-c", "prev=$(find src/main -type f -printf '%T@ %p\\n' 2>/dev/null | sha1sum | cut -d' ' -f1); while true; do cur=$(find src/main -type f -printf '%T@ %p\\n' 2>/dev/null | sha1sum | cut -d' ' -f1); if [ \"$cur\" != \"$prev\" ]; then ./gradlew -q classes; prev=$cur; fi; sleep 1; done & exec ./gradlew bootRun"]

# CMD ["sh", "-c", "./gradlew compileJava --continuous -q & ./gradlew bootRun"]
