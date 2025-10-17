-- Create room table
CREATE TABLE room (
    id VARCHAR(255) PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- Create booking table
CREATE TABLE booking (
    id UUID PRIMARY KEY,
    room_id VARCHAR(255) NOT NULL,
    employee_id VARCHAR(255) NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    FOREIGN KEY (room_id) REFERENCES room(id)
);

-- Create index for performance when checking availability
CREATE INDEX idx_booking_room_id ON booking(room_id);
CREATE INDEX idx_booking_period ON booking(start_time, end_time);

-- Insert sample room for testing
INSERT INTO room (id, name) VALUES ('meeting-room-1', 'Meeting Room 1');
INSERT INTO room (id, name) VALUES ('meeting-room-2', 'Meeting Room 2');
INSERT INTO room (id, name) VALUES ('office-berlin-1', 'Berlin Office 1');
