CREATE DATABASE IF NOT EXISTS railway_system;
USE railway_system;

-- 1. Stations Table
CREATE TABLE stations (
    station_id INT PRIMARY KEY AUTO_INCREMENT,
    station_name VARCHAR(100) NOT NULL,
    city VARCHAR(100) NOT NULL,
    capacity INT DEFAULT 0,
    opening_date DATE
);

-- 2. Trains Table
CREATE TABLE trains (
    train_id INT PRIMARY KEY AUTO_INCREMENT,
    train_number VARCHAR(20) NOT NULL UNIQUE,
    train_name VARCHAR(100) NOT NULL,
    capacity INT NOT NULL,
    train_type ENUM('Passenger', 'Cargo', 'Mixed') NOT NULL,
    manufacturer VARCHAR(100)
);

-- 3. Routes Table
CREATE TABLE routes (
    route_id INT PRIMARY KEY AUTO_INCREMENT,
    route_name VARCHAR(100) NOT NULL,
    start_station_id INT,
    end_station_id INT,
    total_distance_km DECIMAL(10,2),
    FOREIGN KEY (start_station_id) REFERENCES stations(station_id),
    FOREIGN KEY (end_station_id) REFERENCES stations(station_id)
);

-- 4. Schedule Table
CREATE TABLE schedule (
    schedule_id INT PRIMARY KEY AUTO_INCREMENT,
    train_id INT,
    route_id INT,
    departure_time DATETIME,
    arrival_time DATETIME,
    status ENUM('On Time', 'Delayed', 'Cancelled', 'Completed') DEFAULT 'On Time',
    FOREIGN KEY (train_id) REFERENCES trains(train_id),
    FOREIGN KEY (route_id) REFERENCES routes(route_id)
);

-- 5. Passengers Table
CREATE TABLE passengers (
    passenger_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    date_of_birth DATE
);

-- 6. Tickets Table
CREATE TABLE tickets (
    ticket_id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_id INT,
    schedule_id INT,
    seat_number VARCHAR(10),
    price DECIMAL(10,2),
    purchase_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    class ENUM('First', 'Second', 'Business', 'Economy'),
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id),
    FOREIGN KEY (schedule_id) REFERENCES schedule(schedule_id)
);

-- 7. Cargo Types Table
CREATE TABLE cargo_types (
    cargo_type_id INT PRIMARY KEY AUTO_INCREMENT,
    type_name VARCHAR(100) NOT NULL,
    description TEXT,
    hazardous BOOLEAN DEFAULT FALSE
);

-- 8. Cargo Shipments Table
CREATE TABLE cargo_shipments (
    shipment_id INT PRIMARY KEY AUTO_INCREMENT,
    schedule_id INT,
    cargo_type_id INT,
    weight_kg DECIMAL(10,2),
    sender_name VARCHAR(100),
    receiver_name VARCHAR(100),
    shipment_value DECIMAL(15,2),
    FOREIGN KEY (schedule_id) REFERENCES schedule(schedule_id),
    FOREIGN KEY (cargo_type_id) REFERENCES cargo_types(cargo_type_id)
);

-- 9. Employees Table
CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    position VARCHAR(100),
    hire_date DATE,
    salary DECIMAL(10,2),
    station_id INT,
    FOREIGN KEY (station_id) REFERENCES stations(station_id)
);

-- 10. Maintenance Table
CREATE TABLE maintenance (
    maintenance_id INT PRIMARY KEY AUTO_INCREMENT,
    train_id INT,
    maintenance_date DATE,
    maintenance_type VARCHAR(100),
    cost DECIMAL(10,2),
    description TEXT,
    FOREIGN KEY (train_id) REFERENCES trains(train_id)
);

-- 11. Route Stations (Many-to-Many Junction Table)
CREATE TABLE route_stations (
    route_station_id INT PRIMARY KEY AUTO_INCREMENT,
    route_id INT,
    station_id INT,
    stop_order INT,
    stop_duration_min INT,
    FOREIGN KEY (route_id) REFERENCES routes(route_id),
    FOREIGN KEY (station_id) REFERENCES stations(station_id)
);

-- 12. Train Crew (Many-to-Many Junction Table)
CREATE TABLE train_crew (
    crew_id INT PRIMARY KEY AUTO_INCREMENT,
    schedule_id INT,
    employee_id INT,
    role VARCHAR(100),
    FOREIGN KEY (schedule_id) REFERENCES schedule(schedule_id),
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);

-- 13. Train Maintenance History
CREATE TABLE train_maintenance_history (
    history_id INT PRIMARY KEY AUTO_INCREMENT,
    train_id INT,
    maintenance_date DATE,
    description TEXT,
    cost DECIMAL(10,2),
    FOREIGN KEY (train_id) REFERENCES trains(train_id)
);

