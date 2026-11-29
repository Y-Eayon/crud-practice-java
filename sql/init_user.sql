use crud_practice_java_notepad;
create table user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户id',
    nickname varchar(6) not null COMMENT '昵称',
    sex varchar(1) not null COMMENT '性别',
    birthday DATE COMMENT '出生日期',
    username varchar(20) not null unique KEY comment '用户名',
    password varchar(60) not null comment '密码',
    create_time DATETIME not null  comment '创建时间',
    change_time DATETIME not null comment '更新时间'

)