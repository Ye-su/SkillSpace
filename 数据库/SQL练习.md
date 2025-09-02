# SQL 练习

## 案例1

1 创建数据库test01_library;

```sql
CREATE DATABASE test01_library;
```

2 创建表 books，表结构如下：

| 字段名     | 字段说明 | 数据类型         |
| ------- | ---- | ------------ |
| id      | 书编号  | INT          |
| name    | 书名   | VARCHAR(50)  |
| authors | 作者   | VARCHAR(100) |
| price   | 价格   | FLOAT        |
| pubdate | 出版日期 | YEAR         |
| note    | 说明   | VARCHAR(100) |
| num     | 库存   | INT          |

```sql
CREATE TABLE books(
    id INT,
    name VARCHAR(50),
    authors VARCHAR(100),
    price FLOAT,
    pubdate YEAR,
    note VARCHAR(100),
    num INT
);
```

3 向books表中插入记录

1) 不指定字段名称，插入第一条记录
   
   ```sql
   INSERT INTO books VALUES(1 ,'Tal of AAA', 'Dickes' ,23 ,1995 ,'novel' ,11);
   ```
2. 指定所有字段名称，插入第二记录
   
   ```sql
   INSERT INTO books(id,name,authors,price,pubdate,note,num) VALUES(2 , 'EmmaT' , 'Jane lura' , 35 , 1993 , 'joke' , 22 );
   ```

3. 同时插入多条记录（剩下的所有记录）
   
   ```sql
   INSERT INTO books(id,name,authors,price,pubdate,note,num) VALUES( 3,'Story of Jane','Jane Tim',40, 2001,'novel',0);
   INSERT INTO books(id,name,authors,price,pubdate,note,num) VALUES( 4,'Lovey Day','George Byron',20, 2005,'novel',30);
   INSERT INTO books(id,name,authors,price,pubdate,note,num) VALUES( 5,'Old land','Honore Blade',30, 2010,'law',0);
   INSERT INTO books(id,name,authors,price,pubdate,note,num) VALUES( 6,'The Battle','Upton Sara',30, 1999,'medicine',40);
   INSERT INTO books(id,name,authors,price,pubdate,note,num) VALUES( 7,'Rose Hood','Richard haggard',28, 2008,'cartoon',28);
   ```

| id  | name          | authors         | price | pubdate | note     | num |
| --- | ------------- | --------------- | ----- | ------- | -------- | --- |
| 1   | Tal of AAA    | Dickes          | 23    | 1995    | novel    | 11  |
| 2   | EmmaT         | Jane lura       | 35    | 1993    | joke     | 22  |
| 3   | Story of Jane | Jane Tim        | 40    | 2001    | novel    | 0   |
| 4   | Lovey Day     | George Byron    | 20    | 2005    | novel    | 30  |
| 5   | Old land      | Honore Blade    | 30    | 2010    | law      | 0   |
| 6   | The Battle    | Upton Sara      | 30    | 1999    | medicine | 40  |
| 7   | Rose Hood     | Richard haggard | 28    | 2008    | cartoon  | 28  |

4 将小说类型(novel)的书的价格都增加5。

```sql
UPDATE books SET price=price+5 WHERE note = 'novel';
id|name         |authors        |price|pubdate|note    |num|
--+-------------+---------------+-----+-------+--------+---+
 1|Tal of AAA   |Dickes         | 28.0|   1995|novel   | 11|
 2|EmmaT        |Jane lura      | 35.0|   1993|joke    | 22|
 3|Story of Jane|Jane Tim       | 45.0|   2001|novel   |  0|
 4|Lovey Day    |George Byron   | 25.0|   2005|novel   | 30|
 5|Old land     |Honore Blade   | 30.0|   2010|law     |  0|
 6|The Battle   |Upton Sara     | 30.0|   1999|medicine| 40|
 7|Rose Hood    |Richard haggard| 28.0|   2008|cartoon | 28|
```

5 将名称为EmmaT的书的价格改为40，并将说明改为drama。

```sql
UPDATE books SET price=40,note = 'drama' WHERE name = 'EmmaT';
id|name |authors  |price|pubdate|note |num|
--+-----+---------+-----+-------+-----+---+
 2|EmmaT|Jane lura| 40.0|   1993|drama| 22|
```

6 删除库存为0的记录。

```sql
DELETE FROM books WHERE num = 0;
id|name      |authors        |price|pubdate|note    |num|
--+----------+---------------+-----+-------+--------+---+
 1|Tal of AAA|Dickes         | 28.0|   1995|novel   | 11|
 2|EmmaT     |Jane lura      | 40.0|   1993|drama   | 22|
 4|Lovey Day |George Byron   | 25.0|   2005|novel   | 30|
 6|The Battle|Upton Sara     | 30.0|   1999|medicine| 40|
 7|Rose Hood |Richard haggard| 28.0|   2008|cartoon | 28|;
```

7 统计书名中包含a字母的书

```sql
SELECT COUNT(*) FROM books WHERE name LIKE "%a%"; 
COUNT(*)|
--------+
       4|
```

8 统计书名中包含a字母的书的数量和库存总量

```sql
SELECT COUNT(*) AS 书的数量,SUM(num) AS 库存总量  FROM books WHERE name LIKE "%a%"; 
书的数量|库存总量|
----+----+
   4| 103|
```

9 找出“novel”类型的书，按照价格降序排列

```sql
SELECT * FROM books WHERE note = 'novel' ORDER BY price DESC ;
id|name      |authors     |price|pubdate|note |num|
--+----------+------------+-----+-------+-----+---+
 1|Tal of AAA|Dickes      | 28.0|   1995|novel| 11|
 4|Lovey Day |George Byron| 25.0|   2005|novel| 30|
```

