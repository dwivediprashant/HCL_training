package com.example.food.controller;

import com.example.food.service.FoodRecommendationService;
import com.example.food.service.FoodService;
import com.example.food.service.VegFoodService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {

	private static final Logger logger = LoggerFactory.getLogger(FoodController.class);

	private final FoodService defaultFoodService;
	private final VegFoodService vegFoodService;
	private final FoodRecommendationService foodRecommendationService;

	public FoodController(
			FoodService defaultFoodService,
			VegFoodService vegFoodService,
			FoodRecommendationService foodRecommendationService) {
		this.defaultFoodService = defaultFoodService;
		this.vegFoodService = vegFoodService;
		this.foodRecommendationService = foodRecommendationService;
	}

	@GetMapping(value = "/food/default", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getDefaultFood() {
		return logResponse("/food/default", defaultFoodService.getFoodDetails());
	}

	@GetMapping(value = "/food/veg", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getVegetarianFood() {
		return logResponse("/food/veg", vegFoodService.getFoodDetails());
	}

	@GetMapping(value = "/food/veg/menu", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getVegetarianMenu() {
		return logResponse("/food/veg/menu", vegFoodService.getMenuDetails());
	}

	@GetMapping(value = "/food/nonveg", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getNonVegetarianFood() {
		return logResponse("/food/nonveg", foodRecommendationService.getNonVegetarianFood());
	}

	@GetMapping(value = "/food/nonveg/menu", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getNonVegetarianMenu() {
		return logResponse("/food/nonveg/menu", foodRecommendationService.getNonVegetarianMenu());
	}

	@GetMapping(value = "/food/recommendation", produces = MediaType.APPLICATION_JSON_VALUE)
	public String getFoodRecommendation() {
		return logResponse("/food/recommendation", foodRecommendationService.getRecommendedFood());
	}

	private String logResponse(String endpoint, String response) {
		logger.info("Response for GET {}: {}", endpoint, response);
		return response;
	}
}
