FROM tomcat:9-jdk17

WORKDIR /app

# Copy website files
COPY src/main/webapp/ /usr/local/tomcat/webapps/ROOT/

# Copy Java source files
COPY src/main/java/ /app/src/main/java/

# Create classes directory
RUN mkdir -p /usr/local/tomcat/webapps/ROOT/WEB-INF/classes

# Compile Java files
RUN javac -cp "/usr/local/tomcat/lib/servlet-api.jar:/usr/local/tomcat/webapps/ROOT/WEB-INF/lib/*" \
    -d /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
    $(find /app/src/main/java -name "*.java")

EXPOSE 8080

CMD ["catalina.sh", "run"]
