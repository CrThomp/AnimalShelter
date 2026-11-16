# AnimalShelter



6 selected requirements IDS

Two patterns plan to use

design pattern each addresses

planned participating classes

one scenario in which the patterns will work together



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
!\[Class Diagram] (classDiagram.png)





