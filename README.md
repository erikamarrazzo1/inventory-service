
# INVENTORY SERVICE

The inventory-service is a service written in Java, using the Spring framework, which contains the operations required to manage a customer orders platform.

## Technologies

🪶 **Maven** 3.9.8 \
☕ **Java** openjdk17  \
🍃 **Spring** 3.4.4  \
🐘 **PostgreSQL** 13 \
🐇 **RabbiMQ** 3-management \
🔎 **Elasticsearch** 8.17.4 \
🐳 **Docker Compose**

In addiction: *JPA* for object relational mapping; *liquibase* to perform automatic populing of database; *lombok* to autogenerate common operations (getter, setter, to string, etc.).

##
## Run Locally

Clone the project

```bash
 git clone https://https://github.com/erikamarrazzo1/inventory-service 
```

Go to the project directory

```bash
 cd <your-path>/inventory-service
```

Run the command

```bash
 docker compose -p demo -f ./docker/docker-compose.yml up -d
```

Check the correct run

```bash
 docker ps
```




##
## API Reference

All APIs can be tested here: http://localhost:8081/swagger-ui/index.html

##
## E/R Diagram

![ERDiagram](src/main/resources/static/er-diagram.png)

##
## Stock Management Flow

<p align="center">
  <img src="src/main/resources/static/flow-tech.jpeg" alt="ERDiagram" width="350"/>
</p>

##
## Architecture

<p align="center">
  <img src="src/main/resources/static/architecture.jpeg" alt="ERDiagram" width="350"/>
</p>
