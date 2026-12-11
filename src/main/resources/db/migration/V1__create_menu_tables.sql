CREATE TABLE menu_category (
                               id BIGSERIAL PRIMARY KEY,
                               name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE menu_item (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(150) NOT NULL,
                           description TEXT,
                           price NUMERIC(10, 2) NOT NULL,
                           category_id BIGINT NOT NULL,
                           CONSTRAINT fk_menu_item_category FOREIGN KEY (category_id) REFERENCES menu_category(id)
);

