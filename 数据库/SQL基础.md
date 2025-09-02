# SQL基础

>   以下内容来自【学通4种数据库SQL语言（MySQL、Oracle、SQL Server和PostgreSQL）】 https://www.bilibili.com/video/BV1wK411B7jD/?share_source=copy_web&vd_source=8d7483a73a7acbdf6dddd1b67990a7fe
>
>   涵盖了常见的后端增删改查操作，能覆盖大部分的工作场景。

## sql环境

```sql
-- 创建部门表
drop table job_history;
drop table employees;
drop table departments;
create table departments(
  deptno  int primary key,
  dname varchar(12) not null,
  managerno int,
  loc varchar(10)
)CHARACTER SET utf8;
-- 向部门表中插入记录
insert into departments values(1,'开发部',2,'一楼');
insert into departments values(2,'测试部',3,'二楼');
insert into departments values(3,'销售部',8,'一楼');
insert into departments values(4,'新业务部',null,'二楼');
-- 创建员工表
create table employees(
  empno int primary key ,
  name char(10) not null,
  deptno int,
  email varchar(20),
  hiredate date,
  salary numeric(8, 2) default 8000.00,
  FOREIGN KEY(deptno) REFERENCES departments(deptno)
)CHARACTER SET utf8;
-- 向员工表中插入记录
insert into employees values(1,'周福生',NULL,'zhou@gmail.com','2000-12-02',90000.00);
insert into employees values(2,'王五',1,'wangsu@gmail.com','2013-01-03',9100.00);
insert into employees values(3,'李四',2,'lisi@qq.com','2021-02-10',13900.00);
insert into employees values(4,'赵六',1,'zhaoliu@qq.com','2022-12-1',15000.00);
insert into employees values(5,'李明',1,'liming@qq.com','2004-09-11',25200.00);
insert into employees values(6,'孙军',2,'sunjun@163.com','2016-05-22',9700.00);
insert into employees values(7,'钱杰',3,'qianjie@outlook.com','2013-07-22',8900.00);
insert into employees values(8,'程娟',3,'chengjuan@gmail.com','2013-07-22',14900.00);
insert into employees values(9,'赵卫华',1,'zhaoweihua@gmail.com','2009-11-12',21900.00);
-- 创建岗位历史表
create table job_history(
  empno int,
  start_date date,
  end_date date,
  deptno int,
  PRIMARY KEY(empno,start_date),
  FOREIGN KEY(empno) REFERENCES employees(empno)
)CHARACTER SET utf8;
-- 向岗位历史表中插入数据
insert into job_history values(2,'2013-01-03','2015-12-31',3);
insert into job_history values(2,'2016-01-01','2018-12-31',2);
insert into job_history values(3,'2015-01-01','2017-12-31',2);
insert into job_history values(4,'2010-01-01','2015-12-31',1);
insert into job_history values(5,'2015-06-30','2016-12-31',2);
insert into job_history values(9,'2009-11-12','2010-12-31',1);
commit;
select * from departments;
select * from employees; 
select * from job_history;
```

## 字段colum

> 查询时指定需要的字段

```sql
SELECT * FROM employees;
SELECT empno, name, deptno, email, hiredate, salary FROM employees;
select name, (salary+1000)*12 as anual_salary from employees;
select name, (salary+1000)*12 anual_salary from employees;
```

### 关于字段的查询

`select * from table_name;`

> 在开发环境中, 二维表的字段数量是动态的, 在业务中, 使用select * 不严谨, 所以在开发中要将所有的字段都列出来, 避免数据库更新后产生多余的查询.

对于字段为empno, name, deptno, email, hiredate, salar的一张表, 应该使用

```sql
SELECT empno, name, deptno, email, hiredate, salary FROM employees;
```

而不是

```sql
SELECT * FROM employees;
```

## 字段的别名

> 顾名思义, 别名就是使用自定的名称从查询结果中代替表中的某一字段名;

语法: 

`select name, (salary+1000)*12 as anual_salary from employees;` 

在字段名后添加as即可为此字段设置别名, 也可以简写去掉as直接在字段名后设置别名

`select name, (salary+1000)*12 anual_salary from employees;`

在使用别名时, 若别名有空格, 中文, 数据库关键词, 特殊字符(%, +, / 等)时, 需将别名用双引号包含, ""

### 练习

查询员工号, 月薪和14薪

```sql
SELECT empno AS "员工号", salary AS "月薪", salary*14 AS "14薪" FROM employees;
员工号|月薪 |14薪 |
---+--------+----------+
 1|90000.00|1260000.00|
 2| 9100.00| 127400.00|
 3|13900.00| 194600.00|
 4|15000.00| 210000.00|
 5|25200.00| 352800.00|
 6| 9700.00| 135800.00|
 7| 8900.00| 124600.00|
 8|14900.00| 208600.00|
 9|21900.00| 306600.00|
```

## DISTINCT去重复值

在查询时, 如果只关心值, 而不需了解值的个数, 可以使用DISTINCT去除重复值

语法 : 在去重的字段前加 DISTINCT 

例如 : 

```sql
SELECT deptno FROM employees;
deptno|
------+
      |
     1|
     1|
     1|
     1|
     2|
     2|
     3|
     3|
```

```sql
SELECT DISTINCT deptno FROM employees;
deptno|
------+
      |
     1|
     2|
     3|
```

## WHERE条件过滤

| 运算符   | 说明   |
| ----- | ---- |
| =     | 等于   |
| !=或<> | 不等于  |
| >     | 大于   |
| <     | 小于   |
| >=    | 大于等于 |
| <=    | 小于等于 |

例如 : 

```sql
select 1 where 1=1;

select 1 where 1=0;

select name, salary, hire_date from employess where hire_date < '2010-01-01';
```

### 练习

查询入职时间在2010年以前的员工的姓名, 工资和增加10%的工资

```sql
SELECT name, salary, salary*1.1 AS "update salary", hiredate FROM employees WHERE hiredate < '2010-01-01';
name|salary  |update salary|hiredate  |
----+--------+-------------+----------+
周福生 |90000.00|    99000.000|2000-12-02|
李明  |25200.00|    27720.000|2004-09-11|
赵卫华 |21900.00|    24090.000|2009-11-12|
```

## AND OR NOT 逻辑运算符

AND OR NOT 可以在where子句中添加逻辑运算,查询更复杂的条件

例如 : 

```sql
SELECT name,salary, hiredate FROM employees WHERE hiredate < "2010-01-01" AND salary >10000;
name|salary  |hiredate  |
----+--------+----------+
周福生 |90000.00|2000-12-02|
李明  |25200.00|2004-09-11|
赵卫华 |21900.00|2009-11-12| 
SELECT name,salary, hiredate FROM employees WHERE hiredate < "2010-01-01" OR salary >10000;
name|salary  |hiredate  |
----+--------+----------+
周福生 |90000.00|2000-12-02|
李四  |13900.00|2021-02-10|
赵六  |15000.00|2022-12-01|
李明  |25200.00|2004-09-11|
程娟  |14900.00|2013-07-22|
赵卫华 |21900.00|2009-11-12|
```

sql逻辑运算符的优先级顺序为：

* **NOT** 或者 **!** 

* **AND** 或者 **&&** 

* **OR** 或者 **||** 

例如 :

```sql
SELECT * FROM employees WHERE deptno = 3 OR salary >10000 AND hiredate > '2015-01-01';
empno|name|deptno|email              |hiredate  |salary  |
-----+----+------+-------------------+----------+--------+
    3|李四  |     2|lisi@qq.com        |2021-02-10|13900.00|
    4|赵六  |     1|zhaoliu@qq.com     |2022-12-01|15000.00|
    7|钱杰  |     3|qianjie@outlook.com|2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22|14900.00| 
SELECT * FROM employees WHERE deptno = 3 OR (salary >10000 AND hiredate > '2015-01-01');
empno|name|deptno|email              |hiredate  |salary  |
-----+----+------+-------------------+----------+--------+
    3|李四  |     2|lisi@qq.com        |2021-02-10|13900.00|
    4|赵六  |     1|zhaoliu@qq.com     |2022-12-01|15000.00|
    7|钱杰  |     3|qianjie@outlook.com|2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22|14900.00|
```

两次查询结果相同, 因为and的优先级高于or

NOT 使用not可以对not后面的内容取反

```sql
SELECT * FROM employees WHERE NOT (deptno=3 OR salary>=10000);
empno|name|deptno|email           |hiredate  |salary |
-----+----+------+----------------+----------+-------+
    2|王五  |     1|wangsu@gmail.com|2013-01-03|9100.00|
    6|孙军  |     2|sunjun@163.com  |2016-05-22|9700.00| 
SELECT * FROM employees WHERE deptno!=3 AND salary<10000;
empno|name|deptno|email           |hiredate  |salary |
-----+----+------+----------------+----------+-------+
    2|王五  |     1|wangsu@gmail.com|2013-01-03|9100.00|
    6|孙军  |     2|sunjun@163.com  |2016-05-22|9700.00|
```

### 练习

写出符合以下条件的sql(用not和不用not)

部门号不是3**并且**工资不大于15000

```sql
SELECT * FROM employees WHERE deptno != 3 AND salary <=15000;
SELECT * FROM employees WHERE NOT (deptno = 3 OR  salary > 15000)
empno|name|deptno|email           |hiredate  |salary  |
-----+----+------+----------------+----------+--------+
    2|王五  |     1|wangsu@gmail.com|2013-01-03| 9100.00|
    3|李四  |     2|lisi@qq.com     |2021-02-10|13900.00|
    4|赵六  |     1|zhaoliu@qq.com  |2022-12-01|15000.00|
    6|孙军  |     2|sunjun@163.com  |2016-05-22| 9700.00|;
```

## IN匹配多个值

IN 操作符允许您在 WHERE 子句中规定多个值。

例如 :    

```sql
select 1 where 1 in (1,2);
```

也可以用or实现这种逻辑

```sql
select 1 where 1=1 or 1=2;
```

## BEWTEEN指定范围

> BETWEEN 操作符选取介于两个值之间的数据范围内的值。这些值可以是数值、文本或者日期

例如 :

```sql
SELECT name, hiredate FROM employees WHERE hiredate BETWEEN "2013-01-01" AND "2013-12-31";
```

也可以用运算符实现

```sql
SELECT name, hiredate FROM employees WHERE hiredate >= "2013-01-01" AND hiredate <="2013-12-31";
```

也可以使用not获取between的补集

```sql
SELECT name, hiredate FROM employees WHERE hiredate NOT BETWEEN "2013-01-01" AND "2013-12-31";
```

### 练习

使用BETWEEN查询工资在10000到15000之间的员工

```sql
SELECT * FROM employees WHERE salary  BETWEEN 10000 AND 15000;
empno|name|deptno|email              |hiredate  |salary  |
-----+----+------+-------------------+----------+--------+
    3|李四  |     2|lisi@qq.com        |2021-02-10|13900.00|
    4|赵六  |     1|zhaoliu@qq.com     |2022-12-01|15000.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22|14900.00|
```

----5月18日

## LIKE匹配字符串

> LIKE 操作符用于在 WHERE 子句中搜索列中的指定模式。通常与通配符结合使用.

| 通配符                     | 功能             |
| ----------------------- | -------------- |
| %                       | 代替任意个字符, 0~无穷  |
| _                       | 一个下划线代表一个任意字符  |
| [charlist]              | 字符列表内任意单个字符    |
| [^charlist]或[!charlist] | 不在字符列表内的任意单个字符 |

使用通配符时，必须使用 **like** 关键字，而且要注意以下几点：

* 注意大小写，MySQL默认配置是不区分大小写的，但是有些情况下可能会区分。
* 注意尾部空格，% 通配符不能匹配空格。
* 注意NULL值，% 通配符不能匹配NULL值。
* 不要过度使用通配符，如果其他操作符能达到相同的目的，应该使用其他操作符。
* 不要把通配符用在搜索模式的开始处（最左侧），因为这样会导致全表扫描，搜索起来是最慢的。
* 如果数据中有 % 或 _ 等符号，需要用 **escape** 关键字进行转义。

例如 :

