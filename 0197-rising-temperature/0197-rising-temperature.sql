# Write your MySQL query statement below
select w1.id
from Weather as w1, Weather as w2
where datediff(w1.recordDate, w2.recordDate)=1
and w1.temperature > w2.temperature

-- w1 -> represent today's temperature
-- w2 -> represent yesterday's temperature