-- 14. Passenger Feedback
CREATE TABLE passenger_feedback (
    feedback_id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_id INT,
    schedule_id INT,
    rating INT CHECK (rating BETWEEN 1 AND 5),
    comments TEXT,
    feedback_date DATE,
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id),
    FOREIGN KEY (schedule_id) REFERENCES schedule(schedule_id)
);

-- 15. Financial Transactions
CREATE TABLE financial_transactions (
    transaction_id INT PRIMARY KEY AUTO_INCREMENT,
    transaction_date DATE,
    amount DECIMAL(15,2),
    transaction_type ENUM('Ticket Sale', 'Cargo Shipment', 'Maintenance', 'Salary', 'Other'),
    description TEXT
);

-- Insert Sample Data
INSERT INTO stations (station_name, city, capacity, opening_date) VALUES
('Central Station', 'New York', 5000, '1900-01-01'),
('Grand Terminal', 'Chicago', 3000, '1925-05-15'),
('Union Station', 'Los Angeles', 4000, '1939-03-20'),
('Penn Station', 'New York', 3500, '1910-08-10'),
('South Station', 'Boston', 2500, '1898-12-05'),
('King Cross', 'London', 4500, '1852-01-01'),
('Gare du Nord', 'Paris', 3800, '1846-06-14'),
('Tokyo Station', 'Tokyo', 5200, '1914-12-20'),
('Shanghai Hongqiao', 'Shanghai', 4800, '2010-07-01'),
('Berlin Hauptbahnhof', 'Berlin', 3200, '2006-05-28');

INSERT INTO trains (train_number, train_name, capacity, train_type, manufacturer) VALUES
('T100', 'Express Northeast', 300, 'Passenger', 'Siemens'),
('T200', 'Freight Master', 0, 'Cargo', 'General Electric'),
('T300', 'Coastal Connector', 250, 'Passenger', 'Bombardier'),
('T400', 'Mixed Transport', 150, 'Mixed', 'Alstom'),
('T500', 'Metro Express', 400, 'Passenger', 'Kawasaki'),
('T600', 'Bullet Train', 350, 'Passenger', 'Hitachi'),
('T700', 'Heavy Freighter', 0, 'Cargo', 'CRRC'),
('T800', 'Trans-European', 280, 'Passenger', 'Talgo'),
('T900', 'Regional Commuter', 320, 'Passenger', 'Stadler'),
('T1000', 'Intercity Express', 380, 'Passenger', 'Siemens');

INSERT INTO routes (route_name, start_station_id, end_station_id, total_distance_km) VALUES
('Northeast Corridor', 1, 5, 500.75),
('Transcontinental', 2, 3, 3500.25),
('Metro Line', 1, 4, 15.50),
('Coastal Route', 3, 5, 2800.00),
('Freight Line', 2, 1, 1200.30),
('Euro Express', 6, 7, 492.80),
('Asia Connect', 8, 9, 1750.40),
('Capital Link', 10, 6, 1093.20),
('Regional Service', 4, 5, 350.75),
('International Line', 7, 10, 1055.60);

INSERT INTO route_stations (route_id, station_id, stop_order, stop_duration_min) VALUES
(1, 1, 1, 0),
(1, 4, 2, 5),
(1, 5, 3, 0),
(2, 2, 1, 0),
(2, 1, 2, 15),
(2, 3, 3, 0),
(3, 1, 1, 0),
(3, 4, 2, 0),
(4, 3, 1, 0),
(4, 5, 2, 0),
(5, 2, 1, 0),
(5, 1, 2, 0),
(6, 6, 1, 0),
(6, 7, 2, 0),
(7, 8, 1, 0),
(7, 9, 2, 0),
(8, 10, 1, 0),
(8, 6, 2, 0),
(9, 4, 1, 0),
(9, 5, 2, 0);

INSERT INTO schedule (train_id, route_id, departure_time, arrival_time, status) VALUES
(1, 1, '2023-10-01 08:00:00', '2023-10-01 12:30:00', 'Completed'),
(2, 5, '2023-10-01 10:30:00', '2023-10-01 18:45:00', 'Completed'),
(3, 4, '2023-10-01 09:15:00', '2023-10-02 10:20:00', 'Completed'),
(4, 3, '2023-10-01 07:30:00', '2023-10-01 08:00:00', 'Completed'),
(5, 1, '2023-10-01 14:00:00', '2023-10-01 18:30:00', 'Completed'),
(6, 6, '2023-10-01 06:45:00', '2023-10-01 11:30:00', 'Completed'),
(7, 5, '2023-10-01 20:00:00', '2023-10-02 04:00:00', 'Completed'),
(8, 8, '2023-10-01 12:00:00', '2023-10-01 19:30:00', 'Completed'),
(9, 9, '2023-10-01 16:30:00', '2023-10-01 19:45:00', 'Completed'),
(10, 7, '2023-10-01 13:15:00', '2023-10-01 18:45:00', 'Completed');

