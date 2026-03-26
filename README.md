# Spring Dependency Injection – Skill 4
## Constructor & Setter Injection (XML + Annotation)

---

## Project Structure

```
SpringDI/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/studentdi/
│       │       ├── xml/
│       │       │   ├── Student.java       ← POJO (XML config)
│       │       │   └── MainXML.java       ← Main class (XML)
│       │       └── annotation/
│       │           ├── Student.java       ← POJO (@Component)
│       │           ├── AppConfig.java     ← @Configuration class
│       │           └── MainAnnotation.java← Main class (Annotation)
│       └── resources/
│           └── applicationContext.xml     ← Spring XML config
├── lib/                                   ← Spring JARs go here
├── .classpath
├── .project
└── README.md
```

---

## How to Import into STS / Eclipse

1. Open **Spring Tool Suite (STS)** or Eclipse.
2. Go to **File → Import → General → Existing Projects into Workspace**.
3. Select the unzipped `SpringDI` folder → Click **Finish**.
4. Add required Spring JARs to `lib/` (see below).
5. Right-click project → **Refresh**.

---

## Required Spring JARs (place in `/lib`)

Download from [https://mvnrepository.com](https://mvnrepository.com) — Spring Framework 5.3.x:

| JAR | Maven Coordinates |
|-----|-------------------|
| spring-context-5.3.39.jar | org.springframework:spring-context:5.3.39 |
| spring-core-5.3.39.jar | org.springframework:spring-core:5.3.39 |
| spring-beans-5.3.39.jar | org.springframework:spring-beans:5.3.39 |
| spring-aop-5.3.39.jar | org.springframework:spring-aop:5.3.39 |
| spring-expression-5.3.39.jar | org.springframework:spring-expression:5.3.39 |
| commons-logging-1.2.jar | commons-logging:commons-logging:1.2 |

---

## Running the Application

### XML Configuration Demo
Run: `com.studentdi.xml.MainXML`

**Expected Output:**
```
=== XML Configuration Demo ===

Constructor Injection:
Student { studentId=201, name='Bob Smith', course='Electronics Engineering', year=2 }

Setter Injection:
Student { studentId=202, name='Carol White', course='Mechanical Engineering', year=4 }
```

### Annotation Configuration Demo
Run: `com.studentdi.annotation.MainAnnotation`

**Expected Output:**
```
=== Annotation Configuration Demo ===

Constructor + Setter Injection (Annotation-based):
Student { studentId=101, name='Alice Johnson', course='Data Science', year=2 }
```

---

## Key Concepts Demonstrated

| Feature | XML Config | Annotation Config |
|---------|-----------|-------------------|
| Constructor Injection | `<constructor-arg>` | `@Autowired` on constructor + `@Value` |
| Setter Injection | `<property>` | `@Value` on setter method |
| Bean Definition | `<bean id="..." class="...">` | `@Component` |
| Container Load | `ClassPathXmlApplicationContext` | `AnnotationConfigApplicationContext` |

---

## GitHub Push Commands

```bash
git init
git add .
git commit -m "Skill 4: Spring Constructor and Setter Injection"
git remote add origin https://github.com/<your-username>/SpringDI.git
git push -u origin main
```
