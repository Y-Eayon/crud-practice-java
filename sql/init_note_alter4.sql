use crud_practice_java_notepad;
alter table note ADD COLUMN user_id BIGINT COMMENT '所属用户id';
-- 此处不设置notnull是因为我已有的数据没有此字段，添加notnull会失败，只能先添加了字段补充内容后才能修改为notnull类型 --
-- 手动通过接口或者直接修改添加用户id后可以设置为notnull
alter table note  modify column user_id BIGINT NOT NULL COMMENT '所属用户id';