-- 此修改目的是为了给userId添加索引，并且了解前后区别 --
USE crud_practice_java_notepad;
-- 先进行explain查看未建索引时的结果 --
EXPLAIN SELECT id,name,create_time,change_time,content from note where user_id = 3;

-- 1	select——type = SIMPLE	table = note		type = ALL		row = 3	33.33	extra = Using where --

-- 给userId字段建立索引 --

ALTER table note ADD INDEX idx_note_user_id(user_id);

EXPLAIN SELECT id,name,create_time,change_time,content from note where user_id = 3;

-- type变为了ref，ref是const，Extra为null意味着没有在根据索引拿到数据后进行额外操作直接返回 --