# Smart Clinic Management System
# Database Schema Design

## 1. Doctor Table
- doctor_id (Primary Key)
- doctor_name
- specialization
- email
- phone

## 2. Patient Table
- patient_id (Primary Key)
- patient_name
- age
- gender
- phone

## 3. Admin Table
- admin_id (Primary Key)
- username
- password

## 4. Appointment Table
- appointment_id (Primary Key)
- doctor_id (Foreign Key)
- patient_id (Foreign Key)
- appointment_date
- status
