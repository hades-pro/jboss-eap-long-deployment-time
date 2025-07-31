# Simulating a Long Deployment Time in JBoss EAP

This project demonstrates how to simulate a long deployment time in JBoss EAP, which can be useful for testing timeout scenarios, deployment monitoring, and server configuration optimization.

## Version Requirements
- Java 21
- JBoss EAP 8.1
- Maven 3.x

## How It Works

The project uses a `ServletContextListener` that introduces a deliberate delay during the application's initialization phase. When the application is deployed to JBoss EAP, the server will appear to hang for the specified duration (default: 30 seconds) before completing the deployment.

### Implementation Details

The long deployment time is simulated through the `CustomContextListener` class which:
1. Implements the `ServletContextListener` interface
2. Is registered using the `@WebListener` annotation
3. Overrides the `contextInitialized` method to introduce a 30-second delay using `Thread.sleep()`

## Building the Project

To build the project, run:

```bash
mvn clean package
```

This will generate a WAR file in the `target` directory named after the project.

## Deployment

Deploy the generated WAR file to your JBoss EAP 8.1 server using one of these methods:

1. **Manual deployment**: Copy the WAR file to the `standalone/deployments` directory of your JBoss EAP installation.
2. **Management console**: Use the JBoss EAP management console to upload and deploy the WAR file.
3. **CLI deployment**: Use the JBoss CLI to deploy the application.

## Configuration

The default delay is set to 30 seconds. To modify this value, edit the `Thread.sleep()` parameter in the `CustomContextListener.java` file and rebuild the project.

## Use Cases

- Testing deployment timeout configurations
- Verifying monitoring systems for slow deployments
- Simulating problematic deployments for troubleshooting
- Testing server behavior under extended deployment scenarios

## Project Structure

- `src/main/java/com/edw/CustomContextListener.java`: Contains the listener that introduces the deployment delay
- `src/main/webapp/WEB-INF/jboss-web.xml`: JBoss-specific configuration (sets context root to "/")
- `pom.xml`: Maven project configuration

## Notes

- This project is for testing and demonstration purposes only
- Long deployments in production environments should be avoided
- The application has minimal functionality beyond simulating the deployment delay