```sql
SELECT * FROM employees e WHERE name LIKE "李%";
empno|name|deptno|email        |hiredate  |salary  |
-----+----+------+-------------+----------+--------+
    3|李四  |     2|lisi@qq.com  |2021-02-10|13900.00|
    5|李明  |     1|liming@qq.com|2004-09-11|25200.00|
SELECT * FROM employees e WHERE name LIKE "___";
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    1|周福生 |      |zhou@gmail.com      |2000-12-02|90000.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|21900.00|
```

## ORDER BY ESC DESC排序

> 默认按照升序对记录进行排序。如果需要按照降序对记录进行排序，您可以使用 DESC 关键字。
> 
> * **ASC**：表示按升序排序。
> * **DESC**：表示按降序排序。

例如 : 

```sql
SELECT * FROM employees e ORDER BY empno ;
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    1|周福生 |      |zhou@gmail.com      |2000-12-02|90000.00|
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 9100.00|
    3|李四  |     2|lisi@qq.com         |2021-02-10|13900.00|
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01|15000.00|
    5|李明  |     1|liming@qq.com       |2004-09-11|25200.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 9700.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22|14900.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|21900.00| 
SELECT * FROM employees e ORDER BY deptno DESC ,salary ASC ;
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22|14900.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 9700.00|
    3|李四  |     2|lisi@qq.com         |2021-02-10|13900.00|
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 9100.00|
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01|15000.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|21900.00|
    5|李明  |     1|liming@qq.com       |2004-09-11|25200.00|
    1|周福生 |      |zhou@gmail.com      |2000-12-02|90000.00|
```

### 练习

按照部门升序和入职日期降序查询员工

```sql
SELECT * FROM employees e ORDER BY deptno ASC ,hiredate DESC ;
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01|15000.00|
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 9100.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|21900.00|
    5|李明  |     1|liming@qq.com       |2004-09-11|25200.00|
    3|李四  |     2|lisi@qq.com         |2021-02-10|13900.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 9700.00|
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|90000.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22|14900.00| 
```

## NULL 值

> sql中的null值是指在表中的某个字段没有值的情况。如果一个字段是可选的，那么我们可以在不向该字段添加值的情况下插入新记录或更新已有的记录。这意味着该字段将以null值保存。
> 
> null值的处理方式与其他值不同。null用作未知的或不适用的值的占位符
> 
> 我们不能使用比较运算符来测试null值，比如 =、< 或 <>。我们必须使用 **is null** 和 **is not null** 操作符。
> 
> 注意事项：
> 
> * null值与零值, 空格 和空字符串""不同。一个字段为空格并不意味着它是null。
> * null值会影响一些函数和运算的结果，比如count()、<col> != <value>、null + 1 等。
> * 如果数据中有null值，我们应该注意处理它们，避免出现错误或异常。

例如 : 

```sql
SELECT 1+NULL ;
1+NULL|
------+
      | 
SELECT 1-NULL ;
1-NULL|
------+
      | 
```

在示例的两个查询中, null不管是+1还是-1, 其结果都为null.

```sql
INSERT INTO employees (empno,name) VALUES(18,'刘德华');
empno|name|deptno|email|hiredate|salary |
-----+----+------+-----+--------+-------+
   18|刘德华 |      |     |        |8000.00| 
INSERT INTO employees (empno,name,salary) VALUES(19,'郭富城', NULL);
mpno|name|deptno|email|hiredate|salary|
----+----+------+-----+--------+------+
  19|郭富城 |      |     |        |      |
```

在上面两个示例中, 不指定salary的值在数据插入时取默认值8000

而指定salary为null 时, salary的值为null

```sql
SELECT * FROM employees WHERE salary IS NULL; 
empno|name|deptno|email|hiredate|salary|
-----+----+------+-----+--------+------+
   19|郭富城 |      |     |        |      | 
SELECT * FROM employees WHERE salary IS NOT NULL; 
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|90000.00|
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 9100.00|
    3|李四  |     2|lisi@qq.com         |2021-02-10|13900.00|
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01|15000.00|
    5|李明  |     1|liming@qq.com       |2004-09-11|25200.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 9700.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22|14900.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|21900.00|
   18|刘德华 |      |                    |          | 8000.00| 
DELETE FROM employees WHERE empno = 18 OR empno =19;
```

在上面两个查询中可以看到, 判断字段是否为null时, 采取的操作符时is null和is not null

因为

```sql
SELECT * FROM employees WHERE NULL = NULL;
empno|name|deptno|email|hiredate|salary|
-----+----+------+-----+--------+------+

SELECT * FROM employees WHERE NULL != NULL;
empno|name|deptno|email|hiredate|salary|
-----+----+------+-----+--------+------+;
```

可以看到, 当判断条件为null = null时, 查询结果为空, 判断条件为null != null时, 查询结果也为空, 说明 null等于null和null不等null都是不正确的

## NOT IN细节

有一个需求 : 查询没有员工的部门

有一种做法 :

```sql
-- 首先添加一个部门, 此时部门没有员工
INSERT INTO departments (deptno,dname) VALUES (5,'Operation');
-- 查询没有员工的部门
SELECT deptno ,dname FROM departments d WHERE d.deptno NOT IN (SELECT e.deptno FROM employees e);
deptno|dname    |
------+---------+
     4|新业务部     |
     5|Operation| 
-- 向用户表插入一个没有部门的员工 
INSERT INTO employees (empno,name,deptno) VALUES(18,'刘德华',NULL);
-- 此时再进行查询
SELECT deptno ,dname FROM departments d WHERE d.deptno NOT IN (SELECT e.deptno FROM employees e);
deptno|dname|
------+-----+  
-- 发现没有员工的部门为空
-- 导致这种情况的原因----NOT IN 后面的集合包含null值, 而deptno正好也为null, 此时这个查询出现了bug
```

### 练习

用两种方法解决这种错误

方案1 :

```sql
SELECT deptno ,dname FROM departments d WHERE 
d.deptno NOT IN (SELECT e.deptno FROM employees e WHERE deptno IS NOT NULL );
deptno|dname    |
------+---------+
     4|新业务部     |
     5|Operation|
```

这种方法在IN后面的集合中排除了NULL值

```sql
SELECT deptno,dname FROM departments d 
WHERE NOT EXISTS (SELECT 1 FROM employees e WHERE d.deptno=e.deptno);
deptno|dname    |
------+---------+
     4|新业务部     |
     5|Operation| 
```

这种方法在子查询里面添加了一个条件判断, 

exists运算符可以连接子查询，用来判断子查询是否有返回的结果，如果有结果返回则为真，否则为假。如果exists为真，就会继续执行外查询中的sql；如果exists为假，就不会返回任何结果

```sql
SELECT deptno ,dname FROM departments d WHERE d.deptno NOT IN (SELECT IFNULL(e.deptno,0) FROM employees e);
deptno|dname    |
------+---------+
     4|新业务部     |
     5|Operation| 
```

这种方法是替换, 将结果中的null替换为0, 避免null和null产生匹配

## UPDATE 更新数据

> update 用于更新表中的字段值, 

例如 : 

```sql
UPDATE employees SET deptno = 3 WHERE empno = 3;
UPDATE employees SET deptno = 3 , salary = salary + 1000 WHERE empno = 3;
UPDATE employees SET salary = DEFAULT WHERE empno = 3;
```

一共3个要素, 1.指定表名 2.指定字段和的值. 3. 修改条件指定要修改的行

## 在UPDATE中使用子查询

需求, 把员工号为2的经理的下属的工资增加1000元

```sql
SELECT * FROM employees;
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|90000.00|
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 9100.00|
    3|李四  |     3|lisi@qq.com         |2021-02-10| 8000.00|
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01|15000.00|
    5|李明  |     1|liming@qq.com       |2004-09-11|25200.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 9700.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22| 8900.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22|14900.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|21900.00|
   18|刘德华 |      |                    |          | 8000.00| 
SELECT * FROM departments;
deptno|dname    |managerno|loc|
------+---------+---------+---+
     1|开发部      |        2|一楼 |
     2|测试部      |        3|二楼 |
     3|销售部      |        8|一楼 |
     4|新业务部     |         |二楼 |
     5|Operation|         |   |
```

经过查询, 可以发现, 通过员工表并不能直接查询经理 ;

只能间接地从部门表获取经理号, 再从员工表获取部门号, 从而获取经理号;

我们可以使用两条sql语句完成这个操作 ;

首先查询经理号为2的部门;

```sql
SELECT deptno FROM departments d WHERE managerno = 2;
deptno|
------+
     1|
```

然后更新属于这个部门的员工的工资;

```sql
UPDATE salary = salary+1000 FROM employees WHERE deptno = 1;
```

这种写法并不专业, 我们可以使用子查询获取这种间接关系从而直接更新 :

```sql
UPDATE employees SET salary = salary + 1000 
    WHERE deptno = (SELECT deptno FROM departments WHERE managerno = 2);
```

查询结果只有一条时, 可以使用等号, 而如果查询结果有多条时, 只能用in

```sql
UPDATE employees SET salary = saary + 1000 
    WHERE deptno IN (SELECT deptno FROM departments WHERE managerno = 2 OR managerno = 3);
```

sql中的update是一种很危险的操作, 稍有失误就容易使表中的数据出现错误. 

在开发中可以使用得出既定结果的sql语句, 查看查询结果是否和我们想要的结果相同;

若相同改为update语句即可

```sql
SELECT empno, name, deptno, email, hiredate, salary + 1000 FROM employees e
    WHERE e.deptno IN (SELECT deptno FROM departments WHERE managerno = 2 OR managerno = 3);
```

### 练习

给所有的经理的工资上涨10%

难点 : 工资在employees表中, 但这个表中看不出哪个员工是经理, 需要到department表中查找经理的员工号

```sql
UPDATE employees SET salary = salary * 1.1 
    WHERE empno IN (SELECT empno FROM departments WHERE managerno IS NOT NULL);
```

在此需将子查询中的NULL排除, 避免将没有部门的员工的工资上涨.

## DELETE 删除数据

> DELETE用于从表中删除数据, DELETE的执行流程是将符合条件的数据一条一条地删除

例如 : 

```sql
DELETE FROM employess WHERE empno = 9;
```

### 使用TRUNCATE删除全表

在删除全部数据时, 我们除了使用DELETE之外, 也可以使用TRUNCATE删除表里的全部数据;

这两个关键字的区别如下:

* delete属于**DML**（数据操作语言），可以删除表中的部分或全部数据，支持**where**条件和**事务**，但是效率较低，不会释放空间。
* truncate属于**DDL**（数据定义语言），只能删除表中的全部数据，不支持**where**条件和**事务**，但是效率较高，会释放空间.

如果删除某张表的全部数据, 使用TRUNCATE无疑比DELETE效率更高, 但TRUNCATE只能在全表删除时使用;

语法对比 :

```sql
DELETE FROM employees ;
TRUNCATE TABLE employees;
```

## DELETE中的子查询

需求 : 删除2号经理及其下属

不使用子查询 

首先查出2号经理及其下属的部门

```sql
SELECT deptno FROM departments d WHERE d.managerno = 2;
```

然后删除属于这个部门的员工

```sql
DELETE FROM employees WHERE deptno = 1;
```

使用子查询

```sql
DELETE FROM employees WHERE deptno = 
(SELECT deptno FROM departments d WHERE d.managerno = 2);
```

## 传统的多表连接的方法

需求 : 查出员工对应的部门名

```sql
DESC employees ;
Field   |Type        |Null|Key|Default|Extra|
--------+------------+----+---+-------+-----+
empno   |int(11)     |NO  |PRI|       |     |
name    |char(10)    |NO  |   |       |     |
deptno  |int(11)     |YES |MUL|       |     |
email   |varchar(20) |YES |   |       |     |
hiredate|date        |YES |   |       |     |
salary  |decimal(8,2)|YES |   |8000.00|     | 

DESC departments;
Field    |Type       |Null|Key|Default|Extra|
---------+-----------+----+---+-------+-----+
deptno   |int(11)    |NO  |PRI|       |     |
dname    |varchar(12)|NO  |   |       |     |
managerno|int(11)    |YES |   |       |     |
loc      |varchar(10)|YES |   |       |     |
```

通过查看表结构可以发现, 在employees表中没有部门名这个字段, 部门名这个字段在departments表中

要查询出员工对应的部门名, 我们要使用连接.

直接连接 : 

