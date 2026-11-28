1. Creational patterns
Focus: Object creation and controlling object instantiation.










1. Factory Method Must know

Creates objects without exposing the instantiation logic to the calling code.

- Example: Creating different payment providers.













2. Singleton
Ensures a class has only one instance.

- Example: Shared configuration or application-wide service.













3. Builder
Constructs complex objects step by step.

- Example: Building an HTTP request with optional headers, parameters and authentication.



2. Structural patterns
Focus: How objects and classes fit together.










1. Adapter Must know

Makes incompatible interfaces work together.

- Example: Integrating a third-party payment API into your existing payment interface.













2. Decorator Must know

Adds functionality to an object dynamically without modifying its original class.

- Example: Adding logging, caching or authentication around a service.













3. Facade
Provides a simplified interface to a complex subsystem.

- Example: A single service that coordinates several internal services.



3. Behavioral patterns
Focus: Communication and responsibility between objects.










1. Strategy Must know

Encapsulates interchangeable algorithms.

- Example: Different payment, discount or shipping calculation strategies.













2. Observer Must know

Notifies multiple subscribers when an object's state changes.

- Example: Event-driven systems, notifications and publish/subscribe.













3. Chain of Responsibility
Passes a request through a sequence of handlers.

- Example: ASP.NET Core middleware pipeline, request validation and authorization.













4. Command
Encapsulates a request as an object.

- Example: Undo/redo, job queues and background tasks.