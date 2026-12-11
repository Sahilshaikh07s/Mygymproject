FROM tomcat:9-jdk17

WORKDIR /app

COPY src/main/webapp/ /usr/local/tomcat/webapps/ROOT/

RUN mkdir -p /usr/local/tomcat/webapps/ROOT/WEB-INF/classes

RUN javac -cp "/usr/local/tomcat/lib/servlet-api.jar:/usr/local/tomcat/webapps/ROOT/WEB-INF/lib/*" \
-d /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
$(find src/main/java -name "*.java")

EXPOSE 8080

CMD ["catalina.sh", "run"]
