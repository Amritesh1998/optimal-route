It follows two strategies:-
basic (greedy sequential approach)
optimal (Constraint-Based Exhaustive Search)

How to Run the Application

1. unzip it

2. Open project in IDE
File → Import → Existing Maven Project
Select the project directory.

3. Run the application

Run:
RouteApplication.java

or using Maven:

mvn spring-boot:run

4. Application URL
http://localhost:8080
Testing the API

Use Postman or curl.

Example:
POST http://localhost:8080/api/routes/optimize

Request Body
{
  "startLocation": {
    "name": "Aman",
    "latitude": 12.9352,
    "longitude": 77.6245
  },
  "orders": [
    {
      "id": "1",
      "preparationTimeMinutes": 10,
      "restaurant": {
        "name": "R1",
        "latitude": 12.930,
        "longitude": 77.620
      },
      "consumer": {
        "name": "C1",
        "latitude": 12.940,
        "longitude": 77.630
      }
    }
  ],
  "strategy": "basic"
}