INSERT INTO passengers (first_name, last_name, email, phone, date_of_birth) VALUES
('John', 'Doe', 'john.doe@email.com', '123-456-7890', '1985-03-15'),
('Jane', 'Smith', 'jane.smith@email.com', '234-567-8901', '1990-07-22'),
('Robert', 'Johnson', 'robert.j@email.com', '345-678-9012', '1978-11-05'),
('Emily', 'Williams', 'emily.w@email.com', '456-789-0123', '1995-02-18'),
('Michael', 'Brown', 'michael.b@email.com', '567-890-1234', '1982-09-30'),
('Sarah', 'Davis', 'sarah.d@email.com', '678-901-2345', '1988-12-10'),
('David', 'Miller', 'david.m@email.com', '789-012-3456', '1975-06-25'),
('Jennifer', 'Wilson', 'jennifer.w@email.com', '890-123-4567', '1992-04-08'),
('Christopher', 'Taylor', 'chris.t@email.com', '901-234-5678', '1980-01-12'),
('Amanda', 'Anderson', 'amanda.a@email.com', '012-345-6789', '1998-08-20');

INSERT INTO tickets (passenger_id, schedule_id, seat_number, price, class) VALUES
(1, 1, 'A12', 85.50, 'First'),
(2, 1, 'B07', 65.00, 'Economy'),
(3, 2, 'C15', 120.00, 'Business'),
(4, 3, 'D22', 150.75, 'First'),
(5, 4, 'E09', 45.25, 'Economy'),
(6, 5, 'F18', 95.00, 'Business'),
(7, 6, 'G05', 110.50, 'First'),
(8, 7, 'H11', 75.25, 'Economy'),
(9, 8, 'I03', 130.00, 'Business'),
(10, 9, 'J20', 55.75, 'Economy');

INSERT INTO cargo_types (type_name, description, hazardous) VALUES
('Electronics', 'Consumer electronics and devices', FALSE),
('Food Products', 'Perishable and non-perishable food items', FALSE),
('Chemicals', 'Industrial and agricultural chemicals', TRUE),
('Automotive', 'Vehicle parts and accessories', FALSE),
('Construction Materials', 'Building supplies and raw materials', FALSE),
('Pharmaceuticals', 'Medicines and medical supplies', FALSE),
('Textiles', 'Fabrics and clothing items', FALSE),
('Furniture', 'Home and office furniture', FALSE),
('Machinery', 'Industrial equipment and machinery', FALSE),
('Agricultural Products', 'Crops and farming products', FALSE);

INSERT INTO cargo_shipments (schedule_id, cargo_type_id, weight_kg, sender_name, receiver_name, shipment_value) VALUES
(2, 3, 5000.75, 'ChemCo Inc', 'AgriSolutions Ltd', 25000.00),
(2, 5, 12000.50, 'BuildRite Materials', 'ConstructPlus Co', 18000.75),
(7, 9, 8500.25, 'MachineWorks Intl', 'IndustrialTech Corp', 42000.50),
(7, 1, 3200.00, 'ElectroGadgets', 'TechRetail Inc', 15000.00),
(10, 4, 9500.75, 'AutoParts Direct', 'CarMasters Ltd', 28000.25),
(10, 6, 1800.50, 'PharmaHealth', 'MediCare Distributors', 35000.75),
(3, 10, 15000.00, 'FarmFresh Produce', 'GlobalFoods Inc', 12000.00),
(3, 2, 8000.25, 'FoodDistributors Co', 'MarketChain Ltd', 9500.50),
(5, 7, 5200.75, 'TextileMakers', 'FashionRetail Group', 16000.25),
(5, 8, 6800.00, 'FurnitureWorld', 'HomeStyle Stores', 22000.00);

INSERT INTO employees (first_name, last_name, position, hire_date, salary, station_id) VALUES
('James', 'Wilson', 'Station Manager', '2010-05-15', 75000.00, 1),
('Mary', 'Thompson', 'Ticket Agent', '2015-02-20', 42000.00, 1),
('William', 'Harris', 'Conductor', '2012-08-10', 58000.00, 2),
('Patricia', 'Martin', 'Engineer', '2018-03-25', 65000.00, 2),
('Richard', 'White', 'Security Officer', '2016-11-05', 48000.00, 3),
('Linda', 'Clark', 'Maintenance Technician', '2014-07-12', 52000.00, 3),
('Charles', 'Lewis', 'Customer Service', '2019-01-30', 40000.00, 4),
('Barbara', 'Robinson', 'Station Manager', '2011-09-18', 78000.00, 4),
('Joseph', 'Walker', 'Baggage Handler', '2017-04-22', 38000.00, 5),
('Susan', 'Young', 'Ticket Agent', '2013-12-08', 43000.00, 5);

