# Uber/Rapido-like Backend (Spring Boot + JWT)

## Run
1. Create DB:
   ```sql
   CREATE DATABASE rapido_db;
   ```
2. Update `src/main/resources/application.yml` with your DB creds.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Swagger UI: http://localhost:8080/swagger-ui/index.html

## API Flow
- POST /api/auth/register
- POST /api/auth/login
- PUT /api/drivers/{driverId}/location  (ROLE_DRIVER)
- POST /api/rides/book                 (ROLE_CUSTOMER)
- POST /api/rides/{rideId}/accept      (ROLE_DRIVER)
- POST /api/rides/{rideId}/start       (ROLE_DRIVER)
- POST /api/rides/{rideId}/complete    (ROLE_DRIVER)
- POST /api/rides/{rideId}/cancel      (ROLE_CUSTOMER)
