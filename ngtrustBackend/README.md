# NG Trust Backend

## Project Overview
EventCraft Management System is a web application for event decoration companies to manage packages and client bookings.
NG Trust Backend is a Spring Boot REST API for managing clients, bookings, products, departments, employees, locations, returns, missing items, and stock reports.  
It demonstrates practical database modeling with one-to-one, one-to-many, and many-to-many relationships for a real business workflow.

## Technologies Used
- Java 21
- Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA (Hibernate)
- Maven
- POSTGRESQL 
- JSON over HTTP

## What This Project Helps With
This backend helps event decoration companies centralize package management, client bookings, and inventory tracking.  
It improves data consistency by enforcing entity relationships and validation logic in one backend service.  
It also provides searchable, sortable, and paginated endpoints for easier reporting and decision making.

## API Domain Covered
- Client registration and login
- Booking and booking items
- Product management
- Department and employee management
- Location and address management
- Returns and missing items
- Stock reports and comparison endpoints

## Screenshots And Explanations

### 1. ERD
![ERD](<pics/ngtrust_erd.png>)
This ERD shows the full database design used by the backend.  
It explains how entities are connected, including one-to-many and many-to-many flows.  
It is the blueprint used to implement JPA mappings.

### 2. Register Client
![Register Client](<pics/registerClient.png>)
This image shows successful client registration through the API.  
It confirms required client fields are accepted and persisted correctly.  
It is the entry point for creating client data used by booking and reporting features.

### 3. Booking (One-to-Many)
![Booking One To Many](<pics/booking(onetomany).png>)
This screenshot demonstrates the one-to-many relationship around booking data.  
One booking can contain multiple booking item records.  
This supports real-world scenarios where a single booking includes multiple products.

### 4. Booking Many-to-Many (Image 1)
![Booking Many To Many 1](<pics/addingProduct1toBookin(many to many).png>)
This screenshot shows adding the first product to a booking using the join flow.  
It demonstrates the many-to-many concept between bookings and products.  
The join table keeps the relationship and extra attributes like quantity.

### 5. Booking Many-to-Many (Image 2)
![Booking Many To Many 2](<pics/addingProduct2toBooking(many to many).png>)
This image shows adding another product to the same booking.  
It proves one booking can reference multiple products through booking items.  
This is a core part of the many-to-many implementation.

### 6. Booking Many-to-Many (Image 3)
![Booking Many To Many 3](<pics/addingProduct3toBooking(many to many).png>)
This screenshot extends the booking with a third linked product.  
It confirms the mapping scales naturally for multiple product entries.  
It is consistent with the ERD join-table design.

### 7. Get Users By Province
![Get Users By Province](<pics/gettingUsersByProvince.png>)
This image shows filtering users by province name.  
It verifies address and location data are integrated with client retrieval.  
It supports location-based analysis and operations.

### 8. Get Users By Province Code
![Get Users By Province Code](<pics/gettingUsersByProvinceCode.png>)
This screenshot demonstrates filtering users using province code.  
It is useful when APIs or systems rely on coded regional values.  
It provides an alternative query path to province-name search.

### 9. Get Users By Province (Western Province)
![Get Users By Province Western](<pics/gettingUsersByProvince(western province).png>)
This image shows a concrete example query for Western Province.  
It validates that province-based filtering returns expected localized results.  
It is a practical proof of the province search use case.

### 10. existsBy Validation
![existsBy](<pics/existBy.png>)
This screenshot demonstrates duplicate-check logic using existsBy repository methods.  
It helps prevent repeated records such as duplicate emails or names.  
This improves data quality and consistency.

### 11. Pagination (Page 0)
![Pagination Page 0](<pics/page0.png>)
This image shows paginated endpoint results for page 0.  
It proves the API supports controlled data retrieval with page parameters.  
This is important for performance and frontend usability.

### 12. Pagination (Page 1)
![Pagination Page 1](<pics/page1.png>)
This screenshot shows the next result page in the same endpoint.  
It confirms paging navigation works correctly across multiple pages.  
It demonstrates stable and predictable ordering between pages.

### 13. Save Location Parent
![Save Location Parent](<pics/saving location parent.png>)
This image shows creating a parent location record.  
Parent locations are used to build hierarchical location structures.  
This supports region trees such as province to district relationships.

### 14. Save Location Child
![Save Location Child](<pics/saving location child.png>)
This screenshot shows creating a child location linked to a parent.  
It demonstrates recursive location design with parent_location_id.  
This is useful for geographic hierarchy modeling.

### 15. Sort Product By Price
![Sort Product By Price](<pics/sortingProductByPrice.png>)
This image demonstrates product sorting by price through API query parameters.  
It helps users quickly inspect products from low to high or high to low price.  
This improves product analysis and decision support.


