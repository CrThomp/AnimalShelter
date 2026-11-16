# \# Animal Shelter

# 

# \## Selected Requirements

# 

# | ID | Requirement |

# |----|------------|

# | R1.1 | Start with at least five animals and track an ID, species, age, and health status. |

# | R1.3 | Track and update an animal status such as intake, available, pending, adopted, or another clearly documented lifecycle. |

# | R2.1 | Define at least two staff roles with different responsibilities. |

# | R2.2 | Give staff members a capacity and assign them to animals or tasks without exceeding it. |

# | R3.1 | Represent adopter preferences using at least two characteristics such as species, size, age range, or temperament. |

# | R3.2 | Match an adopter to an eligible animal and update the relevant adoption state. |

# | R4.1 | Perform basic care actions such as feeding, cleaning, exercise, or socialization. |

# | R4.2 | Schedule and perform a medical action such as an intake exam, treatment, or vaccination. |

# 

# \---

# 

# \# Design Patterns

# 

# \## Pattern 1: Observer

# 

# \### Justification

# 

# Many parts of the system need to react when an animal's status changes. The Observer design pattern is a behavioral pattern that creates a one-to-many relationship between a subject (`Animal`) and its observers. When the subject's state changes, all registered observers are automatically notified and updated.

# 

# Examples of state changes include:

# 

# \- An animal is adopted.

# \- A medical treatment is completed.

# \- An animal becomes available for adoption.

# 

# When these events occur, multiple parts of the system must respond. Shelter records need to be updated, staff members need to be notified, and adoption information must be updated. The Observer pattern allows these updates to occur automatically without tightly coupling the classes together.

# 

# \### Requirements Supported

# 

# \- R1.3

# \- R3.2

# \- R4.2

# 

# \---

# 

# \## Pattern 2: Facade

# 

# \### Justification

# 

# The Facade design pattern provides a simplified interface to a group of related subsystems. It hides the complexity of the underlying system and provides a single entry point for client code.

# 

# The Animal Shelter system will consist of several independent subsystems:

# 

# \- Animal Management

# \- Staff Management

# \- Adoption Management

# \- Care Management

# \- Medical Management

# 

# Implementing a `ShelterFacade` class will allow users to interact with a single interface instead of communicating with each subsystem directly. This reduces coupling between components and keeps the client code simpler and easier to maintain.

# 

# \### Requirements Supported

# 

# \- R1.1

# \- R1.3

# \- R2.1

# \- R2.2

# \- R3.1

# \- R3.2

# \- R4.1

# \- R4.2

# 

# \---

# 

# \# Planned Participating Classes

# 

# \## Core Objects

# 

# \### Animal

# Initializes and stores information about an animal, including ID, species, age, health status, and adoption status.

# 

# \### Adopter

# Initializes and stores information about an adopter and their adoption preferences.

# 

# \### Staff

# Initializes and stores information about shelter staff members, including their role and task capacity.

# 

# \## Management and Observer Classes

# 

# \### AnimalManagement

# Manages animal records and animal-related actions. Participates in both the Observer and Facade patterns.

# 

# \### StaffNotification

# Observer class responsible for notifying staff of important animal status changes.

# 

# \### StaffManagement

# Manages staff assignments, capacities, and responsibilities.

# 

# \### AdoptionStatistics

# Observer class responsible for tracking and updating adoption-related statistics.

# 

# \### AdoptionMatch

# Handles matching adopters to eligible animals based on adopter preferences.

# 

# \### CareScheduling

# Schedules and manages animal care activities such as feeding, exercise, and cleaning.

# 

# \### MedicalScheduling

# Schedules and manages medical care activities such as exams, treatments, and vaccinations.

# 

# \---

# 

# \# Pattern Interaction Scenario

# 

# \## Scenario: An Adopter Successfully Adopts an Animal

# 

# 1\. An adopter is matched with an appropriate animal.

# 2\. The adopter selects the animal for adoption.

# 3\. `Main` calls:

# 

# ```java

# shelterFacade.processAdoption(adopter, animal);

# ```

# 

# 4\. The Facade pattern coordinates the adoption process by:

# &#x20;  - Verifying the animal is available.

# &#x20;  - Confirming adoption requirements are met.

# &#x20;  - Updating the animal's status from \*\*AVAILABLE\*\* to \*\*ADOPTED\*\*.

# &#x20;  - Updating shelter records.

# &#x20;  - Removing the animal from the available adoption list.

# 

# 5\. Once the animal's status changes, the Observer pattern takes over:

# &#x20;  - `StaffNotification` alerts shelter staff.

# &#x20;  - `AdoptionStatistics` updates adoption metrics.

# &#x20;  - `MedicalScheduling` closes any pending medical tasks associated with the animal.

# 

# This scenario demonstrates how the Facade pattern simplifies a complex adoption workflow while the Observer pattern automatically updates all interested components after an important state change.

# 

# \---

# 

# \# Class Diagram

# 

# !\[Class Diagram](classDiagram.png)

