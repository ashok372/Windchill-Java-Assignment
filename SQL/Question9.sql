-- Question 9
-- Part Table Design

-- Create Database

CREATE DATABASE Windchill_Assignment;
GO

-- Use Database

USE Windchill_Assignment;
GO

---------------------------------------------------

-- Create WT_PART Table

CREATE TABLE WT_PART
(
    PART_ID INT PRIMARY KEY,

    PART_NUMBER VARCHAR(20) UNIQUE NOT NULL,

    PART_NAME VARCHAR(100) NOT NULL,

    REVISION CHAR(1) NOT NULL,

    LIFECYCLE_STATE VARCHAR(20) NOT NULL,

    CREATED_BY VARCHAR(50) NOT NULL,

    CREATED_DATE DATETIME NOT NULL,

    MODIFIED_DATE DATETIME
);

---------------------------------------------------

-- Insert Sample Data

INSERT INTO WT_PART
(PART_ID, PART_NUMBER, PART_NAME, REVISION, LIFECYCLE_STATE, CREATED_BY, CREATED_DATE, MODIFIED_DATE)
VALUES
(1,'P001','Battery Assembly','A','RELEASED','Ashok',GETDATE(),GETDATE()),
(2,'P002','Battery Cell','A','RELEASED','Ashok',GETDATE(),GETDATE()),
(3,'P003','Battery Cover','A','INWORK','Rahul',GETDATE(),GETDATE()),
(4,'P004','Wiring Harness','B','UNDER_REVIEW','John',GETDATE(),GETDATE()),
(5,'P005','Connector','A','RELEASED','Ashok',GETDATE(),GETDATE()),
(6,'P006','Mounting Bracket','A','INWORK','Rahul',GETDATE(),GETDATE());

---------------------------------------------------

-- Verify Data

SELECT *
FROM WT_PART;