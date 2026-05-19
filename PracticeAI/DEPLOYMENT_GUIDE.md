# Deployment Guide - Skill Development Learning Platform

## 📋 Quick Start

### Windows Users
1. Double-click `build_and_run.bat`
2. Or open Command Prompt in the project folder and run:
   ```
   build_and_run.bat
   ```

### Linux/Mac Users
1. Make the script executable:
   ```bash
   chmod +x build_and_run.sh
   ```
2. Run the script:
   ```bash
   ./build_and_run.sh
   ```

## 🔧 Manual Compilation & Execution

### Step 1: Download SQLite JDBC Driver
- Download from: https://github.com/xerial/sqlite-jdbc/releases
- Or use gradle/maven to manage dependency

### Step 2: Create Directory Structure
```bash
mkdir bin lib
```

### Step 3: Copy SQLite JDBC to lib folder
```
lib/sqlite-jdbc-3.44.0.0.jar
```

### Step 4: Compile All Java Files
```bash
javac -d bin -cp lib/sqlite-jdbc-3.44.0.0.jar ^
    src/Main.java ^
    src/models/*.java ^
    src/services/*.java ^
    src/database/*.java ^
    src/ui/*.java
```

### Step 5: Run the Application
```bash
java -cp bin;lib/sqlite-jdbc-3.44.0.0.jar Main
```

## 📦 Using Maven (Alternative)

Create `pom.xml` in project root:

```xml
<project>
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.skillapp</groupId>
    <artifactId>skill-learning-platform</artifactId>
    <version>1.0.0</version>
    
    <dependencies>
        <dependency>
            <groupId>org.xerial</groupId>
            <artifactId>sqlite-jdbc</artifactId>
            <version>3.44.0.0</version>
        </dependency>
    </dependencies>
    
    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-jar-plugin</artifactId>
                <version>3.2.0</version>
                <configuration>
                    <archive>
                        <manifest>
                            <mainClass>Main</mainClass>
                        </manifest>
                    </archive>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

Then compile and run:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass=Main
```

## 🐳 Docker Deployment (Optional)

Create `Dockerfile`:

```dockerfile
FROM openjdk:11-jre-slim

WORKDIR /app

COPY bin/ ./bin/
COPY lib/ ./lib/

CMD ["java", "-cp", "bin:lib/*", "Main"]
```

Build and run:
```bash
docker build -t skill-app .
docker run -it skill-app
```

## 🌐 Web Interface Deployment (Future)

To convert to a web application using Spring Boot:

1. **Add Spring Boot dependency** to Maven
2. **Create REST Controllers** for each service
3. **Create Frontend** with HTML/CSS/JavaScript or React
4. **Deploy to Apache Tomcat or AWS**

## 📊 System Requirements

| Component | Requirement |
|-----------|-------------|
| Java Version | 8 or higher |
| RAM | Minimum 256MB, Recommended 1GB |
| Disk Space | 100MB (includes dependencies) |
| Database | SQLite (embedded) |
| OS | Windows, Linux, macOS |

## ⚙️ Configuration

### Database Configuration
Edit `DatabaseManager.java`:
```java
private static final String DB_FILE = "skillapp.db";
```

To use a different database location:
```java
private static final String DB_FILE = "/path/to/skillapp.db";
```

### Connection Pool (For Production)
Consider using HikariCP for connection pooling:
```java
HikariConfig config = new HikariConfig();
config.setJdbcUrl("jdbc:sqlite:skillapp.db");
config.setMaximumPoolSize(10);
```

## 🔒 Security Checklist

- [ ] Change database file permissions (600 on Linux)
- [ ] Implement password hashing (BCrypt/PBKDF2)
- [ ] Use HTTPS for web deployment
- [ ] Implement input validation/sanitization
- [ ] Add rate limiting for login attempts
- [ ] Enable SQL query logging for audit trail
- [ ] Regular database backups
- [ ] Use environment variables for sensitive config

## 📝 Logging & Monitoring

### Enable Logging
```java
import java.util.logging.*;

Logger logger = Logger.getLogger("SkillApp");
logger.info("Application started");
logger.severe("Error occurred: " + exception);
```

### Monitor Key Metrics
- User registrations per day
- Quiz pass rates
- Average time to complete levels
- Most popular skills
- User retention rate

## 🚀 Production Deployment

### Option 1: Self-Hosted VPS
1. Install Java on server
2. Upload compiled JAR file
3. Run as background service using `screen` or `systemd`

### Option 2: Cloud Platforms

**AWS EC2:**
```bash
# Connect to instance
ssh -i key.pem ec2-user@your-instance

# Install Java
sudo yum install java-11-openjdk

# Upload and run
scp -i key.pem -r PracticeAI ec2-user@your-instance:/home/
cd /home/PracticeAI
java -cp bin:lib/* Main
```

**Heroku:** Package as WAR and deploy with Spring Boot

**Azure:** Use Azure App Service with Java runtime

### Option 3: Containerized Deployment (Docker/Kubernetes)
```bash
docker build -t skill-app:latest .
docker push your-registry/skill-app:latest
kubectl apply -f deployment.yaml
```

## 🔄 Backup & Restore

### Backup Database
```bash
# Linux
cp skillapp.db skillapp.db.backup.$(date +%Y%m%d)

# Windows
copy skillapp.db skillapp.db.backup
```

### Schedule Regular Backups
```bash
# Crontab (Linux)
0 2 * * * /home/user/backup_db.sh

# Windows Task Scheduler
# Run backup_db.bat daily at 2 AM
```

## 📈 Scaling Considerations

For larger deployments:

1. **Database:**
   - Migrate from SQLite to PostgreSQL/MySQL
   - Implement connection pooling
   - Add read replicas

2. **Backend:**
   - Convert to microservices architecture
   - Implement caching (Redis/Memcached)
   - Use message queues (RabbitMQ/Kafka)

3. **Frontend:**
   - Separate into dedicated web application
   - Use CDN for static assets
   - Implement load balancing

## 🐛 Troubleshooting

### Issue: `ClassNotFoundException: org.sqlite.JDBC`
**Solution:** Ensure SQLite JDBC JAR is in classpath
```bash
java -cp bin:lib/sqlite-jdbc-3.44.0.0.jar Main
```

### Issue: Database file not found
**Solution:** Ensure write permissions in application directory
```bash
chmod 777 ./
```

### Issue: Out of Memory
**Solution:** Increase heap size
```bash
java -Xmx1024m -cp bin:lib/* Main
```

### Issue: Port already in use (if using web framework)
**Solution:** Change port in configuration
```
server.port=8081
```

## 📞 Support & Documentation

- **GitHub:** Host code on GitHub for collaboration
- **Wiki:** Create detailed internal documentation
- **Issues:** Track bugs and feature requests
- **Releases:** Tag stable versions

## ✅ Post-Deployment Checklist

- [ ] Test all core features
- [ ] Verify database operations
- [ ] Check user authentication flow
- [ ] Test quiz functionality
- [ ] Validate progress tracking
- [ ] Review error logs
- [ ] Monitor system resources
- [ ] Setup automated backups
- [ ] Create user documentation
- [ ] Plan maintenance window schedule

---

**Last Updated:** May 2026  
**Version:** 1.0.0

