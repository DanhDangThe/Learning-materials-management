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
-- Table structure for table `material`
--

DROP TABLE IF EXISTS `material`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `material` (
  `id` int NOT NULL AUTO_INCREMENT,
  `topic_id` int NOT NULL,
  `level_id` int DEFAULT NULL,
  `uploader_id` int NOT NULL,
  `name` varchar(200) NOT NULL,
  `type` enum('pdf','slide','video','reference') NOT NULL,
  `file_url` varchar(255) NOT NULL,
  `description` text,
  `uploaded_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `status` enum('public','private','archived') NOT NULL DEFAULT 'public',
  PRIMARY KEY (`id`),
  KEY `topic_id` (`topic_id`),
  KEY `level_id` (`level_id`),
  KEY `uploader_id` (`uploader_id`),
  CONSTRAINT `material_ibfk_1` FOREIGN KEY (`topic_id`) REFERENCES `topic` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `material_ibfk_2` FOREIGN KEY (`level_id`) REFERENCES `learning_level` (`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `material_ibfk_3` FOREIGN KEY (`uploader_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `material`
--

LOCK TABLES `material` WRITE;
/*!40000 ALTER TABLE `material` DISABLE KEYS */;
INSERT INTO `material` VALUES (1,1,1,2,'Bài giảng Đại số cơ bản','pdf','/files/algebra_basic.pdf','Tài liệu PDF cho môn Đại số','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(2,1,2,2,'Slide Ma trận nâng cao','slide','/files/matrix_slide.pptx','Slide về ma trận và ứng dụng','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(3,2,1,2,'Giới hạn và đạo hàm','pdf','/files/calculus_intro.pdf','Tài liệu giải tích cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(4,4,1,3,'Cơ học cổ điển căn bản','pdf','/files/mechanics_basic.pdf','Tài liệu cơ học cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(5,5,2,3,'Slide Điện từ học','slide','/files/electromagnetic.pptx','Slide thuyết trình môn điện từ học','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(6,6,1,4,'Java cơ bản cho người mới bắt đầu','pdf','/files/java_basic.pdf','Giới thiệu ngôn ngữ Java','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(7,6,3,4,'Video OOP trong Java','video','/videos/java_oop.mp4','Video bài giảng OOP nâng cao','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(8,7,1,4,'SQL cơ bản','pdf','/files/sql_intro.pdf','Hướng dẫn học SQL cho người mới','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(9,7,2,4,'Slide CSDL nâng cao','slide','/files/db_advanced.pptx','Slide về tối ưu hóa CSDL','2025-09-09 19:19:04','2025-09-09 19:19:04','private'),(10,9,1,2,'Ngữ pháp cơ bản tiếng Anh','pdf','/files/english_grammar.pdf','Tài liệu ngữ pháp cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(11,10,2,2,'Tài liệu Tiếng Anh chuyên ngành CNTT','reference','/files/english_it.pdf','Tài liệu tham khảo cho CNTT','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(12,11,1,3,'Kinh tế vi mô nhập môn','pdf','/files/microeconomics.pdf','Giáo trình vi mô cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(13,12,2,3,'Kinh tế vĩ mô nâng cao','pdf','/files/macroeconomics.pdf','Tài liệu nghiên cứu vĩ mô','2025-09-09 19:19:04','2025-09-09 19:19:04','archived'),(14,6,1,1,'Nguyễn Trung Anh Tuấn','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','java',NULL,NULL,'public'),(15,6,1,1,'java','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','java','2025-09-12 07:37:29','2025-09-12 07:37:29','public'),(16,6,2,1,'Nguyễn Trung Anh Tuấn','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','java','2025-09-12 07:51:53','2025-09-12 07:51:53','public'),(17,6,3,1,'java','reference','https://res.cloudinary.com/dqtk7akkz/raw/upload/v1757638742/hl2yjlq7d0txgeheor4k','java','2025-09-12 07:58:11','2025-09-12 07:58:11','public'),(18,3,1,1,'Bài giảng Đại số cơ bản','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','Tài liệu PDF cho môn Đại số','2025-09-12 12:56:57','2025-09-12 12:56:57','public'),(19,11,1,1,'Bài giảng Đại số cơ bản','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','Tài liệu PDF cho môn Đại số','2025-09-12 12:57:17','2025-09-12 12:57:17','public'),(20,1,2,1,'Bài giảng Đại số cơ bản','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','Tài liệu PDF cho môn Đại số','2025-09-12 12:57:26','2025-09-12 12:57:26','public'),(21,6,1,1,'abc','reference','https://res.cloudinary.com/dqtk7akkz/raw/upload/v1757658931/z1ploftdwwritm5l17a8','nhap','2025-09-12 13:34:41','2025-09-12 13:34:41','public');
/*!40000 ALTER TABLE `material` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-09-18  0:28:38
