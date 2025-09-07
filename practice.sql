USE railway_system;

-- 10 LEFT JOINS
-- 1. All stations with their routes (including stations without routes)
SELECT s.station_name, r.route_name
FROM stations s
LEFT JOIN routes r ON s.station_id = r.start_station_id;

-- 2. All trains with their maintenance history
SELECT t.train_number, m.maintenance_date, m.cost
FROM trains t
LEFT JOIN maintenance m ON t.train_id = m.train_id;

-- 3. All passengers with their tickets
SELECT p.first_name, p.last_name, t.ticket_id
FROM passengers p
LEFT JOIN tickets t ON p.passenger_id = t.passenger_id;

-- 4. All employees with their assigned stations
SELECT e.first_name, e.position, s.station_name
FROM employees e
LEFT JOIN stations s ON e.station_id = s.station_id;

-- 5. All routes with their intermediate stations
SELECT r.route_name, rs.stop_order, s.station_name
FROM routes r
LEFT JOIN route_stations rs ON r.route_id = rs.route_id
LEFT JOIN stations s ON rs.station_id = s.station_id;

-- 6. All schedule entries with train information
SELECT sch.departure_time, t.train_number, t.train_name
FROM schedule sch
LEFT JOIN trains t ON sch.train_id = t.train_id;

-- 7. All cargo types with their shipments
SELECT ct.type_name, COUNT(cs.shipment_id) as shipment_count
FROM cargo_types ct
LEFT JOIN cargo_shipments cs ON ct.cargo_type_id = cs.cargo_type_id
GROUP BY ct.type_name;

-- 8. All maintenance records with train details
SELECT m.maintenance_date, t.train_number, m.cost
FROM maintenance m
LEFT JOIN trains t ON m.train_id = t.train_id;

-- 9. All stations with employee count
SELECT s.station_name, COUNT(e.employee_id) as employee_count
FROM stations s
LEFT JOIN employees e ON s.station_id = e.station_id
GROUP BY s.station_name;

-- 10. All passengers with feedback
SELECT p.first_name, p.last_name, f.rating, f.comments
FROM passengers p
LEFT JOIN passenger_feedback f ON p.passenger_id = f.passenger_id;

-- 10 RIGHT JOINS
-- 1. Routes that have schedule entries
SELECT r.route_name, COUNT(s.schedule_id) as schedule_count
FROM schedule s
RIGHT JOIN routes r ON s.route_id = r.route_id
GROUP BY r.route_name;

-- 2. Cargo types that have shipments
SELECT ct.type_name, SUM(cs.weight_kg) as total_weight
FROM cargo_shipments cs
RIGHT JOIN cargo_types ct ON cs.cargo_type_id = ct.cargo_type_id
GROUP BY ct.type_name;

-- 3. Employees assigned to train crew
SELECT e.first_name, e.last_name, tc.role
FROM train_crew tc
RIGHT JOIN employees e ON tc.employee_id = e.employee_id;

-- 4. Maintenance records for all trains
SELECT t.train_number, m.maintenance_date
FROM maintenance m
RIGHT JOIN trains t ON m.train_id = t.train_id;

-- 5. Stations that are part of routes
SELECT s.station_name, rs.stop_order
FROM route_stations rs
RIGHT JOIN stations s ON rs.station_id = s.station_id;

-- 6. Tickets with passenger information (including unused passenger slots)
SELECT p.first_name, t.ticket_id, t.price
FROM tickets t
RIGHT JOIN passengers p ON t.passenger_id = p.passenger_id;

-- 7. Schedule with cargo shipments
SELECT sch.departure_time, cs.weight_kg, ct.type_name
FROM cargo_shipments cs
RIGHT JOIN schedule sch ON cs.schedule_id = sch.schedule_id
LEFT JOIN cargo_types ct ON cs.cargo_type_id = ct.cargo_type_id;

-- 8. Routes with their start stations
SELECT s.station_name, r.route_name
FROM stations s
RIGHT JOIN routes r ON s.station_id = r.start_station_id;

