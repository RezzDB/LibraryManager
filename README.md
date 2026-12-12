# **Personal Library Manager**

Joseph Krish B. Sering

CSIT227 G8

## **Features:**
 - Shows items in the library in a JTable along with the Title, Author, Year, Genre and Status
 - Adding of books and magazines using GridLayout, JComboBox and JTextFields
 - Editable items by clicking on the row and pressing update using ListSelectionListener
 - Deletable items using the table and delete function
 -  A Search bar which filters using Library.search
 - Borrowing and Returning of books and magazines
 - Full Input validation (hopefully) by throwing IllegalArgumentException and IllegalStateException

## How to Run:

###### (this tutorial is for IntelliJ IDEA since thats what i used)

1. Download the zip from the github repository and unzip it
2. Run IntelliJ IDEA
3. Go to File > Open and select the unzipped folder
4. Run the program by pressing the green play button or through the terminal 

## Screenshot: 

![img.png](src/docs/screenshot.png)

## UML class diagram:

![uml.png](src/docs/uml.png)

## Reflection:
 for me the hardest part of during this activity was making the MainFrame i.e coding with Java Swing as I haven't been used to coding with java swing before and it was quite the learning curve to learn the libraries needed to create the GUI. eventually I found out about the import javax.swing.*; package which made it a little bit easier but still slightly difficult on certain parts, more specifically the implementing each function to interact with each other such as the Update and Delete button to act on the right item after implementing the search function, with the issue being the search changing the item and its position in the row, in the end I fixed it by using  Library.search(keyword) for the item at the selected row

Though difficult I also learned a lot about Swing programing and Java programming in general, using a JFrame, BorderLayout and panels that use GridLayout, FlowLayout and ActionListener lambdas that made each button call a method. I also learned a lot about utilizing runtime exception such as IllegalArgumentException and NumberFormatException which were useful to catch error cases such as the year not being a valid number and pressing buttons such as Delete and Return without having anything selected.

Lastly, I applied the OOP principles during this project through many ways, to list them down it would be abstraction which I applied on the LibraryItem (i.e getDetails(), getAuthor(), getGenre()). another one would be Inheritance which let the Book and Magazine class reuse said classes and add only their own fields, another one would be Encapsulation as each field is private and have setters. and lastly Polymorphism which I used on the table to treat books and magazines in the same way.