```sql
SELECT * FROM employees e ,departments d ;
empno|name|deptno|email               |hiredate  |salary   |deptno|dname    |managerno|loc|
-----+----+------+--------------------+----------+---------+------+---------+---------+---+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|     1|开发部      |        2|一楼 |
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|     2|测试部      |        3|二楼 |
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|     3|销售部      |        8|一楼 |
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|     4|新业务部     |         |二楼 |
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|     5|Operation|         |   |
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|     1|开发部      |        2|一楼 |
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|     2|测试部      |        3|二楼 |
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|     3|销售部      |        8|一楼 |
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|     4|新业务部     |         |二楼 |
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|     5|Operation|         |   |
    3|李四  |     3|lisi@qq.com         |2021-02-10|  8800.00|     1|开发部      |        2|一楼 |
    3|李四  |     3|lisi@qq.com         |2021-02-10|  8800.00|     2|测试部      |        3|二楼 |
    3|李四  |     3|lisi@qq.com         |2021-02-10|  8800.00|     3|销售部      |        8|一楼 |
    3|李四  |     3|lisi@qq.com         |2021-02-10|  8800.00|     4|新业务部     |         |二楼 |
......
```

直接连接这两张表, 我们发现第一张表的每一个字段都和第二张表的每一个字段进行的连接, 组成了一个笛卡尔集. 

通过观察发现, 这并不是我们想要的结果, employees表中的每一行都重复出现了4次, 并且只有其中一行是期望得到的数据. 

所以我们要使用条件, 有目的地进行连接

```sql
SELECT * FROM employees e ,departments d WHERE e.deptno = d.deptno ;
empno|name|deptno|email               |hiredate  |salary   |deptno|dname|managerno|loc|
-----+----+------+--------------------+----------+---------+------+-----+---------+---+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|     2|测试部  |        3|二楼 |
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|     1|开发部  |        2|一楼 |
    3|李四  |     3|lisi@qq.com         |2021-02-10|  8800.00|     3|销售部  |        8|一楼 |
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01| 20900.00|     1|开发部  |        2|一楼 |
    5|李明  |     1|liming@qq.com       |2004-09-11| 32120.00|     1|开发部  |        2|一楼 |
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 11770.00|     2|测试部  |        3|二楼 |
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22|  9790.00|     3|销售部  |        8|一楼 |
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22| 16390.00|     3|销售部  |        8|一楼 |
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12| 28490.00|     1|开发部  |        2|一楼 |
```

上面的查询得出了我们想要的结果, 可以看出来, 相比上面的连接, 我们使用了WHERE子句过滤了deptno不相等的结果, 从而得出了正确答案.

如果只想查看员工名和部门名, 只需在SELECT后面指定这两个字段即可.

```sql
SELECT name,dname FROM employees e ,departments d WHERE e.deptno = d.deptno ;
name|dname|
----+-----+
周福生 |测试部  |
王五  |开发部  |
李四  |销售部  |
赵六  |开发部  |
李明  |开发部  |
孙军  |测试部  |
钱杰  |销售部  |
程娟  |销售部  |
赵卫华 |开发部  |
```

如果要带上部门号则

```sql
SELECT name,dname,deptno FROM employees e ,departments d WHERE e.deptno = d.deptno;
Error occurred during SQL query execution

原因：
 SQL 错误 [1052] [23000]: Column 'deptno' in field list is ambiguous
```

此时我们发现, 查询报错了

depton 有歧义, 原来是因为表employees和表departments都有deptno字段, 但sql并不知道要显示哪张表的deptno, 所以报错, 此时我们需要在字段中指定要查询哪张表中的的deptno

```sql
SELECT name,dname,e.deptno FROM employees e ,departments d WHERE e.deptno = d.deptno;
-- 或
SELECT name,dname,d.deptno FROM employees e ,departments d WHERE e.deptno = d.deptno;

name|dname|deptno|
----+-----+------+
周福生 |测试部  |     2|
王五  |开发部  |     1|
李四  |销售部  |     3|
赵六  |开发部  |     1|
李明  |开发部  |     1|
孙军  |测试部  |     2|
钱杰  |销售部  |     3|
程娟  |销售部  |     3|
赵卫华 |开发部  |     1|
```

这样就能消除歧义

### 练习

需求 : 查询员工的姓名, 部门名, 入职时间, 离职时间

此查询需连接3张表, 

```sql
SELECT e.name, d.dname, j.start_date ,j.end_date 
FROM employees e ,departments d ,job_history j 
WHERE e.empno = j.empno AND d.deptno =j.deptno ;

name|dname|start_date|end_date  |
----+-----+----------+----------+
王五  |销售部  |2013-01-03|2015-12-31|
王五  |测试部  |2016-01-01|2018-12-31|
李四  |测试部  |2015-01-01|2017-12-31|
赵六  |开发部  |2010-01-01|2015-12-31|
李明  |测试部  |2015-06-30|2016-12-31|
赵卫华 |开发部  |2009-11-12|2010-12-31|
```

## INNER JOIN 内连接

上个例子中的 查出员工对应的部门名 使用了传统的多表连接方法, 这种查询可以使用内连接实现

```sql
SELECT e.name, d.dname, e.deptno FROM employees e INNER JOIN departments d ON e.deptno=d.deptno;
name|dname|deptno|
----+-----+------+
周福生 |测试部  |     2|
王五  |开发部  |     1|
李四  |销售部  |     3|
赵六  |开发部  |     1|
李明  |开发部  |     1|
孙军  |测试部  |     2|
钱杰  |销售部  |     3|
程娟  |销售部  |     3|
赵卫华 |开发部  |     1|
```

因为连接方式很多, 默认使用的是INNER JOIN 内连接. 所以 INNER JOIN 关键字也可以使用 JOIN 简写代替. 

```sql
SELECT e.name, d.dname, e.deptno FROM employees e JOIN departments d ON e.deptno=d.deptno;
```

查询 : 员工名和员工的工作历史信息

```sql
SELECT j.*, e.name FROM employees e JOIN job_history j ON e.empno = j.empno ;
empno|start_date|end_date  |deptno|name|
-----+----------+----------+------+----+
    2|2013-01-03|2015-12-31|     3|王五  |
    2|2016-01-01|2018-12-31|     2|王五  |
    3|2015-01-01|2017-12-31|     2|李四  |
    4|2010-01-01|2015-12-31|     1|赵六  |
    5|2015-06-30|2016-12-31|     2|李明  |
    9|2009-11-12|2010-12-31|     1|赵卫华 |
```

### 练习

在上一次查询中, 使用了传统的方式连接3张表, 这里我们用INNER JOIN实现一遍.

需求 : 使用内连接查询员工的姓名, 部门名, 入职时间, 离职时间

```sql
SELECT e.name, d.dname, j.start_date, j.end_date FROM job_history j JOIN mployees e ,departments d ON j.empno = e.empno , j.deptno = d.deptno;
    Error occurred during SQL query execution
SQL 错误 [1064] [42000]: You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near 'ON j.empno = e.empno , j.deptno = d.deptno' at line 1cchan
```

 尝试使用传统连接的方式在 JOIN 后面写要连接的两张表, 在 ON 后面写两张表的连接条件

```sql
SELECT e.name, d.dname, j.start_date, j.end_date FROM job_history j JOIN employees e ,departments d ON j.empno = e.empno , j.deptno = d.deptno;
    Error occurred during SQL query execution
SQL 错误 [1064] [42000]: You have an error in your SQL syntax; check the manual that corresponds to your MySQL server version for the right syntax to use near 'ON j.empno = e.empno , j.deptno = d.deptno' at line 1

SELECT e.name, d.dname, j.start_date, j.end_date FROM job_history j 
    JOIN employees e ON j.empno = e.empno 
    JOIN departments d ON j.deptno = d.deptno;
name|dname|start_date|end_date  |
----+-----+----------+----------+
王五  |销售部  |2013-01-03|2015-12-31|
王五  |测试部  |2016-01-01|2018-12-31|
李四  |测试部  |2015-01-01|2017-12-31|
赵六  |开发部  |2010-01-01|2015-12-31|
李明  |测试部  |2015-06-30|2016-12-31|
赵卫华 |开发部  |2009-11-12|2010-12-31|
```

TODO

可以发现, 这种语法是错误的, 因为 INNER JOIN 是一种二元操作符, 它需要两个表作为输入, 然后输出一个新的表. 

如果要连接多个表，可以使用多个 INNER JOIN 语句

```sql
SELECT e.name, d.dname, j.start_date, j.end_date FROM job_history j 
    JOIN employees e ON j.empno = e.empno 
    JOIN departments d ON j.deptno = d.deptno;
name|dname|start_date|end_date  |
----+-----+----------+----------+
王五  |销售部  |2013-01-03|2015-12-31|
王五  |测试部  |2016-01-01|2018-12-31|
李四  |测试部  |2015-01-01|2017-12-31|
赵六  |开发部  |2010-01-01|2015-12-31|
李明  |测试部  |2015-06-30|2016-12-31|
赵卫华 |开发部  |2009-11-12|2010-12-31|
```

使用两条 INNER JOIN , 分别连接 employees 表和 departments 表, 分别指定连接条件

## SELF JOIN 自连接

> 自连接是一种特殊的内连接，它是将一张表与自己连接，通常需要使用别名来区分同一张表的不同实例。

先添加一条数据 : 

```sql
INSERT INTO employees(empno,name) VALUES(20, "李四");
```

查询 : employees表中同名的人的姓名和员工号

```sql
SELECT e1.name,e2.empno,e1.empno FROM employees e1 
JOIN employees e2 ON e1.name = e2.name AND e1.empno <> e2.empno;
name|empno|empno|
----+-----+-----+
李四  |    3|   20|
李四  |   20|    3|
```

再写一个复杂一些的例子 :

    查询历史上在一起共事 (同一个部门) 过的两名员工的员工号和共事开始时间

```sql
SELECT jh1.empno AS "员工1",jh2.empno AS "员工2", jh1.start_date AS "共事开始时间" 
    FROM job_history jh1 JOIN job_history jh2 ON
    jh1.deptno = jh2.deptno AND jh1.empno <> jh2.empno 
    AND 
    jh1.start_date BETWEEN jh2.start_date AND jh2.end_date; 
员工1|员工2|共事开始时间    |
---+---+----------+
  2|  3|2016-01-01|
  5|  3|2015-06-30|
  2|  5|2016-01-01|
  4|  9|2010-01-01|
```

梳理一遍这个查询的逻辑 : 

1. 要查的字段分为 员工1的员工号 员工2的员工号 员工间共事的开始时间

2. 查询的要求是在某一段时间内处于同一个部门

同一个部门写成sql语句就是`jh1.deptno = jh2.deptno AND jh1.empno <> jh2.empno`

同一时间段 : 员工1的开始时间要处于员工2的开始时间和结束时间之间 并且 员工2的开始时间位于员工1的开始时间和结束时间之间, 但转化为sql只用一句`jh1.start_date BETWEEN jh2.start_date AND jh2.end_date;`就行了.

如果添加了`jh2.start_date BETWEEN jh1.start_date AND jh1.end_date;`这一条件后

```sql
SELECT jh1.empno AS "员工1",jh2.empno AS "员工2", jh1.start_date AS "共事开始时间" 
    FROM job_history jh1 JOIN job_history jh2 ON
    jh1.deptno = jh2.deptno AND jh1.empno <> jh2.empno 
    AND 
    (jh1.start_date BETWEEN jh2.start_date AND jh2.end_date
    AND 
    jh2.start_date BETWEEN jh1.start_date AND jh1.end_date); 
员工1|员工2|共事开始时间|
---+---+------+
```

反而查出来的结果集里面为空了, 为什么会出现这种状况? 

如果两张表内连接, 在不限制的条件下, 两张表会生成一个笛卡尔集, 若1张只有3行数据的表, 我们用1,2,3代表这三条数据, 这个笛卡尔集的9行分别为 11,12,13,21,22,23,31,32,33  排除其中两条数据相同的行剩下 12,13,21,23,31,32  在这里我们可以发现, 剩下的数据只有一半是前一行和后一行交换了位置, 且所有的数据都有前后交换的版本, 在下面的过滤语句中发现, 每一条数据相当于在jh1和jh2里面都带入过滤一次, 所以不必考虑jh2, 相同情况的下前后交换的笛卡尔集会覆盖后面的一种情况. 

