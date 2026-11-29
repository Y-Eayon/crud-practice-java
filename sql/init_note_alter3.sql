use crud_practice_java_notepad;
 alter table note change note_id id BIGINT AUTO_INCREMENT COMMENT '主键id';
 alter table note change note_name name varchar(100)  COMMENT '笔记名称';
 alter table note change note_content content TEXT  COMMENT '笔记内容';