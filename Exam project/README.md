# 📚 Exam Schedule Organizer - Exam Management System

## Student Information
**Student Name:** Orumbekov Kutman
**Group:** COMFCI-25
**Submission Date:** 18-april

##  Project Description
Exam Schedule Organizer is a Java console application for managing exam schedules. The program allows users to add, view, update, and delete exam records, as well as export/import data to CSV format.

##  Project Objectives
- Create a convenient system for managing exam schedules
- Implement all CRUD operations (Create, Read, Update, Delete)
- Ensure data persistence between program sessions
- Demonstrate OOP principles: Encapsulation, Inheritance, Polymorphism
- Implement data export/import in CSV format

##  Project Requirements (10 key requirements)

| # | **REQUIREMENT**               **IMPLEMENTION** 
| 1 | **CRUD Operations** : Create, Read, Update, Delete exam records.
| 2 | **Command Line Interface**: User-friendly menu with clear prompts.
| 3 | **Input Validation** : Empty field check, unique ID, positive numbers.
| 4 | **Data Persistence** : Automatic save/load to exams.txt file.
| 5 | **Modular Design** : 4 separate classes with specific responsibilities.
| 6 | **Documentation** : Detailed README with all information.
| 7 | **Error Handling** : Try-catch blocks for file and input errors.
| 8 | **Encapsulation** : Private fields with getters/setters in Exam class.
| 9 | **Inheritance** : FinalExam extends parent class Exam.
| 10 | **Polymorphism** : Overridden getInfo() method in child class.

##  Project Architecture

### Class Structure

Exam project/
 Exam.java : Parent class (Encapsulation)
 FinalExam.java : Child class (Inheritance, Polymorphism)
 ExamManager.java : CRUD logic + File handling
Main.java : User interface + Menu
 exams.txt : Data storage file (auto-created)

 
### Class Description

    Class           Methods                     Purpose 

 **Exam** | `getInfo()`, getters/setters | Stores exam data .

 **FinalExam** | `getInfo()` (overridden) | Extends Exam with extra field .

 **ExamManager** | `addExam()`, `showAllExams()`, `findById()`, `updateExam()`, `deleteExam()`, `searchByCourse()` | Data management, CRUD, file operations .

 **Main** | `main()`, `showMenu()`, `addExam()`, `exportToCSV()`, `importFromCSV()` | User interface, menu, validation .

### Data Structures & Algorithms
 **ArrayList<Exam>** - Main data structure for storing exams
 **ObjectInputStream/ObjectOutputStream** - Object serialization to file
 **Linear Search** - Finding exams by ID (iterates through list)
 **CSV Parsing** - Line-by-line reading and writing CSV files

##  Test Cases and Expected Outputs

## Test 1: Add Exam

**Input:** ID: 20362016, Course: Java Programming, Date: 2026-12-15 10:00, Room: BIGLAB, Duration: 120  1MIdterm/2FinalExam: 1

**Expected Output:** "Exam successfully added!"

**Actual Output:** ![alt text](1.png)


### Test 2: Duplicate ID Prevention

**Input:**: Same ID: 20362016

**Expected Output:**: "Error: Exam with this ID already exists!"

**Actual Output:**: ![alt text](2.png)


### Test 3: View All Exams

**Expected Output:**: List of all exams with their information.

**Actual Output:**: ![alt text](3.png)


### Test 4: Search by ID

**Input:**:20362016

**Expected Output:**: "Found: ID: 20362016 | Course: Java Programming | Date: 2024-12-15 10:00..."

**Actual Output:**: ![`alt text`](4.png)


### Test 5: Update Exam

**Input:**: ID: 20362016, New Room: Room 210

**Expected Output:**: "Exam updated!"

**Actual Output:**: ![alt text](5.png)


### Test 6: Delete Exam

**Input:**:ID: 20362016

**Expected Output**: "Exam deleted!"

**Actual Output:**: ![alt text](6.png)


### Test 7: Export to CSV

**Input:**: Filename: exams.csv

**Expected Output**: "Export completed! File: exams.csv"

**Actual Output:**: ![alt text](7.png)


### Test 8: Import from CSV

**Input:**: Filename: exams.csv

**Expected Output**: "Imported X exams"

**Actual Output:**: ![alt text](8.png)


### Test 9: Empty Field Validation

**Input:**: Empty course name

**Expected Output**: "Course name cannot be empty!"

**Actual Output:**: ![alt text](9.png)


### Test 10: Negative Duration Validation

**Input:**: Duration: -30

**Expected Output**: "Invalid duration!"

**Actual Output:**:![alt text](10.png)


##  Project Files

## File       |        Purpose 

| `Exam.java` | Parent class with encapsulation .
| `FinalExam.java` | Child class (inheritance, polymorphism) .
| `ExamManager.java` | CRUD logic and file operations .
| `Main.java` | User interface and menu .
| `exams.txt` | Binary serialization data file .

##  How to Run the Project

### Requirements
Java JDK 8 or higher
 Any IDE (VS Code, IntelliJ IDEA, Eclipse) or command line

### Run Instructions
1. Download all Java files to the same folder
2. Open terminal in the project folder
3. Compile: `javac Main.java`
4. Run: `java Main`

### Example Program Session

=== СИСТЕМА УПРАВЛЕНИЯ ЭКЗАМЕНАМИ ===

========== MAIN MENU ==========      
1. Добавить экзамен
2. Показать все экзамены
3. Найти экзамен по ID
4. Обновить экзамен
5. Удалить экзамен
6. Поиск по курсу
7. Экспорт в CSV
8. Импорт из CSV
9. Статистика
0. Выход
Ваш выбор: 1

--- ДОБАВЛЕНИЕ ЭКЗАМЕНА ---
Введите ID: 123456......


##  Challenges and Solutions

## Challenge                     | Solution |

 Saving objects to file : Used Java serialization (ObjectOutputStream) .
 Unique ID validation : Linear search through ArrayList before adding .
 Invalid input handling : Try-catch blocks with error messages .
 CSV export : Used PrintWriter with string formatting .

##  OOP Principles Demonstrated

##  Principle          | Implementation |
 **Encapsulation** : Private fields in Exam class + public getters/setters .
 **Inheritance** : `FinalExam extends Exam` .
 **Polymorphism** : Overridden `getInfo()` method in FinalExam .

## ✅ Conclusion

The project successfully implements all requirements:
- ✅ Full CRUD operations
- ✅ OOP principles (Encapsulation, Inheritance, Polymorphism)
- ✅ Data persistence in file
- ✅ CSV import/export
- ✅ Error handling and validation
- ✅ Modular structure

## 🔗 Presentation Link
https://canva.link/tbliumdvp0em3mk

## 📧 Contact
kutmanorumbekov@gmail.com