### 练习

查询历史上曾在2号和3号部门都工作过的员工, 

错误写法, 

```sql
SELECT * FROM job_history jh WHERE deptno = 2 AND deptno = 3;
SELECT * FROM job_history jh WHERE deptno = 2 OR deptno = 3;
```

题解 : 

```sql
SELECT jh1.empno , jh2.empno FROM job_history jh1 JOIN job_history jh2 
    ON (jh1.deptno = 2 AND jh2.deptno = 3 
    AND jh1.empno = jh2.empno ) 
    AND jh1.start_date NOT BETWEEN jh2.start_date AND jh2.end_date; 
empno|empno|
-----+-----+
    2|    2|
```

## OUTER JOIN 外连接

在复习此内容前先添加一条数据

```sql
INSERT INTO employees(empno,name) VALUES(19, "郭靖");
```

> 外连接是指在连接两个或多个表时，返回其中一个表中的所有记录，即使另一个表中没有匹配的记录。外连接有三种类型：左连接、右连接和全连接。

使用内连接的方式查询一次员工名和其对应的部门名

```sql
SELECT e.name, d.dname FROM employees e INNER JOIN departments d ON e.deptno=d.deptno;
name|dname|
----+-----+
周福生 |测试部  |
王五  |开发部  |
李四  |销售部  |
赵六  |开发部  |
李明  |开发部  |
孙军  |测试部  |
钱杰  |销售部  |
程娟  |销售部  |
赵卫华 |开发部  |
```

### 左外连接

> 左外连接的关键字为LEFT OUT JOIN ,可简写为 LEFT JOIN

新添加的郭靖并没有被查询出来,  内连接只有对where条件匹配的行才能进行返回, 新添加的郭靖的部门号为空, 所以没有在结果中返回. 

那么如何才能在结果中获取没有部门号的郭靖, 同时还能获取到其他人的部门名呢.

```sql
SELECT e.name, d.dname FROM employees e LEFT OUTER JOIN departments d ON e.deptno=d.deptno;
-- 或
SELECT e.name, d.dname FROM employees e LEFT JOIN departments d ON e.deptno=d.deptno;
name|dname|
----+-----+
王五  |开发部  |
赵六  |开发部  |
李明  |开发部  |
赵卫华 |开发部  |
周福生 |测试部  |
孙军  |测试部  |
李四  |销售部  |
钱杰  |销售部  |
程娟  |销售部  |
刘德华 |     |
李四  |     |
```

可以使用左外连接, 在左外连接中, 左表的所有行都会返回, 与右表有匹配则右表返回, 不匹配则用null值.

### 右外连接

> 左外连接的关键字为RIGHT OUT JOIN ,可简写为 RIGHT JOIN

相同地, 想显示全部部门名可以使用右外连接, 

在右外连接中, 右表的所有行都会返回, 与左表有匹配则左表返回, 不匹配则用null值.

```sql
SELECT e.name, d.dname FROM employees e RIGHT OUTER JOIN departments d ON e.deptno=d.deptno;
-- 或
SELECT e.name, d.dname FROM employees e RIGHT JOIN departments d ON e.deptno=d.deptno; 
name|dname    |
----+---------+
周福生 |测试部      |
王五  |开发部      |
李四  |销售部      |
赵六  |开发部      |
李明  |开发部      |
孙军  |测试部      |
钱杰  |销售部      |
程娟  |销售部      |
赵卫华 |开发部      |
    |新业务部     |
    |Operation|
```

### 全外连接

> 左表和右表的数据都返回, 没有对应的匹配数据就是null

使用全外连接可以查看所有的用户名和部门名 以及他们的对应关系

MySQL不支持全外连接, 使用左右连接的nuion可实现全外连接的效果

```sql
SELECT e.name, d.dname FROM employees e RIGHT JOIN departments d ON e.deptno=d.deptno
UNION 
SELECT e.name, d.dname FROM employees e LEFT JOIN departments d ON e.deptno=d.deptno;
name|dname    |
----+---------+
王五  |开发部      |
赵六  |开发部      |
李明  |开发部      |
赵卫华 |开发部      |
周福生 |测试部      |
孙军  |测试部      |
李四  |销售部      |
钱杰  |销售部      |
程娟  |销售部      |
    |新业务部     |
    |Operation|
刘德华 |         |
李四  |         |
```

前面的例子都是两张表进行外连接, 但无论多少张表都能进行外连接, 连接是一种二元操作, 两张表连接的结果一时一张表, 无论多少张表都能互相连接.

这是一个连接3张表的例子

需求 : 查询用户的当前部门号和曾经待过的部门

```sql
SELECT name,managerno,e.deptno '当前部门'
    FROM employees e LEFT JOIN departments d 
    ON e.deptno = d.deptno 
    LEFT JOIN job_history j 
    ON e.empno = j.empno ; 
name|managerno|当前部门|
----+---------+----+
周福生 |        3|   2|
王五  |        2|   1|
李四  |        8|   3|
赵六  |        2|   1|
李明  |        2|   1|
孙军  |        3|   2|
钱杰  |        8|   3|
程娟  |        8|   3|
赵卫华 |        2|   1|
刘德华 |         |    |
李四  |         |    |
```

### 外连接常见场景

* 查询两个数据源中的不匹配记录
* 查询两个数据源中的全部记录
* 查询两个数据源中的部分记录
* 查询两个数据源中的交集记录
* 查询两个数据源中的差集记录
* 查询两个数据源中的并集记录
* 查询两个数据源中的笛卡尔积记录

### 练习

查询所有员工的工作岗位变化记录

```sql
SELECT e.empno, e.name, j.start_date, j.deptno FROM employees e 
    LEFT JOIN job_history j ON e.empno = j.empno ; 
empno|name|start_date|deptno|
-----+----+----------+------+
    1|周福生 |          |      |
    2|王五  |2013-01-03|     3|
    2|王五  |2016-01-01|     2|
    3|李四  |2015-01-01|     2|
    4|赵六  |2010-01-01|     1|
    5|李明  |2015-06-30|     2|
    6|孙军  |          |      |
    7|钱杰  |          |      |
    8|程娟  |          |      |
    9|赵卫华 |2009-11-12|     1|
   18|刘德华 |          |      |
   20|李四  |          |      |
```

## CROSS JOIN 交叉连接

> 两个表交叉连接的结果就是两个表的笛卡尔集, 交叉连接不能做任何限制, 和无限制的传统的多表连接方法一样;

```sql
SELECT * FROM employees e CROSS JOIN departments d;
-- 等价于
SELECT * FROM employees e , departments d;
```

交叉连接在开发中应用较少, 我能想到的应用场景就是上衣和裤子搭配, 获取每一种搭配;

## UNION 集合联合

> SQL UNION 操作符合并两个或多个 SELECT 语句的结果。

        请注意，UNION 内部的每个 SELECT 语句必须拥有相同数量的列。列也必须拥有相似的数据类型。同时，每个 SELECT 语句中的列的顺序必须相同。

查询员工号和部门号;

```sql
SELECT empno ,deptno FROM employees e ; 
empno|deptno|
-----+------+
   18|      |
   20|      |
    2|     1|
    4|     1|
    5|     1|
    9|     1|
    1|     2|
    6|     2|
    3|     3|
    7|     3|
    8|     3|
```

查询经理号和部门号;

```sql
SELECT managerno ,deptno FROM departments d ; 
managerno|deptno|
---------+------+
        2|     1|
        3|     2|
        8|     3|
         |     4|
         |     5|
```

使用UNION联合这两个结果

```sql
SELECT empno ,deptno FROM employees e 
UNION 
SELECT managerno ,deptno FROM departments d ; 
empno|deptno|
-----+------+
   18|      |
   20|      |
    2|     1|
    4|     1|
    5|     1|
    9|     1|
    1|     2|
    6|     2|
    3|     3|
    7|     3|
    8|     3|
    3|     2|
     |     4|
```

经过比对可发现, UNION后的结果是被UNION的两张表的集合, 在其中去除了重复部分.

如果不想去除两张表的重复内容 可以使用UNION ALL

```sql
SELECT empno ,deptno FROM employees e 
UNION ALL
SELECT managerno ,deptno FROM departments d ;  
......
```

如果两张表字段不匹配, 那么用值补上也可查出结果;

```sql
SELECT empno ,salary  FROM employees e 
UNION 
SELECT managerno ,2000.0 FROM departments d ; 
empno|salary   |
-----+---------+
    1|100100.00|
    2| 14410.00|
    3|  8800.00|
    4| 20900.00|
    5| 32120.00|
    6| 11770.00|
    7|  9790.00|
    8| 16390.00|
    9| 28490.00|
   18|  8800.00|
   20|  8000.00|
    2|  2000.00|
    3|  2000.00|
    8|  2000.00|
     |  2000.00|
```

应用例子 : 
将员工的工资分为3档

```sql
SELECT name ,salary , '低薪' AS 工资档次 FROM employees WHERE salary < 10000 
UNION 
SELECT name ,salary , '中等' AS 工资档次 FROM employees WHERE salary BETWEEN 10000 AND 20000
UNION 
SELECT name ,salary , '高薪' AS 工资档次 FROM employees WHERE salary > 20000; 
name|salary   |工资档次|
----+---------+----+
李四  |  8800.00|低薪  |
钱杰  |  9790.00|低薪  |
刘德华 |  8800.00|低薪  |
李四  |  8000.00|低薪  |
王五  | 14410.00|中等  |
孙军  | 11770.00|中等  |
程娟  | 16390.00|中等  |
周福生 |100100.00|高薪  |
赵六  | 20900.00|高薪  |
李明  | 32120.00|高薪  |
赵卫华 | 28490.00|高薪  |
```

### INTERSECT

相对的, intersect就是从去除两张表相同的部分;

```sql
SELECT empno ,deptno FROM employees e 
INTERSECT 
SELECT managerno ,deptno FROM departments d ;  
empno|deptno|
-----+------+
    2|     1|
    8|     3|
```

### 练习

查询所有员工的姓名和入职时间, 根据入职时间将员工分成创始人, 老员工, 新员工

1. 早于2010之前入职的列为创始人

2. 在2010年和2019年之间的列为老员工

3. 在2020年之后列为新员工

```sql
SELECT name, hiredate , '创始人' AS '资深程度' FROM employees WHERE hiredate < '2010-01-01'
UNION 
SELECT name, hiredate , '老员工' AS '资深程度' FROM employees WHERE hiredate BETWEEN '2010-01-01' AND '2020-01-01'
UNION 
SELECT name, hiredate , '新员工' AS '资深程度' FROM employees WHERE hiredate > '2020-01-01'; 
name|hiredate  |资深程度|
----+----------+----+
周福生 |2000-12-02|创始人 |
李明  |2004-09-11|创始人 |
赵卫华 |2009-11-12|创始人 |
王五  |2013-01-03|老员工 |
孙军  |2016-05-22|老员工 |
钱杰  |2013-07-22|老员工 |
程娟  |2013-07-22|老员工 |
李四  |2021-02-10|新员工 |
赵六  |2022-12-01|新员工 |
```

## 常用的聚合分组函数

下面的例子包括了常见的分组函数.

```sql
SELECT MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    AVG(salary) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e; 
最低工资|最高工资|平均工资    |总工资  |员工数|
-------+---------+------------+---------+---+
8000.00|100100.00|22297.500000|267570.00| 12| ; 
```

平均工资显示的位数超过了正常货币位数, 使用

```sql
SELECT MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    CAST(AVG(salary) AS DECIMAL(10,2)) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e ;
```

在使用聚合函数时, 函数不会将NULL值带入计算

```sql
SELECT * FROM departments d ;
deptno|dname    |managerno|loc|
------+---------+---------+---+
     1|开发部      |        2|一楼 |
     2|测试部      |        3|二楼 |
     3|销售部      |        8|一楼 |
     4|新业务部     |         |二楼 |
     5|Operation|         |   | 
SELECT COUNT(deptno),COUNT(dname),COUNT(managerno) FROM departments d ; 
COUNT(deptno)|COUNT(dname)|COUNT(managerno)|
-------------+------------+----------------+
            5|           5|               3|
```

