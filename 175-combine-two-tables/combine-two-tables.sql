-- Write your PostgreSQL query statement below
Select firstName,lastName,city,state from Person Left JOIN Address on Person.personId = Address.personId;