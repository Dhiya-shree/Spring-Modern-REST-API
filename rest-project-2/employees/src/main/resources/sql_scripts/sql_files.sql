SELECT * FROM EMPLOYEE ;

INSERT INTO employee (first_name, last_name, mail)
VALUES
    ('Leslie', 'Andrews', 'leslie@luv2code.com'),
    ('Emma', 'Baumgarten', 'emma@luv2code.com'),
    ('Yuri', 'Petrov', 'yuri@luv2code.com'),
    ('Juan', 'Vega', 'juan@luv2code.com');

create table users(
                      user_id varchar(50) primary key,
                      password varchar(50) ,
                      active boolean
);

create table roles(
                      user_id varchar(50) ,
                      role varchar(50),
                      unique(user_id,role) ,
                      foreign key (user_id) references users(user_id));

INSERT INTO users (user_id, password, active)
VALUES
    ('john', '{noop}test123', TRUE),
    ('mary', '{noop}test123', TRUE),
    ('susan', '{noop}test123', TRUE);


INSERT INTO roles(user_id, role)
VALUES
    ('john', 'ROLE_EMPLOYEE'),
    ('mary', 'ROLE_EMPLOYEE'),
    ('mary', 'ROLE_MANAGER'),
    ('susan', 'ROLE_EMPLOYEE'),
    ('susan', 'ROLE_MANAGER'),
    ('susan', 'ROLE_ADMIN');