可以看到, 4,5 条managerno为空的字段并未计入, 在COUNT时, 尽量使用COUNT(*)能避免NULL值被忽略.

分组聚合函数也能加入过滤条件

```sql
SELECT MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    CAST(AVG(salary) AS DECIMAL(10,2)) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e 
WHERE hiredate > '2020-01-01';
```

## GROUP BY 分组

> GROUP BY 语句用于结合聚合函数，根据一个或多个列对结果集进行分组。

在练习GROUP BY 分组前, 我们先看一条查询

```sql
SELECT deptno '部门',
    MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    AVG(salary) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e WHERE deptno = 1
UNION 
SELECT deptno '部门',
    MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    AVG(salary) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e WHERE deptno = 2
UNION 
SELECT deptno '部门',
    MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    AVG(salary) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e WHERE deptno = 3;      
部门|最低工资    |最高工资     |平均工资        |总工资      |员工数|
--+--------+---------+------------+---------+---+
 1|14410.00| 32120.00|23980.000000| 95920.00|  4|
 2|11770.00|100100.00|55935.000000|111870.00|  2|
 3| 8800.00| 16390.00|11660.000000| 34980.00|  3|
```

这条查询使用了union聚合了三条查询的结果, 其实用一条sql也可以实现

```sql
SELECT deptno '部门',
    MIN(salary) AS '最低工资', 
    MAX(salary) AS '最高工资', 
    AVG(salary) AS '平均工资', 
    SUM(salary) AS '总工资' ,
    COUNT(*) AS '员工数' 
FROM employees e GROUP BY deptno ;
部门|最低工资    |最高工资     |平均工资        |总工资      |员工数|
--+--------+---------+------------+---------+---+
  | 8000.00|  8800.00| 8266.666667| 24800.00|  3|
 1|14410.00| 32120.00|23980.000000| 95920.00|  4|
 2|11770.00|100100.00|55935.000000|111870.00|  2|
 3| 8800.00| 16390.00|11660.000000| 34980.00|  3|
```

GROUP BY 也可以和ORDER BY 配合

```sql
SELECT deptno '部门',
    AVG(salary) AS '平均工资'
FROM employees e GROUP BY deptno ORDER BY 平均工资; 
部门|平均工资        |
--+------------+
  | 8266.666667|
 3|11660.000000|
 1|23980.000000|
 2|55935.000000|
```

注意 : ORDER BY 后面的字段名不要加 '' 号, 并且, ORDER BY 只能在 GROUP BY 之后.

GROUP BY 后也可以写多个字段, 按第一个字段分好组后 第一组再按第二个字段分组;

## HAVING 过滤分组

先看一条sql

```sql
SELECT deptno, AVG(salary) AS '平均工资' FROM employees
    WHERE 平均工资 > 13000 
    GROUP BY deptno ; Error occurred during SQL query execution

原因：
 SQL 错误 [1054] [42S22]: Unknown column '平均工资' in 'where clause'
```

报错显示平均工资是未知列, 

在sql中 WHERE 子句执行在GROUP BY之前, 所以GROUP BY 里面不能使用WHERE 过滤了; 要过滤 GROUP BY 中的字段, 可以使用 HAVING来过滤, HAVING 的执行在 GROUP BY 之后.

```sql
SELECT deptno, AVG(salary) AS '平均工资' FROM employees
    GROUP BY deptno 
    HAVING 平均工资 > 13000 ;
deptno|平均工资        |
------+------------+
     1|23980.000000|
     2|55935.000000|
```

使用HAVING就能过滤 GROUP BY 之后的数据.

HAVING中也能像WHERE 中过滤那样, 使用and or 等连接

```sql
SELECT deptno, AVG(salary) AS '平均工资' , COUNT(empno) AS '员工数' FROM employees
    GROUP BY deptno 
    HAVING 平均工资 > 13000 AND 员工数 > 3;  
deptno|平均工资        |员工数|
------+------------+---+
     1|23980.000000|  4|
```

### 对比HAVING和WHERE

```sql
SELECT deptno, AVG(salary) AS '平均工资' , COUNT(empno) AS '员工数' FROM employees
    WHERE deptno <>2
    GROUP BY deptno 
    HAVING 平均工资 > 13000; 

deptno|平均工资        |员工数|
------+------------+---+
     1|23980.000000|  4|
```

```sql
SELECT deptno, AVG(salary) AS '平均工资' , COUNT(empno) AS '员工数' FROM employees
    GROUP BY deptno 
    HAVING 平均工资 > 13000 AND deptno <>2;  
deptno|平均工资        |员工数|
------+------------+---+
     1|23980.000000|  4|
```

在这个例子中WHERE中的条件能直接移动到HAVING里面

```sql
SELECT deptno, AVG(salary) AS '平均工资' , COUNT(empno) AS '员工数' FROM employees
    WHERE empno <>2
    GROUP BY deptno 
HAVING AVG(salary) > 13000 ; 
deptno|平均工资        |员工数|
------+------------+---+
     2|55935.000000|  2|
     1|27170.000000|  3| 
```

```sql
SELECT deptno, AVG(salary) AS '平均工资' , COUNT(empno) AS '员工数' FROM employees
    GROUP BY deptno 
HAVING AVG(salary) > 13000 AND empno <>2;  
Error occurred during SQL query execution

原因：
 SQL 错误 [1054] [42S22]: Unknown column 'empno' in 'having clause'
```

在这里却不能, 因为子句可以应用于任何列，而 having 子句只能应用于 group by 子句或聚合函数中的列

最后总结一下  HAVING 和 WHERE 的不同

* where 子句用于对表或表值对象中的单个行进行筛选，而 having 子句用于对分组后的各组数据进行筛选。
* where 子句在 group by 子句之前执行，而 having 子句在 group by 子句之后执行。
* where 子句不能与聚合函数一起使用，而 having 子句可以与聚合函数一起使用。
* where 子句可以应用于任何列，而 having 子句只能应用于 group by 子句或聚合函数中的列。

### 练习

统计岗位历史(job_history)表中岗位更换超过两次的员工

```sql
SELECT empno, COUNT(*) FROM job_history GROUP BY empno HAVING COUNT(*) >=2; 
empno|COUNT(*)|
-----+--------+
    2|       2|
```

## 子查询

查询入职时间比李四早的员工;

```sql
SELECT * FROM employees WHERE hiredate < (SELECT hiredate FROM employees WHERE name = '李四');
empno|name|deptno|email               |hiredate  |salary   |
-----+----+------+--------------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|
    2|王五  |     1|wangsu@gmail.com    |2013-01-03| 14410.00|
    5|李明  |     1|liming@qq.com       |2004-09-11| 32120.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 11770.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22|  9790.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22| 16390.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12| 28490.00|
```

### 练习

查询工资高于平均工资的员工;

```sql
SELECT * FROM employees WHERE salary > (SELECT AVG(salary) FROM employees); 
empno|name|deptno|email               |hiredate  |salary   |
-----+----+------+--------------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|
    5|李明  |     1|liming@qq.com       |2004-09-11| 32120.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12| 28490.00|
```

## IN中的子查询

查询在二楼办公的员工姓名和员工号

```sql
SELECT name, deptno FROM employees e 
    WHERE e.deptno IN (SELECT deptno FROM departments WHERE loc = '二楼'); 
name|deptno|
----+------+
周福生 |     2|
孙军  |     2|
```

### 练习

查询没有换过部门的员工姓名

```sql
SELECT empno, name  FROM employees 
    WHERE empno IN (SELECT empno FROM job_history GROUP BY empno HAVING COUNT(empno) = 1);
empno|name|
-----+----+
    3|李四  |
    4|赵六  |
    5|李明  |
    9|赵卫华 |
```

## 子查询和连接

先看一个子查询

查询在二楼办公的员工姓名和员工号

先在departments表中查出在二楼办公的员工号, 再在employess表中使用IN匹配这些员工号

```sql
SELECT name, deptno FROM employees e 
    WHERE e.deptno IN (SELECT deptno FROM departments WHERE loc = '二楼'); 
name|deptno|
----+------+
周福生 |     2|
孙军  |     2|
```

用连接代替 : 

employess表左连接department表, 连接条件为部门号相等, 指定查询条件为地址为2楼

```sql
SELECT empno, name FROM employees e 
    LEFT JOIN departments d  ON d.deptno = e.deptno WHERE d.loc = '二楼';
empno|name|
-----+----+
    1|周福生 |
    6|孙军  |
```

查询每个部门工资最高的员工

```sql
SELECT * FROM employees e 
    WHERE (deptno ,salary ) IN 
    (SELECT deptno ,MAX(salary)  FROM employees WHERE deptno IS NOT NULL GROUP BY deptno);
empno|name|deptno|email              |hiredate  |salary   |
-----+----+------+-------------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com     |2000-12-02|100100.00|
    5|李明  |     1|liming@qq.com      |2004-09-11| 32120.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22| 16390.00|
```

-----能不能在子查询中查出员工号, 使用员工号进行匹配

使用连接先查出每个部门工资最高的部门号和工资, 使用右连接, 获取匹配的员工信息

```sql
SELECT e.* FROM employees e RIGHT JOIN
    (SELECT deptno ,MAX(salary) AS his_salary FROM employees WHERE deptno IS NOT NULL GROUP BY deptno) AS a
    ON (e.deptno = a.deptno AND e.salary = a.his_salary) WHERE e.deptno IS NOT NULL;
empno|name|deptno|email              |hiredate  |salary   |
-----+----+------+-------------------+----------+---------+
    5|李明  |     1|liming@qq.com      |2004-09-11| 32120.00|
    1|周福生 |     2|zhou@gmail.com     |2000-12-02|100100.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22| 16390.00|
```

### 练习

使用连接代替下面的子查询

```sql
SELECT empno, name  FROM employees 
    WHERE empno IN (SELECT empno FROM job_history GROUP BY empno HAVING COUNT(empno) = 1);
```

```sql
SELECT e.empno, e.name  FROM employees e RIGHT JOIN 
    (SELECT jh.empno FROM job_history jh GROUP BY jh.empno HAVING COUNT(jh.empno) = 1) AS temp
    ON e.empno = temp.empno; 
empno|name|
-----+----+
    3|李四  |
    4|赵六  |
    5|李明  |
    9|赵卫华 |
```

## ALL关键字

> ALL关键字代表集合中的所有值

查询比一号部门所有员工的工资都高的员工

```sql
SELECT * FROM employees e WHERE salary > ALL (SELECT salary FROM employees WHERE deptno = 1);
empno|name|deptno|email         |hiredate  |salary   |
-----+----+------+--------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com|2000-12-02|100100.00|
```

查询所有不是经理的员工

```sql
SELECT * FROM employees e 
    WHERE e.empno <> ALL (SELECT d.managerno FROM departments d WHERE d.managerno IS NOT NULL);
empno|name|deptno|email               |hiredate  |salary   |
-----+----+------+--------------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01| 20900.00|
    5|李明  |     1|liming@qq.com       |2004-09-11| 32120.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22| 11770.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22|  9790.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12| 28490.00|
   18|刘德华 |      |                    |          |  8800.00|
   19|郭靖  |      |                    |          |  8000.00|
```

## ANY关键字

> ANY关键字代表集合中任意值, 只要与集合中任意元素匹配即可成立

查询比2号部门任一员工工资低的员工

```sql
SELECT * FROM employees WHERE salary < ANY (SELECT salary FROM employees WHERE deptno = 2); 
empno|name|deptno|email               |hiredate  |salary  |
-----+----+------+--------------------+----------+--------+
    2|王五  |     1|wangsu@gmail.com    |2013-01-03|14410.00|
    3|李四  |     3|lisi@qq.com         |2021-02-10| 8800.00|
    4|赵六  |     1|zhaoliu@qq.com      |2022-12-01|20900.00|
    5|李明  |     1|liming@qq.com       |2004-09-11|32120.00|
    6|孙军  |     2|sunjun@163.com      |2016-05-22|11770.00|
    7|钱杰  |     3|qianjie@outlook.com |2013-07-22| 9790.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22|16390.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12|28490.00|
   18|刘德华 |      |                    |          | 8800.00|
   19|郭靖  |      |                    |          | 8000.00|
```

查询所有的经理的姓名

