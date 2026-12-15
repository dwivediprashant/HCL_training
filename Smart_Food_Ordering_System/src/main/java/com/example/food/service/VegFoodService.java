package com.example.food.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
// Use this bean when FoodService is injected without a qualifier.
@Primary
public class VegFoodService implements FoodService {

	public static final String FOOD_DETAILS = """
			{"foodType":"Vegetarian","foodName":"Paneer Butter Masala","price":220,"availability":"Available"}
			""".strip();

	public static final String MENU_DETAILS = """
			[
			  {"foodType":"Vegetarian","foodName":"Paneer Butter Masala","price":220,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Masala Dosa","price":140,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Palak Paneer","price":200,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Vegetable Biryani","price":180,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Chole Bhature","price":160,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Aloo Paratha","price":120,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Dal Makhani","price":210,"availability":"Available"},
			  {"foodType":"Vegetarian","foodName":"Idli Sambar","price":110,"availability":"Available"}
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
