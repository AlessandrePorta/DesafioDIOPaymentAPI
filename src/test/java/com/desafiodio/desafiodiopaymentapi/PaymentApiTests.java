package com.desafiodio.desafiodiopaymentapi;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class PaymentApiTests {
    @Autowired
    private WebApplicationContext context;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @ParameterizedTest
    @CsvSource({"PIX,PENDING,PIX-", "CREDIT_CARD,APPROVED,CARD-", "BOLETO,PENDING,BOLETO-"})
    void createsAndRetrievesPayment(String method, String expectedStatus, String referencePrefix) throws Exception {
        String location = mvc.perform(post("/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"amount":49.90,"method":"%s"}
                                """.formatted(method)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(expectedStatus))
                .andReturn().getResponse().getHeader("Location");

        String id = location.substring("/payments/".length());
        mvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.amount").value(49.90))
                .andExpect(jsonPath("$.method").value(method))
                .andExpect(jsonPath("$.status").value(expectedStatus))
                .andExpect(jsonPath("$.instructions").value(
                        org.hamcrest.Matchers.containsString(referencePrefix + id)));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "{\"amount\":0,\"method\":\"PIX\"}",
            "{\"amount\":1.001,\"method\":\"PIX\"}",
            "{\"amount\":10,\"method\":\"UNKNOWN\"}",
            "{\"amount\":10}"
    })
    void rejectsInvalidPayment(String body) throws Exception {
        mvc.perform(post("/payments").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsNotFoundForUnknownPayment() throws Exception {
        mvc.perform(get("/payments/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }
}
