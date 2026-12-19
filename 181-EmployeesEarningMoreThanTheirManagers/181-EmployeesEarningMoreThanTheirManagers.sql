-- Last updated: 19/12/2026, 21:43:20

        select e.name as "employee" from employee as e join employee as m on e.managerid = m.id where e.salary > m.salary;