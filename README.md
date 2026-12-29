# Spring Boot project

[繁體中文](README.zh-TW.md)

A small [Spring Boot](https://spring.io/projects/spring-boot) project to start from. It has a Thymeleaf page, an example
API endpoint, a health check, tests and a Dockerfile. It runs as it is: there is nothing to fill in first.

## Run it

You need a JDK, version 25 or newer, such as [Eclipse Temurin](https://adoptium.net/temurin/releases/). Maven is
downloaded the first time.

```bash
./mvnw spring-boot:run
```

On Windows, use `.\mvnw.cmd` in place of `./mvnw`.

- <http://localhost:8080/>: the example page
- <http://localhost:8080/hello?name=Amy>: the example API endpoint
- <http://localhost:8080/health>: the health check

## Develop

| To | Do |
|---|---|
| Change the page | Edit `src/main/resources/templates/index.html` and `HomeController.java` |
| Add an API endpoint | Add a controller like `HelloController.java`, which is only an example |
| Run the tests | `./mvnw verify` |
| Add a package | Add it to `dependencies` in `pom.xml` |
| Rename the project | Change `groupId` and `artifactId` in `pom.xml`, and the package `com.example.app`. Leave `finalName`: the `Dockerfile` uses it |

## Run it in a container

```bash
docker build -t spring-boot-app .
docker run --rm -p 8080:8080 spring-boot-app
```

The container does not run as root. Its health check calls `/health`, so change the `Dockerfile` if you move that
endpoint. With a read-only file system (`--read-only`), add `--tmpfs /tmp`, where Tomcat keeps its files.

## CI/CD on III DevOps

This template needs III DevOps 0.5.0 or newer. On an older one the pipeline cannot start: remove the line with
`plugin-ci` from `.gitlab-ci.yml`.

| File | What it is for |
|---|---|
| `.jobs/test.gitlab-ci.yml` | Runs the tests on every push. Add your own jobs in `.jobs/` too |
| `.gitlab-ci.yml` | Brings in the jobs of the platform and its scans. **Reset GitLab CI** puts it back to the platform's version |
| `iiidevops/` | Belongs to the platform; leave it in place |

Scans such as SonarQube and Semgrep are switched on under **Pipeline Settings** on the platform, not in these
files.

The tests start together with the scans, and your build and deploy jobs come after them. **When a test fails, nothing is
built or deployed.** From III DevOps 0.6.0 on, a scan that goes wrong is only a warning. In earlier versions some of
them stop the pipeline, and nothing is built or deployed.

The SonarQube scan is the exception: it waits for the tests and reads their coverage, so it does not run when a test
fails. It finds them by the job's name, so keep `sonarqube::coverage`. The job also runs without that scan. Before III
DevOps 0.6.0, the scan does not wait and shows 0% coverage.

- **Keep `pom.xml` in the root directory.** The SonarQube scan looks for it there.
- **To use another version of Java**, change `java.version` in `pom.xml` and the images in `.jobs/test.gitlab-ci.yml` and the
  `Dockerfile` together. Spring Boot 4.2 needs Java 17 or newer.

## License

The template is under the [MIT License](LICENSE); how to license the code you add is up to you. `mvnw` and `mvnw.cmd` are
part of Apache Maven Wrapper, under the Apache License 2.0.