10 查询图书信息，按照库存量降序排列，如果库存量相同的按照note升序排列

```sql
SELECT * FROM books ORDER BY num DESC ,note ASC;
id|name      |authors        |price|pubdate|note    |num|
--+----------+---------------+-----+-------+--------+---+
 6|The Battle|Upton Sara     | 30.0|   1999|medicine| 40|
 4|Lovey Day |George Byron   | 25.0|   2005|novel   | 30|
 7|Rose Hood |Richard haggard| 28.0|   2008|cartoon | 28|
 2|EmmaT     |Jane lura      | 40.0|   1993|drama   | 22|
 1|Tal of AAA|Dickes         | 28.0|   1995|novel   | 11|
```

11 按照note分类统计书的数量

```sql
SELECT note ,SUM(num)FROM books GROUP BY note;
note    |SUM(num)|
--------+--------+
novel   |      41|
drama   |      22|
medicine|      40|
cartoon |      28|
```

12 按照note分类统计书的库存量，显示库存量超过30本的

```sql
SELECT note ,SUM(num) AS 图书数量 FROM books GROUP BY note HAVING 图书数量 > 30;
note    |图书数量|
--------+----+
novel   |  41|
medicine|  40|
```

<mark>13 查询所有图书，每页显示5本，显示第二页</mark> 

```sql

```

14 按照note分类统计书的库存量，显示库存量最多的

```sql
SELECT note , SUM(num) AS 图书数量 FROM books 
    GROUP BY note 
    HAVING 图书数量 = 
        (SELECT MAX(nums) from 
            (SELECT SUM(num) AS nums 
                FROM books GROUP BY note) AS temp); 
note |图书数量|
-----+----+
novel|  41|
```

<mark>15 查询书名达到10个字符的书，不包括里面的空格</mark>

```sql
SELECT * , LENGTH(REPLACE(name,' ','')) AS name_length FROM books HAVING name_length >= 10;
```

<mark>16 查询书名和类型，其中note值为novel显示小说，law显示法律，medicine显示医药，cartoon显示卡通，joke显示笑话</mark>

```sql
SELECT name, '小说' AS 类型 FROM books WHERE note = 'novel'
UNION 
SELECT name, '法律' AS 类型 FROM books WHERE note = 'law'
UNION 
SELECT name, '医药' AS 类型 FROM books WHERE note = 'medicine'
UNION 
SELECT name, '卡通' AS 类型 FROM books WHERE note = 'cartoon'
UNION 
SELECT name, '笑话' AS 类型 FROM books WHERE note = 'joke';
```

优化

```sql
select name, case when note = 'novel' then '小说'
                   when note = 'law' then '法律'
                   when note = 'medicine' then '医药'
                   when note = 'cartoon' then '卡通'
                   when note = 'joke' then '笑话'
                   else '其他' end as type
from books;
```

17 查询书名、库存，其中num值超过30本的，显示滞销，大于0并低于10的，显示畅销，为0的显示需要无货

```sql
SELECT name, num ,'滞销' AS 销售情况 FROM books WHERE num > 30
UNION 
SELECT name, num ,'畅销' AS 销售情况 FROM books WHERE num BETWEEN 1 AND 9;
UNION 
SELECT name, num ,'无货' AS 销售情况 FROM books WHERE num = 0;
```

18 统计每一种note的库存量，并合计总量

```sql
SELECT note, SUM(num) , (SELECT SUM(num) FROM books) AS 图书总量 FROM books GROUP BY note ; 
note    |SUM(num)|图书总量|
--------+--------+----+
novel   |      41| 131|
drama   |      22| 131|
medicine|      40| 131|
cartoon |      28| 131|
```

20 统计库存量前三名的图书

```sql
SELECT name, num  FROM books ORDER BY num DESC LIMIT 3;
name      |num|
----------+---+
The Battle| 40|
Lovey Day | 30|
Rose Hood | 28|
```

21 找出最早出版的一本书

```sql
SELECT *  FROM books ORDER BY pubdate DESC LIMIT 1;
id|name     |authors        |price|pubdate|note   |num|
--+---------+---------------+-----+-------+-------+---+
 7|Rose Hood|Richard haggard| 28.0|   2008|cartoon| 28|
```

22 找出novel中价格最高的一本书

```sql
SELECT * FROM books ORDER BY price DESC LIMIT 1;
id|name |authors  |price|pubdate|note |num|
--+-----+---------+-----+-------+-----+---+
 2|EmmaT|Jane lura| 40.0|   1993|drama| 22|
```

<mark>23 找出书名中字数最多的一本书，不含空格</mark>

```sql
SELECT * , LENGTH(REPLACE(name,' ','')) AS name_length FROM books ORDER BY name_length DESC LIMIT 1;
```

## 真实案例

```sql
CREATE TABLE example
(
    id            SERIAL PRIMARY KEY,
    field_content VARCHAR(100)
);

INSERT INTO example (field_content)
VALUES ('3-8'),
       ('4'),
       ('1-3,5-6'),
       ('1,2,3,4,5,6');
```

![7cc3ef382688d8ec875a5e94a5f1046.png](D:\Code\myNode\数据库\SQL练习.assets\7cc3ef382688d8ec875a5e94a5f1046.png)

请做一下数据格式统一处理，处理后的表数据如下图所示：

![2183910f9ad814e78a283b72ac9a003.png](D:\Code\myNode\数据库\SQL练习.assets\2183910f9ad814e78a283b72ac9a003.png)

```sql

```
