package com.example.assignment1.service;

// ╔══════════════════════════════════════════════════════════════════╗
// ║            ✏️  YOUR TASK: IMPLEMENT THIS FILE                   ║
// ║  Fill in the method bodies below. Do NOT change signatures.     ║
// ╚══════════════════════════════════════════════════════════════════╝

import com.example.assignment1.dto.RestaurantRequest;
import com.example.assignment1.exception.InvalidRequestException;
import com.example.assignment1.exception.ResourceNotFoundException;
import com.example.assignment1.model.Restaurant;
import com.example.assignment1.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    /**
     * TODO: Create a new restaurant.
     * <p>
     * Steps:
     * 1. Validate that the restaurant name is not null or blank (empty/whitespace).
     * If invalid → throw InvalidRequestException("Restaurant name cannot be empty")
     * 2. Validate that the location is not null or blank.
     * If invalid → throw InvalidRequestException("Restaurant location cannot be empty")
     * 3. Create a new Restaurant object (id should be null — the repository will assign it).
     * 4. Save it using the repository and return the saved restaurant.
     */
    public Restaurant createRestaurant(RestaurantRequest request) {
        // TODO: Implement this method
        // what does request.getName() == null checks?
        // it checks if the name is null, which means it has not been provided at all. If we only checked isEmpty() or isBlank(),
        // we would miss the case where the name is null, which could lead to a NullPointerException when we try to call methods on it.
        // what does request.getName().isEmpty() checks?
        // it checks if the name is an empty string (""), which means it has been provided but contains no characters. This is also invalid for a restaurant name.

        if (request.getName() == null || request.getName().isEmpty() || request.getName().isBlank()) {
            throw new InvalidRequestException("Restaurant name cannot be empty");
        }
        if (request.getLocation() == null || request.getLocation().isEmpty()) {
            throw new InvalidRequestException("Restaurant location cannot be empty");
        }
        Restaurant restaurant = new Restaurant(null, request.getName(), request.getLocation());
        return restaurantRepository.save(restaurant);
    }

    /**
     * TODO: Get a restaurant by its ID.
     * <p>
     * Steps:
     * 1. Look up the restaurant in the repository using findById.
     * 2. If not found → throw ResourceNotFoundException("Restaurant not found with id: " + id)
     * 3. Return the found restaurant.
     * <p>
     * Hint: Optional has an .orElseThrow() method that is very useful here.
     */
    public Restaurant getRestaurantById(Long id) {
        // TODO: Implement this method
        Optional<Restaurant> restaurant = restaurantRepository.findById(id);
        // what does below line do?
        // it checks if the restaurant is present in the Optional. If it is, it returns the restaurant.
        // If it is not, it throws a ResourceNotFoundException with a message that includes the id.
        return restaurant.orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
    }

    /**
     * TODO: Get all restaurants.
     *
     * @return list of all restaurants (empty list if none exist)
     */
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = restaurantRepository.findAll();
        if (restaurants.isEmpty()) {
            return List.of(); // return empty list if no restaurants exist
        }
        return restaurants;
    }

    /**
     * TODO: Update an existing restaurant.
     * <p>
     * Steps:
     * 1. Fetch the existing restaurant using getRestaurantById (will throw if not found).
     * 2. Validate that the new name is not null or blank.
     * If invalid → throw InvalidRequestException("Restaurant name cannot be empty")
     * 3. Validate that the new location is not null or blank.
     * If invalid → throw InvalidRequestException("Restaurant location cannot be empty")
     * 4. Update the existing restaurant's name and location with values from the request.
     * 5. Save and return the updated restaurant.
     */
    public Restaurant updateRestaurant(Long id, RestaurantRequest request) {
        // TODO: Implement this method
        Restaurant restaurant = getRestaurantById(id);
        if (request.getName() == null || request.getName().isEmpty() || request.getName().isBlank()) {
            throw new InvalidRequestException("Restaurant name cannot be empty");
        }
        if (request.getLocation() == null || request.getLocation().isEmpty()) {
            throw new InvalidRequestException("Restaurant location cannot be empty");
        }
        restaurant.setName(request.getName());
        restaurant.setLocation(request.getLocation());
        return restaurantRepository.save(restaurant);
    }

    /**
     * TODO: Delete a restaurant by ID.
     * <p>
     * Steps:
     * 1. Verify the restaurant exists using getRestaurantById (will throw if not found).
     * 2. Delete it from the repository using deleteById.
     */
    public void deleteRestaurant(Long id) {
        // TODO: Implement this method
        getRestaurantById(id); // will throw if not found
        restaurantRepository.deleteById(id);
    }
}
