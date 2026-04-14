package com.example.assignment1.controller;

// ╔══════════════════════════════════════════════════════════════════╗
// ║            ✏️  YOUR TASK: IMPLEMENT THIS FILE                   ║
// ║  Fill in the method bodies below. Do NOT change signatures.     ║
// ╚══════════════════════════════════════════════════════════════════╝

import com.example.assignment1.dto.MenuRequest;
import com.example.assignment1.dto.MenuResponse;
import com.example.assignment1.service.MenuService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    /**
     * TODO: POST /api/menus
     * Create a new menu.
     * <p>
     * - Return HTTP 201 (Created) with the MenuResponse.
     */
    @PostMapping
    public ResponseEntity<MenuResponse> createMenu(@RequestBody MenuRequest request) {
        // TODO: Implement this method
        MenuResponse response = menuService.createMenu(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * TODO: GET /api/menus
     * Get all menus.
     * <p>
     * - Return HTTP 200 with the list of all MenuResponse.
     */
    @GetMapping
    public ResponseEntity<List<MenuResponse>> getAllMenus() {
        // TODO: Implement this method
        List<MenuResponse> responses = menuService.getAllMenus();
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    /**
     * TODO: GET /api/menus/{id}
     * Get a menu by ID.
     * <p>
     * - Return HTTP 200 with the MenuResponse.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MenuResponse> getMenuById(@PathVariable Long id) {
        // TODO: Implement this method
        MenuResponse response = menuService.getMenuById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * TODO: GET /api/menus/restaurant/{restaurantId}
     * Get all menus for a specific restaurant.
     * <p>
     * - Return HTTP 200 with the list of MenuResponse.
     */
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuResponse>> getMenusByRestaurant(@PathVariable Long restaurantId) {
        // TODO: Implement this method
        List<MenuResponse> menus = menuService.getMenusByRestaurantId(restaurantId);
        return new ResponseEntity<>(menus, HttpStatus.OK);
    }

    /**
     * TODO: GET /api/menus/date/{date}
     * Get all menus for a specific date.
     * <p>
     * The date format in the URL is "yyyy-MM-dd" (e.g., /api/menus/date/2026-02-10).
     * The @DateTimeFormat annotation on the parameter handles parsing automatically.
     * <p>
     * - Return HTTP 200 with the list of MenuResponse.
     */
    @GetMapping("/date/{date}")
    public ResponseEntity<List<MenuResponse>> getMenusByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        // TODO: Implement this method
        List<MenuResponse> menus = menuService.getMenusByDate(date);
        return new ResponseEntity<>(menus, HttpStatus.OK);
    }

    /**
     * TODO: GET /api/menus/restaurant/{restaurantId}/date/{date}
     * Get all menus for a specific restaurant on a specific date.
     * This returns all meals (breakfast, lunch, dinner) for that restaurant on that date.
     * <p>
     * - Return HTTP 200 with the list of MenuResponse.
     */
    @GetMapping("/restaurant/{restaurantId}/date/{date}")
    public ResponseEntity<List<MenuResponse>> getMenusByRestaurantAndDate(
            @PathVariable Long restaurantId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        // TODO: Implement this method
        List<MenuResponse> menus = menuService.getMenusByRestaurantIdAndDate(restaurantId, date);
        return new ResponseEntity<>(menus, HttpStatus.OK);
    }

    /**
     * TODO: PUT /api/menus/{id}
     * Update an existing menu.
     * <p>
     * - Return HTTP 200 with the updated MenuResponse.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MenuResponse> updateMenu(@PathVariable Long id,
                                                   @RequestBody MenuRequest request) {
        // TODO: Implement this method
        MenuResponse menu = menuService.updateMenu(id, request);
        return new ResponseEntity<>(menu, HttpStatus.OK);
    }

    /**
     * TODO: DELETE /api/menus/{id}
     * Delete a menu.
     * <p>
     * - Return HTTP 204 (No Content) with an empty body.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {
        // TODO: Implement this method
        menuService.deleteMenu(id);
        return ResponseEntity.noContent().build();

    }
}
