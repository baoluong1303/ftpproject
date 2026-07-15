Bachelor Project: Build an FTP Client in Java
Name: Lương Gia Bảo
Student ID: 10423010
Major: Computer Science (CSE)
Intake: 2023

1. INTRODUCTION
- This project is a simple FTP Client program using Socket Programming for network communication and Java Swing for the GUI 
- The program connects to a public FTP server to handle file operations such as listing files, uploading/downloading/deleting files, and creating new folders. 

2. REQUIREMENTS
- Java JDK 17 or higher
- Visual Studio Code
- Java Extension Pack for VS Code

3. HOW TO RUN THE CODE
- Open the project folder in VS Code
- Check to ensure that all Java files are inside the "src" folder
- Open "Main.java"
- Run the program using the "Run" button in VS Code  
Or run the program using the terminal
javac src/*.java
java src.Main
- The code runs and the GUI will appear

4. HOW TO USE THE GUI 
* Connect to the FTP Server 
Enter the username, password, server address, and server port into the text fields.  
The default FTP server port is always port 21. 
If the server uses a different port, enter that number in
 
- Example: Connect to ftp.gnu.org
Username: anonymous
Password: (any fake email address)
Server Address: ftp.gnu.org

- Example: Connect to test.rebex.net
Username: demo
Password: password
Server Address: test.rebex.net

- Example: Connect to ftp.dlptest.com 
Username: dlpuser
Password: rNrKYTX9g7z3RgJRmxWuGHbeu
Server Address: ftp.dlptest.com

* Browse Files 
- The LEFT table is the files and folders from the FTP SERVER
- The RIGHT table is the files and folders from the LOCAL COMPUTER
- To get into the folder, double-click its name. The program will move into that folder and show all the files there    
- To get out of the folder, double-click the ".." entry in the table
- Use the combo box to choose the local drive (C or D)

* Refresh
- Click the Refresh button to reload the folders and files on both tables  
- They will be updated with the newest changes  

* Create a Folder
- Choose either the SERVER table or LOCAl table first
- Click the Create Folder button and enter the folder name
- The program will create the folder in that location

* Upload a File
- Choose a FILE from the LOCAL TABLE  
- Click the Upload button to upload the file to the FTP server

* Download a File  
- Choose a FILE from the SERVER TABLE
- Click the Download button to download the file to the local computer.

* Delete Files or Folders
- Choose a FILE or FOLDER from either LOCAL table or SERVER table
- Click the Delete button to delete the chosen item

* Disconnect
- Click the Disconnect button to close the FTP connection.

5. INTEGRITY DECLARATION
I confirm that this submission is my own work. I did not copy code from AI tools, classmates, or online repositories.