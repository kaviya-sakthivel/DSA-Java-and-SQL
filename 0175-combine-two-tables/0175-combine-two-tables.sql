# Write your MySQL query stat
select
p.firstname,
p.lastname,
a.city,
a.state
From Person as p
Left join Address as a
on p.personId=a.personId;