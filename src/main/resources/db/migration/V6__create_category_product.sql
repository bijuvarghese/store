create table categories
(
    id TINYINT AUTO_INCREMENT primary key,
    name varchar(255) NOT NULL
);

create table products
(
    id BIGINT AUTO_INCREMENT primary key,
    name varchar(255) NOT NULL,
    price decimal(10, 2) NOT NULL,
    category_id TINYINT,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE RESTRICT
);

