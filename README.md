# 🕒 Java Thread Clock App

A simple real-time digital clock built using **Java Threads** and **Docker**. The application displays the current system time and updates it every second using a dedicated thread.

## 🚀 Features

- Displays the current system time
- Updates every second
- Uses Java Multithreading
- Dockerized application
- Beginner-friendly project

## 📁 Project Structure

```
docker-clock-app/
│── Main.java
│── ClockThread.java
│── Dockerfile
│── README.md
```

## 🛠️ Technologies Used

- Java 21
- Java Threads
- Docker

## ▶️ Build the Docker Image

```bash
docker build -t java-thread-clock .
```

## ▶️ Run the Docker Container

```bash
docker run java-thread-clock
```

## 💻 Sample Output

```
10:45:01
10:45:02
10:45:03
10:45:04
...
```

## 📄 Dockerfile

```dockerfile
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN javac Main.java ClockThread.java

CMD ["java", "Main"]
```

## 📚 Concepts Covered

- Java Threads
- Thread.sleep()
- LocalTime
- Docker Images
- Docker Containers
- Dockerfile

## 👨‍💻 Author

**Mustafa Shikalgar**