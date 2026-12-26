package com.example.app;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.net.URI;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AppApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void health() throws Exception {
        mvc.perform(get("/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
    }

    @ParameterizedTest
    @CsvSource({
        "/, World",
        "/?name=, World",
        "/?name=Amy, Amy",
        "/?name=%3Cb%3E, &lt;b&gt;",
    })
    void page(String url, String name) throws Exception {
        mvc.perform(get(URI.create(url)))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("<h1>Hello, " + name + "!</h1>")));
    }

    @ParameterizedTest
    @CsvSource({
        "/hello, World",
        "/hello?name=Amy, Amy",
    })
    void hello(String url, String name) throws Exception {
        mvc.perform(get(url)).andExpect(status().isOk()).andExpect(jsonPath("$.message").value("Hello, " + name + "!"));
    }

    @Test
    void helloRejectsAnEmptyName() throws Exception {
        mvc.perform(get("/hello?name=")).andExpect(status().isBadRequest());
    }
}
