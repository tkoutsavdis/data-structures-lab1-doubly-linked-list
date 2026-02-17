# Data Structures Lab 1: Doubly Linked List Implementation

## Overview

A comprehensive **Doubly Linked List** implementation project developed as part of a university Data Structures course. This project demonstrates practical knowledge of fundamental data structure concepts, including node-based storage, bidirectional traversal, dynamic list manipulation, and file I/O operations.

**What it does:**
- Reads a text file and stores each line/token into a doubly linked list
- Supports bidirectional navigation (forward/backward) through the list
- Allows dynamic editing and manipulation of nodes
- Persists list state back to file for later retrieval

## Quick Start

### Eclipse
1. Import project: **File → Import → Existing Projects into Workspace**
2. Browse to the folder containing `.project` and `src/`
3. Right-click → **Run As → Java Application** → Select `project1.Console`
4. Follow prompts: press 'm' to load a file, 'w' to create one, 'g' to quit

## Features

- **Doubly Linked List Data Structure**: Full implementation with forward and backward traversal capabilities
- **Interactive Console Interface**: User-friendly menu-driven interaction for list operations
- **File Operations**: Load and persist linked list data from/to text files
- **Bidirectional Navigation**: Move forward and backward through list nodes
- **Word-Line Indexing**: Track word occurrences with line numbers (Pair class)
- **Dynamic Node Management**: Add, traverse, and manipulate nodes at runtime
- **File-Based Data Persistence**: Convert file pointers and maintain list state

## How to Import & Run in Eclipse

1. Right-click on the project in Package Explorer
2. Select **Run As → Java Application**
3. Choose `project1.Console` as the main class
4. Follow the on-screen prompts:
   - Press **'w'** to create and write a new file
   - Press **'m'** to load an existing file
   - Press **'g'** to quit

## Project Structure

```
project1/
├── src/project1/               # Source code directory
│   ├── Console.java            # Main class; handles user interaction & file I/O
│   ├── DoubleLinkedList.java   # Doubly linked list implementation
│   ├── Node.java               # Node class with bidirectional pointers
│   ├── Pair.java               # Pair<String, Integer> class for word-line tracking
│   └── PointerFileCreation.java # File pointer and persistence utilities
├── example.txt                 # Sample input file
├── .project                    # Eclipse project configuration
├── .classpath                  # Eclipse build path configuration
├── .gitignore                  # (excludes bin/ and other artifacts)
└── README.md                   # This file
```
## Key Classes
| Class | Purpose |
|-------|---------|
| `Console` | Main entry point; manages user interface and file operations |
| `DoubleLinkedList` | Core data structure with traversal and manipulation methods |
| `Node` | Individual list node with `next`, `prev` pointers and string data |
| `Pair` | Stores word-line associations; implements `Comparable` interface |
| `PointerFileCreation` | Handles file I/O and list serialization |

## Core Operations

- **Traverse Forward**: Move to the next node in the list
- **Traverse Backward**: Move to the previous node in the list
- **Add Node**: Insert a new node at the current position
- **Print Node**: Display the current node's content
- **Go to First**: Navigate to the head of the list
- **File I/O**: Load and save list state from/to external files

## Notes

- The project implements **doubly-linked list traversal** in both forward and backward directions
- **Word indexing** capabilities allow tracking the first occurrence of words and their line numbers
- File loading is **case-sensitive**; ensure proper file paths and names
- The list maintains pointers to head, current position, and tail for efficient navigation
- **Output**: List operations can be printed to console or exported to files
- For detailed exercise requirements, refer to **Lab-1.pdf**
- For implementation details and results, see **Report-1.pdf**

## Usage Example

After importing and running in Eclipse:
```
No loading file....
Press 'w' to write new file or m to load file or g to quit
m
Give me file name (+path)
example.txt
```
The program will load the file and present menu options for list manipulation.
---

**Course**: Data Structures (Laboratory 1)  
**Language**: Java  
**IDE**: Eclipse  
**Implementation Year**: 2020
