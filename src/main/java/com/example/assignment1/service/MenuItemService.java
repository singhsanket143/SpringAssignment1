package com.example.assignment1.service;

// ╔══════════════════════════════════════════════════════════════════╗
// ║            ✏️  YOUR TASK: IMPLEMENT THIS FILE                   ║
// ║  Fill in the method bodies below. Do NOT change signatures.     ║
// ╚══════════════════════════════════════════════════════════════════╝

import com.example.assignment1.dto.MenuItemRequest;
import com.example.assignment1.exception.InvalidRequestException;
import com.example.assignment1.exception.ResourceNotFoundException;
import com.example.assignment1.model.MenuItem;
import com.example.assignment1.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    /**
     * TODO: Create a new menu item.
     *
     * Steps:
     *   1. Validate that the name is not null or blank.
     *      If invalid → throw InvalidRequestException("Menu item name cannot be empty")
     *   2. Validate that the price is greater than 0.
     *      If invalid → throw InvalidRequestException("Menu item price must be greater than 0")
     *   3. Validate that the category is not null.
     *      If invalid → throw InvalidRequestException("Menu item category cannot be null")
     *   4. Create a new MenuItem object from the request fields (id should be null).
     *   5. Save using the repository and return the saved menu item.
     */
    public MenuItem createMenuItem(MenuItemRequest request) {
        // TODO: Implement this method
        // 1. Validate name
        if (request.getName() == null || request.getName().isBlank()) {
            throw new InvalidRequestException("Menu item name cannot be empty");
        }

        // 2. Validate price
        double price = request.getPrice();

        if (price <= 0) {
            throw new InvalidRequestException("Menu item price must be greater than 0");
        }

        // 3. Validate category
        if (request.getCategory() == null) {
            throw new InvalidRequestException("Menu item category cannot be null");
        }

        // 4. Create a new MenuItem object
        MenuItem menuItem = new MenuItem();
        menuItem.setId(null); // Ensure ID is null for new entity
        menuItem.setName(request.getName());
        menuItem.setPrice(request.getPrice());
        menuItem.setCategory(request.getCategory());
        menuItem.setVegetarian(request.isVegetarian());
        menuItem.setDescription(request.getDescription()); // optional field

        // 5. Save and return
        return menuItemRepository.save(menuItem);
    }

    /**
     * TODO: Get a menu item by its ID.
     *
     * Steps:
     *   1. Look up the menu item in the repository using findById.
     *   2. If not found → throw ResourceNotFoundException("Menu item not found with id: " + id)
     *   3. Return the found menu item.
     */
    public MenuItem getMenuItemById(Long id) {
        // TODO: Implement this method
        // 1. Validate ID
        if (id == null) {
            throw new InvalidRequestException("Menu item ID must not be null");
        }

        // 2. Fetch from repository
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));
    }

    /**
     * TODO: Get all menu items.
     *
     * @return list of all menu items (empty list if none exist)
     */
    public List<MenuItem> getAllMenuItems() {
        // TODO: Implement this method
        List<MenuItem> menuItems = menuItemRepository.findAll();

        if (menuItems.isEmpty()) {
            throw new ResourceNotFoundException("No menu items found");
        }

        return menuItems;
    }

    /**
     * TODO: Update an existing menu item.
     *
     * Steps:
     *   1. Fetch the existing menu item using getMenuItemById (will throw if not found).
     *   2. Validate the request fields (same validations as create):
     *      - name not null/blank
     *      - price > 0
     *      - category not null
     *   3. Update all fields of the existing menu item with values from the request:
     *      name, description, price, vegetarian, category.
     *   4. Save and return the updated menu item.
     */
    public MenuItem updateMenuItem(Long id, MenuItemRequest request) {
        // TODO: Implement this method
        // 1. Validate ID
        if (id == null) {
            throw new InvalidRequestException("Menu item ID must not be null");
        }

        // 2. Validate request
        if (request == null) {
            throw new InvalidRequestException("Menu item request must not be null");
        }

        // 3. Validate name
        if (request.getName() == null || request.getName().isBlank()) {
            throw new InvalidRequestException("Menu item name cannot be empty");
        }

        // 4. Validate price
        double price = request.getPrice();

        if (price <= 0) {
            throw new InvalidRequestException("Menu item price must be greater than 0");
        }

        // 5. Validate category
        if (request.getCategory() == null) {
            throw new InvalidRequestException("Menu item category cannot be null");
        }

        // 6. Fetch existing menu item
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));

        // 7. Update fields
        menuItem.setName(request.getName());
        menuItem.setPrice(request.getPrice());
        menuItem.setCategory(request.getCategory());
        menuItem.setDescription(request.getDescription());

        // 8. Save and return updated entity
        return menuItemRepository.save(menuItem);
    }

    /**
     * TODO: Delete a menu item by ID.
     *
     * Steps:
     *   1. Verify the menu item exists using getMenuItemById (will throw if not found).
     *   2. Delete it from the repository using deleteById.
     */
    public void deleteMenuItem(Long id) {
        // TODO: Implement this method
        if (id == null) {
            throw new InvalidRequestException("MenuItem ID must not be null");
        }

        // 2. Fetch the menu
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Menu not found"));

        // 3. Delete the menu
        menuItemRepository.deleteById(menuItem.getId());
    }
}
