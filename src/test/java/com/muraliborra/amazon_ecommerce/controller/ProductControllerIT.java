package com.muraliborra.amazon_ecommerce.controller;

import com.muraliborra.amazon_ecommerce.dto.product.*;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory; // <-- add

import java.math.BigDecimal;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")  // <-- force test profile
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductControllerIT {

    @LocalServerPort
    int port;

    @Autowired
    TestRestTemplate rest;

    private String baseUrl;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/api/products";
        // Enable PATCH support
     // Use Apache HttpClient so PATCH works
        CloseableHttpClient http = HttpClients.createDefault();
        rest.getRestTemplate().setRequestFactory(new HttpComponentsClientHttpRequestFactory(http));
    }

    @Test
    void create_get_update_delete_over_http() {
        // CREATE
        var dto = new ProductCreateRequest();
        dto.setName("Logi MX Master");
        dto.setDescription("wireless mouse");
        dto.setSku("SKU-" + System.currentTimeMillis());
        dto.setPrice(new BigDecimal("15.99"));
        dto.setStock(25);

        var createResp = rest.postForEntity(baseUrl, dto, ProductResponse.class);
        assertThat(createResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        var created = Objects.requireNonNull(createResp.getBody());
        long id = created.getId();

        // GET
        var got = rest.getForObject(baseUrl + "/" + id, ProductResponse.class);
        assertThat(got).isNotNull();
        assertThat(got.getSku()).isEqualTo(dto.getSku());

        // PATCH
        var upd = new ProductUpdateRequest();
        upd.setName("HTTP Mouse Pro");
        upd.setPrice(new BigDecimal("19.99"));

        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        var patchResp = rest.exchange(baseUrl + "/" + id,
                HttpMethod.PATCH, new HttpEntity<>(upd, headers), ProductResponse.class);

        assertThat(patchResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(Objects.requireNonNull(patchResp.getBody()).getName()).isEqualTo("HTTP Mouse Pro");

        // DELETE
        rest.delete(baseUrl + "/" + id);
        var afterDelete = rest.getForEntity(baseUrl + "/" + id, String.class);
        assertThat(afterDelete.getStatusCode().is4xxClientError()).isTrue();
    }
}
