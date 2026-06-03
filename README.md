# Restaurant Listing Service - Hotel Management System

## Overview

The Restaurant Listing Service is a Spring Boot microservice responsible for managing restaurant information within the Hotel Management System (HMS). The service stores restaurant details in a MySQL database and registers itself with the Eureka Discovery Server for service discovery.

## Features

* Create restaurant records
* Retrieve restaurant details
* MySQL database integration
* Service registration with Eureka Server
* Kubernetes deployment support
* Externalized configuration using ConfigMaps and Secrets

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Spring Cloud Netflix Eureka Client
* Docker
* Kubernetes
* Maven

## Prerequisites

Before deploying the service, ensure the following components are available:

* Kubernetes Cluster
* Eureka Server running and accessible
* MySQL Database
* kubectl configured
* Docker image available in container registry

## Kubernetes Setup

### 1. Verify Current Context

```bash
kubectl config current-context
```

### 2. Create Namespace

```bash
kubectl create namespace rony-hms
```

### 3. Set Namespace as Default

```bash
kubectl config set-context --current --namespace=rony-hms
```

### 4. Verify Active Namespace

```bash
kubectl config view --minify --output=jsonpath={..namespace}
```

Expected Output:

```text
rony-hms
```

## Configure Database Credentials

Create a Kubernetes Secret containing MySQL credentials.

```bash
kubectl create secret generic restaurant-db-secret \
--from-literal=SPRING_DATASOURCE_USERNAME=admin \
--from-literal=SPRING_DATASOURCE_PASSWORD=adminadmin \
-n rony-hms
```

### Verify Secret

```bash
kubectl get secrets -n rony-hms
```

```bash
kubectl describe secret restaurant-db-secret -n rony-hms
```

## Configure Application Settings

Apply the ConfigMap containing environment-specific configurations.

```bash
kubectl apply -f ./k8s/configmap.yaml
```

### Verify ConfigMap

```bash
kubectl get configmap -n rony-hms
```

```bash
kubectl describe configmap restaurant-config -n rony-hms
```

### Delete ConfigMap (Optional)

```bash
kubectl delete configmap restaurant-config -n rony-hms
```

## Deploy Restaurant Listing Service

### Apply Deployment Manifest

```bash
kubectl apply -f ./k8s/deployment.yaml
```

### Verify Deployment

```bash
kubectl get deployments -n rony-hms
```

### Verify Running Pods

```bash
kubectl get pods -n rony-hms
```

## Monitor Application

### Stream Application Logs

```bash
kubectl logs -f deployment/restaurantlisting -n rony-hms
```

Look for messages indicating:

* Successful application startup
* Eureka registration completed
* Database connection established

## Expose Service

### Apply Service Manifest

```bash
kubectl apply -f ./k8s/service.yaml
```

### Verify Service

```bash
kubectl get svc -n rony-hms
```

## Access Container Shell

First retrieve the running pod name:

```bash
kubectl get pods -n rony-hms
```

Connect to the container:

```bash
kubectl exec -it restaurantlisting-fbc74fd4c-8wxb2 -- /bin/bash
```

Verify the container user:

```bash
whoami
```

Expected Output:

```text
spring
```

## Access Service Locally

Forward the Kubernetes service port to your local machine:

```bash
kubectl port-forward svc/restaurantlisting-service 9091:9091 -n rony-hms
```

The service becomes accessible at:

```text
http://localhost:9091
```

## Service Registration

The Restaurant Listing Service registers itself with the Eureka Server during startup.

Verify registration by opening the Eureka Dashboard:

```text
http://localhost:8761
```

You should see the following service listed:

```text
RESTAURANTLISTING
```

## Project Structure

```text
restaurant-listing-service/
│
├── src/
├── k8s/
│   ├── configmap.yaml
│   ├── deployment.yaml
│   └── service.yaml
├── pom.xml
└── README.md
```

## Configuration Components

### Kubernetes Secret

Stores sensitive information:

* Database Username
* Database Password

### Kubernetes ConfigMap

Stores non-sensitive configuration:

* Database URL
* Eureka Server URL
* Application properties
* Environment-specific settings

## Service Information

| Property                | Value                      |
| ----------------------- | -------------------------- |
| Service Name            | Restaurant Listing Service |
| Spring Application Name | restaurantlisting          |
| Namespace               | rony-hms                   |
| Container User          | spring                     |
| Port                    | 9091                       |
| Discovery Client        | Eureka                     |
| Database                | MySQL                      |

## Architecture Role

The Restaurant Listing Service is responsible for:

* Managing restaurant information
* Persisting restaurant data in MySQL
* Registering with Eureka Discovery Server
* Serving restaurant-related APIs to other HMS microservices

## Cleanup

Delete deployment:

```bash
kubectl delete deployment restaurantlisting -n rony-hms
```

Delete service:

```bash
kubectl delete service restaurantlisting-service -n rony-hms
```

Delete ConfigMap:

```bash
kubectl delete configmap restaurant-config -n rony-hms
```

Delete Secret:

```bash
kubectl delete secret restaurant-db-secret -n rony-hms
```
