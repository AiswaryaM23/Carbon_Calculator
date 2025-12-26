# Carbon Calculator

A Java Swing application designed to help users track and analyze their carbon footprint effortlessly. This application calculates carbon emissions based on daily activities such as electricity usage, transportation, water consumption, and food intake, providing visual insights through interactive charts.

## Features

*   **User Authentication**: Secure Login and Sign Up system.
*   **Carbon Footprint Calculation**: Calculates emissions from:
    *   Electricity
    *   Transportation
    *   Water
    *   Food
*   **Data Visualization**: Visualizes data using JFreeChart:
    *   Line Charts for historical trends.
    *   Pie Charts for composition analysis.
    *   Bar Charts for comparison.
*   **Input Validation**: Includes email validation and password strength checking.
*   **Database Integration**: Stores user data and calculation history in a MySQL database.

## Prerequisites

*   **Java Development Kit (JDK)**: Version 21 or higher.
*   **MySQL Server**: For database management.
*   **Libraries**:
    *   `mysql-connector-j` (MySQL JDBC Driver)
    *   `jfreechart` (Charting library)
    *   `jcommon` (JFreeChart dependency)

## Installation and Setup

1.  **Clone the repository** or download the source code.

2.  **Database Setup**:
    *   Install MySQL Server.
    *   Create a database named `mydb`.
    *   Update the database credentials in the source code if necessary. The default configuration expects:
        *   URL: `jdbc:mysql://localhost:3306/mydb`
        *   User: `root`
        *   Password: `tiger`
    *   *Note: You may need to adjust the `Main.java` and `Page/*.java` files to match your local database username and password.*

3.  **Library Configuration**:
    *   Ensure the `Jar` folder contains the necessary `.jar` files:
        *   `mysql-connector-j-9.2.0.jar`
        *   `jfreechart-1.0.19.jar`
        *   `jcommon-1.0.23.jar`

4.  **Compiling the Application**:
    Open a terminal in the project root directory and run:
    ```bash
    javac -cp ".;Jar/jfreechart-1.0.19/lib/jfreechart-1.0.19.jar;Jar/jfreechart-1.0.19/lib/jcommon-1.0.23.jar;Jar/mysql-connector-j-9.2.0.jar" Main.java Page/*.java
    ```

5.  **Running the Application**:
    ```bash
    java -cp ".;Jar/jfreechart-1.0.19/lib/jfreechart-1.0.19.jar;Jar/jfreechart-1.0.19/lib/jcommon-1.0.23.jar;Jar/mysql-connector-j-9.2.0.jar" Main
    ```

## Usage

1.  Launch the application.
2.  Create a new account using the "Create Account" button.
3.  Login with your credentials.
4.  Enter your consumption data (Electricity, Transport, Water, Food).
5.  View your calculated carbon footprint and analyze the charts on the dashboard.

## License

MIT License

Copyright (c) 2025

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
