# My Personal Project

## My Stamp Collection

This project is code that you can use to organize the location of your **canadian stamps**. You can look up a canadian stamp by it's *SCOTT* number, and the program will return the page(s) of a stamp book that the stamp is found on. 

This program only works for Canadian stamps that have a *SCOTT* number. You can add as many stamps as you want. Each page has stamps on it, and you must record their *SCOTT* numbers and input that into each page's list of Stamps. 


## User Stories

## Story 1 
- As a user, I want to be able to add a stamp book to my collection. 
- As a user, I want to be able to view a list of stamp books in my collection. 
- As a user, I want to be able to assign a stamp book a name.


## Story 2
- As a user, I want to be able to create a new stamp book.
- As a user, I want to be able to mark a stamp book as complete/un-complete
- As a user, I want to be able to add pages to a stamp book.
- As a user, I want to be able to select a stamp book and view a list of page numbers.


## Story 3
- As a user, I want to be able to create a new Page. 
- As a user, I want to be able to add pages to a stamp book.
- As a user, I want to be able to select a page and view the list of stamps.


## Story 4
- As a user, I want to be able to create a new stamp.
- As a user, I want to be able to select a stamp and add it to a page in a stamp book.


## Story 5
- As a user, I want to be able to assign a number to a stamp. 
- As a user, I want to be able to add a description to a stamp.*
- As a user, I want to be able to view a list of page number's and their corresponding book name's that a stamp is found in


## Story 6
- As a user, I want to be able to save my collection to file (if I so choose)


## Story 7
- As a user, I want to be able to be able to load my to-do list from file (if I so choose)


## Instructions for End User

# How to use the GUI:
- To add a new StampBook to your collection, click on the button that says ADD A NEW STAMPBOOK (+) once you parse a new file path in. 

The two additional required actions: 
- You can add a new Stamp to a StampBook in your Collection by clicking on your StampBook of choice, then clicking on Add Stamp. You will then be prompted for Stamp details. 

- You can search for a specific Stamp's location by clicking "Search for a Stamp Location" on the start screen. 

# Where to find the visual Component: 
- Click on a StampBook. Then, click on view this StampBook's pages. Then, choose a page, and if there is a stamp on there, it will either show a picture of the stamp if there is a copy in images, or a generic picture of a stamp. Under each image will be the stamp's Scott Number. 

# How to save the state of the application to file
- There is a button at the top of the screen where you can save and close your collection.

# How to load the state of the application from file
- You can load in a state of application from a file by writing in the file name at the very start of the GUI. For example, if in your workspace, you have a collection that is under the file path "/data/stampcollection.json", you just simply type in "stampcollection" and your collection will pop up. 
