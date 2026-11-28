# AnimalShelter



| ID |      REQUIREMENT      |

|----|-----------------------|

| R1.1 | Start with at least five animals and track an ID, species, age and health status. |

| R1.3 | Track and update an animal status such as intake, available, pending, adopted, or another clearly documented lifecycle. |

| R2.1 | Define at least two staff roles with different responsibilities. |

| R2.2 | Give staff members a capacity and assign them to animals or tasks without exceeding it. |

| R3.1 | Represent adopter preferences using at least two characteristics such as species, size, age range, or temperament. |

| R3.2 | Match an adopter to an eligible animal and update the relevant adoption state. |

| R4.1 | Perform basic care actions such as feeding, cleaning, exercise, or socialization. |

| R4.2 | Schedule and perform a medical action such as an intake exam, treatment, or vaccination. |





Two Patterns to be used:



Pattern 1: Observer

Justification: 
Many parts of the system need to react when the animal's status changes. The Observer Design pattern is a behavioral pattern that creates a one-to-many relationship between the subject (animal) and many multiple observers. When the subject's state changes all the observers will be notified and updated. 
Some examples of the subject's state changing is when an animal is adopted, medical treatment is completed or an animal becomes available. When the subject goes through these state changes, the observers (observing classes) will need to update. The shelter records will update, staff will be notified on state changes and adoption status need to update and change.

This Design pattern will coordinate with the following IDs:

* R1.3
* R3.2
* R4.2 



Pattern 2: Facade

Justification:

The Facade design pattern is meant to tidy up the interface to a number of related objects that have often been developed incrementally.

The animal shelter system will consist of independent subsystems, Animal Management, Staff Management, Adoption Management, Care Management and Medical Management. Implementing a ShelterFacade design pattern will provide a simplified system interface with single entry point to coordinate with these subsystems. The user can interact with the facade rather than communicating with each subsystem directly, relieving the overall design from having the complexity of the subsystems in the client code. 

This Design pattern will coordinate with the following IDs:

* R1.1
* R1.3
* R2.1
* R2.2
* R3.1
* R3.2
* R4.1
* R4.2





Planned participating classes:



Animal (This will initialize the animal object)

Adopter (This will initialize the adopter object)

Staff (This will initialize the Staff member object)



AnimalManagement (This will be used in observer and facade design patterns, actions in relationship to the animal object)

StaffNotification (This is an observing class that notifies staff about information on the animal)

StaffManagement (This is to manage the staff, their capacity of tasks, and actions)

AdoptionStatistics (This class will manage the statistics of animals all available adoptable animals)

AdoptionMatch (This class will handle the logics for client matching to an animal as specified by requirements)

CareScheduling (This class will manage scheduling care of the animals as defined in the requirements)

MedicalScheduling (This class will manage scheduling medical care of the animals)



One scenario in which the patterns will work together:

Scenario: An Adopter Successfully Adopts an Animal

* The user is matched with an appropriate animal
* The user selects an animal for adoption
* The main will call for the shelterFacade to process the adoption taking two parameters, Adopter adopter and Animal animal. Adopter and Animal are both object classes

The Facade design pattern will check the animal is available, adoption requirements are met, update the animal's status from available to adopted, update the shelter records and remove the animal from the adoption list. 

Once the animal's status has changed, the Observer pattern will take over. The animal object will notify all registered observers to alert shelter staff (through StaffNotification), update adoption metrics (AdoptionStatistics) and close any pending medical tasks for that animal (MedicalScheduling). 





Class Diagram:


