CREATE DATABASE  IF NOT EXISTS `hoclieudb` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `hoclieudb`;
-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: localhost    Database: hoclieudb
-- ------------------------------------------------------
-- Server version	8.0.41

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
-- Table structure for table `answer`
--

DROP TABLE IF EXISTS `answer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `answer` (
  `id` int NOT NULL AUTO_INCREMENT,
  `question_id` int NOT NULL,
  `content` varchar(255) NOT NULL,
  `is_correct` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `question_id` (`question_id`),
  CONSTRAINT `answer_ibfk_1` FOREIGN KEY (`question_id`) REFERENCES `question` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `answer`
--

LOCK TABLES `answer` WRITE;
/*!40000 ALTER TABLE `answer` DISABLE KEYS */;
INSERT INTO `answer` VALUES (1,1,'Đúng',0),(2,1,'Sai',1),(3,2,'Số hàng độc lập',1),(4,2,'Số cột độc lập',1),(5,2,'Tổng số dòng',0),(6,3,'Số hàng = số cột',1),(7,3,'Số hàng ≠ số cột',0),(8,4,'2x',1),(9,4,'x',0),(10,4,'x^3',0),(11,5,'sin(x) + C',1),(12,5,'-sin(x) + C',0),(13,5,'cos(x) + C',0),(14,6,'0',0),(15,6,'1',1),(16,6,'∞',0);
/*!40000 ALTER TABLE `answer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chat_message`
--

DROP TABLE IF EXISTS `chat_message`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `chat_message` (
  `id` int NOT NULL AUTO_INCREMENT,
  `classroom_id` int NOT NULL,
  `sender_id` int NOT NULL,
  `message` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL,
  `sent_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `classroom_id` (`classroom_id`),
  KEY `sender_id` (`sender_id`),
  CONSTRAINT `chat_message_ibfk_1` FOREIGN KEY (`classroom_id`) REFERENCES `classroom` (`id`),
  CONSTRAINT `chat_message_ibfk_2` FOREIGN KEY (`sender_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat_message`
--

LOCK TABLES `chat_message` WRITE;
/*!40000 ALTER TABLE `chat_message` DISABLE KEYS */;
/*!40000 ALTER TABLE `chat_message` ENABLE KEYS */;
UNLOCK TABLES;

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
  `start_time` datetime DEFAULT NULL,
  `end_time` datetime DEFAULT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `teacher_id` (`teacher_id`),
  CONSTRAINT `classroom_ibfk_1` FOREIGN KEY (`teacher_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `classroom`
--

LOCK TABLES `classroom` WRITE;
/*!40000 ALTER TABLE `classroom` DISABLE KEYS */;
/*!40000 ALTER TABLE `classroom` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `enrollment`
--

DROP TABLE IF EXISTS `enrollment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `enrollment` (
  `id` int NOT NULL AUTO_INCREMENT,
  `classroom_id` int NOT NULL,
  `student_id` int NOT NULL,
  `enrolled_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `classroom_id` (`classroom_id`),
  KEY `student_id` (`student_id`),
  CONSTRAINT `enrollment_ibfk_1` FOREIGN KEY (`classroom_id`) REFERENCES `classroom` (`id`),
  CONSTRAINT `enrollment_ibfk_2` FOREIGN KEY (`student_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `enrollment`
--

LOCK TABLES `enrollment` WRITE;
/*!40000 ALTER TABLE `enrollment` DISABLE KEYS */;
/*!40000 ALTER TABLE `enrollment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exam`
--

DROP TABLE IF EXISTS `exam`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `exam` (
  `id` int NOT NULL AUTO_INCREMENT,
  `topic_id` int NOT NULL,
  `teacher_id` int NOT NULL,
  `name` varchar(150) NOT NULL,
  `description` text,
  PRIMARY KEY (`id`),
  KEY `topic_id` (`topic_id`),
  KEY `teacher_id` (`teacher_id`),
  CONSTRAINT `exam_ibfk_1` FOREIGN KEY (`topic_id`) REFERENCES `topic` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `exam_ibfk_2` FOREIGN KEY (`teacher_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exam`
--

LOCK TABLES `exam` WRITE;
/*!40000 ALTER TABLE `exam` DISABLE KEYS */;
INSERT INTO `exam` VALUES (1,1,6,'Đề thi Đại số cơ bản','Kiểm tra kiến thức cơ bản về đại số tuyến tính'),(2,2,6,'Đề thi Giải tích cơ bản','Kiểm tra kiến thức cơ bản về giải tích 1');
/*!40000 ALTER TABLE `exam` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `exam_attempt`
--

DROP TABLE IF EXISTS `exam_attempt`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `exam_attempt` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `exam_name` varchar(255) NOT NULL,
  `correct_count` int DEFAULT '0',
  `total_questions` int DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `exam_attempt_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `exam_attempt`
--

LOCK TABLES `exam_attempt` WRITE;
/*!40000 ALTER TABLE `exam_attempt` DISABLE KEYS */;
INSERT INTO `exam_attempt` VALUES (1,6,'Đề thi Đại số cơ bản',1,3),(2,6,'Đề thi Đại số cơ bản',2,3);
/*!40000 ALTER TABLE `exam_attempt` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `learning_level`
--

DROP TABLE IF EXISTS `learning_level`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `learning_level` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `description` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `learning_level`
--

LOCK TABLES `learning_level` WRITE;
/*!40000 ALTER TABLE `learning_level` DISABLE KEYS */;
INSERT INTO `learning_level` VALUES (1,'Cơ bản','Kiến thức nền tảng cho người mới học'),(2,'Trung cấp','Kiến thức ở mức độ trung bình'),(3,'Nâng cao','Kiến thức chuyên sâu dành cho người đã có nền tảng'),(4,'Chuyên gia','Tài liệu nghiên cứu, nâng cao kiến thức ở mức chuyên gia');
/*!40000 ALTER TABLE `learning_level` ENABLE KEYS */;
UNLOCK TABLES;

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
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `material`
--

LOCK TABLES `material` WRITE;
/*!40000 ALTER TABLE `material` DISABLE KEYS */;
INSERT INTO `material` VALUES (1,1,1,2,'Bài giảng Đại số cơ bản','pdf','/files/algebra_basic.pdf','Tài liệu PDF cho môn Đại số','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(2,1,2,2,'Slide Ma trận nâng cao','slide','/files/matrix_slide.pptx','Slide về ma trận và ứng dụng','2025-09-09 19:19:04','2025-09-16 09:34:37','public'),(3,2,1,2,'Giới hạn và đạo hàm','pdf','/files/calculus_intro.pdf','Tài liệu giải tích cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(4,4,1,3,'Cơ học cổ điển căn bản','pdf','/files/mechanics_basic.pdf','Tài liệu cơ học cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(5,5,2,3,'Slide Điện từ học','slide','/files/electromagnetic.pptx','Slide thuyết trình môn điện từ học','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(6,6,1,4,'Java cơ bản cho người mới bắt đầu','pdf','/files/java_basic.pdf','Giới thiệu ngôn ngữ Java','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(7,6,3,4,'Video OOP trong Java','video','/videos/java_oop.mp4','Video bài giảng OOP nâng cao','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(8,7,1,4,'SQL cơ bản','pdf','/files/sql_intro.pdf','Hướng dẫn học SQL cho người mới','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(9,7,2,4,'Slide CSDL nâng cao','slide','/files/db_advanced.pptx','Slide về tối ưu hóa CSDL','2025-09-09 19:19:04','2025-09-09 19:19:04','private'),(10,9,1,2,'Ngữ pháp cơ bản tiếng Anh','pdf','/files/english_grammar.pdf','Tài liệu ngữ pháp cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(11,10,2,2,'Tài liệu Tiếng Anh chuyên ngành CNTT','reference','/files/english_it.pdf','Tài liệu tham khảo cho CNTT','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(12,11,1,3,'Kinh tế vi mô nhập môn','pdf','/files/microeconomics.pdf','Giáo trình vi mô cơ bản','2025-09-09 19:19:04','2025-09-09 19:19:04','public'),(13,12,2,3,'Kinh tế vĩ mô nâng cao','pdf','/files/macroeconomics.pdf','Tài liệu nghiên cứu vĩ mô','2025-09-09 19:19:04','2025-09-09 19:19:04','archived'),(14,6,1,1,'Nguyễn Trung Anh Tuấn','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','java',NULL,NULL,'public'),(15,6,1,1,'java','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','java','2025-09-12 07:37:29','2025-09-12 07:37:29','public'),(16,6,2,1,'Nguyễn Trung Anh Tuấn','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','java','2025-09-12 07:51:53','2025-09-12 07:51:53','public'),(17,6,3,1,'java','reference','https://res.cloudinary.com/dqtk7akkz/raw/upload/v1757638742/hl2yjlq7d0txgeheor4k','java','2025-09-12 07:58:11','2025-09-12 07:58:11','public'),(18,3,1,1,'Bài giảng Đại số cơ bản','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','Tài liệu PDF cho môn Đại số','2025-09-12 12:56:57','2025-09-12 12:56:57','public'),(19,11,1,1,'Bài giảng Đại số cơ bản','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','Tài liệu PDF cho môn Đại số','2025-09-12 12:57:17','2025-09-12 12:57:17','public'),(20,1,2,1,'Bài giảng Đại số cơ bản','reference','https://cdn-media.sforum.vn/storage/app/media/anh-dep-54.jpg','Tài liệu PDF cho môn Đại số','2025-09-12 12:57:26','2025-09-12 12:57:26','public'),(21,6,1,1,'abc','reference','https://res.cloudinary.com/dqtk7akkz/raw/upload/v1757658931/z1ploftdwwritm5l17a8','nhap','2025-09-12 13:34:41','2025-09-12 13:34:41','public'),(22,4,1,1,'Nguyễn Trung Anh Tuấn','reference','https://res.cloudinary.com/dqtk7akkz/raw/upload/v1757985337/etosdenw0p3howd5du3s','java','2025-09-16 08:14:54','2025-09-16 08:14:54','public');
/*!40000 ALTER TABLE `material` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `material_feedback`
--

DROP TABLE IF EXISTS `material_feedback`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `material_feedback` (
  `id` int NOT NULL AUTO_INCREMENT,
  `material_id` int NOT NULL,
  `user_id` int NOT NULL,
  `type` enum('NOTE','COMMENT','QUESTION') CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL,
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL,
  `is_private` tinyint(1) DEFAULT '0',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `material_id` (`material_id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `material_feedback_ibfk_1` FOREIGN KEY (`material_id`) REFERENCES `material` (`id`) ON DELETE CASCADE,
  CONSTRAINT `material_feedback_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_520_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `material_feedback`
--

LOCK TABLES `material_feedback` WRITE;
/*!40000 ALTER TABLE `material_feedback` DISABLE KEYS */;
/*!40000 ALTER TABLE `material_feedback` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `question`
--

DROP TABLE IF EXISTS `question`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `question` (
  `id` int NOT NULL AUTO_INCREMENT,
  `exam_id` int NOT NULL,
  `content` text NOT NULL,
  PRIMARY KEY (`id`),
  KEY `exam_id` (`exam_id`),
  CONSTRAINT `question_ibfk_1` FOREIGN KEY (`exam_id`) REFERENCES `exam` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `question`
--

LOCK TABLES `question` WRITE;
/*!40000 ALTER TABLE `question` DISABLE KEYS */;
INSERT INTO `question` VALUES (1,1,'Ma trận A nhân B có bằng B nhân A không?'),(2,1,'Định nghĩa hạng của ma trận là gì?'),(3,1,'Khi nào một ma trận được gọi là ma trận vuông?'),(4,2,'Đạo hàm của hàm số y = x^2 là gì?'),(5,2,'Nguyên hàm của hàm số y = cos(x) là gì?'),(6,2,'Giới hạn lim(x→0) (sin(x)/x) bằng bao nhiêu?');
/*!40000 ALTER TABLE `question` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `subject`
--

DROP TABLE IF EXISTS `subject`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `subject` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `description` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `subject`
--

LOCK TABLES `subject` WRITE;
/*!40000 ALTER TABLE `subject` DISABLE KEYS */;
INSERT INTO `subject` VALUES (1,'Toán học','Các môn liên quan đến toán học cơ bản và nâng cao'),(2,'Vật lý','Các môn liên quan đến vật lý cơ bản, cơ học, điện từ'),(3,'Công nghệ thông tin','Lập trình, cơ sở dữ liệu, mạng máy tính'),(4,'Ngôn ngữ Anh','Tiếng Anh cơ bản và chuyên ngành'),(5,'Kinh tế học','Nguyên lý kinh tế, vi mô, vĩ mô và tài chính');
/*!40000 ALTER TABLE `subject` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `topic`
--

DROP TABLE IF EXISTS `topic`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `topic` (
  `id` int NOT NULL AUTO_INCREMENT,
  `subject_id` int NOT NULL,
  `name` varchar(100) NOT NULL,
  `description` text,
  PRIMARY KEY (`id`),
  KEY `subject_id` (`subject_id`),
  CONSTRAINT `topic_ibfk_1` FOREIGN KEY (`subject_id`) REFERENCES `subject` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `topic`
--

LOCK TABLES `topic` WRITE;
/*!40000 ALTER TABLE `topic` DISABLE KEYS */;
INSERT INTO `topic` VALUES (1,1,'Đại số','Các kiến thức về đại số tuyến tính, ma trận'),(2,1,'Giải tích','Giới hạn, đạo hàm, tích phân và ứng dụng'),(3,1,'Xác suất thống kê','Lý thuyết xác suất và thống kê ứng dụng'),(4,2,'Cơ học cổ điển','Động lực học, tĩnh học, cơ học chất lưu'),(5,2,'Điện từ học','Điện trường, từ trường và sóng điện từ'),(6,3,'Lập trình Java','Ngôn ngữ lập trình Java cơ bản và nâng cao'),(7,3,'Cơ sở dữ liệu','SQL, mô hình dữ liệu và quản trị CSDL'),(8,3,'Mạng máy tính','Nguyên lý mạng, TCP/IP, bảo mật mạng'),(9,4,'Ngữ pháp cơ bản','Các thì, cấu trúc câu cơ bản'),(10,4,'Tiếng Anh chuyên ngành CNTT','Thuật ngữ và kỹ năng đọc hiểu tài liệu CNTT'),(11,5,'Kinh tế vi mô','Cung cầu, thị trường và hành vi người tiêu dùng'),(12,5,'Kinh tế vĩ mô','GDP, lạm phát, thất nghiệp và chính sách tiền tệ');
/*!40000 ALTER TABLE `topic` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `name` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `password` varchar(255) NOT NULL,
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `user_role` varchar(15) NOT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'admin1','Nguyễn Văn A','admin1@example.com','$2a$10$5X9k5N1sTc1/CjVH5XJoje3QMYijH3ETpgkox00R0MdPaJPPrf7wO','2025-09-09 19:19:04','ROLE_ADMIN',NULL),(2,'lect1','Trần Thị B','lecturer1@example.com','123456','2025-09-09 19:19:04','ROLE_USER',NULL),(3,'lect2','Lê Văn C','lecturer2@example.com','123456','2025-09-09 19:19:04','ROLE_USER',NULL),(4,'lect3','Phạm Thị D','lecturer3@example.com','123456','2025-09-09 19:19:04','ROLE_USER',NULL),(5,'a','a','danhvisk2004@gmail.com','$2a$10$W1aYpieIVAS.HUyyGrQNW.xynq8.Io2br5zXDeGpVgte0MganG35.',NULL,'ROLE_USER','https://res.cloudinary.com/dqtk7akkz/image/upload/v1757953807/ugfqxqseqgmhbiq1db1t.png'),(6,'tuan','Nguyễn Trung Anh Tuấn','minhtuan88@gmail.com','$2a$10$k.UYaFTkfBu0vL8E.iU/aOH8Shfy83MyGsArBdRja7nX9WfPmoxXa',NULL,'ROLE_TEACHER','https://res.cloudinary.com/dqtk7akkz/image/upload/v1757983123/ysbpkz6esfzadv4lnfga.jpg');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'hoclieudb'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-09-17 10:39:34
