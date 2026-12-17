# Smart Clinic Management System - User Stories

## ADMIN

### 1. Admin Login
**As an** Admin,
**I want to** login to Admin Portal with email and password,
**So that** I can securely manage the clinic.

**Acceptance Criteria:**
- Admin can login with valid email and password
- Invalid credentials show error message "Invalid email or password"
- After login, Admin Dashboard is displayed
- Session expires after 30 minutes of inactivity

**Priority:** High
**Story Points:** 3

### 2. Admin Adds Doctor
**As an** Admin,
**I want to** add a new Doctor with name, specialization, email, phone,
**So that** patients can book appointments with that doctor.

**Acceptance Criteria:**
- All fields are required and validated
- Duplicate email is not allowed
- New doctor appears in Doctors list immediately
- Success message "Doctor added successfully" is shown

**Priority:** High
**Story Points:** 5

### 3. Admin Views Reports
**As an** Admin,
**I want to** view daily, monthly and yearly patient reports,
**So that** I can track clinic performance.

**Acceptance Criteria:**
- Report shows total appointments, total patients per doctor
- Admin can filter by date, month and year
- Report data is correct as per database
- Report can be viewed for any doctor

**Priority:** Medium
**Story Points:** 5

## DOCTOR

### 1. Doctor Login
**As a** Doctor,
**I want to** login to Doctor Portal,
**So that** I can view my appointments.

**Acceptance Criteria:**
- Doctor can login with valid credentials
- Invalid login shows error message
- After login, My Appointments page is shown

**Priority:** High
**Story Points:** 3

### 2. Doctor Views Appointments
**As a** Doctor,
**I want to** view list of my patient appointments,
**So that** I can prepare for consultations.

**Acceptance Criteria:**
- List shows patient name, date, time, reason
- Doctor sees only his own appointments
- Appointments are sorted by date and time
- Doctor can filter by date

**Priority:** High
**Story Points:** 5

### 3. Doctor Updates Appointment Status
**As a** Doctor,
**I want to** update appointment status to Completed / Cancelled,
**So that** patient and admin know the current status.

**Acceptance Criteria:**
- Status can be changed from Pending to Completed/Cancelled
- Updated status is saved in database
- Updated status is visible to Patient and Admin

**Priority:** Medium
**Story Points:** 3

## PATIENT

### 1. Patient Registration & Login
**As a** Patient,
**I want to** register and login to Patient Portal,
**So that** I can book appointments.

**Acceptance Criteria:**
- Patient can register with name, phone, email, password
- Duplicate email is not allowed
- Patient can login with registered email and password
- Invalid login shows error message

**Priority:** High
**Story Points:** 5

### 2. Patient Searches Doctor
**As a** Patient,
**I want to** search doctor by name, specialization and available time,
**So that** I can find the right doctor.

**Acceptance Criteria:**
- Patient can search by name
- Patient can filter by specialization and time
- Search results show doctor name, specialization, available time
- If no doctor found, "No doctors found" message is shown

**Priority:** High
**Story Points:** 5

### 3. Patient Books Appointment
**As a** Patient,
**I want to** book an appointment with a doctor,
**So that** I can consult the doctor.

**Acceptance Criteria:**
- Patient can select doctor, date and time
- Already booked slot is not available
- After booking, confirmation message is shown
- Appointment appears in Doctor's appointment list

**Priority:** High
**Story Points:** 8
