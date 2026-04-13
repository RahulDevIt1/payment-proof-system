# Payment Proof System (Corporate → Aggregator → Bank)

## Overview

This project demonstrates a secure transaction flow between three services:

* **Corporate** – generates and signs transactions
* **Aggregator** – verifies and forwards requests
* **Bank** – independently verifies transactions before accepting

The main goal is to ensure that the **Bank does not trust the Aggregator**, and both services verify that the request is genuinely authorized by the Corporate.

---

## Problem Statement

In many systems, intermediaries (like aggregators) sit between clients and core systems (like banks).
If the bank blindly trusts the aggregator, it becomes a security risk.

This project solves that by using **digital signatures**, so that:

* Only the Corporate can authorize a transaction
* Any modification in transit is detected
* Both Aggregator and Bank validate the request independently

---

## How the flow works

1. Corporate creates a transaction
2. It builds a data string and signs it using its private key
3. The request is sent to the Aggregator
4. Aggregator:

   * Verifies the signature
   * Transforms the request format
   * Forwards it to the Bank
5. Bank:

   * Verifies the signature again
   * Checks for replay attacks
   * Accepts or rejects the transaction

---

## Key Features

* Digital signature using **SHA256withRSA**
* Independent verification at both Aggregator and Bank
* Replay attack protection using timestamp and transaction ID
* Basic logging for tracing transaction flow
* Dockerized setup to run all services together

---

## Project Structure

```
corporate-app/
aggregator-app/
bank-app/
docker-compose.yml
```

Each service follows a simple structure:

* Controller – handles API requests
* Service – contains business logic
* Client – handles external API calls
* Util – shared helper logic

---

## Running the Project

### 1. Build the applications

```
mvn clean package -DskipTests
```

---

### 2. Start all services using Docker

```
docker-compose up --build
```

---

### 3. Test the flow

Send a request:

```
curl -X POST http://localhost:8081/corporate/send
```

---

## Expected Output

### Successful transaction

```
Transaction Accepted
```

---

### Failure cases

```
Invalid Signature
```

```
Replay attack detected
```

---

## Security Scenarios Covered

* Modified request → signature validation fails
* Fake request directly to Aggregator → rejected
* Replay of old transaction → rejected
* Aggregator cannot forge transactions (no private key)

---

## Assumptions

* Public key is shared via Corporate service
* Replay protection is implemented in-memory
* All services are running locally via Docker

---

## Possible Improvements

* Use Redis for distributed replay protection
* Add proper API response structure
* Add global exception handling
* Introduce authentication (JWT)
* Add monitoring and metrics

---

## Summary

This project focuses on ensuring **secure communication between services using digital signatures**.
Even if the Aggregator is compromised, the Bank can still safely verify whether a transaction was actually authorized by the Corporate.

---
