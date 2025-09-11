# How to Switch Between JDBC and MyBatis Implementations

This application is designed to allow easy switching between JDBC and MyBatis data access implementations without changing the business logic of the application.

## Option 1: Using Different Main Classes

The simplest way to switch between implementations is to run different main classes:

- `com.solvd.Main` - Uses the default JDBC implementation
- `com.solvd.MainMyBatis` - Uses the MyBatis implementation

## Option 2: Changing Imports in Main Class

You can also modify the imports in your main class to switch between implementations:

### For JDBC Implementation:

```java
// Default JDBC implementations
import com.solvd.service.StationService;
import com.solvd.service.TrainService;
import com.solvd.service.RouteService;
```

### For MyBatis Implementation:

```java
// MyBatis implementations
import com.solvd.mybatisimpl.service.StationServiceImpl;
import com.solvd.mybatisimpl.service.TrainServiceImpl;
import com.solvd.mybatisimpl.service.RouteServiceImpl;
```

Then create service instances in your main method:

```java
// Using JDBC
StationService stationService = new StationService();

// OR using MyBatis
StationService stationService = new StationServiceImpl();
```

## Option 3: Using Dependency Injection (Advanced)

For a more flexible approach, you could implement a simple dependency injection container:

1. Create a ServiceFactory class:

```java
public class ServiceFactory {
    private static boolean useMybatis = false;

    public static void useMybatis(boolean use) {
        useMybatis = use;
    }

    public static StationService createStationService() {
        return useMybatis ? 
            new com.solvd.mybatisimpl.service.StationServiceImpl() : 
            new com.solvd.service.StationService();
    }

    // Similar methods for other services
}
```

2. Use the factory in your main class:

```java
// To use MyBatis
ServiceFactory.useMybatis(true);

// Get services
StationService stationService = ServiceFactory.createStationService();
```

This allows changing the implementation without modifying imports or using different main classes.
