# Host: localhost  (Version: 5.0.96-community)
# Date: 2024-05-10 22:00:44
# Generator: MySQL-Front 5.3  (Build 4.234)

/*!40101 SET NAMES utf8 */;

#
# Structure for table "courses"
#

DROP TABLE IF EXISTS `courses`;
CREATE TABLE `courses` (
  `courseno` varchar(12) NOT NULL COMMENT '课程编号',
  `coursename` varchar(255) default NULL COMMENT '课程名称',
  `credit` int(11) default NULL COMMENT '学分',
  `credithour` int(11) default NULL COMMENT '学时',
  `coursetype` int(11) default NULL COMMENT '课程类型：1必修，2选修',
  `experimenttype` int(11) default NULL COMMENT '实验方式：1单开实验，2课内实验',
  `description` varchar(255) default NULL,
  PRIMARY KEY  (`courseno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

#
# Data for table "courses"
#

INSERT INTO `courses` VALUES ('2','2',2,2,2,2,'2'),('210731100801','程序设计基础实验',1,22,1,1,NULL),('210731104001','网络安全实验',1,22,1,1,NULL);

#
# Structure for table "experimentitems"
#

DROP TABLE IF EXISTS `experimentitems`;
CREATE TABLE `experimentitems` (
  `itemno` varchar(12) NOT NULL COMMENT '实验项目编号，由课程代码后10位+2位课程内序号组成',
  `itemname` varchar(255) default NULL COMMENT '实验项目名称',
  `courseno` varchar(255) default NULL COMMENT '课程编号',
  `itemhour` int(11) default NULL COMMENT '实验学时',
  `itemcontent` varchar(255) default NULL COMMENT '实验内容',
  `itemtype` int(11) default NULL COMMENT '实验类型：1演示、2验证、3综合、4设计研究',
  `iscompulsory` int(11) default NULL COMMENT '是否必做：1必做，0选做',
  PRIMARY KEY  (`itemno`),
  KEY `courseno` (`courseno`),
  CONSTRAINT `experimentitems_ibfk_1` FOREIGN KEY (`courseno`) REFERENCES `courses` (`courseno`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

#
# Data for table "experimentitems"
#

INSERT INTO `experimentitems` VALUES ('073110080101','C语言基础','210731104001',2,'熟悉C语言输入输出',2,1),('073110080102','数据存储与表示','210731104001',2,'掌握C数据类型和相关运算',2,1),('073110080103','程序流程控制1','210731104001',2,'理解C分支和循环结构',2,1),('073110080104','程序流程控制2','210731104001',2,'理解C分支和循环结构',2,1),('073110080105','简单问题求解的程序设计','210731104001',2,'理解问题求解的基本思路和自定义函数',3,1),('073110080106','C语言数组','210731104001',3,'掌握C语言数组使用',2,1),('073110080107','C语言字符串','210731104001',2,'掌握C语言字符串使用',2,1),('073110080108','数据间接访问','210731104001',2,'掌握C指针',2,1),('073110080109','数据的顺序组织','210731104001',2,'使用数组（串）和指针',3,1),('073110080110','数据存储与程序组织结构','210731104001',2,'使用函数、数组和字符串和指针的案例',3,1),('073110080111','组织复杂数据','210731104001',2,'掌握结构体和复杂数据组织方法',4,1),('073110080112','问题求解策略','210731104001',2,'掌握递归、理解问题求解策略',4,0),('073110080113','问题求解策略2','210731104001',2,'编写求解问题的复杂案例',4,0),('073110080114','程序设计思维','210731104001',2,'编写程序求解困难问题',4,0),('073110400101','MAC地址欺骗攻击','210731100801',2,'熟悉MAC地址欺骗攻击原理和过程',1,1),('073110400102','Smurf攻击','210731100801',2,'熟悉Smurf攻击原理和过程',1,1),('073110400103','RIP路由项欺骗攻击','210731100801',2,'熟悉RIP路由项欺骗攻击原理和过程',1,1),('073110400104','防DHCP欺骗攻击','210731100801',2,'掌握防DHCP欺骗攻击原理和过程',2,1),('073110400105','防生成树欺骗攻击','210731100801',2,'掌握防生成树欺骗攻击原理和过程',2,1),('073110400106','VLAN防MAC地址欺骗攻击','210731100801',2,'掌握VLAN防MAC地址欺骗攻击原理和过程',2,1),('073110400107','OSPF路由项欺骗攻击和防御','210731100801',2,'掌握OSPF路由项欺骗攻击和防御',2,1),('073110400108','钓鱼网站','210731100801',2,'掌握钓鱼网站原理',3,1),('073110400109','入侵检测系统','210731100801',2,'掌握入侵检测系统原理',3,1),('073110400110','策略路由项','210731100801',2,'设计并研究策略路由项',4,1),('073110400111','流量管制','210731100801',2,'设计并研究流量管制',4,1);

#
# Structure for table "user"
#

DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `uid` int(10) NOT NULL auto_increment,
  `uname` varchar(30) collate utf8_unicode_ci NOT NULL,
  `password` varchar(255) collate utf8_unicode_ci NOT NULL,
  `role` varchar(10) collate utf8_unicode_ci NOT NULL default '0',
  PRIMARY KEY  (`uid`),
  UNIQUE KEY `uname` (`uname`)
) ENGINE=MyISAM AUTO_INCREMENT=23 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

#
# Data for table "user"
#

/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (17,'66','C+SlEAhgEg+l7c1VeAaDsQ==','0'),(18,'6','C+SlEAhgEg+l7c1VeAaDsQ==','0'),(19,'12345678910','zbWO81t+YKq/M6LmOk/ITQ==','0'),(20,'202111070824','zbWO81t+YKq/M6LmOk/ITQ==','0'),(21,'202111070824  and 1=2','zbWO81t+YKq/M6LmOk/ITQ==','0'),(22,'202111070808','zbWO81t+YKq/M6LmOk/ITQ==','1');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