-- 9. Employees with their salaries and positions
SELECT e.position, AVG(e.salary) as avg_salary
FROM employees e
RIGHT JOIN (SELECT DISTINCT position FROM employees) pos ON e.position = pos.position
GROUP BY e.position;

-- 10. Feedback with passenger details
SELECT p.first_name, f.rating, f.comments
FROM passenger_feedback f
RIGHT JOIN passengers p ON f.passenger_id = p.passenger_id;

-- 10 INNER JOINS
-- 1. Active schedule with train details
SELECT t.train_number, sch.departure_time, sch.arrival_time
FROM schedule sch
INNER JOIN trains t ON sch.train_id = t.train_id;

-- 2. Tickets with passenger and schedule info
SELECT p.first_name, p.last_name, t.seat_number, sch.departure_time
FROM tickets t
INNER JOIN passengers p ON t.passenger_id = p.passenger_id
INNER JOIN schedule sch ON t.schedule_id = sch.schedule_id;

-- 3. Cargo shipments with type and schedule
SELECT ct.type_name, cs.weight_kg, sch.departure_time
FROM cargo_shipments cs
INNER JOIN cargo_types ct ON cs.cargo_type_id = ct.cargo_type_id
INNER JOIN schedule sch ON cs.schedule_id = sch.schedule_id;

-- 4. Employees at each station
SELECT s.station_name, e.first_name, e.position
FROM employees e
INNER JOIN stations s ON e.station_id = s.station_id;

-- 5. Route details with stations
SELECT r.route_name, s.station_name, rs.stop_order
FROM routes r
INNER JOIN route_stations rs ON r.route_id = rs.route_id
INNER JOIN stations s ON rs.station_id = s.station_id;

-- 6. Train crew assignments
SELECT t.train_number, e.first_name, tc.role, sch.departure_time
FROM train_crew tc
INNER JOIN employees e ON tc.employee_id = e.employee_id
INNER JOIN schedule sch ON tc.schedule_id = sch.schedule_id
INNER JOIN trains t ON sch.train_id = t.train_id;

-- 7. Maintenance costs by train
SELECT t.train_number, SUM(m.cost) as total_maintenance_cost
FROM maintenance m
INNER JOIN trains t ON m.train_id = t.train_id
GROUP BY t.train_number;

-- 8. Passenger feedback with details
SELECT p.first_name, f.rating, f.comments, t.train_number
FROM passenger_feedback f
INNER JOIN passengers p ON f.passenger_id = p.passenger_id
INNER JOIN schedule sch ON f.schedule_id = sch.schedule_id
INNER JOIN trains t ON sch.train_id = t.train_id;

-- 9. Financial transactions by type
SELECT transaction_type, SUM(amount) as total_amount
FROM financial_transactions
GROUP BY transaction_type;

-- 10. Station capacity utilization
SELECT s.station_name, COUNT(DISTINCT sch.schedule_id) as daily_departures
FROM stations s
INNER JOIN routes r ON s.station_id = r.start_station_id
INNER JOIN schedule sch ON r.route_id = sch.route_id
GROUP BY s.station_name;

-- 10 OUTER JOINS (MySQL uses LEFT/RIGHT JOIN combination for FULL OUTER)
-- 1. All stations and all routes (combination)
SELECT s.station_name, r.route_name
FROM stations s
LEFT JOIN routes r ON s.station_id = r.start_station_id
UNION
SELECT s.station_name, r.route_name
FROM stations s
RIGHT JOIN routes r ON s.station_id = r.start_station_id;

-- 2. All employees and all crew assignments
SELECT e.first_name, tc.role
FROM employees e
LEFT JOIN train_crew tc ON e.employee_id = tc.employee_id
UNION
SELECT e.first_name, tc.role
FROM employees e
RIGHT JOIN train_crew tc ON e.employee_id = tc.employee_id;