```sql
SELECT * FROM employees WHERE empno = ANY (SELECT managerno FROM departments); 
empno|name|deptno|email              |hiredate  |salary  |
-----+----+------+-------------------+----------+--------+
    2|王五  |     1|wangsu@gmail.com   |2013-01-03|14410.00|
    3|李四  |     3|lisi@qq.com        |2021-02-10| 8800.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22|16390.00|
```

## 相关子查询

> 相关子查询时指在子查询中使用外部查询的值

查询比自己部门平均工资高的员工

```sql
SELECT * FROM employees e WHERE salary > (SELECT AVG(salary) FROM employees WHERE e.deptno = deptno); 
empno|name|deptno|email               |hiredate  |salary   |
-----+----+------+--------------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com      |2000-12-02|100100.00|
    5|李明  |     1|liming@qq.com       |2004-09-11| 32120.00|
    8|程娟  |     3|chengjuan@gmail.com |2013-07-22| 16390.00|
    9|赵卫华 |     1|zhaoweihua@gmail.com|2009-11-12| 28490.00|
```

在这个查询中, 子查询使用了外部查询中的e.deptno

相关子查询的要点就是分清楚哪个字段是外部字段, 哪个是子查询字段, 利用好条件

## EXIST运算符

> EXISTS 运算符用于判断查询子句是否有记录，如果有一条或多条记录存在返回 True，否则返回 False。

查询所有更换过部门的员工的姓名

```sql
SELECT name FROM employees e WHERE empno IN (SELECT DISTINCT empno FROM job_history);
name|
----+
王五  |
李四  |
赵六  |
李明  |
赵卫华 |
```

使用EXIST 运算符实现

```sql
SELECT name FROM employees e 
    WHERE EXISTS (SELECT empno FROM job_history jh WHERE jh.empno = e.empno); 
name|
----+
王五  |
李四  |
赵六  |
李明  |
赵卫华 |
```

在此条sql中, 查看子查询, 子查询中用了`jh.empno = e.empno`来判断员工是否换过工作岗位, 如果换过则子查询有值, 外部查询就会保留这条记录, 如果没有则舍弃.

对比这两条sql的执行流程, 

    使用IN时,子查询遍历了job_history全表, 将这张表的empno做成了一个集合, 这个集合再和employees表对比, 返回了员工号再此集合中的数据

    使用EXIST时, 子查询并没有遍历job_history, 而是用employees表和job_history表对比, 返回了符合条件的数据.

通过比较可以发现, 使用IN时, sql遍历了job_history全表, 而使用EXIST时, sql遍历的是employees表, 总之 : 使用IN时SQL遍历了子查询中的表, 使用EXIST时SQL遍历了外部查询中的表.

由此可以得出 : 当外部查询的表的数据远远多于(10倍以上)子查询表时, 使用IN能提高SQL的效率(相比使用EXIST), 当子查询数据量远远多于外部查询时使用EXIST能提高SQL的效率(相比使用IN), 在生产环境中应避重就轻, 遍历数据较少的那张表.

### 练习

用NOT IN 找出没有换过部门的员工, sql如下

```sql
SELECT name FROM employees e 
    WHERE empno NOT IN 
    (SELECT DISTINCT empno FROM job_history jh);
```

```sql
SELECT name FROM employees e 
    WHERE NOT EXISTS (SELECT empno FROM job_history jh WHERE e.empno = jh.empno);
```

## SELECT子句中的子查询

查询员工的姓名，工资和公司平均工资

```sql
SELECT name,salary,(SELECT AVG(salary) FROM employees e) AS 公司平均工资 FROM employees e ; 
name|salary   |公司平均工资      |
----+---------+------------+
周福生 |100100.00|23597.272727|
王五  | 14410.00|23597.272727|
李四  |  8800.00|23597.272727|
赵六  | 20900.00|23597.272727|
李明  | 32120.00|23597.272727|
孙军  | 11770.00|23597.272727|
钱杰  |  9790.00|23597.272727|
程娟  | 16390.00|23597.272727|
赵卫华 | 28490.00|23597.272727|
刘德华 |  8800.00|23597.272727|
郭靖  |  8000.00|23597.272727|
```

查询员工的姓名，工资和部门平均工资

```sql
SELECT name,salary,deptno,
    (SELECT AVG(salary) FROM employees WHERE deptno=e.deptno) AS 部门平均工资 
    FROM employees e ORDER BY deptno;
name|salary   |deptno|部门平均工资      |
----+---------+------+------------+
刘德华 |  8800.00|      |            |
郭靖  |  8000.00|      |            |
王五  | 14410.00|     1|23980.000000|
赵六  | 20900.00|     1|23980.000000|
李明  | 32120.00|     1|23980.000000|
赵卫华 | 28490.00|     1|23980.000000|
周福生 |100100.00|     2|55935.000000|
孙军  | 11770.00|     2|55935.000000|
李四  |  8800.00|     3|11660.000000|
钱杰  |  9790.00|     3|11660.000000|
程娟  | 16390.00|     3|11660.000000|           |
```

### 练习

查询部门名和部门的工资总和

```sql
SELECT dname,
    (SELECT SUM(salary) FROM employees WHERE deptno=d.deptno) AS 部门平均工资 
    FROM departments d ;
dname    |部门平均工资   |
---------+---------+
开发部      | 95920.00|
测试部      |111870.00|
销售部      | 34980.00|
新业务部     |         |
Operation|         |
```

## FROM 子句中的子查询

任何一个查询结果再SQL中都能当作一张表

```sql
SELECT * FROM ( 
    SELECT dname,(SELECT SUM(salary) FROM employees WHERE deptno=d.deptno) AS 部门平均工资 FROM departments d
) AS aa;
```

这里就使用这个特性对结果进行处理

```sql
SELECT * FROM ( 
    SELECT dname,(SELECT SUM(salary) FROM employees WHERE deptno=d.deptno) AS 部门平均工资 FROM departments d
) AS aa ORDER BY 部门平均工资 DESC; 
dname    |部门平均工资   |
---------+---------+
测试部      |111870.00|
开发部      | 95920.00|
销售部      | 34980.00|
新业务部     |         |
Operation|         |
```

---- 时间不在于你拥有多少, 而在于你怎样使用

## PARTITION BY 窗口函数

> PARTITION BY 和GROUP BY 类似, 但功能更多也更复杂

使用GROUP BY查询每个部门的工资合计

```sql
SELECT deptno , SUM(salary) 部门工资合计 FROM employees GROUP BY deptno ;
deptno|部门工资合计   |
------+---------+
      | 16800.00|
     1| 95920.00|
     2|111870.00|
     3| 34980.00|
```

使用PARTITION BY 查询每个部门的工资合计

```sql
SELECT name ,deptno , SUM(salary) OVER (PARTITION BY deptno) 部门工资合计 FROM employees e ;
----+------+---------+
刘德华 |      | 16800.00|
郭靖  |      | 16800.00|
王五  |     1| 95920.00|
赵六  |     1| 95920.00|
李明  |     1| 95920.00|
赵卫华 |     1| 95920.00|
周福生 |     2|111870.00|
孙军  |     2|111870.00|
李四  |     3| 34980.00|
钱杰  |     3| 34980.00|
程娟  |     3| 34980.00|
```

观察这两个sql :

从结果来看 GROUP BY 列出了deptno和该deptno的工资的总和. 而PARTITION BY列出了每一个人的deptno和该deptno的工资的合计.

从sql语法来看 GROUP BY用在FROM 子句之后, PARTITION BY用在聚合函数的 OVER 后面.

-----------

同样的, 在 PARTITION BY前使用聚合函数, 字段的null值是不计入的

```sql
SELECT name ,deptno , COUNT(deptno) OVER (PARTITION BY deptno) 部门工资合计 FROM employees e ; 
name|deptno|部门工资合计|
----+------+------+
刘德华 |      |     0|
郭靖  |      |     0|
王五  |     1|     4|
赵六  |     1|     4|
李明  |     1|     4|
赵卫华 |     1|     4|
周福生 |     2|     2|
孙军  |     2|     2|
李四  |     3|     3|
钱杰  |     3|     3|
程娟  |     3|     3|
```

PARTITION BY 可以指定多个字段进行分区

```sql
SELECT name ,deptno ,salary , COUNT(deptno) OVER (PARTITION BY deptno,salary) 部门工资合计 FROM employees e ; 
name|deptno|salary   |部门工资合计|
----+------+---------+------+
郭靖  |      |  8000.00|     0|
刘德华 |      |  8800.00|     0|
王五  |     1| 14410.00|     1|
赵六  |     1| 20900.00|     1|
赵卫华 |     1| 28490.00|     1|
李明  |     1| 32120.00|     1|
孙军  |     2| 11770.00|     1|
周福生 |     2|100100.00|     1|
李四  |     3|  8800.00|     1|
钱杰  |     3|  9790.00|     1|
程娟  |     3| 16390.00|     1|
```

如果OVER() 后面不填写任何内容, 则使用全部字段, 这里不做展示.

----------

我们也可以使用 ORDER BY 对分区内的字段进行排序.

```sql
SELECT empno ,name ,deptno ,salary , 
    COUNT(deptno) OVER (PARTITION BY deptno ORDER BY empno) 部门工资合计 
    FROM employees e ;
empno|name|deptno|salary   |部门工资合计|
-----+----+------+---------+------+
   18|刘德华 |      |  8800.00|     0|
   19|郭靖  |      |  8000.00|     0|
    2|王五  |     1| 14410.00|     1|
    4|赵六  |     1| 20900.00|     2|
    5|李明  |     1| 32120.00|     3|
    9|赵卫华 |     1| 28490.00|     4|
    1|周福生 |     2|100100.00|     1|
    6|孙军  |     2| 11770.00|     2|
    3|李四  |     3|  8800.00|     1|
    7|钱杰  |     3|  9790.00|     2|
    8|程娟  |     3| 16390.00|     3|
```

使用 FIRST_VALUE 和 LAST_VALUE来返回分组中的第一个值和最后一个值, 注意 : 这里的FIRST_VALUE 和 LAST_VALUE都是是当前字段往上计算的第一个值或者最后一个值

```sql
SELECT name,deptno,hiredate, 
    FIRST_VALUE(hiredate) OVER (PARTITION BY deptno ORDER BY hiredate) frist,
    LAST_VALUE(hiredate) OVER (PARTITION BY deptno ORDER BY hiredate) last
    FROM employees; 
name|deptno|hiredate  |frist      |last      |
----+------+----------+----------+----------+
刘德华 |      |          |          |          |
郭靖  |      |          |          |          |
李明  |     1|2004-09-11|2004-09-11|2004-09-11|
赵卫华 |     1|2009-11-12|2004-09-11|2009-11-12|
王五  |     1|2013-01-03|2004-09-11|2013-01-03|
赵六  |     1|2022-12-01|2004-09-11|2022-12-01|
周福生 |     2|2000-12-02|2000-12-02|2000-12-02|
孙军  |     2|2016-05-22|2000-12-02|2016-05-22|
钱杰  |     3|2013-07-22|2013-07-22|2013-07-22|
程娟  |     3|2013-07-22|2013-07-22|2013-07-22|
李四  |     3|2021-02-10|2013-07-22|2021-02-10|
```

使用 LEAD 和 LAG 来返回记录中的前一个值和后一个值

```sql
SELECT name, deptno, deptno, hiredate,
    LEAD(hiredate) OVER (PARTITION BY deptno ORDER BY hiredate) "lead",
    LAG(hiredate) OVER (PARTITION BY deptno ORDER BY hiredate) "lag"
    FROM employees; 
name|deptno|deptno|hiredate  |lead      |lag       |
----+------+------+----------+----------+----------+
刘德华 |      |      |          |          |          |
郭靖  |      |      |          |          |          |
李明  |     1|     1|2004-09-11|2009-11-12|          |
赵卫华 |     1|     1|2009-11-12|2013-01-03|2004-09-11|
王五  |     1|     1|2013-01-03|2022-12-01|2009-11-12|
赵六  |     1|     1|2022-12-01|          |2013-01-03|
周福生 |     2|     2|2000-12-02|2016-05-22|          |
孙军  |     2|     2|2016-05-22|          |2000-12-02|
钱杰  |     3|     3|2013-07-22|2013-07-22|          |
程娟  |     3|     3|2013-07-22|2021-02-10|2013-07-22|
李四  |     3|     3|2021-02-10|          |2013-07-22|
```

