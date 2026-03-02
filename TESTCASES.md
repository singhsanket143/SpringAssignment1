PS C:\DEV\SpringAssignment1> python3 test_apis.py
============================================================
What to Eat? — API Test Suite
============================================================

═══ RESTAURANT CRUD TESTS ═══

--- Create ---
✅ Create restaurant returns 201
✅ Created restaurant has id
✅ Created restaurant name matches
✅ Created restaurant location matches
✅ Create second restaurant returns 201

--- Create Validation ---
✅ Empty name returns 400
✅ Empty location returns 400
✅ Null name returns 400
✅ Blank name (whitespace) returns 400

--- Get All ---
✅ Get all returns 200
✅ Get all returns at least 2 restaurants

--- Get By ID ---
✅ Get by ID returns 200
✅ Get by ID returns correct restaurant

--- Not Found ---
✅ Get non-existent returns 404

--- Update ---
✅ Update returns 200
✅ Updated name is correct
✅ Updated location is correct

--- Update Validation ---
✅ Update with empty name returns 400
✅ Update non-existent returns 404

--- Delete ---
✅ Delete returns 204
✅ Deleted restaurant is gone (404)
✅ Delete non-existent returns 404

═══ MENU ITEM CRUD TESTS ═══

--- Create ---
✅ Create 'Pancakes' returns 201
✅ 'Pancakes' has id
✅ Create 'Scrambled Eggs' returns 201
✅ 'Scrambled Eggs' has id
✅ Create 'Bacon Strips' returns 201
✅ 'Bacon Strips' has id
✅ Create 'Orange Juice' returns 201
✅ 'Orange Juice' has id
✅ Create 'Caesar Salad' returns 201
✅ 'Caesar Salad' has id
✅ Create 'Grilled Chicken' returns 201
✅ 'Grilled Chicken' has id
✅ Create 'Chocolate Cake' returns 201
✅ 'Chocolate Cake' has id
✅ Create 'Tomato Soup' returns 201
✅ 'Tomato Soup' has id
✅ Create 'Steak' returns 201
✅ 'Steak' has id
✅ Create 'Iced Tea' returns 201
✅ 'Iced Tea' has id

--- Create Validation ---
✅ Empty name returns 400
✅ Negative price returns 400
✅ Zero price returns 400
✅ Null category returns 400

--- Get All ---
✅ Get all returns 200
✅ Get all returns at least 10 items

--- Get By ID ---
✅ Get by ID returns 200
✅ Get by ID returns correct item
✅ Price is correct
✅ Vegetarian flag is correct

--- Not Found ---
✅ Get non-existent returns 404

--- Update ---
✅ Update returns 200
✅ Updated name is correct
✅ Updated price is correct

--- Update Validation ---
✅ Update with empty name returns 400
✅ Update non-existent returns 404

--- Delete ---
✅ Delete returns 204
✅ Deleted item is gone (404)
✅ Delete non-existent returns 404

═══ MENU CRUD + QUERY TESTS ═══

--- Create Menus ---
✅ Create Alpha breakfast (date1) returns 201
✅ Menu response has id
✅ Menu response has restaurantName
✅ Menu response has items list
✅ Menu response items count matches
✅ Create Alpha lunch (date1) returns 201
✅ Create Alpha dinner (date1) returns 201
✅ Create Beta breakfast (date1) returns 201
✅ Create Alpha breakfast (date2) returns 201

--- Create Validation ---
✅ Null restaurantId returns 400
✅ Null date returns 400
✅ Null mealType returns 400
✅ Empty menuItemIds returns 400
✅ Null menuItemIds returns 400

--- Duplicate Check ---
✅ Duplicate menu returns 409 Conflict

--- Invalid References ---
✅ Non-existent restaurant returns 404
✅ Non-existent menu item returns 404

--- Get By ID ---
✅ Get menu by ID returns 200
✅ Menu has correct mealType
✅ Menu has correct date
✅ Menu items are enriched (have names)
✅ Get non-existent menu returns 404

--- Get All ---
✅ Get all menus returns 200
✅ Get all returns at least 5 menus

--- Query: By Restaurant ---
✅ Get menus by restaurant returns 200
✅ Alpha has 4 menus (3 on date1 + 1 on date2)
✅ Beta has 1 menu
✅ Non-existent restaurant returns 404

--- Query: By Date ---
✅ Get menus by date1 returns 200
✅ Date1 has 4 menus (3 Alpha + 1 Beta)
✅ Date2 has 1 menu
✅ Future date returns empty list

--- Query: By Restaurant + Date ---
✅ Alpha on date1 returns 200
✅ Alpha on date1 has 3 menus (B/L/D)
✅ All meal types present
✅ Alpha on date2 has 1 menu
✅ Beta on date2 has 0 menus

--- Update Menu ---
✅ Update menu returns 200
✅ Updated menu has 5 items
✅ Update non-existent menu returns 404

--- Delete Menu ---
✅ Delete menu returns 204
✅ Deleted menu is gone (404)
✅ Delete non-existent menu returns 404

============================================================
RESULTS: 104/104 passed, 0 failed
============================================================

🎉 All tests passed! Great job!

PS C:\DEV\SpringAssignment1>