package com.microservices.order;

import com.microservices.order.client.InventoryClient;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderServiceApplicationTests {

	@LocalServerPort
	private Integer port;

	@MockitoBean
	private InventoryClient inventoryClient;

	@BeforeEach
	void setup() {
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;

		reset(inventoryClient);

	}

	@Test
	void shouldCreateOrder() {
		when(inventoryClient.isInStock(anyString(), anyInt())).thenReturn(true);

		String requestBody = """
                {
                    "skuCode": "IPHONE-15-PRO",
                    "price": 1299.99,
                    "quantity": 2
                }
                """;


		RestAssured.given()
				.contentType(ContentType.JSON)
				.body(requestBody)
				.when()
				.post("/api/v1/order")
				.then()
				.statusCode(201)
				.body(Matchers.equalTo("Order placed successfully"));
	}

	@Test
	void shouldNotCreateOrderWhenProductIsOutOfStock() {
		when(inventoryClient.isInStock(anyString(), anyInt())).thenReturn(false);

		String requestBody = """
            {
                "skuCode": "IPHONE-15-PRO",
                "price": 1299.99,
                "quantity": 10
            }
            """;

		RestAssured.given()
				.contentType(ContentType.JSON)
				.body(requestBody)
				.when()
				.post("/api/v1/order")
				.then()
				.statusCode(500)
				.body("error", Matchers.equalTo("Internal Server Error"));
	}
}