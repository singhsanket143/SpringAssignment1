package com.example.assignment1.service;

// ╔══════════════════════════════════════════════════════════════════╗
// ║            ✏️  YOUR TASK: IMPLEMENT THIS FILE                   ║
// ║  Fill in the method bodies below. Do NOT change signatures.     ║
// ║  The helper method toMenuResponse() is already done for you.    ║
// ╚══════════════════════════════════════════════════════════════════╝

import com.example.assignment1.dto.MenuRequest;
import com.example.assignment1.dto.MenuResponse;
import com.example.assignment1.exception.DuplicateResourceException;
import com.example.assignment1.exception.InvalidRequestException;
import com.example.assignment1.exception.ResourceNotFoundException;
import com.example.assignment1.model.Menu;
import com.example.assignment1.model.MenuItem;
import com.example.assignment1.model.Restaurant;
import com.example.assignment1.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MenuService {

    private final MenuRepository menuRepository;
    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;

    public MenuService(MenuRepository menuRepository,
                       RestaurantService restaurantService,
                       MenuItemService menuItemService) {
        this.menuRepository = menuRepository;
        this.restaurantService = restaurantService;
        this.menuItemService = menuItemService;
    }

    /**
     * TODO: Create a new menu.
     *
     * This is the most interesting method — it involves cross-service validation!
     *
     * Steps:
     *   1. Validate that restaurantId is not null.
     *      → throw InvalidRequestException("Restaurant ID cannot be null")
     *   2. Validate that date is not null.
     *      → throw InvalidRequestException("Menu date cannot be null")
     *   3. Validate that mealType is not null.
     *      → throw InvalidRequestException("Meal type cannot be null")
     *   4. Validate that menuItemIds is not null and not empty.
     *      → throw InvalidRequestException("Menu must contain at least one item")
     *   5. Verify the restaurant exists by calling restaurantService.getRestaurantById().
     *      (It will throw ResourceNotFoundException automatically if not found.)
     *   6. Verify ALL menu item IDs are valid by calling menuItemService.getMenuItemById()
     *      for each ID in the list. (Each call throws if the item doesn't exist.)
     *   7. Check for duplicate: use menuRepository.findByRestaurantIdAndDateAndMealType().
     *      If a menu already exists for this combination → throw DuplicateResourceException(
     *        "Menu already exists for restaurant " + restaurantId + " on " + date + " for " + mealType)
     *   8. Create a new Menu object (id = null, set all fields from request).
     *   9. Save it using the repository.
     *  10. Convert the saved menu to a MenuResponse using the toMenuResponse() helper and return it.
     */
    public MenuResponse createMenu(MenuRequest request) {
        // TODO: Implement this method
        if (request.getRestaurantId() == null) {
            throw new InvalidRequestException("Restaurant ID must not be null");
        }
        if (request.getDate() == null) {
            throw new InvalidRequestException("Date must not be null");
        }
        if (request.getMealType() == null) {
            throw new InvalidRequestException("Meal type must not be null");
        }
        if (request.getMenuItemIds() == null || request.getMenuItemIds().isEmpty()) {
            throw new InvalidRequestException("Menu items list must not be null or empty");
        }

        // --- Verify Restaurant Exists ---
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));

        // --- Verify Menu Items Exist ---
        List<MenuItem> menuItems = menuItemRepository.findAllById(request.getMenuItemIds());

        if (menuItems.size() != request.getMenuItemIds().size()) {
            throw new ResourceNotFoundException("Some menu items do not exist");
        }

        // --- Prevent Duplicate Menu ---
        boolean exists = menuRepository.existsByRestaurantIdAndDateAndMealType(
                request.getRestaurantId(),
                request.getDate(),
                request.getMealType()
        );

        if (exists) {
            throw new DuplicateResourceException("Menu already exists for this restaurant, date, and meal type");
        }

        // --- Create Menu Entity ---
        Menu menu = new Menu();
        menu.setRestaurant(restaurant);
        menu.setDate(request.getDate());
        menu.setMealType(request.getMealType());
        menu.setMenuItems(new HashSet<>(menuItems));

        // --- Save to Database ---
        menu = menuRepository.save(menu);

        // --- Return Response ---
        return new MenuResponse("Menu created successfully", menu.getId());
    }

    /**
     * TODO: Get a menu by its ID, returned as a MenuResponse.
     *
     * Steps:
     *   1. Find the menu by ID in the repository.
     *   2. If not found → throw ResourceNotFoundException("Menu not found with id: " + id)
     *   3. Convert to MenuResponse using toMenuResponse() and return.
     */
    public MenuResponse getMenuById(Long id) {
        // TODO: Implement this method
        // 1. Validate input
        if (id == null) {
            throw new InvalidRequestException("Menu ID must not be null");
        }

        // 2. Fetch menu from repository
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        // 3. Convert to MenuResponse
        return menu.toMenuResponse();
    }

    /**
     * TODO: Get all menus as a list of MenuResponse.
     *
     * Steps:
     *   1. Fetch all menus from the repository.
     *   2. Convert each one to MenuResponse using toMenuResponse().
     *   3. Return the list.
     *
     * Hint: You can use a stream with .map(this::toMenuResponse) or a for-loop.
     */
    public List<MenuResponse> getAllMenus() {
        // TODO: Implement this method
        // 1. Fetch all menus from the repository
        List<Menu> menus = menuRepository.findAll();

        // 2. Convert each one to MenuResponse using toMenuResponse()
        List<MenuResponse> responses = menus.stream()
                .map(Menu::toMenuResponse)
                .collect(Collectors.toList());

        // 3. Return the list
        return responses;
    }

    /**
     * TODO: Get all menus for a specific restaurant.
     *
     * Steps:
     *   1. Verify the restaurant exists using restaurantService.getRestaurantById().
     *   2. Find all menus for this restaurant using menuRepository.findByRestaurantId().
     *   3. Convert each to MenuResponse and return.
     */
    public List<MenuResponse> getMenusByRestaurantId(Long restaurantId) {
        // TODO: Implement this method
        // 1. Verify restaurant exists
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));

        // 2. Fetch menus for the restaurant
        List<Menu> menus = menuRepository.findByRestaurantId(restaurantId);

        // 3. Convert each Menu to MenuResponse
        return menus.stream()
                .map(Menu::toMenuResponse)
                .collect(Collectors.toList());
    }

    /**
     * TODO: Get all menus for a specific date.
     *
     * Steps:
     *   1. Find all menus for this date using menuRepository.findByDate().
     *   2. Convert each to MenuResponse and return.
     */
    public List<MenuResponse> getMenusByDate(LocalDate date) {
        // TODO: Implement this method
        // 1. Validate input
        if (date == null) {
            throw new InvalidRequestException("Date must not be null");
        }

        // 2. Fetch menus for the given date
        List<Menu> menus = menuRepository.findByDate(date);

        // 3. Convert each Menu to MenuResponse
        return menus.stream()
                .map(Menu::toMenuResponse)
                .collect(Collectors.toList());
    }

    /**
     * TODO: Get all menus for a specific restaurant on a specific date.
     *
     * Steps:
     *   1. Verify the restaurant exists.
     *   2. Find menus using menuRepository.findByRestaurantIdAndDate().
     *   3. Convert each to MenuResponse and return.
     */
    public List<MenuResponse> getMenusByRestaurantIdAndDate(Long restaurantId, LocalDate date) {
        // TODO: Implement this method
        // 1. Validate input
        if (restaurantId == null) {
            throw new InvalidRequestException("Restaurant ID must not be null");
        }
        if (date == null) {
            throw new InvalidRequestException("Date must not be null");
        }

        // 2. Verify restaurant exists
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));

        // 3. Fetch menus for the given restaurant and date
        List<Menu> menus = menuRepository.findByRestaurantIdAndDate(restaurantId, date);

        // 4. Convert each Menu to MenuResponse
        return menus.stream()
                .map(Menu::toMenuResponse)
                .collect(Collectors.toList());
    }

    /**
     * TODO: Update an existing menu.
     *
     * Steps:
     *   1. Find the existing menu by ID. If not found → throw ResourceNotFoundException.
     *   2. Validate the request fields (same as create: restaurantId, date, mealType, menuItemIds).
     *   3. Verify the restaurant exists.
     *   4. Verify all menu item IDs exist.
     *   5. Check for duplicate: if the (restaurantId + date + mealType) combination has changed,
     *      check that no OTHER menu already uses that combination.
     *      Use menuRepository.findByRestaurantIdAndDateAndMealType().
     *      If a duplicate is found AND it's not the same menu (different ID) → throw DuplicateResourceException.
     *   6. Update the existing menu's fields.
     *   7. Save and convert to MenuResponse.
     */
    public MenuResponse updateMenu(Long id, MenuRequest request) {
        // TODO: Implement this method
        // 1. Validate input
        if (id == null) {
            throw new InvalidRequestException("Menu ID must not be null");
        }
        if (request == null) {
            throw new InvalidRequestException("Menu request must not be null");
        }
        if (request.getRestaurantId() == null) {
            throw new InvalidRequestException("Restaurant ID must not be null");
        }
        if (request.getDate() == null) {
            throw new InvalidRequestException("Date must not be null");
        }
        if (request.getMealType() == null) {
            throw new InvalidRequestException("Meal type must not be null");
        }
        if (request.getMenuItemIds() == null || request.getMenuItemIds().isEmpty()) {
            throw new InvalidRequestException("Menu items list must not be null or empty");
        }

        // 2. Fetch existing menu
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        // 3. Verify restaurant exists
        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));

        // 4. Verify all menu items exist
        List<MenuItem> menuItems = menuItemRepository.findAllById(request.getMenuItemIds());
        if (menuItems.size() != request.getMenuItemIds().size()) {
            throw new ResourceNotFoundException("Some menu items do not exist");
        }

        // 5. Check for duplicate menu (exclude current menu)
        boolean duplicateExists = menuRepository.existsByRestaurantIdAndDateAndMealTypeAndIdNot(
                request.getRestaurantId(),
                request.getDate(),
                request.getMealType(),
                id
        );
        if (duplicateExists) {
            throw new DuplicateResourceException("Menu already exists for this restaurant, date, and meal type");
        }

        // 6. Update menu entity
        menu.setRestaurant(restaurant);
        menu.setDate(request.getDate());
        menu.setMealType(request.getMealType());
        menu.setMenuItems(new HashSet<>(menuItems));

        // 7. Save updated menu
        menu = menuRepository.save(menu);

        // 8. Return response
        return menu.toMenuResponse();
    }

    /**
     * TODO: Delete a menu by ID.
     *
     * Steps:
     *   1. Verify the menu exists (look it up, throw ResourceNotFoundException if not found).
     *   2. Delete it using the repository.
     */
    public void deleteMenu(Long id) {
        // TODO: Implement this method
        // 1. Validate input
        if (id == null) {
            throw new InvalidRequestException("Menu ID must not be null");
        }

        // 2. Fetch the menu
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        // 3. Delete the menu
        menuRepository.delete(menu);
    }

    // ═══════════════════════════════════════════════════════════════
    //  HELPER METHOD — DO NOT MODIFY
    // ═══════════════════════════════════════════════════════════════

    /**
     * Converts a Menu entity into a MenuResponse DTO.
     * Enriches the response with the restaurant's name/location and full MenuItem objects
     * (instead of just IDs).
     */
    private MenuResponse toMenuResponse(Menu menu) {
        Restaurant restaurant = restaurantService.getRestaurantById(menu.getRestaurantId());
        List<MenuItem> items = menu.getMenuItemIds().stream()
                .map(menuItemService::getMenuItemById)
                .toList();

        MenuResponse response = new MenuResponse();
        response.setId(menu.getId());
        response.setRestaurantName(restaurant.getName());
        response.setRestaurantLocation(restaurant.getLocation());
        response.setDate(menu.getDate());
        response.setMealType(menu.getMealType());
        response.setItems(items);
        return response;
    }
}
