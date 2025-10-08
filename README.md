# EDC Peppol Platform

This project provides a comprehensive platform for becoming a Peppol Service Provider. It includes a fully functional Peppol Access Point (AP) and a user-facing portal for onboarding and billing.

## Modules

### 1. Peppol Access Point (`peppol-ap`)

This module contains the source code for the Peppol Access Point. It is based on the [phase4](https://github.com/phax/phase4) library, a certified Peppol AS4 implementation.

#### Building and Running the Access Point

To build the Access Point, run the following command from the project's root directory:

```bash
mvn clean install
```

This will build the `peppol-ap` module and all of its submodules. The resulting artifacts will be available in their respective `target` directories.

There are two ways to run the Access Point:

**Option 1: Deploying as a WAR file (recommended for production)**

To run the Access Point, you will need to deploy the `phase4-peppol-server-webapp` WAR file (located in `peppol-ap/phase4-peppol-server-webapp/target`) to a servlet container like Apache Tomcat.

**Option 2: Running with an embedded Jetty server (for development)**

For development and testing purposes, you can run the Access Point directly using the embedded Jetty server. From the `peppol-ap/phase4-peppol-server-webapp` directory, execute the following command:

```bash
mvn jetty:run
```

The Access Point will be available at `http://localhost:8080/`.

### 2. Peppol Portal (`peppol-portal`)

This module is a Spring Boot application that serves as the user-facing portal for your Peppol service. It provides the foundation for user onboarding, billing, and other administrative tasks.

#### Building and Running the Portal

To build the portal, run the following command from the project's root directory:

```bash
mvn clean install
```

To run the portal, execute the following command:

```bash
mvn -f peppol-portal spring-boot:run
```

The portal will be accessible at `http://localhost:8080`.

## How the Modules Work Together

The `peppol-ap` and `peppol-portal` modules are designed to work together to provide a complete Peppol service offering:

1.  **User Onboarding:** The `peppol-portal` will handle the registration and management of users who want to use your Peppol service.
2.  **Document Transmission:** Once onboarded, users can send and receive Peppol documents (e.g., invoices) through the `peppol-ap`.
3.  **Billing:** The `peppol-portal` will track the number of documents transmitted by each user and handle the billing process.

## Peppol Integration

The `peppol-ap` module integrates with the Peppol network by:

*   **Sending and Receiving AS4 Messages:** It uses the phase4 library to securely send and receive Peppol documents using the AS4 protocol.
*   **Service Metadata Publisher (SMP):** It can be configured to publish your participants' capabilities to an SMP, allowing other participants on the Peppol network to discover them.
*   **Service Metadata Locator (SML):** It uses an SML to discover the capabilities of other participants on the network.
