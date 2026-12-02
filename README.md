# Home Support – Smart Complaint Management Platform

A centralized complaint management platform designed to simplify how service requests are submitted, monitored, and managed across residential societies, educational campuses, corporate offices, business parks, and other managed environments.

Home Support aims to replace scattered and manual complaint-handling processes with a structured digital platform connecting customers, employees, and service management teams.

The platform currently supports customer and employee workflows, with a long-term vision of introducing AI-powered complaint analysis, intelligent prioritization, and technician assistance.

## Screenshots

### Role Selection
![Role Selection](docs/Screenshots/role-selection.jpeg)

### Customer Dashboard
![Customer Dashboard](docs/Screenshots/customer-dashboard.jpeg)

### Employee Dashboard
![Employee Dashboard](docs/Screenshots/employee-dashboard.jpeg)

### Service Request Form
![Request Form](docs/Screenshots/request-form.jpeg)

### Booking Confirmation
![Booking Confirmation](docs/Screenshots/booking-confirmation.jpeg)

## Key Features

### Customer Module

- **Customer Registration:** New customers can create their accounts.
- **Secure Authentication:** JWT-based login.
- **Service Requests:** Submit complaints by selecting a service category and describing the problem.
- **Request Scheduling:** Select a preferred date and available time slot.
- **Location Details:** Provide building and room/flat number manually.
- **Request Tracking:** View submitted requests, details, and current status.
- **Request Cancellation:** Cancel submitted requests.
- **Rebooking:** Book again using a previously completed request.

### Employee Module

- **Separate Employee Login:** Dedicated employee authentication flow.
- **Request Monitoring:** View customer-submitted service requests.
- **Dashboard Statistics:** Access request-related statistics.
- **Staff Management:** Add new employees.
- **Controlled Account Creation:** Employee accounts are created through the existing employee workflow rather than public registration.

## Application Workflow

### Customer Workflow

1. Register or log in.
2. Access the customer dashboard.
3. Select a service category.
4. Enter the problem description and building/room details.
5. Choose a preferred date and time slot.
6. Submit the service request.
7. View, track, or cancel submitted requests.
8. Rebook completed requests when needed.

### Employee Workflow

1. Log in using employee credentials.
2. Access the employee dashboard.
3. View customer-submitted requests.
4. Monitor dashboard statistics.
5. Add employees when required.

## Technology Stack

| Category | Technology |
|---|---|
| Programming Language | Kotlin |
| UI Framework | Jetpack Compose |
| Architecture | MVVM |
| Dependency Injection | Hilt |
| API Communication | Retrofit |
| Authentication | JWT |
| Local Data Storage | Preferences DataStore |
| Navigation | Navigation Compose |
| Image Loading | Coil |
| Asynchronous Operations | Kotlin Coroutines |
| Backend | Spring Boot |
| Database | PostgreSQL |

## Architecture

The Android application follows the Model-View-ViewModel (MVVM) architectural pattern.

The application separates UI components, business logic, data handling, and network communication to improve maintainability and code organization.

Main architectural components:

- **UI Layer:** Jetpack Compose screens and reusable UI components.
- **ViewModel Layer:** Handles UI state and application logic.
- **Repository Layer:** Coordinates data operations and API communication.
- **Network Layer:** Retrofit-based API integration and authentication interceptor.
- **Dependency Injection:** Hilt manages application dependencies.
- **Local Storage:** DataStore stores authentication-related information, including JWT tokens.

## Project Structure

```text
app/src/main/java/com/example/homesupport/
│
├── Components/       # Reusable Compose UI components
├── data/local/       # DataStore implementation
├── di/               # Dependency injection modules
├── dto/              # Customer API data models
├── EMPLOYEE/         # Employee module
│   ├── components/
│   ├── dto/
│   ├── network/
│   ├── repository/
│   ├── screens/
│   └── viewmodel/
├── location/         # Location-related components
├── nav/              # Navigation graph
├── network/          # Retrofit and authentication interceptor
├── permission/       # Permission handling
├── repository/       # Customer repositories
├── screens/          # Customer application screens
├── ui/theme/         # Application theme and typography
└── viewmodel/        # Customer ViewModels
```

## Backend Integration

Home Support uses a separate Spring Boot backend for authentication, request management, employee operations, and database interactions.

- **Backend Repository:** [Home Support – Spring Boot Backend](https://github.com/JainSatyam08/Home-Support-App-Backend)
- **Hosted Backend:** [Home Support API](https://home-support-app-backend.onrender.com)

The Android application communicates with the backend through REST APIs using Retrofit.

## Future Enhancements

The long-term vision is to evolve Home Support into an AI-powered complaint and facility management ecosystem.

### 1. AI-Powered Customer Assistant

- Introduce an AI chatbot to help customers describe their problems and raise service requests.
- Automatically analyse complaint descriptions and suggest appropriate service categories.
- Recommend complaint priority based on urgency, problem type, and impact.
- Guide users through request submission and provide relevant assistance.

### 2. Intelligent Complaint Processing for Management

- Automatically analyse incoming complaints before they reach the management team.
- Identify incomplete, unclear, or duplicate requests.
- Group similar complaints and generate concise summaries for management.
- Recommend priority levels based on complaint patterns, urgency, and potential impact.
- Assist management with complaint review and request-processing decisions.

### 3. AI-Assisted Database Management

- Provide natural-language assistance for database-related operations.
- Help management understand and retrieve complaint information.
- Assist with record updates, corrections, and deletion workflows.
- Support safe, permission-controlled database operations with appropriate validation and confirmation.

### 4. AI Technician Assistant

- Build a technician-focused assistant that can recommend relevant tools and spare parts based on the reported issue.
- Suggest possible causes and troubleshooting steps.
- Help technicians prepare for service visits.
- Provide useful information about equipment, components, and repair requirements.

### 5. Platform Improvements

- GPS-based address identification.
- Photo and video attachments for service requests.
- Employee-side complaint status management.
- Staff deletion and improved staff management.
- Enhanced complaint monitoring and reporting.

## Project Vision

Home Support aims to become a reusable and extensible platform for organizations that manage multiple users, service departments, technicians, and operational facilities.

Potential application environments include:

- Residential societies and apartments.
- Educational institutions and campuses.
- Corporate offices.
- IT parks and business parks.
- Large organizations and managed facilities.

By combining centralized complaint management with future AI capabilities, the platform aims to make service coordination more organized, intelligent, and efficient.

## License

A formal open-source license can be added separately if the project is intended for public reuse.
