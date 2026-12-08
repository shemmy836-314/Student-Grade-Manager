Student Grade Manager (Console)

VirtualWorks Java Development Internship – Task 1

1. Project Overview

Student Grade Manager is a console-based Java application developed as part of the VirtualWorks Java Development Internship.

The application manages student academic records, accepts marks for five subjects, calculates total marks, percentage and grades, displays student reports, identifies the class topper and allows searching for students using their roll numbers.

2. Technologies Used

- Java (JDK 17 or newer)
- Scanner class for user input
- ArrayList for storing student records
- VS Code for development

3. Project Structure

Student-Grade-Manager/
│
├── GradeManager.java
├── README.md
├── sample_input.txt
└── expected_results.md

4. Features

- Student information management.
- Input of student name and roll number.
- Marks entry for five subjects.
- Input validation for numeric values.
- Rejects marks below 0 and above 100.
- Rejects duplicate roll numbers.
- Prevents empty student names.
- Calculates total marks.
- Calculates percentage.
- Assigns grades automatically.
- Displays a formatted student report.
- Identifies the class topper.
- Searches students using roll numbers.
- Handles students who are not found.

5. Grading System

Percentage| Grade
90 and above| A
75 – 89.99| B
60 – 74.99| C
40 – 59.99| D
Below 40| F

6. How to Run the Project

Prerequisites

Install Java JDK 17 or newer.

Download Java from:

https://adoptium.net/

Step 1: Open the project folder

Open the project folder in VS Code.

Step 2: Open the terminal

Select Terminal → New Terminal.

Step 3: Compile the program

javac GradeManager.java

Step 4: Run the program

java GradeManager

Step 5: Enter student details

Enter the number of students and provide their names, roll numbers and marks for five subjects.

The program validates the information and displays the student report and class topper.

7. Sample Testing

The application can be tested using:

- Valid student records.
- Invalid marks such as -5 and 120.
- Non-numeric input such as abc.
- Duplicate roll numbers.
- Empty student names.
- Existing and non-existing roll numbers during student search.

The supplied VirtualWorks sample input and expected results can also be used for testing.

To run using the supplied sample input:

java GradeManager < sample_input.txt

Compare the program output with "expected_results.md".

8. Learning Outcomes

Through this project, I practised:

- Java object-oriented programming.
- Classes and objects.
- Constructors and methods.
- Arrays and ArrayLists.
- Loops and conditional statements.
- Exception handling.
- User input validation.
- Searching and data processing.
- Compiling and executing Java programs.

9. Internship Information

Organization: VirtualWorks / VirtualWorks Labs

Internship: Java Development Internship

Task: Task 1 – Student Grade Manager (Console)

10. Conclusion

This project helped me understand the fundamentals of Java programming and apply them to a practical console-based application. It strengthened my knowledge of object-oriented programming, input validation, calculations and student record management.

---

Developed as part of the VirtualWorks Java Development Internship.