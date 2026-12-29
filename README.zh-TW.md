# Spring Boot 專案

[English](README.md)

一個可以直接開始開發的 [Spring Boot](https://spring.io/projects/spring-boot) 小專案，包含 Thymeleaf 頁面、示範 API
端點、健康檢查、測試與 Dockerfile。建立後就能執行，不需要先填任何設定。

## 執行

需要先安裝 JDK 25 以上，例如 [Eclipse Temurin](https://adoptium.net/temurin/releases/)。第一次執行時會自動下載 Maven。

```bash
./mvnw spring-boot:run
```

在 Windows 上，請把 `./mvnw` 換成 `.\mvnw.cmd`。

- <http://localhost:8080/>：示範頁面
- <http://localhost:8080/hello?name=Amy>：示範 API 端點
- <http://localhost:8080/health>：健康檢查

## 開發

| 想做的事 | 做法 |
|---|---|
| 修改頁面 | 修改 `src/main/resources/templates/index.html` 與 `HomeController.java` |
| 新增 API 端點 | 參考 `HelloController.java` 新增 controller，它只是示範 |
| 執行測試 | `./mvnw verify` |
| 新增套件 | 加到 `pom.xml` 的 `dependencies` |
| 修改專案名稱 | 修改 `pom.xml` 的 `groupId`、`artifactId`，以及套件名稱 `com.example.app`。`finalName` 請保留，`Dockerfile` 會用到 |

## 用容器執行

```bash
docker build -t spring-boot-app .
docker run --rm -p 8080:8080 spring-boot-app
```

容器不使用 root 執行。容器的健康檢查會呼叫 `/health`，要改這個端點的路徑時，請一起修改 `Dockerfile`。
使用唯讀檔案系統（`--read-only`）執行時，請加上 `--tmpfs /tmp`，Tomcat 會在那裡放檔案。

## III DevOps 的 CI/CD

這個範本需要 III DevOps 0.5.0 以上。較舊的版本無法啟動 pipeline，請刪掉 `.gitlab-ci.yml` 裡有 `plugin-ci` 的那一行。

| 檔案 | 用途 |
|---|---|
| `.jobs/test.gitlab-ci.yml` | 每次推送時執行測試。自己的 job 也請放在 `.jobs/` |
| `.gitlab-ci.yml` | 引入平台與各項掃描的 job。使用「**重設 GitLab CI**」會還原成平台的版本 |
| `iiidevops/` | 由平台使用，請保留 |

SonarQube、Semgrep 等掃描請在平台的「**Pipeline 設定**」開啟，不用修改這些檔案。

測試和掃描同時開始，建置與部署的 job 在它們之後才執行。**測試失敗時，不會建置，也不會部署**。從 III DevOps 0.6.0
起，掃描出錯只會顯示警告；更早的版本，有些掃描出錯會讓 pipeline 停下來，不會建置，也不會部署。

只有 SonarQube 掃描會等測試跑完，並讀取測試的覆蓋率，所以測試失敗時不會掃描。它用名稱尋找測試的 job，請保留
`sonarqube::coverage` 這個名稱。沒有開啟 SonarQube 時，這個 job 照樣執行。III DevOps 0.6.0 之前的版本，掃描不會等測試，覆蓋率會是 0%。

- **`pom.xml` 請放在根目錄。** SonarQube 掃描只會在根目錄尋找。
- **要換 Java 版本時**，`pom.xml` 的 `java.version`、`.jobs/test.gitlab-ci.yml` 和 `Dockerfile` 的映像要一起改。Spring Boot
  4.2 需要 Java 17 以上。

## 授權

範本採用 [MIT 授權](LICENSE)；您自己加上的程式要用什麼授權，由您決定。`mvnw` 與 `mvnw.cmd` 屬於 Apache Maven Wrapper，
採用 Apache License 2.0。
