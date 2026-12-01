CREATE TABLE inscription (
    id INTEGER,
    date DATE,
    status VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE participant (
    id INTEGER,
    fname VARCHAR(255),
    lname VARCHAR(255),
    email VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE teacher (
    id INTEGER,
    fname VARCHAR(255),
    lname VARCHAR(255),
    email VARCHAR(255),
    PRIMARY KEY (id)
);

CREATE TABLE event (
    id INTEGER,
    title VARCHAR(255),
    description VARCHAR(255),
    startdate DATE,
    enddate DATE,
    PRIMARY KEY (id)
);

CREATE TABLE place (
    id INTEGER,
    name VARCHAR(255),
    address VARCHAR(255),
    capacity INTEGER,
    PRIMARY KEY (id)
);

ALTER TABLE inscription ADD COLUMN participant_id INTEGER;
ALTER TABLE inscription ADD FOREIGN KEY (participant_id) REFERENCES participant(id);
ALTER TABLE event ADD COLUMN place_id INTEGER;
ALTER TABLE event ADD FOREIGN KEY (place_id) REFERENCES place(id);
ALTER TABLE event ADD COLUMN teacher_id INTEGER;
ALTER TABLE event ADD FOREIGN KEY (teacher_id) REFERENCES teacher(id);
ALTER TABLE inscription ADD COLUMN event_id INTEGER;
ALTER TABLE inscription ADD FOREIGN KEY (event_id) REFERENCES event(id);
