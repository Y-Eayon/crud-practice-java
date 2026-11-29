create database crud_practice_java_notepad;

use  crud_practice_java_notepad;

create table note(
                     note_id BIGINT PRIMARY KEY  AUTO_INCREMENT comment "主键id",
                     note_name varchar(100) comment "笔记名称",
                     create_time DATETIME comment "创建日期",
                     change_time DATETIME comment "修改日期"
)