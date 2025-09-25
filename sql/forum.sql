# 创建数据库
drop database if exists forum_db;
create database forum_db character set utf8mb4 collate utf8mb4_general_ci;
# 选择数据库
use forum_db;

# 创建表
# 用户表
drop table if exists t_user;
create table t_user (
	id bigint primary key auto_increment comment '编号，主键自增',
    username varchar(20) not null unique comment '用户名，唯一',
    password varchar(32) not null comment '加密后的密码',
    nickname varchar(50) not null comment '昵称',
    phone_num varchar(20) comment '手机号',
    email varchar(50) comment '电子邮箱',
    gender tinyint not null default 2 comment '性别 0女，1男，2保密',
    salt varchar(32) not null comment '为密码加盐',
    avatar_url varchar(255) comment '用户头像路径',
    article_count int not null default 0 comment '发帖数量',
    is_admin tinyint not null default 0 comment '是否管理员 0否，1是',
    remark varchar(1000) comment '备注，自我介绍',
    state tinyint not null default 0 comment '状态 0正常，1禁言',
    delete_state tinyint not null default 0 comment '是否删除，0否，1是',
    create_time datetime not null comment '创建时间，精确到秒',
    update_time datetime not null comment '更新时间，精确到秒'
);

# 版块表
drop table if exists t_board;
create table t_board (
	id bigint primary key auto_increment comment '编号，主键自增',
    name varchar(50) not null comment '版块名',
    article_count int not null default 0 comment '帖子数量',
    sort int not null default 0 comment '排序优先级，升序',
    state tinyint not null default 0 comment '状态 0正常，1禁用',
    delete_state tinyint not null default 0 comment '是否删除，0否，1是',
    create_time datetime not null comment '创建时间，精确到秒',
    update_time datetime not null comment '更新时间，精确到秒'
);

# 帖子表
drop table if exists t_article;
create table t_article (
	id bigint primary key auto_increment comment '编号，主键自增',
    board_id bigint not null comment '编号，主键自增',
    user_id bigint not null comment '发帖人，关联用户编号',
    title varchar(100) not null comment '帖子标题',
    content text not null comment '帖子正文',
    visit_count int not null default 0 comment '访问量',
    reply_count int not null default 0 comment '回复数',
    like_count int not null default 0 comment '点赞数',
    state tinyint not null default 0 comment '状态 0正常，1禁用',
    delete_state tinyint not null default 0 comment '是否删除，0否，1是',
    create_time datetime not null comment '创建时间，精确到秒',
    update_time datetime not null comment '更新时间，精确到秒'
);


# 帖子回复表
drop table if exists t_article_reply;
create table t_article_reply (
	id bigint primary key auto_increment comment '编号，主键自增',
    article_id bigint not null comment '关联帖子编号',
    postUser_id bigint not null comment '楼主用户，关联用户编号',
    reply_id bigint comment '关联回复编号，支持楼中楼',
    reply_user_id bigint comment '楼主下的回复用户编号，支持楼中楼',
    content varchar(500) not null comment '回贴内容',
    like_count int not null comment '回贴内容',
    state tinyint not null default 0 comment '状态 0正常，1禁用',
    delete_state tinyint not null default 0 comment '是否删除，0否，1是',
    create_time datetime not null comment '创建时间，精确到秒',
    update_time datetime not null comment '更新时间，精确到秒'

);

# 站内信表
drop table if exists t_message;
create table t_message (
	id bigint primary key auto_increment comment '编号，主键自增',
    post_user_id bigint not null comment '发送者，关联用户编号',
    receive_user_id bigint not null comment '接收者，关联用户编号',
    content varchar(255) not null comment '内容',
    state tinyint not null default 0 comment '状态 0正常，1禁用',
    delete_state tinyint not null default 0 comment '是否删除，0否，1是',
    create_time datetime not null comment '创建时间，精确到秒',
    update_time datetime not null comment '更新时间，精确到秒'
);

-- 写入版块信息数据
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES
(1, 'Java', 0, 1, 0, 0, '2023-06-25 10:25:55', '2023-06-25 10:25:55');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES
(2, 'C++', 0, 2, 0, 0, '2023-06-25 10:25:56', '2023-06-25 10:25:56');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES
(3, '前端技术', 0, 3, 0, 0, '2023-06-25 10:25:56', '2023-06-25 10:25:56');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES
(4, 'MySQL', 0, 4, 0, 0, '2023-06-25 19:05:22', '2023-06-25 19:05:22');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES (5, '面试宝典', 0, 5, 0, 0, '2023-06-25 19:05:22', '2023-06-25 19:05:22');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES (6, '经验分享', 0, 6, 0, 0, '2023-06-25 19:05:22', '2023-06-25 19:05:22');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES
(7, '招聘信息', 0, 7, 0, 0, '2023-06-25 19:05:22', '2023-06-25 19:05:22');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES (8, '福利待遇', 0, 8, 0, 0, '2023-06-25 19:05:22', '2023-06-25 19:05:22');
INSERT INTO `t_board` (`id`, `name`, `article_count`, `sort`, `state`, `delete_state`, `create_time`, `update_time`) VALUES (9, '灌水区', 0, 9, 0, 0, '2023-06-25 19:05:22', '2023-06-25 19:05:22');
