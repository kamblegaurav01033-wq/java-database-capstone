# Smart Clinic Management System - Database Schema Design

Database: smart_clinic
DBMS: MySQL

## 1. Admin Table

| Field | Data Type | Constraints | Description |
|-------|-----------|-------------|-------------|
| admin_id | INT | PRIMARY KEY, AUTO_INCREMENT | Unique Admin ID |
| name | VARCHAR(100) | NOT NULL | Admin Name |
| email | VARCHAR(100) | NOT NULL, UNIQUE | Admin Email for Login |
| password | VARCHAR(255) | NOT NULL | Encrypted Password |
| phone | VARCHAR(15) | NOT NULL | Admin Phone Number |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Account Created Date |

## 2. Doctor Table

| Field | Data Type | Constraints | Description |
|-------|-----------|-------------|-------------|
| doctor_id | INT | PRIMARY KEY, AUTO_INCREMENT | Unique Doctor ID |
| name | VARCHAR(100) | NOT NULL | Doctor Name |
| specialization | VARCHAR(100) | NOT NULL | e.g. Cardiologist, Dermatologist |
| email | VARCHAR(100) | NOT NULL, UNIQUE | Doctor Email for Login |
| password | VARCHAR(255) | NOT NULL | Encrypted Password |
| phone | VARCHAR(15) | NOT NULL | Doctor Phone Number |
| available_time | VARCHAR(50) | NOT NULL | e.g. 10:00 AM - 12:00 PM |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record Created Date |

## 3. Patient Table

| Field | Data Type | Constraints | Description |
|-------|-----------|-------------|-------------|
| patient_id | INT | PRIMARY KEY, AUTO_INCREMENT | Unique Patient ID |
| name | VARCHAR(100) | NOT NULL | Patient Name |
| age | INT | NOT NULL | Patient Age |
| gender | VARCHAR(10) | NOT NULL | Male / Female / Other |
| phone | VARCHAR(15) | NOT NULL | Patient Phone Number |
| email | VARCHAR(100) | NOT NULL, UNIQUE | Patient Email for Login |
| password | VARCHAR(255) | NOT NULL | Encrypted Password |
| address | VARCHAR(255) | NULL | Patient Address |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record Created Date |

## 4. Appointment Table

| Field | Data Type | Constraints | Description |
|-------|-----------|-------------|-------------|
| appointment_id | INT | PRIMARY KEY, AUTO_INCREMENT | Unique Appointment ID |
| patient_id | INT | NOT NULL, FOREIGN KEY REFERENCES Patient(patient_id) | Who booked |
| doctor_id | INT | NOT NULL, FOREIGN KEY REFERENCES Doctor(doctor_id) | With which doctor |
| appointment_date | DATE | NOT NULL | Date of Appointment |
| appointment_time | TIME | NOT NULL | Time of Appointment |
| reason | VARCHAR(255) | NULL | Reason for visit |
| status | VARCHAR(20) | NOT NULL DEFAULT 'Pending' | Pending / Confirmed / Completed / Cancelled |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Booking Date |

## Relationships

1. One Patient can have Many Appointments - One-to-Many
   Patient (patient_id) -> Appointment (patient_id)

2. One Doctor can have Many Appointments - One-to-Many
   Doctor (doctor_id) -> Appointment (doctor_id)

3. One Admin manages Many Doctors - One-to-Many
   Admin manages Doctor records

## SQL - CREATE TABLES

```sql
CREATE DATABASE smart_clinic;
USE smart_clinic;

CREATE TABLE Admin (
  admin_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  phone VARCHAR(15) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Doctor (
  doctor_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  specialization VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  phone VARCHAR(15) NOT NULL,
  available_time VARCHAR(50) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Patient (
  patient_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  age INT NOT NULL,
  gender VARCHAR(10) NOT NULL,
  phone VARCHAR(15) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  address VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Appointment (
  appointment_id INT PRIMARY KEY AUTO_INCREMENT,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  appointment_date DATE NOT NULL,
  appointment_time TIME NOT NULL,
  reason VARCHAR(255),
  status VARCHAR(20) NOT NULL DEFAULT 'Pending',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (patient_id) REFERENCES Patient(patient_id),
  FOREIGN KEY (doctor_id) REFERENCES Doctor(doctor_id)
);
