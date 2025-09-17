CREATE DATABASE  IF NOT EXISTS `hoclieudb` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `hoclieudb`;
-- MySQL dump 10.13  Distrib 8.0.40, for Win64 (x86_64)
--
-- Host: localhost    Database: hoclieudb
-- ------------------------------------------------------
-- Server version	8.0.40

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `classroom`
--

DROP TABLE IF EXISTS `classroom`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `classroom` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci,
  `teacher_id` int NOT NULL,
  `start_time` time DEFAULT NULL,
  `end_time` time DEFAULT NULL,
  `price` decimal(12,2) NOT NULL DEFAULT '0.00',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `teacher_id` (`teacher_id`),
  CONSTRAINT `classroom_ibfk_1` FOREIGN KEY (`teacher_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `classroom`
--

LOCK TABLES `classroom` WRITE;
/*!40000 ALTER TABLE `classroom` DISABLE KEYS */;
INSERT INTO `classroom` VALUES (2,'Toán','Dạy toán lớp 12',1,'04:17:00','16:17:00',0.00,'2025-09-16 16:17:54'),(3,'Văn','adu',1,'18:33:00','20:33:00',0.00,'2025-09-17 15:33:29'),(4,'Anh','qưe',1,'15:48:00','19:47:00',0.00,'2025-09-17 15:47:21'),(5,'lop chuyen','ass',1,'20:38:00','20:41:00',100000.00,'2025-09-17 20:35:19'),(6,'lop x','ass',1,'21:31:00','21:35:00',100000.00,'2025-09-17 21:30:00'),(7,'lop x','ass',1,'22:37:00','12:41:00',100000.00,'2025-09-17 21:37:53'),(8,'lop x','ass',1,'22:48:00','12:48:00',100000.00,'2025-09-17 21:48:08'),(9,'lop x','ass',1,'22:03:00','12:03:00',100000.00,'2025-09-17 22:03:09'),(10,'lop x','ass',1,'22:12:00','12:12:00',100000.00,'2025-09-17 22:12:32'),(11,'lop x','ass',1,'12:24:00','13:24:00',100000.00,'2025-09-17 22:24:27'),(12,'lop x','ass',1,'22:32:00','12:32:00',100000.00,'2025-09-17 22:32:44'),(13,'lop x','ass',1,'23:36:00','14:36:00',100000.00,'2025-09-17 22:36:45'),(14,'lop x','ass',1,'22:48:00','22:51:00',100000.00,'2025-09-17 22:45:53'),(15,'lop x','ass',1,'22:49:00','22:52:00',100000.00,'2025-09-17 22:48:52'),(16,'lop x','ass',1,'22:52:00','13:52:00',100000.00,'2025-09-17 22:52:10'),(17,'lop x','ass',1,'22:56:00','22:57:00',100000.00,'2025-09-17 22:52:16'),(18,'lop x','ass',1,'23:06:00','12:06:00',100000.00,'2025-09-17 23:06:26'),(19,'lop x','ass',1,'23:16:00','23:17:00',100000.00,'2025-09-17 23:16:10'),(20,'lop x','ass',1,'12:19:00','15:19:00',100000.00,'2025-09-17 23:19:03'),(21,'lop x','ass',1,'23:23:00','23:24:00',10000.00,'2025-09-17 23:23:35'),(22,'lop x','ass',1,'23:26:00','23:28:00',10000.00,'2025-09-17 23:26:54'),(23,'lop x','ass',1,'23:35:00','14:34:00',10000.00,'2025-09-17 23:34:23'),(24,'lop x','ass',1,'12:38:00','23:43:00',10000.00,'2025-09-17 23:38:10'),(25,'lop x','ass',1,'00:06:00','04:03:00',10000.00,'2025-09-18 00:03:44'),(26,'lop x','ass',1,'00:09:00','01:09:00',10000.00,'2025-09-18 00:09:33'),(27,'lop x','ass',1,'00:23:00','02:19:00',10000.00,'2025-09-18 00:19:37'),(28,'lop x','ass',1,'01:23:00','03:23:00',10000.00,'2025-09-18 00:23:48');
/*!40000 ALTER TABLE `classroom` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-09-18  0:28:39
