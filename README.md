

\# ScholarSphere

\### Digital Knowledge Platform \& Content Access Management System



ScholarSphere is a microservices-based digital knowledge platform designed to manage digital learning resources, user authentication, access permissions, and reading activity.



The project uses Spring Boot and Spring Cloud to build independent services that communicate with each other.



\## Problem Statement



Managing digital learning resources requires organized content storage, secure user authentication, permission management, and usage tracking.



ScholarSphere addresses these requirements through a microservices architecture.



\## Technologies Used



\- Java

\- Spring Boot

\- Spring Cloud

\- Spring Data JPA

\- H2 Database

\- Spring Security

\- JWT Authentication

\- Netflix Eureka Server

\- Spring Cloud Gateway

\- Spring Cloud LoadBalancer

\- OpenFeign

\- Maven

\- Postman

\- Spring Tool Suite (STS)



\## Microservices Architecture



The project consists of six main services:



| Service | Port | Responsibility |

|---|---:|---|

| Eureka Server | 8761 | Service discovery |

| API Gateway | 8080 | Centralized API routing |

| Auth Service | 8081 | User authentication and JWT generation |

| Access Service | 8082 | Content access permissions |

| Content Service | 8083 | Content management and CRUD |

| Usage Service | 8084 | Reading activity tracking |



\*\*Additional Content Service instance:\*\* Port 8085, used to demonstrate load balancing.



\## Architecture Flow



```mermaid

flowchart TD

&#x20;   A\[Postman / Client] --> B\[API Gateway]

&#x20;   B --> C\[Eureka Server]

&#x20;   B --> D\[Auth Service]

&#x20;   B --> E\[Access Service]

&#x20;   B --> F\[Content Service]

&#x20;   F --> G\[Usage Service]

&#x20;   H\[Content Service Instance 2] --> B

&#x20;   F --> I\[(H2 Database)]

&#x20;   E --> J\[(H2 Database)]

&#x20;   G --> K\[(H2 Database)]

```



Eureka provides service discovery, while the Gateway routes incoming requests to the appropriate services.



\## Key Features



\- User registration and login

\- JWT-based authentication

\- Protected REST API endpoints

\- Digital content CRUD operations

\- Access permission verification

\- Reading history and duration tracking

\- Service discovery using Eureka

\- Centralized API routing

\- Multiple Content Service instances for load balancing

\- Inter-service communication using OpenFeign



\## Project Structure



```text

ScholarSphere/

│

├── eureka-server/

├── api-gateway/

├── auth-service/

├── access-service/

├── content-service/

├── usage-service/

├── postman/

├── .gitignore

└── README.md

```



\## How to Run the Project



Open the six Spring Boot projects in Spring Tool Suite (STS).



Start the services in this order:



1\. Eureka Server

2\. Auth Service

3\. Content Service (8083)

4\. Content Service second instance (8085)

5\. Usage Service

6\. Access Service

7\. API Gateway



Verify service registration using:



http://localhost:8761



\## API Testing



Postman is used to test the REST APIs.



Important operations include:



\- User registration and login

\- Retrieve all content

\- Create new content

\- Update existing content

\- Delete content

\- Check access permissions

\- Read content and record usage

\- Retrieve usage history

\- Test load balancing between Content Service instances



The Postman collection is available in the `postman/` directory.



\## Load Balancing



Two instances of Content Service run on different ports:



\- Instance 1: 8083

\- Instance 2: 8085



Both instances register with Eureka under the same service name. Requests can be routed between the available instances through service discovery and load balancing.



\## Learning Outcomes



This project demonstrates practical implementation of:



\- Microservices architecture

\- REST API development

\- JWT authentication

\- Database integration using Spring Data JPA

\- Service discovery

\- API Gateway routing

\- Inter-service communication

\- Load balancing

\- API testing using Postman



\## Author



Dinesh Reddy



B.Tech Computer Science and Engineering



\## Project



ScholarSphere - Digital Knowledge Platform \& Content Access Management System