INSERT INTO maintenance (train_id, maintenance_date, maintenance_type, cost, description) VALUES
(1, '2023-09-15', 'Routine Inspection', 1200.50, 'Regular maintenance and safety check'),
(2, '2023-09-18', 'Engine Service', 3500.75, 'Engine overhaul and parts replacement'),
(3, '2023-09-20', 'Brake System', 2800.25, 'Brake system maintenance and calibration'),
(4, '2023-09-22', 'Interior Refurbishment', 4200.00, 'Seat replacement and interior cleaning'),
(5, '2023-09-25', 'Electrical Systems', 3100.50, 'Wiring check and electrical system update'),
(6, '2023-09-28', 'Wheel Replacement', 5300.75, 'Wheel replacement and alignment'),
(7, '2023-10-01', 'Body Work', 4800.25, 'Exterior painting and body repairs'),
(8, '2023-10-03', 'HVAC Service', 2200.00, 'Air conditioning system maintenance'),
(9, '2023-10-05', 'Software Update', 1500.50, 'Control systems software update'),
(10, '2023-10-08', 'Comprehensive Overhaul', 8500.75, 'Full train inspection and maintenance');

INSERT INTO train_crew (schedule_id, employee_id, role) VALUES
(1, 3, 'Conductor'),
(1, 4, 'Engineer'),
(2, 3, 'Conductor'),
(2, 4, 'Engineer'),
(3, 3, 'Conductor'),
(3, 4, 'Engineer'),
(4, 3, 'Conductor'),
(4, 4, 'Engineer'),
(5, 3, 'Conductor'),
(5, 4, 'Engineer');

INSERT INTO train_maintenance_history (train_id, maintenance_date, description, cost) VALUES
(1, '2023-03-15', 'Routine inspection', 1000.00),
(1, '2023-06-15', 'Brake system check', 1500.50),
(2, '2023-04-10', 'Engine service', 3200.75),
(2, '2023-07-20', 'Electrical systems update', 2800.25),
(3, '2023-05-05', 'Interior cleaning', 800.00),
(3, '2023-08-12', 'Wheel alignment', 2200.50),
(4, '2023-02-18', 'Software update', 1200.75),
(4, '2023-09-22', 'HVAC service', 1800.25),
(5, '2023-01-10', 'Body work', 3500.00),
(5, '2023-10-05', 'Comprehensive overhaul', 6000.50);

INSERT INTO passenger_feedback (passenger_id, schedule_id, rating, comments, feedback_date) VALUES
(1, 1, 5, 'Excellent service and comfortable journey', '2023-10-01'),
(2, 1, 4, 'Good experience, but slightly delayed', '2023-10-01'),
(3, 2, 3, 'Average service, room for improvement', '2023-10-01'),
(4, 3, 5, 'Outstanding comfort and punctuality', '2023-10-02'),
(5, 4, 4, 'Good value for money', '2023-10-01'),
(6, 5, 2, 'Delayed and crowded', '2023-10-01'),
(7, 6, 5, 'Perfect journey, will travel again', '2023-10-01'),
(8, 7, 4, 'Comfortable but food options limited', '2023-10-02'),
(9, 8, 3, 'Average experience', '2023-10-01'),
(10, 9, 5, 'Excellent staff and service', '2023-10-01');

INSERT INTO financial_transactions (transaction_date, amount, transaction_type, description) VALUES
('2023-10-01', 15050.00, 'Ticket Sale', 'Daily ticket sales'),
('2023-10-01', 185000.75, 'Cargo Shipment', 'Freight transportation revenue'),
('2023-10-01', 28500.50, 'Maintenance', 'Scheduled maintenance costs'),
('2023-10-01', 52000.00, 'Salary', 'Monthly staff salaries'),
('2023-10-01', 7500.25, 'Other', 'Miscellaneous expenses'),
('2023-10-02', 16800.75, 'Ticket Sale', 'Daily ticket sales'),
('2023-10-02', 192000.25, 'Cargo Shipment', 'Freight transportation revenue'),
('2023-10-02', 12000.00, 'Maintenance', 'Emergency repairs'),
('2023-10-02', 0.00, 'Salary', 'No salary payments today'),
('2023-10-02', 3200.50, 'Other', 'Office supplies and expenses');