create database MD04SS05EX01;
use MD04SS05EX01;

create table students
(
    id          int primary key auto_increment,
    name        varchar(100),
    email       varchar(100),
    birthday    DATE,
    averageMark float
);
INSERT INTO students (name, email, birthday, averageMark)
VALUES ('Nguyễn Văn A', 'nguyenvana@example.com', '2000-01-15', 7.5),
       ('Trần Thị B', 'tranthib@example.com', '1999-06-20', 8.2),
       ('Lê Văn C', 'levanc@example.com', '2001-03-10', 6.9),
       ('Phạm Thị D', 'phamthid@example.com', '2000-12-05', 9.0),
       ('Hoàng Văn E', 'hoangvane@example.com', '1998-08-25', 7.8);

delimiter $$
create procedure getAllStudents()
begin
    select * from students;
end $$
delimiter $$

delimiter $$
create procedure addStudent(
    name_in varchar(100),
    email_in varchar(100),
    birthday_in DATE,
    averageMark_in float
)
begin
    insert into students(name, email, birthday, averageMark) VALUES (name_in, email_in, birthday_in, averageMark_in);
end
$$
delimiter $$

delimiter $$
create procedure updateStudent(
    name_in varchar(100),
    email_in varchar(100),
    birthday_in DATE,
    averageMark_in float,
    id_in int
)
begin
    update students
    set name = name_in, email= email_in, birthday= birthday_in, averageMark=averageMark_in
    where id = id_in;
end
$$
delimiter $$

delimiter $$
create procedure getStudent(id_in int)
begin
    select * from students where id = id_in;
end $$
delimiter $$

delimiter $$
create procedure deleteById(id_in int)
begin
    delete from students where id = id_in;
end $$
delimiter $$

delimiter $$
create procedure findByNameOrEmail(key_in varchar(100), sort_by bit)
begin
    declare keyWord varchar(100);
    set keyWord = CONCAT('%', key_in, '%');
    if sort_by = 0 then
    select * from students where name like keyWord or email like keyWord order by id asc ;
    else
        select * from students where name like keyWord or email like keyWord order by id desc ;
        end if ;
end $$
delimiter $$