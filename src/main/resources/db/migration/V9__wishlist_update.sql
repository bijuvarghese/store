ALTER TABLE wishlist
DROP
COLUMN product_id;

ALTER TABLE wishlist
    ADD product_id BIGINT NOT NULL;