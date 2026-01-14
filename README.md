# StudyBoard - Tutoring Platform

## Requirements

All commands must be executed in the project root directory:

`2025_assignment3_studyboard/`

### 1. Run tests

Using the Maven Wrapper (recommended, no global Maven required):

- On **Windows**:

  ```bash
  mvnw.cmd clean test
  ```

- On **Linux/macOS**:

  ```bash
  ./mvnw clean test
  ```

If you have Maven installed globally, you can also run:

```bash
mvn clean test
```

This executes all JUnit tests, which in turn use the `StudyBoardFacade` to exercise the implemented CRUD and search operations.

### 2. Run the application

Using the Maven Wrapper:

- On **Windows**:

  ```bash
  mvnw.cmd spring-boot:run
  ```

- On **Linux/macOS**:

  ```bash
  ./mvnw spring-boot:run
  ```

Or with a global Maven installation:

```bash
mvn spring-boot:run
```

### 3. Generate Javadoc (API documentation)

You can generate the HTML Javadoc for the project with Maven.

Using the Maven Wrapper (recommended):

- On **Windows**:

  ```bash
  mvnw.cmd javadoc:javadoc
  ```

- On **Linux/macOS**:

  ```bash
  ./mvnw javadoc:javadoc
  ```

Or with a global Maven installation:

```bash
mvn javadoc:javadoc
```

After the command completes, open the generated documentation at:

`target/site/apidocs/index.html`

in a web browser.
