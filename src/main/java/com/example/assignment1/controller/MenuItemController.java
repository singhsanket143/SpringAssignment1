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

import com.example.assignment1.dto.MenuItemRequest;
import com.example.assignment1.model.MenuItem;
import com.example.assignment1.service.MenuItemService;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

  private final MenuItemService menuItemService;

  public MenuItemController(MenuItemService menuItemService) {
    this.menuItemService = menuItemService;
  }

  /**
   * TODO: POST /api/menu-items
   * Create a new menu item.
   *
   * - Return HTTP 201 (Created) with the created MenuItem.
   */
  @PostMapping
  public ResponseEntity<MenuItem> createMenuItem(
    @RequestBody MenuItemRequest request
  ) {
    MenuItem menuItem = this.menuItemService.createMenuItem(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(menuItem);
  }

  /**
   * TODO: GET /api/menu-items
   * Get all menu items.
   *
   * - Return HTTP 200 with the list of all menu items.
   */
  @GetMapping
  public ResponseEntity<List<MenuItem>> getAllMenuItems() {
    List<MenuItem> menuItems = this.menuItemService.getAllMenuItems();
    return ResponseEntity.ok(menuItems);
  }

  /**
   * TODO: GET /api/menu-items/{id}
   * Get a menu item by ID.
   *
   * - Return HTTP 200 with the menu item.
   */
  @GetMapping("/{id}")
  public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
    MenuItem menuItem = this.menuItemService.getMenuItemById(id);
    return ResponseEntity.ok(menuItem);
  }

  /**
   * TODO: PUT /api/menu-items/{id}
   * Update an existing menu item.
   *
   * - Return HTTP 200 with the updated menu item.
   */
  @PutMapping("/{id}")
  public ResponseEntity<MenuItem> updateMenuItem(
    @PathVariable Long id,
    @RequestBody MenuItemRequest request
  ) {
    MenuItem menuItem = this.menuItemService.updateMenuItem(id, request);
    return ResponseEntity.ok(menuItem);
  }

  /**
   * TODO: DELETE /api/menu-items/{id}
   * Delete a menu item.
   *
   * - Return HTTP 204 (No Content) with an empty body.
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
    this.menuItemService.deleteMenuItem(id);

    return ResponseEntity.noContent().build();
  }
}
