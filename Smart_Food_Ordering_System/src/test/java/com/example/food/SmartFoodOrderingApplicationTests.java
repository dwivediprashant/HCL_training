package com.example.food;

import com.example.food.service.FoodService;
import com.example.food.service.NonVegFoodService;
import com.example.food.service.VegFoodService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SmartFoodOrderingApplicationTests {

	@Autowired
	private FoodService defaultFoodService;

	@Autowired
	private ConfigurableApplicationContext applicationContext;

	@Value("${local.server.port}")
	private int port;

	@Test
	void contextLoads() {
	}

	@Test
	void primaryFoodServiceIsVegetarian() {
		assertEquals(VegFoodService.class, defaultFoodService.getClass());
	}

	@Test
	void allFoodEndpointsReturnJsonResponses() throws Exception {
		assertFalse(applicationContext.getBeanFactory().containsSingleton("nonVegFoodService"));
		var expectedFoods = new String[][] {
				{"/food/default", VegFoodService.FOOD_DETAILS},
				{"/food/veg", VegFoodService.FOOD_DETAILS},
				{"/food/veg/menu", VegFoodService.MENU_DETAILS},
				{"/food/nonveg", NonVegFoodService.FOOD_DETAILS},
				{"/food/nonveg/menu", NonVegFoodService.MENU_DETAILS},
				{"/food/recommendation", NonVegFoodService.FOOD_DETAILS}
		};
		var client = HttpClient.newHttpClient();

		for (var expectedFood : expectedFoods) {
			var request = HttpRequest.newBuilder()
					.uri(URI.create("http://localhost:" + port + expectedFood[0]))
					.GET()
					.build();
			var response = client.send(request, HttpResponse.BodyHandlers.ofString());

			assertEquals(200, response.statusCode(), expectedFood[0]);
			assertEquals("application/json", response.headers().firstValue("Content-Type").orElse(""));
			assertEquals(expectedFood[1], response.body(), expectedFood[0]);
		}
		assertTrue(applicationContext.getBeanFactory().containsSingleton("nonVegFoodService"));
	}

}
