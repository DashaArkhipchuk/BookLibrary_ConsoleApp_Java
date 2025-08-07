# 📚 Library Console Application

A modular Java-based console application for managing a virtual book library. The system leverages the **Command Pattern** and **Repository Pattern**, enabling dynamic user interaction through a text-based interface and persistent data storage using Java serialization.

This project showcases core software design principles and can serve as a foundation for more advanced inventory or catalog systems.

---

## ✨ Key Features

- Text-based command interface  
- Persistent storage via Java object serialization  
- Command Pattern for modular commands  
- Repository Pattern for data abstraction  
- Paginated display of data  
- Basic input validation and error handling  

---

## 📁 Project Structure

com.library.main</br>
├── book</br>
│ ├── entity</br>
│ │ └── Book.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;# Book data model</br>
│ ├── persistence</br>
│ │ └── impl</br>
│ │ ├── BookRepository.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # File-based repository</br>
│ │ └── GenericRepository.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Repository interface</br>
│ └── command</br>
│ ├── Command.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Command interface</br>
│ ├── CommandContainer.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Registers commands</br>
│ └── impl &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Command implementations</br>
│ ├── ClearStorageCommand.java</br>
│ ├── CreateNewObjectCommand.java</br>
│ ├── EditObjectCommand.java</br>
│ ├── ExitCommand.java</br>
│ ├── RemoveObjectCommand.java</br>
│ ├── ShowAllCommandsCommand.java</br>
│ ├── ShowStorageCommand.java</br>
│ └── ShowStorageSizeCommand.java</br>
├── ConsoleShop.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Entry point with command loop</br>
├── Initializer.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Application startup and DI</br>
└── ResourceSupplier.java &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; # Handles user input</br>

---

## Commands Reference
| Command | Description |
|--------- | ---------- |
| exit | Terminates the application |
| clearstorage | Clears all stored book records |
| showstorage | Lists stored books (paginated display) |
| showstoragesize | Displays the current number of books |
| showallcommands | Lists all available commands |
| createnewobject | Creates a new book record |
| editobject <id> | Edits a book by its unique ID |
| removeobject <id> | Deletes a book by its unique ID |

## Book Input Format
After entering the createnewobject command, the expected format is:
`<title> <author> <publishYear> <genre> <price>`</br>
Correct Example:

`AtomicHabits JamesClear 2018 NonFiction 35.53`

Incorrect Example:

1984 Orwell 1949 19.99   # Missing genre

## Sample Session

Enter a command:
createnewobject
FourthWing Yarros 2020 Romantasy 35.53
Book added successfully.

Enter a command:
showstorage
1. Book{ title='FourthWing', author='Yarros', publishYear=2020, genre='Romantasy', price='35.53' }
Page 1 of 1
Total books: 1
Books shown: 1
Only one page available. Type 'close' to exit:
close

Enter a command:
editobject 1
Choose field to edit: publishYear
Enter new value: 2022
Object #1 successfully edited.

Enter a command:
removeobject 1
Book #1 removed successfully.
## Persistence Layer
The BookRepository class implements persistent storage using Java's ObjectOutputStream and ObjectInputStream.

File: books.txt
Save: saveBooksToFile() serializes the list to file.

Load: loadBooksFromFile() deserializes from file.

Books are stored in a single file, and data persists between application runs.

## Design Patterns Used
|Pattern |	Role in App |
|---------|-------------|
|Command Pattern |	Encapsulates user actions as objects |
|Repository Pattern |	Abstracts persistence layer |
|Layered Architecture |	Separates logic across clear modules |

## Implemented tests with coverage: 
![Tests run with coverage screenshot](./img/Coverage.png)