-- 3. All passengers and all tickets
SELECT p.first_name, t.ticket_id
FROM passengers p
LEFT JOIN tickets t ON p.passenger_id = t.passenger_id
UNION
SELECT p.first_name, t.ticket_id
FROM passengers p
RIGHT JOIN tickets t ON p.passenger_id = t.passenger_id;

-- 4. All trains and all maintenance records
SELECT t.train_number, m.maintenance_date
FROM trains t
LEFT JOIN maintenance m ON t.train_id = m.train_id
UNION
SELECT t.train_number, m.maintenance_date
FROM trains t
RIGHT JOIN maintenance m ON t.train_id = m.train_id;

-- 5. All cargo types and all shipments
SELECT ct.type_name, cs.shipment_id
FROM cargo_types ct
LEFT JOIN cargo_shipments cs ON ct.cargo_type_id = cs.cargo_type_id
UNION
SELECT ct.type_name, cs.shipment_id
FROM cargo_types ct
RIGHT JOIN cargo_shipments cs ON ct.cargo_type_id = cs.cargo_type_id;

-- 6. All schedule and all cargo shipments
SELECT sch.schedule_id, cs.shipment_id
FROM schedule sch
LEFT JOIN cargo_shipments cs ON sch.schedule_id = cs.schedule_id
UNION
SELECT sch.schedule_id, cs.shipment_id
FROM schedule sch
RIGHT JOIN cargo_shipments cs ON sch.schedule_id = cs.schedule_id;

-- 7. All routes and all route stations
SELECT r.route_name, rs.route_station_id
FROM routes r
LEFT JOIN route_stations rs ON r.route_id = rs.route_id
UNION
SELECT r.route_name, rs.route_station_id
FROM routes r
RIGHT JOIN route_stations rs ON r.route_id = rs.route_id;

-- 8. All stations and all employees
SELECT s.station_name, e.employee_id
FROM stations s
LEFT JOIN employees e ON s.station_id = e.station_id
UNION
SELECT s.station_name, e.employee_id
FROM stations s
RIGHT JOIN employees e ON s.station_id = e.station_id;

-- 9. All trains and all schedule entries
SELECT t.train_number, sch.schedule_id
FROM trains t
LEFT JOIN schedule sch ON t.train_id = sch.train_id
UNION
SELECT t.train_number, sch.schedule_id
FROM trains t
RIGHT JOIN schedule sch ON t.train_id = sch.train_id;

-- 10. All passengers and all feedback
SELECT p.first_name, f.feedback_id
FROM passengers p
LEFT JOIN passenger_feedback f ON p.passenger_id = f.passenger_id
UNION
SELECT p.first_name, f.feedback_id
FROM passengers p
RIGHT JOIN passenger_feedback f ON p.passenger_id = f.passenger_id;

-- 1 BIG QUERY joining whole database
SELECT 
    t.train_number,
    t.train_name,
    r.route_name,
    s.station_name as start_station,
    es.station_name as end_station,
    sch.departure_time,
    sch.arrival_time,
    p.first_name,
    p.last_name,
    tk.seat_number,
    tk.price,
    ct.type_name as cargo_type,
    cs.weight_kg,
    e.first_name as crew_first_name,
    e.last_name as crew_last_name,
    tc.role,
    m.maintenance_date,
    m.cost as maintenance_cost,
    f.rating as feedback_rating
FROM schedule sch
LEFT JOIN trains t ON sch.train_id = t.train_id
LEFT JOIN routes r ON sch.route_id = r.route_id
LEFT JOIN stations s ON r.start_station_id = s.station_id
LEFT JOIN stations es ON r.end_station_id = es.station_id
LEFT JOIN tickets tk ON sch.schedule_id = tk.schedule_id
LEFT JOIN passengers p ON tk.passenger_id = p.passenger_id
LEFT JOIN cargo_shipments cs ON sch.schedule_id = cs.schedule_id
LEFT JOIN cargo_types ct ON cs.cargo_type_id = ct.cargo_type_id
LEFT JOIN train_crew tc ON sch.schedule_id = tc.schedule_id
LEFT JOIN employees e ON tc.employee_id = e.employee_id
LEFT JOIN maintenance m ON t.train_id = m.train_id
LEFT JOIN passenger_feedback f ON sch.schedule_id = f.schedule_id AND p.passenger_id = f.passenger_id
ORDER BY sch.departure_time;

