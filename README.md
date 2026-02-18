# for implementing the circuit breaker we must need to add below dependencies
1.Resillience4j for circuit breaker configuration
2.Spring Aop Resillience 4j will work only on AOP
3.for checking the status we need to have actuator endpoints

# then what are the service method we have we need to annotate with @CircuitBreaker annotation
this annotation will take two parameters name and fallbackmethod

# the rules for fallbackmethod
the return type of fallbackmethod and service method must be same
the input parameters for the fallbackmethod and service method must need to be same