使用序号函数来返回分组中的序号

1 . RANK 根据排序值返回记录的序号

```sql
SELECT name, deptno, deptno, hiredate,
    RANK() OVER (PARTITION BY deptno ORDER BY salary) 序号
    FROM employees; 
name|deptno|salary   |部门内序号|
----+------+---------+-----+
郭靖  |      |  8000.00|    1|
刘德华 |      |  8800.00|    2|
王五  |     1| 14410.00|    1|
赵六  |     1| 28490.00|    2|
赵卫华 |     1| 28490.00|    2|
李明  |     1| 32120.00|    4|
孙军  |     2| 11770.00|    1|
周福生 |     2|100100.00|    2|
李四  |     3|  8800.00|    1|
钱杰  |     3|  9790.00|    2|
程娟  |     3| 16390.00|    3|
```

可以看到, 使用RANK排序的记录在有相同值时, 相同的值的序号相同 1224, 相同的序号被记录为多条记录

2 . ROW_NUMBER 对于排序相同的记录只返回不同的序号

```sql
SELECT name, deptno, salary,
    ROW_NUMBER() OVER (PARTITION BY deptno ORDER BY salary) 部门内序号
    FROM employees;
name|deptno|salary   |部门内序号|
----+------+---------+-----+
郭靖  |      |  8000.00|    1|
刘德华 |      |  8800.00|    2|
王五  |     1| 14410.00|    1|
赵六  |     1| 28490.00|    2|
赵卫华 |     1| 28490.00|    3|
李明  |     1| 32120.00|    4|
孙军  |     2| 11770.00|    1|
周福生 |     2|100100.00|    2|
李四  |     3|  8800.00|    1|
钱杰  |     3|  9790.00|    2|
程娟  |     3| 16390.00|    3|
```

虽然赵六的salary和赵卫华都是28490, 但是序号也被排序了

3 . DENSE_RANK 进行非跳跃排序

```sql
SELECT name, deptno, salary,
    DENSE_RANK() OVER (PARTITION BY deptno ORDER BY salary) 部门内序号
    FROM employees; 
name|deptno|salary   |部门内序号|
----+------+---------+-----+
郭靖  |      |  8000.00|    1|
刘德华 |      |  8800.00|    2|
王五  |     1| 14410.00|    1|
赵六  |     1| 28490.00|    2|
赵卫华 |     1| 28490.00|    2|
李明  |     1| 32120.00|    3|
孙军  |     2| 11770.00|    1|
周福生 |     2|100100.00|    2|
李四  |     3|  8800.00|    1|
钱杰  |     3|  9790.00|    2|
程娟  |     3| 16390.00|    3|
```

RANK 对吓一条记录进行跳跃排序, 即有两个第一名时第三条记录为第三名. 而DENSE_RANK进行非跳跃排序, 两个第一名后面是第二名

---------

如果要过滤 PARTITION BY 相关字段, WHERE 子句和 HAVING子句都不生效, 要使用子查询, 把查询结果当作一张表来过滤.

```sql
SELECT * FROM (
    SELECT e.name ,e.deptno , SUM(e.salary) OVER (PARTITION BY e.deptno) sum_salary FROM employees e
) e2 WHERE e2.sum_salary > 20000; 
name|deptno|sum_salary|
----+------+----------+
王五  |     1| 103510.00|
赵六  |     1| 103510.00|
李明  |     1| 103510.00|
赵卫华 |     1| 103510.00|
周福生 |     2| 111870.00|
孙军  |     2| 111870.00|
李四  |     3|  34980.00|
钱杰  |     3|  34980.00|
程娟  |     3|  34980.00|
```

### PARTITION BY 和 GROUP BY 的区别

* PARTITION BY是分析函数，GROUP BY是分组函数，两者都可以对数据进行分组，但是分组的方式和结果不同。
* GROUP BY会将数据按照指定的字段或表达式进行分组，然后只保留参与分组的字段和聚合函数的结果，分组后的结果集行数会减少。
* PARTITION BY会将数据按照指定的字段或表达式进行分组，然后保留全部数据的基础上，只对其中某些字段做分组排序（类似Excel中的子汇总），分组后的结果集行数不变。
* GROUP BY在执行顺序上优先于PARTITION BY，也就是说PARTITION BY是在GROUP BY之后，在SELECT之后，在所得结果集之上进行分区。
* 如果在PARTITION BY结果上使用聚合函数，要注意聚合函数是逐条累计运行结果的，而在GROUP BY结果上使用聚合函数，会作用在分组下的所有记录上. 

PARTION BY 和聚合函数的使用

* 传统聚合函数: SUM、MAX、MIN、AVG、COUNT，不加上ORDER BY返回所有记录的聚合统计值，加上ORDER BY排序后返回从开始到当前行的统计值。

* first_value (col) : 分组后的第一个值

* last_value (col) : 分组后的最后一个值，截至到当前行。

* lag (col,n,default): 用于统计窗口内往上第n行值，n默认为1。

* lead(col,n,default) : 用于统计窗口内往下第n行值，n默认为1。

* lag 和lead 有三个参数，第一个参数是列名，第二个参数是偏移量，默认1，第三个参数是超出记录窗口时的默认值。

### 练习

查询每个部门第二个入职的员工

```sql
SELECT * FROM (
    SELECT e.name,e.hiredate ,e.deptno , SUM(e.salary) OVER (PARTITION BY e.deptno ORDER BY e.hiredate) sum_salary,
    RANK () OVER (PARTITION BY e.deptno ORDER BY e.hiredate) deptnono
    FROM employees e
) e2 WHERE  deptnono = 2; 
name|hiredate  |deptno|sum_salary|deptnono|
----+----------+------+----------+--------+
赵卫华 |2009-11-12|     1|  60610.00|       2|
孙军  |2016-05-22|     2| 111870.00|       2|
```

## CASE WHEN 表达式

根据部门号显示部门名

```sql
SELECT name ,deptno,empno ,
    CASE deptno 
    WHEN 1 THEN '开发部'
    WHEN 2 THEN '测试部'
    WHEN 3 THEN '销售部'
    ELSE '其他部门' END deptname 
    FROM employees; 
name|deptno|empno|deptname|
----+------+-----+--------+
周福生 |     2|    1|测试部     |
王五  |     1|    2|开发部     |
李四  |     3|    3|销售部     |
赵六  |     1|    4|开发部     |
李明  |     1|    5|开发部     |
孙军  |     2|    6|测试部     |
钱杰  |     3|    7|销售部     |
程娟  |     3|    8|销售部     |
赵卫华 |     1|    9|开发部     |
刘德华 |      |   18|其他部门    |
郭靖  |      |   19|其他部门    |
```

### CASE 表达式的两种写法

1. ```sql
   简单CASE 函数
   CASE 字段/表达式
   WHEN 匹配值1 THEN 选择项1 
   WHEN 匹配值2 THEN 选择项2
    ...
   ELSE 默认选项 END
   ```

2. ```sql
   搜索CASE 函数
   CASE 
   WHEN 字段1=条件值1 THEN 选择项1
   WHEN 字段2=条件值2 THEN 选择项2
   ... 
   ELSE 默认选项 END
   ```

简单CASE 表达式是字段等于匹配值时将字段设置为选择项, 搜索CASE 表达式是符合WHEN后面的表达式时, 执行THEN后面的式子.

将上面的简单CASE 表达式改为搜索CASE 表达式.

```sql
SELECT name ,deptno,empno ,
    CASE  
    WHEN deptno=1 THEN '开发部'
    WHEN deptno=2 THEN '测试部'
    WHEN deptno=3 THEN '销售部'
    ELSE '其他部门' END deptname 
    FROM employees;
name|deptno|empno|deptname|
----+------+-----+--------+
周福生 |     2|    1|测试部     |
王五  |     1|    2|开发部     |
李四  |     3|    3|销售部     |
赵六  |     1|    4|开发部     |
李明  |     1|    5|开发部     |
孙军  |     2|    6|测试部     |
钱杰  |     3|    7|销售部     |
程娟  |     3|    8|销售部     |
赵卫华 |     1|    9|开发部     |
刘德华 |      |   18|其他部门    |
郭靖  |      |   19|其他部门    |
```

CASE 表达式适合处理查询相同, 但WHERE子句不同的UNION 语句

```sql
SELECT name ,salary , '低薪' AS 工资档次 FROM employees WHERE salary < 10000 
UNION 
SELECT name ,salary , '中等' AS 工资档次 FROM employees WHERE salary BETWEEN 10000 AND 20000
UNION 
SELECT name ,salary , '高薪' AS 工资档次 FROM employees WHERE salary > 20000; 
```

将这条sql语句改为 CASE表达式

```sql
SELECT name ,salary , 
    CASE
        WHEN salary < 10000 THEN '低薪' 
        WHEN salary BETWEEN 10000 AND 20000 THEN '中等' 
        ELSE '高薪' 
    END 薪资水平
    FROM employees ;
```

相比 UNION CASE 只扫描employees表1次, 而UNION 扫描了3次

------------

再来看一个使用CASE 进行统计的例子

```sql
SELECT COUNT(*) 开发部人数 FROM employees WHERE deptno=1;  
SELECT COUNT(*) 测试部人数 FROM employees WHERE deptno=2;  
SELECT COUNT(*) 销售部人数 FROM employees WHERE deptno=3;  
```

对于这种统计, 适合使用CASE 表达式

```sql
SELECT SUM(CASE WHEN deptno = 1 THEN 1 ELSE 0 END) '开发部人数' ,
    SUM(CASE WHEN deptno = 2 THEN 1 ELSE 0 END ) '测试部人数' ,
    SUM(CASE WHEN deptno = 3 THEN 1 ELSE 0 END ) '销售部人数' 
    FROM employees ;
开发部人数|测试部人数|销售部人数|
-----+-----+-----+
    4|    2|    3|
```

在员工表中对于不同的部门设置最低的不同工资, 如果即将插入的员工工资低于此值, 那么就不允许插入

```sql
ALTER TABLE employees ADD CONSTRAINT 
ch_2 CHECK ( 
    CASE
        WHEN deptno=1 AND salary>9000 THEN 1
        WHEN deptno=2 AND salary>8000 THEN 1
        WHEN deptno=3 AND salary>7000 THEN 1
        WHEN deptno IS NULL AND salary>6000 THEN 1
        ELSE 0 
    END =1
);
```

在插入不符合规则的数据时, sql就会报错, 例如 : 

```sql
INSERT employees(name,depton,salary) VALUES('曹雪芹',1,8000);
UPDATE employees SET salary=6000 WHERE deptno=2;
Error occurred during SQL query execution
原因：
 SQL 错误 [3819] [HY000]: Check constraint 'ch_2' is violated.
```

删除此约束, 注意 : 在添加约束时, 约束会对已有的数据进行检查, 如果不符合, 此限制就会增加失败

```sql
ALTER TABLE employees DROP CONSTRAINT ch_2;
```

在使用聚合函数时会遇到 NULL 值, 聚合函数通常会忽略 NULL 值这条记录, 使用CASE 表达式就能将NULL 值替换为其他值带入计算, 例如 : 计算员工的平均工资

```sql
SELECT AVG( CASE WHEN salary IS NULL THEN 0 ELSE salary END ) 平均工资 FROM employees e ; 
平均工资        |
------------+
24287.272727|
```

假设要进行调薪, 工资第一1万的员工工资增加20%, 工资在1万到2万之间的增加10%, 工资高于2万的下调5%.

```sql
SELECT name, salary ,CASE WHEN salary<10000 THEN salary*1.2
    WHEN salary BETWEEN 10000 AND 20000 THEN salary*1.1
    ELSE salary*0.95 END new_salary
    FROM employees e ;
name|salary   |new_salary|
----+---------+----------+
周福生 |100100.00|95095.0000|
王五  | 14410.00| 15851.000|
李四  |  8800.00| 10560.000|
赵六  | 28490.00|27065.5000|
李明  | 32120.00|30514.0000|
孙军  | 11770.00| 12947.000|
钱杰  |  9790.00| 11748.000|
程娟  | 16390.00| 18029.000|
赵卫华 | 28490.00|27065.5000|
刘德华 |  8800.00| 10560.000|
郭靖  |  8000.00|  9600.000|
```

