# Use Eclipse Temurin JDK 21 as the base image
FROM eclipse-temurin:21-jdk

# Set the working directory inside the container
WORKDIR /app 

# Copy all project files from the host machine to the container
COPY . .

# Compile the Java source files
RUN javac Main.java ClockThread.java

# Run the Java application when the container starts
CMD ["java", "Main"]
