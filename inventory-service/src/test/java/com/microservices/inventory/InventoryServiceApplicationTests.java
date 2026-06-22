package com.microservices.inventory;

import com.microservices.inventory.model.Inventory;
import com.microservices.inventory.repository.InventoryRepository;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import static org.hamcrest.Matchers.*;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InventoryServiceApplicationTests {

	@LocalServerPort
	private Integer port;

	@Autowired
	private InventoryRepository inventoryRepository;

	@BeforeEach
	void setup() {
		RestAssured.baseURI = "http://localhost";
		RestAssured.port = port;

		inventoryRepository.deleteAll();

		Inventory inventory = new Inventory();
		inventory.setSkuCode("IPHONE-15-PRO");
		inventory.setQuantity(10);
		inventoryRepository.save(inventory);
	}

	@Test
	void shouldCheckStockWhenProductIsInStock() {
		RestAssured.given()
				.queryParam("skuCode", "IPHONE-15-PRO")
				.queryParam("quantity", 2)
				.when()
				.get("/api/v1/inventory")
				.then()
				.statusCode(200)
				.body(equalTo("true"));
	}

	@Test
	void shouldCheckStockWhenQuantityIsInsufficient() {
		RestAssured.given()
				.queryParam("skuCode", "IPHONE-15-PRO")
				.queryParam("quantity", 15)
				.when()
				.get("/api/v1/inventory")
				.then()
				.statusCode(200)
				.body(equalTo("false"));
	}

	@Test
	void shouldCheckStockWhenProductDoesNotExist() {
		RestAssured.given()
				.queryParam("skuCode", "NON-EXISTENT")
				.queryParam("quantity", 1)
				.when()
				.get("/api/v1/inventory")
				.then()
				.statusCode(200)
				.body(equalTo("false"));
	}
}