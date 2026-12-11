FROM tomcat:9-jdk17

COPY Mygym.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
