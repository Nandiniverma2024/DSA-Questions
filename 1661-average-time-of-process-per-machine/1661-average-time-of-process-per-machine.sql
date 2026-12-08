# Write your MySQL query statement below
select a.machine_id, round(avg(b.timestamp - a.timestamp), 3) as processing_time
from Activity as a
inner join Activity as b
on a.process_id=b.process_id
and a.machine_id=b.machine_id
-- and a.timestamp < b.timestamp
and a.activity_type='start'
and b.activity_type='end'
group by a.machine_id;


-- a.timestamp<b.timestamp
-- a.timestamp => sari start time wali rows le lenge 
-- b.timestamp => sari end time wali rows le lenge 