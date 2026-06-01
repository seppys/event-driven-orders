CREATE TABLE reservations (
                              id          BIGSERIAL PRIMARY KEY,
                              order_id    BIGINT NOT NULL UNIQUE,
                              status      VARCHAR(20) NOT NULL CHECK (status IN ('PENDING', 'CONFIRMED', 'RELEASED'))
);

CREATE TABLE reservation_items (
                                   id              BIGSERIAL PRIMARY KEY,
                                   reservation_id  BIGINT NOT NULL REFERENCES reservations(id) ON DELETE CASCADE,
                                   product_id      BIGINT NOT NULL,
                                   quantity        INTEGER NOT NULL CHECK (quantity > 0),
                                   unit_price      NUMERIC(12, 2) NOT NULL CHECK (unit_price >= 0)
);

CREATE INDEX idx_reservation_items_reservation_id ON reservation_items(reservation_id);
CREATE INDEX idx_reservations_status_expires ON reservations(status);