# CS-320: Software Testing, Automation, and Quality Assurance

This repository holds my work from CS 320 at Southern New Hampshire University. It includes the contact service from Project One (Contact.java, ContactService.java, ContactTest.java, and ContactServiceTest.java) and my Project Two Summary and Reflections Report.

## How can I ensure that my code, program, or software is functional and secure?

The biggest thing I learned in this course is to treat every rule as something that has to be proven with a test instead of assumed. For the contact service, I wrote JUnit tests that checked both sides of each requirement, making sure good data was accepted and bad data like null values, IDs that were too long, or phone numbers with letters in them got rejected. I also used the coverage tool in Eclipse to make sure my tests actually reached every line of code, which helped me catch a gap I would have missed on my own. On the security side, keeping every rule in one place and validating input before it is ever stored makes it much harder for bad data to slip through later.

## How do I interpret user needs and incorporate them into a program?

I start by breaking the customer's requirements down into small, specific rules and then turning each one into both code and a test. When the requirements said a contact ID could not be longer than 10 characters and could not be changed, I enforced that in the Contact class and wrote tests that tried to break it. Doing it this way kept me focused on what the customer actually asked for, and it gave me a clear way to show that every requirement was met.

## How do I approach designing software?

I try to keep things simple and organized so the code is easy to test and easy to change later. In this project, each object handled its own rules, the constructors reused the setters so each rule only lived in one spot, and the services used a HashMap so records could be found quickly by their ID. I also learned to write tests alongside the code instead of waiting until the end, which made it easier to catch problems early and avoid technical debt down the road.
