package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class FoodRecommendationService {

	private final FoodService defaultFoodService;
	private final FoodService nonVegFoodService;

	@Autowired
	public FoodRecommendationService(
			FoodService defaultFoodService,
			// Qualify the dependency and inject it lazily to preserve @Lazy bean creation.
			@Lazy
			@Qualifier("nonVegFoodService") FoodService nonVegFoodService) {
		this.defaultFoodService = defaultFoodService;
		this.nonVegFoodService = nonVegFoodService;
	}

	public String getDefaultFoodDetails() {
		return defaultFoodService.getFoodDetails();
	}

	public String getRecommendedFood() {
		return getNonVegetarianFood();
	}

	public String getNonVegetarianFood() {
		return nonVegFoodService.getFoodDetails();
	}

	public String getNonVegetarianMenu() {
		return nonVegFoodService.getMenuDetails();
	}
}
