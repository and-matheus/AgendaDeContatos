# Contact List

A simple console-based contact management application written in Java. It lets users add, list, search, and remove contacts, all stored in memory during the program's execution.

## Objective

This project was built as a hands-on study exercise, focused on three main learning goals:

- **2D Arrays** — practicing storage and manipulation of structured data using `String[][]` instead of more abstract collections.
- **Project Architecture** — applying separation of concerns between `model` (data representation) and `service` (business logic).
- **Project Structure** — following standard Java package conventions for organizing a small application (Next section).

## Project Structure

```
src/com/amath/contactlist/
├── Main.java                  # Entry point and console menu/UI logic
├── model/
│   └── Contact.java           # Contact data model (name, email, number)
└── service/
    └── ContactManager.java    # Business logic: add, list, search, remove, validation
```
## Tech Stack

- **Language:** Java
- **Input:** `Scanner` (console-based interaction)
- **Storage:** In-memory (data is not persisted between runs)

## Features

- **Add Contact** — Register a new contact with name, email, and phone number.
- **List Contacts** — Display all and only contacts currently saved.
- **Search Contact** — Look up a contact by name or phone number.
- **Remove Contact** — Delete a saved contact by phone number.
- **Exit** — Close the application.


## How It Works

- Contacts are stored in a fixed-size in-memory list (up to 10 entries).
- Email addresses are validated before a contact can be added (must contain `@` in a valid position and end with a `.com` domain).
- Phone numbers are sanitized to keep digits only, which is also used as the unique identifier when searching for or removing a contact.
- Search matches by contact name or phone number.

## Usage

Once running, use the on-screen menu to choose an action:

```
(1) ADD CONTACT
(2) CONTACT LIST
(3) SEARCH CONTACT
(4) REMOVE CONTACT
(5) EXIT
```

Follow the prompts to enter the requested information for each operation.
## Author

Developed by [amatheus-dev](https://github.com/amatheus-dev).