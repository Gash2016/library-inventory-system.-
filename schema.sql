CREATE DATABASE IF NOT EXISTS molsa_library_inventory;
USE molsa_library_inventory;

-- 1. Library Books & Publications
CREATE TABLE books (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    isbn VARCHAR(20) UNIQUE NOT NULL,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(150) NOT NULL,
    category VARCHAR(100) NOT NULL,
    total_copies INT NOT NULL CHECK (total_copies >= 0),
    available_copies INT NOT NULL CHECK (available_copies >= 0),
    shelf_location VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Ministry Office Inventory Items
CREATE TABLE inventory_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    asset_tag VARCHAR(50) UNIQUE NOT NULL,
    item_name VARCHAR(150) NOT NULL,
    department VARCHAR(100) NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    condition_status ENUM('NEW', 'GOOD', 'NEEDS_REPAIR', 'RETIRED') DEFAULT 'GOOD',
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 3. Staff / Borrowers
CREATE TABLE members (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    employee_code VARCHAR(30) UNIQUE NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    department VARCHAR(100) NOT NULL,
    email VARCHAR(120) UNIQUE,
    active_status BOOLEAN DEFAULT TRUE
);

-- 4. Borrowing & Transaction Log
CREATE TABLE loans (
    loan_id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE NULL,
    status ENUM('BORROWED', 'RETURNED', 'OVERDUE') DEFAULT 'BORROWED',
    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (member_id) REFERENCES members(member_id)
);

-- Sample Seed Data
INSERT INTO books (isbn, title, author, category, total_copies, available_copies, shelf_location) VALUES
('978-0134685991', 'Effective Java', 'Joshua Bloch', 'Computer Science', 5, 5, 'A-12'),
('978-0321563842', 'The C++ Programming Language', 'Bjarne Stroustrup', 'Computer Science', 4, 4, 'A-14'),
('978-9994400010', 'Ethiopian Labor Law Guide', 'MoLSA Publications', 'Law & Policy', 10, 10, 'L-01');

INSERT INTO inventory_items (asset_tag, item_name, department, quantity, condition_status) VALUES
('MOLSA-IT-001', 'Desktop Computer (Core i7)', 'IT Directorate', 15, 'GOOD'),
('MOLSA-IT-002', 'Network Laser Printer', 'HR & Administration', 4, 'NEEDS_REPAIR'),
('MOLSA-FUR-010', 'Ergonomic Office Chair', 'Social Affairs Desk', 25, 'NEW');

INSERT INTO members (employee_code, full_name, department, email) VALUES
('EMP-101', 'Gashaw Koricha', 'IT Directorate', 'gashaw.koricha@molsa.gov.et'),
('EMP-102', 'Almaz Kebede', 'Labor Relations', 'almaz.kebede@molsa.gov.et');
