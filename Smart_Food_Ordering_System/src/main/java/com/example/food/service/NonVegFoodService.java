package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
// Create this bean only when a dependency first requests it.
@Lazy
public class NonVegFoodService implements FoodService {

	public static final String FOOD_DETAILS = """
			{"foodType":"Non-Vegetarian","foodName":"Chicken Biryani","price":280,"availability":"Available"}
			""".strip();

	public static final String MENU_DETAILS = """
			[
			  {"foodType":"Non-Vegetarian","foodName":"Chicken Biryani","price":280,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Butter Chicken","price":310,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Chicken Tikka","price":260,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Egg Curry","price":190,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Mutton Rogan Josh","price":360,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Fish Curry","price":290,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Prawn Masala","price":340,"availability":"Available"},
			  {"foodType":"Non-Vegetarian","foodName":"Chicken 65","price":240,"availability":"Available"}
			]
			""".strip();

	@Override
	public String getFoodDetails() {
		return FOOD_DETAILS;
	}

	@Override
	public String getMenuDetails() {
		return MENU_DETAILS;
	}
}