![Class Diagram](https://github.com/CrThomp/AnimalShelter/blob/DelA/classDiagram.png?raw=true)





**Final Design Report:**


**Selected Requirements and Traceability **

| Requirement | Implementation Class | Pattern | Tests | Simulation Evidence |
|--------|------------|---------|--------|------|
| R1.1 | Animal, Animal Management, Simulation | Facade coordinates animal management through ShelterFacade | AnimalTest, SimulationTest | Simulation initializes five animals during startup|
| R1.3 | Animal, ShelterFacade, AnimalManagement | Observer is notified when animal status changes and Facade manages the update | AnimalTest, ObserverPatternTest | Status changes are displayed in the cycle output and the shelter summary |
| R2.1 | Staff, StaffManagement | Facade provides access to staff operations | StaffTest | Veterinarian and Caregiver participate during the simulation | 
| R2.2| Staff, StaffManagement | Facade gives assignment requests and checks capacities | StaffManagementTest | Task assignments occur during daily shelter processing |
| R3.1 | Adopter, AdoptionMatch | Facade delegates matches to AdoptionMatch | AdoptionMatchTest | Adopters are matched using species and age preferences | 
| R3.2 | ShelterFacade, AdoptionMatch, Animal | Facade performs adoption processes and observer reacts to the adoption events | ShelterFacadeTest | Adoption Events and status updates appear during simulation | 
| R4.1 | CareScheduling, AnimalShelterFacade | Facade coordinates care operations | CareSchedulingTest | Feeding and care events will occur during daily cycles |

**Design Pattern Roles**

| Design Pattern | Implementation Class | 
|------|------------|
| Observer | Animal |
| Observer | AnimalObserver |
| Observer | StaffNotification |
| Observer | AdoptionStatistics |
| Observer | MedicalScheduling |
| Facade | ShelterFacade |
| Facade | AnimalManagement |
| Facade | StaffManagement |
| Facade | AdoptionMatch | 
| Facade | CareScheduling |
| Facade | MedicalScheduling |
| Facade | Simulation |

**Pattern Selection and Reasoning**

**Observer Pattern**
The Observer pattern was selected because multiple parts of the implemented shelter system needed to react when an animal's status changes. When an animal is adopted, staff notification, adoption statistics and medical scheduling all require updates. The Observer design pattern allows these notifications to remain loosely connected while still receiving updates when the triggering event happens, which in this case is a change in the animal's status. 
The alternative before implementing the Observer pattern would be creating direct method calls from Animal to every dependent class (without a controlling observer interface).
The direct calls would create connections between the Animal class and would require it to know every subsystem that might need updates, or any future implemented subsystems. The Observer pattern allows additional listeners to be introduced with very minimal code changes. 

**Facade Pattern**
The Facade pattern was selected to provide a more simplified interface for the needed shelter operations. Rather than require code to directly coordinate the management subsystems, a single ShelterFacade manages all interactions with these systems. 
The alternative would be allowing main and simulation to interact directly with every subsystem. The tradeoff of having direct subsystem access is an increase in complexity and making future modifications more difficult. The facade centralizes coordination logic and reduces dependencies. 


**Final Class Diagram**
![Class Diagram](https://github.com/CrThomp/AnimalShelter/blob/DelB/Final%20Diagram%20Shelter%20Project.png?raw=true)


** Deliverable A Changes **
There were many changes made once implementation began. After deliverable A I sought the need for a simulation class to satisfy the cycle execution requirements. I also expanded on the ShelterFacade responsibilities to support the simulation events. I added additional deterministic simulation behavior using seeded random values. Testing was implemented to ensure the Facade and Observer patterns were working as expected and a simulation summary output was added to create a shelter report when called. 
These changes were needed to meet the requirements of the shelter program as well as support the necessary transition from the design process of Deliverable A and the functioning simulation for Deliverable B.

- the most difficult integration problem and what you would improve next

**Most Difficult Integration Problem**
The most difficult problem was maintaining the design Facade and Observer patterns while adding new features to support the adoption process. 
Initially, a lot of my logic was written to be direct method calls which were effective in creating the shelter system, but not the implementation for this assignment. I needed to focus on reducing dependencies for the final design and implementing the listener classes and organizing the management subsystems for the Facade design pattern. Adding and integrating these changes improved the maintainability of the program and will make it easier to add more features to the program later. 
The next processes for this shelter system I would implement would be providing full status updates for staff, and creating staff scheduling. Having opening staff and set roles instead of assigned roles would fit a real life situation best. 
Adding more adoption criteria (perhaps adding the temperament of the animal) would also create a more likely used software. A lot of people care to have dogs that fit their lifestyle, which goes beyond species and age. 
Having medical treatment fully implemented as well as connecting a medical record to an animal will be more realistic when compared to management software for most animal shelters, this too should be implemented. 
Creating a Graphical User Interface (maybe an expanse of the memoranda shell) would also provide a more user-friendly environment as opposed to the console outputs provided currently. 
