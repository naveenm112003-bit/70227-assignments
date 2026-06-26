FROM openjdk:17.0.2-jdk
WORKDIR  /app
COPY /src/com/wip/MyClass.java /app/MyClass.java
RUN javac -d . MyClass.java
CMD ["java","com.wip.MyClass"]