-- 3 GROUP BY queries
-- 1. Total revenue by train type
SELECT t.train_type, SUM(tk.price) as total_revenue
FROM tickets tk
INNER JOIN schedule sch ON tk.schedule_id = sch.schedule_id
INNER JOIN trains t ON sch.train_id = t.train_id
GROUP BY t.train_type;

-- 2. Average maintenance cost by train manufacturer
SELECT manufacturer, AVG(cost) as avg_maintenance_cost
FROM maintenance m
INNER JOIN trains t ON m.train_id = t.train_id
GROUP BY manufacturer;

-- 3. Number of employees by position and station
SELECT s.station_name, e.position, COUNT(*) as employee_count
FROM employees e
INNER JOIN stations s ON e.station_id = s.station_id
GROUP BY s.station_name, e.position;

-- 3 HAVING queries
-- 1. Stations with more than 2 employees
SELECT s.station_name, COUNT(e.employee_id) as employee_count
FROM stations s
LEFT JOIN employees e ON s.station_id = e.station_id
GROUP BY s.station_name
HAVING employee_count > 2;

-- 2. Trains with average maintenance cost over $3000
SELECT t.train_number, AVG(m.cost) as avg_maintenance_cost
FROM trains t
INNER JOIN maintenance m ON t.train_id = m.train_id
GROUP BY t.train_number
HAVING avg_maintenance_cost > 3000;

-- 3. Routes with average distance over 1000km
SELECT route_name, AVG(total_distance_km) as avg_distance
FROM routes
GROUP BY route_name
HAVING avg_distance > 1000;

-- 10 queries with aggregate functions
-- 1. MAX ticket price by class
SELECT class, MAX(price) as max_price
FROM tickets
GROUP BY class;

-- 2. MIN employee salary by position
SELECT position, MIN(salary) as min_salary
FROM employees
GROUP BY position;

-- 3. AVG passenger age
SELECT AVG(YEAR(CURDATE()) - YEAR(date_of_birth)) as avg_age
FROM passengers;

-- 4. SUM of cargo weight by type
SELECT ct.type_name, SUM(cs.weight_kg) as total_weight
FROM cargo_shipments cs
INNER JOIN cargo_types ct ON cs.cargo_type_id = ct.cargo_type_id
GROUP BY ct.type_name;

-- 5. COUNT of maintenance records by train
SELECT t.train_number, COUNT(m.maintenance_id) as maintenance_count
FROM trains t
LEFT JOIN maintenance m ON t.train_id = m.train_id
GROUP BY t.train_number;

-- 6. MAX station capacity
SELECT MAX(capacity) as max_capacity
FROM stations;

-- 7. AVG feedback rating by train
SELECT t.train_number, AVG(f.rating) as avg_rating
FROM passenger_feedback f
INNER JOIN schedule sch ON f.schedule_id = sch.schedule_id
INNER JOIN trains t ON sch.train_id = t.train_id
GROUP BY t.train_number;

-- 8. SUM of financial transactions by type
SELECT transaction_type, SUM(amount) as total_amount
FROM financial_transactions
GROUP BY transaction_type;

-- 9. MIN distance between stations in routes
SELECT MIN(total_distance_km) as min_distance
FROM routes;

-- 10. COUNT of passengers per schedule
SELECT sch.schedule_id, COUNT(tk.passenger_id) as passenger_count
FROM schedule sch
LEFT JOIN tickets tk ON sch.schedule_id = tk.schedule_id
GROUP BY sch.schedule_id;