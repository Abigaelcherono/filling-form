 🚀 Spring Boot Landing Page

A simple, responsive landing page built with Java and Spring Boot. This project features a user registration form that captures data using a `User` model and displays a success message.



 🛠 Tech Stack
Language: Java 21
Framework: Spring Boot 3.x
Template Engine: Thymeleaf (HTML5/CSS3)
Build Tool: Maven



📁 Project Structure
 `User.java`: The Model that stores name and email.
 `FormController.java`: The Controller that handles web requests.
 `index.html`: The View (Landing Page) with the registration form.
 `success.html`: The View shown after a successful submission.



 🚀 How to Run Locally

1. Prerequisites
JDK 17 or 21 installed.
VS Code with the "Extension Pack for Java" installed.

2. Setup
1. Open the folder in VS Code.
2. Wait for the Java Language Server to finish "Indexing."

3. Launching
1. Open `src/main/java/com/example/demo/DemoApplication.java`.
2. Click the **Run** button above the `main` method.
3. Open your browser and go to: `http://localhost:8080`

 ✨ Key Features
 Dynamic Routing: Uses Spring MVC to map URLs to specific HTML templates.
Data Binding: Captures user input (Name/Email) and transfers it from the HTML form to a Java Object (`User.java`).
Thymeleaf Integration: Uses server-side rendering to display personalized success messages.
Validation Ready: Built with a structure that easily allows for future email and name validation.


📝 Learning Notes
This project was used to practice:
Variables:Storing user data in objects.
MVC Pattern:Separating Logic (Java) from Design (HTML).
Troubleshooting: Resolving port conflicts and path issues.
