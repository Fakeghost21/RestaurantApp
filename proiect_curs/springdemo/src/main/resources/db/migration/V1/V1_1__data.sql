-- Inserting data into the USER table
INSERT INTO "USERS" (USER_ID, FIRST_NAME, LAST_NAME, PHONE_NUMBER, EMAIL)
VALUES ('1', 'John', 'Doe', '1234567890', 'john.doe@example.com'),
       ('2', 'Alice', 'Smith', '9876543210', 'alice.smith@example.com'),
       ('3', 'Bob', 'Johnson', '5555555555', 'bob.johnson@example.com');

-- Inserting data into the ORDERS table
INSERT INTO ORDERS (ORDER_ID, TIME, STATUS, USER_ID, MENU_ITEMS)
VALUES ('1001', CURRENT_TIMESTAMP, 'IN_PROGRESS', '1', 'Pizza, Salad'),
       ('1002', '2024-03-03 10:30:00', 'DELIVERED', '2', 'Burger, Fries'),
       ('1003', '2024-03-03 12:00:00', 'IN_DELIVERY', '3', 'Steak, Salad');

-- Inserting data into the ITEM table
INSERT INTO ITEM (ITEM_ID, ITEM_NAME, ITEM_DESCRIPTION, ITEM_PRICE)
VALUES ('101', 'Pizza', 'Cheese pizza with tomato sauce', 10.99),
       ('102', 'Burger', 'Classic beef burger with lettuce and tomato', 8.99),
       ('103', 'Steak', 'Grilled sirloin steak with mashed potatoes', 15.99);

-- Inserting data into the INGREDIENT table
INSERT INTO INGREDIENT (INGREDIENT_ID, INGREDIENT_NAME, EXPIRATION_DATE)
VALUES ('201', 'Cheese', '2024-04-01'),
       ('202', 'Beef', '2024-04-05'),
       ('203', 'Lettuce', '2024-03-10');

-- Inserting data into the INGREDIENT_ITEM table
INSERT INTO INGREDIENT_ITEM (INGREDIENT_ID, ITEM_ID)
VALUES ('201', '101'),
       ('202', '102'),
       ('203', '102'),
       ('202', '103');

-- Inserting data into the ORDER_ITEM table
INSERT INTO ORDER_ITEM (ORDER_ID, ITEM_ID)
VALUES ('1001', '101'),
       ('1002', '102'),
       ('1002', '103'),
       ('1003', '103');

INSERT INTO "USERS" (USER_ID, FIRST_NAME, LAST_NAME, PHONE_NUMBER, EMAIL)
VALUES ('user123', 'John', 'Doe', '1234567890', 'john.doe@example.com');
INSERT INTO ORDERS (ORDER_ID, TIME, STATUS, USER_ID, ITEMS)
VALUES ('order123', CURRENT_TIMESTAMP, 'Pending', 'user123', 'item123');
INSERT INTO ITEM (ITEM_ID, ITEM_NAME, ITEM_DESCRIPTION, ITEM_PRICE)
VALUES ('item123', 'Random Item', 'This is a random item description', 10.99);
INSERT INTO ITEM (ITEM_ID, ITEM_NAME, ITEM_DESCRIPTION, ITEM_PRICE)
VALUES ('item2', 'Random Item3', 'This is a random item description2', 16.99);
INSERT INTO INGREDIENT (INGREDIENT_ID, INGREDIENT_NAME, EXPIRATION_DATE)
VALUES ('ingredient123', 'Random Ingredient', '2024-12-31');
INSERT INTO INGREDIENT_ITEM (INGREDIENT_ID, ITEM_ID)VALUES ('ingredient123', 'item123');
INSERT INTO ORDER_ITEM (ORDER_ID, ITEM_ID) VALUES ('order123', 'item123');

