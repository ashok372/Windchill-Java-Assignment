-- Question 10
-- SQL Queries for WT_PART

-- Fetch all released parts

-- Released Parts

SELECT *
FROM WT_PART
WHERE LIFECYCLE_STATE='RELEASED';

---------------------------------------------------

-- Parts created by Ashok

SELECT *
FROM WT_PART
WHERE CREATED_BY='Ashok';

---------------------------------------------------

-- Latest 10 created parts

SELECT TOP 10 *
FROM WT_PART
ORDER BY CREATED_DATE DESC;

---------------------------------------------------

-- Count by Lifecycle State

SELECT
LIFECYCLE_STATE,
COUNT(*) AS TotalParts
FROM WT_PART
GROUP BY LIFECYCLE_STATE;git --version