### 练习

根据入职时间, 将员工分为创始人, 老员工和新员工

```sql
SELECT name,hiredate, CASE WHEN hiredate < '2010-01-01' THEN '创始人'
    WHEN hiredate BETWEEN '2010-01-01' AND '2019-12-31'THEN '老员工'
    ELSE '新员工' END 资深程度
    FROM employees e ;
name|hiredate  |资深程度|
----+----------+----+
周福生 |2000-12-02|创始人 |
王五  |2013-01-03|老员工 |
李四  |2021-02-10|新员工 |
赵六  |2022-12-01|新员工 |
李明  |2004-09-11|创始人 |
孙军  |2016-05-22|老员工 |
钱杰  |2013-07-22|老员工 |
程娟  |2013-07-22|老员工 |
赵卫华 |2009-11-12|创始人 |
刘德华 |          |新员工 |
郭靖  |          |新员工 |
```

## CTE(Common Table Expression) 公用表达式

> CTE是一个命名的临时结果集，它存在于单个语句的范围内并且可以在该语句中多次引用，而且CTE还可以相互引用。

CTE的基本语法如下 : 

```sql
WITH cte_name (column list) AS (query)
SELECT*FROM cte name;
```

例如 : 查询所有经理的信息

```sql
SELECT * FROM employees e WHERE e.empno IN (SELECT managerno FROM departments);
empno|name|deptno|email              |hiredate  |salary  |
-----+----+------+-------------------+----------+--------+
    2|王五  |     1|wangsu@gmail.com   |2013-01-03|14410.00|
    3|李四  |     3|lisi@qq.com        |2021-02-10| 8800.00|
    8|程娟  |     3|chengjuan@gmail.com|2013-07-22|16390.00|
```

可以把这条sql变成公用表达式

```sql
WITH managers AS 
    (
    SELECT * FROM employees e WHERE e.empno IN (SELECT managerno FROM departments)
    )
SELECT * FROM managers;
```

可以指定公用表达式的字段名

```sql
WITH managers(managerno,name,deptno,email,hiredate,salary) AS 
    (
    SELECT * FROM employees e WHERE e.empno IN (SELECT managerno FROM departments)
    )
SELECT * FROM managers;
managerno|name|deptno|email              |hiredate  |salary  |
---------+----+------+-------------------+----------+--------+
...
```

在一句sql中, 可以指定多个CTE

```sql
WITH emp(empno,name,deptno) AS  
        (  
        SELECT empno,name,deptno FROM employees e2 WHERE e2.empno NOT IN 
            (SELECT managerno FROM departments WHERE managerno IS NOT NULL)
        ),
    managers(managerno,name,deptno,email,hiredate,salary) AS 
        (
        SELECT * FROM employees e WHERE e.empno IN (SELECT managerno FROM departments WHERE managerno IS NOT NULL)
        )
SELECT emp.*,managers.managerno, managers.name AS managers_name FROM emp LEFT JOIN managers ON emp.deptno = managers.deptno;
empno|name|deptno|managerno|managers_name|
-----+----+------+---------+-------------+
    1|周福生 |     2|        3|李四           |
    4|赵六  |     1|        2|王五           |
    5|李明  |     1|        2|王五           |
    6|孙军  |     2|        3|李四           |
    7|钱杰  |     3|        8|程娟           |
    9|赵卫华 |     1|        2|王五           |
   18|刘德华 |      |         |             |
   19|郭靖  |      |         |             |
```

这个sql是查询员工信息和该员工对应的组长信息;

指定了emp(员工表, 不含经理)和managers(经理表), 两张表连接的方式写到了select里, 下面将写道emp表里

```sql
WITH managers(managerno,name,deptno) AS 
        (
        SELECT empno AS managerno,name,deptno FROM employees e WHERE e.empno IN (SELECT managerno FROM departments WHERE managerno IS NOT NULL)
        ),emp(empno,name,deptno, managers_name ) AS  
        (  
        SELECT e2.empno,e2.name,e2.deptno, managers.name AS managers_name FROM employees e2 
            LEFT JOIN managers ON e2.deptno = managers.deptno
            WHERE e2.empno NOT IN 
            (SELECT managerno FROM departments WHERE managerno IS NOT NULL)
        )
SELECT * FROM emp ;
empno|name|deptno|managers_name|
-----+----+------+-------------+
    1|周福生 |     2|李四           |
    4|赵六  |     1|王五           |
    5|李明  |     1|王五           |
    6|孙军  |     2|李四           |
    7|钱杰  |     3|程娟           |
    9|赵卫华 |     1|王五           |
   18|刘德华 |      |             |
   19|郭靖  |      |             |
```

### 通用表达式的递归执行

> 通用表达式有两种类型：非递归的和递归的。递归的通用表达式是指其子查询引用了自身名称的通用表达式。递归的通用表达式可以用于生成序列或遍历层次或树形结构的数据

例如

```sql
WITH RECURSIVE seq AS (
  SELECT 1 AS n -- 初始查询，从1开始
  UNION ALL
  SELECT n + 1 FROM seq -- 递归查询，每次加1
  WHERE n < 10 -- 终止条件，当n达到10时停止
)
SELECT * FROM seq; -- 主查询，输出结果集
n |
--+
 1|
 2|
 3|
 4|
 5|
 6|
 7|
 8|
 9|
10|
```

递归使用通用表达式时, 其中RECURSIVE关键字是必须的. 每个通用表达式由一个名称和一个子查询组成，子查询就是产生结果集的部分。如果一个通用表达式是递归的，那么它的子查询必须包含两个部分：一个初始查询（seed member），它是第一次迭代执行的部分；和一个递归查询（recursive member），它是后续迭代执行的部分，并且包含对自身名称的引用。这两个部分之间必须使用UNION ALL连接。递归查询还必须包含一个终止条件，否则会导致无限循环。

### 练习

将下面这条sql改写为使用cte

```sql
SELECT * FROM employees 
    WHERE empno IN ( SELECT DISTINCT empno FROM job_history);
```

```sql
WITH new_emp AS
    (
    SELECT * FROM employees 
        WHERE empno IN ( SELECT DISTINCT empno FROM job_history)
    )
    SELECT * FROM new_emp;
```

## VIEW 视图

> **视图表** (View) 是在关系数据库中，将一组查询指令构成的结果集，组合成可查询的资料表的一种数据库对象。与资料表不同的是，资料表是一种实体结构（Physical Structure），但视图表是一种虚拟结构（Virtual Structure），在实体资料表中的改变都可以立刻反映在视图表中，不过部分数据库管理系统也支持具更新能力的视图表（Updatable View）。

可以简单地认为视图就是一条被存储起来地sql? 错误, ==视图是基于sql语句, 但不完全等于sql语句, 视图也可以有自己的列名和约束,== 视图比SQL语句更像一个表，只是一个虚拟的表。

将前面查询员工信息和该员工对应的组长信息的sql创建成一个视图

```sql
CREATE VIEW emp_manager AS 
WITH managers(managerno,name,deptno) AS 
        (
        SELECT empno AS managerno,name,deptno FROM employees e WHERE e.empno IN (SELECT managerno FROM departments WHERE managerno IS NOT NULL)
        ),emp(empno,name,deptno, managers_name ) AS  
        (  
        SELECT e2.empno,e2.name,e2.deptno, managers.name AS managers_name FROM employees e2 
            LEFT JOIN managers ON e2.deptno = managers.deptno
            WHERE e2.empno NOT IN 
            (SELECT managerno FROM departments WHERE managerno IS NOT NULL)
        )
SELECT * FROM emp ;
```

我们可以像操作一般表一样操作这个视图.

```sql
SELECT * FROM emp_manager ;
empno|name|deptno|managers_name|
-----+----+------+-------------+
    1|周福生 |     2|李四           |
    4|赵六  |     1|王五           |
    5|李明  |     1|王五           |
    6|孙军  |     2|李四           |
    7|钱杰  |     3|程娟           |
    9|赵卫华 |     1|王五           |
   18|刘德华 |      |             |
   19|郭靖  |      |             |
```

和其他表连接

```sql
SELECT j.* FROM job_history j JOIN emp_manager e ON j.empno = e.empno ;
empno|start_date|end_date  |deptno|
-----+----------+----------+------+
    4|2010-01-01|2015-12-31|     1|
    5|2015-06-30|2016-12-31|     2|
    9|2009-11-12|2010-12-31|     1|
```

### 简单视图与视图更新

只有简单视图可以更新, 简单视图要求符合以下条件

1. 没有集合操作(UNION, UNION ALL, INTERSECT, MINUS)
2. 没有DISTINCT
3. 没有聚合函数(AVG, COUNT, MAX, MIN 等) 和分析函数
4. 没有GROUP BY
5. 不连接(join) 多个表

创建一个简单视图. 

```sql
CREATE VIEW emp2 AS 
SELECT empno,name,deptno,salary,CASE deptno
WHEN 1 THEN '开发部'
WHEN 1 THEN '测试部'
WHEN 1 THEN '销售部'
ELSE '其他部门' END deptname
FROM employees WHERE salary > 10000;
```

更新这个简单视图

```sql
UPDATE emp2 SET salary = salary+1000 WHERE empno = 1;
SELECT * FROM emp2 WHERE empno = 1;
empno|name|deptno|salary   |deptname|
-----+----+------+---------+--------+
    1|周福生 |     2|101100.00|其他部门    |
```

可以看到原表的数据也进行了更新

```sql
SELECT * FROM employees  WHERE empno = 1;
empno|name|deptno|email         |hiredate  |salary   |
-----+----+------+--------------+----------+---------+
    1|周福生 |     2|zhou@gmail.com|2000-12-02|101100.00|
```

对视图进行 DELETE, UPDATE, INSERT 这些操作原表的数据也会更新

如果原表的数据更新后部符合视图的查询条件, 那么

```sql
UPDATE emp2 SET salary = 9000 WHERE empno = 1;
SELECT * FROM emp2;
empno|name|deptno|salary  |deptname|
-----+----+------+--------+--------+
    2|王五  |     1|14410.00|开发部     |
    4|赵六  |     1|28490.00|开发部     |
    5|李明  |     1|32120.00|开发部     |
    6|孙军  |     2|11770.00|其他部门    |
    8|程娟  |     3|16390.00|其他部门    |
    9|赵卫华 |     1|28490.00|开发部     |
```

1号empno的数据salary条件不符合视图查询条件了, 在emp2视图里也没有了这条消息;

-----------------------

如果要免这种情况, 视图更新后不能丢失数据那么在创建时需要指定 `WITH CHECK OPTION`

```sql
CREATE VIEW emp2 AS 
SELECT empno,name,deptno,salary,CASE deptno
WHEN 1 THEN '开发部'
WHEN 1 THEN '测试部'
WHEN 1 THEN '销售部'
ELSE '其他部门' END deptname
FROM employees WHERE salary > 10000
WITH CHECK OPTION;
```

加上`WITH CHECK OPTION;`后执行会造成视图里面的数据不符合sql条件的sql语句, 则这条语句执行不成功.

### 视图的作用

- 简化了操作，把经常使用的数据定义为视图，可以将复杂的SQL查询语句进行封装。
- 提高了安全性，用户只能查询和修改能看到的数据。使用视图，基表中的数据就有了一定的安全性。因为视图是虚拟的，物理上是不存在的，只是存储了数据的集合，我们可以不通过视图将基表中重要的字段信息给用户。
- 增加了逻辑上的独立性，屏蔽了真实表的结构带来的影响。视图是动态的数据的集合，数据是随着基表的更新而更新的。同时，用户对视图，不可以随意的更改和删除，可以保证数据的安全性。

### 练习

将下面的sql创建成视图, 并且增加空值, 使视图中的数据不能被修改成视图检索不到结果.

```sql
SELECT empno,name,salary,hiredate,email FROM employees WHERE email LIKE '%@qq.com' ORDER BY hiredate ;
```

```sql
CREATE VIEW emp_qqemail AS SELECT empno,name,salary,hiredate,email FROM employees WHERE email LIKE '%@qq.com' ORDER BY hiredate 
WITH CHECK OPTION;
```

--------------------------------

> 以上内容兼容MySQL, SQL serve, Oracle, postgreSQL

