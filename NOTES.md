### Run with Docker Selenium Standalone
1. Start container:
   docker-compose up -d
2. Run tests with remoteUrl:
   mvn test -DremoteUrl=http://localhost:4444/wd/hub -Dbrowser=chrome
