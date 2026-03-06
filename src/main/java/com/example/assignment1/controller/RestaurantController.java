package com.example.assignment1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.assignment1.dto.RestaurantRequest;
import com.example.assignment1.model.Restaurant;
import com.example.assignment1.service.RestaurantService;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

  private final RestaurantService restaurantService;

  public RestaurantController(RestaurantService restaurantService) {
    this.restaurantService = restaurantService;
  }

  /**
   * TODO: POST /api/restaurants
   * Create a new restaurant.
   *
   * - Accept a RestaurantRequest from the request body (already done via @RequestBody).
   * - Call the service to create the restaurant.
   * - Return HTTP 201 (Created) with the created restaurant in the response body.
   *
   * Hint: ResponseEntity.status(HttpStatus.CREATED).body(createdRestaurant)
   */
  @PostMapping
  public ResponseEntity<Restaurant> createRestaurant(
    @RequestBody RestaurantRequest request
  ) {
    Restaurant restaurant = this.restaurantService.createRestaurant(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(restaurant);
  }

  /**
   * TODO: GET /api/restaurants
   * Get all restaurants.
   *
   * - Call the service to get all restaurants.
   * - Return HTTP 200 (OK) with the list in the response body.
   *
   * Hint: ResponseEntity.ok(list)
   */
  @GetMapping
  public ResponseEntity<List<Restaurant>> getAllRestaurants() {
    List<Restaurant> restaurantLists =
      this.restaurantService.getAllRestaurants();
    return ResponseEntity.ok(restaurantLists);
  }

  /**
   * TODO: GET /api/restaurants/{id}
   * Get a restaurant by its ID.
   *
   * - The {id} is already extracted via @PathVariable.
   * - Call the service to get the restaurant.
   * - Return HTTP 200 with the restaurant.
   * - If not found, the service throws an exception → GlobalExceptionHandler handles it.
   */
  @GetMapping("/{id}")
  public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id) {
    Restaurant restaurant = this.restaurantService.getRestaurantById(id);
    return ResponseEntity.ok(restaurant);
  }

  /**
   * TODO: PUT /api/restaurants/{id}
   * Update an existing restaurant.
   *
   * - Extract id from path, request body already parsed.
   * - Call the service to update.
   * - Return HTTP 200 with the updated restaurant.
   */
  @PutMapping("/{id}")
  public ResponseEntity<Restaurant> updateRestaurant(
    @PathVariable Long id,
    @RequestBody RestaurantRequest request
  ) {
    Restaurant restaurant = this.restaurantService.updateRestaurant(
      id,
      request
    );
    return ResponseEntity.ok(restaurant);
  }

  /**
   * TODO: DELETE /api/restaurants/{id}
   * Delete a restaurant.
   *
   * - Call the service to delete the restaurant.
   * - Return HTTP 204 (No Content) with an empty body.
   *
   * Hint: ResponseEntity.noContent().build()
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id) {
    this.restaurantService.deleteRestaurant(id);
    return ResponseEntity.noContent().build();
  }
}
