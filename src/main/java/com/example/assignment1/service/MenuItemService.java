package com.example.assignment1.service;

import com.example.assignment1.dto.MenuItemRequest;
import com.example.assignment1.exception.InvalidRequestException;
import com.example.assignment1.exception.ResourceNotFoundException;
import com.example.assignment1.model.MenuItem;
import com.example.assignment1.repository.MenuItemRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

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
    validateMenuItem(request);

    MenuItem menuItem = populateMenuItem(request, null);

    return this.menuItemRepository.save(menuItem);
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
    validateId(id);
    MenuItem menuItem = this.menuItemRepository.findById(id).orElseThrow(() ->
      new ResourceNotFoundException("Menu item not found with id: " + id)
    );
    return menuItem;
  }

  /**
   * TODO: Get all menu items.
   *
   * @return list of all menu items (empty list if none exist)
   */
  public List<MenuItem> getAllMenuItems() {
    List<MenuItem> menuItemList = this.menuItemRepository.findAll();

    if (menuItemList.isEmpty()) {
      return new ArrayList<>();
    }
    return menuItemList;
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
    validateId(id);
    validateMenuItem(request);

    MenuItem menuItem = getMenuItemById(id);

    menuItem = populateMenuItem(request, menuItem);

    return this.menuItemRepository.save(menuItem);
  }

  /**
   * TODO: Delete a menu item by ID.
   *
   * Steps:
   *   1. Verify the menu item exists using getMenuItemById (will throw if not found).
   *   2. Delete it from the repository using deleteById.
   */
  public void deleteMenuItem(Long id) {
    getMenuItemById(id);

    this.menuItemRepository.deleteById(id);
  }

  private void validateMenuItem(MenuItemRequest request) {
    if (request.getName() == null || request.getName().equals("")) {
      throw new InvalidRequestException("Menu item name cannot be empty");
    }

    if (request.getPrice() <= 0) {
      throw new InvalidRequestException(
        "Menu item price must be greater than 0"
      );
    }

    if (request.getCategory() == null) {
      throw new InvalidRequestException("Menu item category cannot be null");
    }
  }

  private void validateId(Long id) {
    if (id == null) {
      throw new InvalidRequestException("Menu ID cannot be null");
    }
  }

  private MenuItem populateMenuItem(
    MenuItemRequest request,
    MenuItem menuItem
  ) {
    if (menuItem == null) {
      menuItem = new MenuItem();
    }
    menuItem.setName(request.getName());
    menuItem.setPrice(request.getPrice());
    menuItem.setCategory(request.getCategory());
    menuItem.setDescription(request.getDescription());
    menuItem.setPrice(request.getPrice());
    menuItem.setVegetarian(request.isVegetarian());

    return menuItem;
  }
}
