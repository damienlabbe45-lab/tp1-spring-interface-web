DELIMITER //

CREATE TRIGGER trg_orders_after_validate
    AFTER UPDATE ON orders
    FOR EACH ROW
BEGIN
    IF NEW.status = 'VALIDATED' AND (OLD.status IS NULL OR OLD.status <> 'VALIDATED') THEN
        INSERT INTO historique_order (
            order_id,
            user_id,
            article_id,
            article_name,
            article_brand,
            price_at_order,
            quantity,
            line_total,
            ordered_at
        )
    SELECT
        NEW.id,
        NEW.user_id,
        a.id,
        a.name,
        a.brand,
        a.price,
        ci.quantity,
        ci.quantity * a.price,
        NOW()
    FROM cart c
             JOIN cart_item ci ON ci.cart_id = c.id
             JOIN article a ON a.id = ci.article_id
    WHERE c.user_id = NEW.user_id;

    DELETE ci
        FROM cart_item ci
        JOIN cart c ON c.id = ci.cart_id
        WHERE c.user_id = NEW.user_id;
END IF;
END//

DELIMITER ;