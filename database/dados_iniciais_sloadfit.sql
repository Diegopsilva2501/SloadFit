-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: sloadfit_db
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Dumping data for table `caracteristicas_exercicios`
--

LOCK TABLES `caracteristicas_exercicios` WRITE;
/*!40000 ALTER TABLE `caracteristicas_exercicios` DISABLE KEYS */;
INSERT INTO `caracteristicas_exercicios` VALUES (1,1,0,0,1,'Em pe','Agachamento com barra'),(2,2,0,0,1,'Em pe','Agachamento com peso corporal'),(3,3,0,0,0,'Sentado','Exercicio realizado no leg press'),(4,4,0,0,0,'Sentado','Extensao de joelhos na maquina'),(5,5,0,0,0,'Sentado','Puxada vertical na maquina'),(6,6,0,0,0,'Sentado','Puxada articulada'),(7,7,0,0,0,'Sentado','Remada horizontal'),(8,8,0,0,0,'Sentado','Puxada com apoio'),(9,9,0,0,0,'Sentado','Supino inclinado com halteres'),(10,10,0,0,0,'Deitado','Supino reto com barra'),(11,11,0,0,0,'Apoiado','Flexao de bracos'),(12,12,0,0,0,'Em pe','Crossover na polia'),(13,13,0,0,0,'Em pe','Rosca direta'),(14,14,0,0,0,'Em pe','Rosca martelo'),(15,15,0,0,0,'Sentado','Rosca Scott'),(16,16,0,0,0,'Em pe','Rosca na polia'),(17,17,0,0,0,'Em pe','Desenvolvimento de ombros'),(18,18,0,0,0,'Em pe','Elevacao lateral'),(19,19,0,0,0,'Em pe','Elevacao frontal'),(20,20,0,0,0,'Em pe','Extensao de triceps na polia'),(21,21,0,0,0,'Deitado','Extensao de triceps deitado'),(22,22,0,0,0,'Deitado','Rosca francesa'),(23,23,0,0,0,'Em pe','Caminhada ou corrida na esteira'),(24,24,0,0,0,'Sentado','Pedalada na bicicleta ergometrica'),(25,25,1,1,1,'Em pe','Burpee com salto'),(26,26,0,0,0,'Apoiado','Escalador cruzado'),(27,27,1,1,1,'Em pe','Agachamento com salto'),(28,28,0,0,0,'Apoiado','Prancha'),(29,29,0,0,0,'Deitado','Abdominal no solo'),(30,30,1,1,1,'Em pe','Pular corda'),(31,31,0,0,0,'Deitado','Abdominal alternado');
/*!40000 ALTER TABLE `caracteristicas_exercicios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `exercicios`
--

LOCK TABLES `exercicios` WRITE;
/*!40000 ALTER TABLE `exercicios` DISABLE KEYS */;
INSERT INTO `exercicios` VALUES (1,1,'Agachamento na barra',NULL),(2,1,'Agachamento livre',NULL),(3,1,'Leg Press 45°',NULL),(4,1,'Cadeira extensora',NULL),(5,2,'Puxada frontal',NULL),(6,2,'Pulley articulado',NULL),(7,2,'Remada baixa',NULL),(8,2,'Puxada graviton',NULL),(9,3,'Supino inclinado com halteres',NULL),(10,3,'Supino reto com barra',NULL),(11,3,'Flexões',NULL),(12,3,'Crossover com pegada alta',NULL),(13,4,'Rosca direta',NULL),(14,4,'Rosca martelo',NULL),(15,4,'Rosca Scott',NULL),(16,4,'Rosca na polia',NULL),(17,5,'Desenvolvimento de ombro',NULL),(18,5,'Elevação lateral',NULL),(19,5,'Elevação frontal',NULL),(20,6,'Extensão de tríceps em pé',NULL),(21,6,'Extensão de tríceps deitado',NULL),(22,6,'Rosca francesa',NULL),(23,9,'Esteira',NULL),(24,9,'Bicicleta ergométrica',NULL),(25,7,'Burpee',NULL),(26,7,'Escalador cruzado',NULL),(27,7,'Agachamento com pulo',NULL),(28,8,'Prancha',NULL),(29,8,'Abdominal solo',NULL),(30,9,'Pular corda',NULL),(31,8,'Abdominal alternado',NULL);
/*!40000 ALTER TABLE `exercicios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `grupos_musculares`
--

LOCK TABLES `grupos_musculares` WRITE;
/*!40000 ALTER TABLE `grupos_musculares` DISABLE KEYS */;
INSERT INTO `grupos_musculares` VALUES (8,'Abdômen'),(4,'Bíceps'),(9,'Cardio'),(7,'Corpo inteiro'),(2,'Costas'),(5,'Ombro'),(3,'Peito'),(1,'Perna'),(6,'Tríceps');
/*!40000 ALTER TABLE `grupos_musculares` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `modelo_treino_dias`
--

LOCK TABLES `modelo_treino_dias` WRITE;
/*!40000 ALTER TABLE `modelo_treino_dias` DISABLE KEYS */;
INSERT INTO `modelo_treino_dias` VALUES (1,1,'Treino A','Segunda-feira'),(2,1,'Treino B','Quinta-feira'),(3,2,'Treino A','Segunda-feira'),(4,2,'Treino B','Quarta-feira'),(5,2,'Treino C','Sexta-feira'),(6,3,'Treino A','Segunda-feira'),(7,3,'Treino B','Terça-feira'),(8,3,'Treino C','Quinta-feira'),(9,3,'Treino D','Sexta-feira'),(10,4,'Treino A','Segunda-feira'),(11,4,'Treino B','Terça-feira'),(12,4,'Treino C','Quarta-feira'),(13,4,'Treino D','Quinta-feira'),(14,4,'Treino E','Sexta-feira'),(15,5,'Treino A','Segunda-feira'),(16,5,'Treino B','Quinta-feira'),(17,6,'Treino A','Segunda-feira'),(18,6,'Treino B','Quarta-feira'),(19,6,'Treino C','Sexta-feira'),(20,7,'Treino A','Segunda-feira'),(21,7,'Treino B','Terça-feira'),(22,7,'Treino C','Quinta-feira'),(23,7,'Treino D','Sexta-feira'),(24,8,'Treino A','Segunda-feira'),(25,8,'Treino B','Terça-feira'),(26,8,'Treino C','Quarta-feira'),(27,8,'Treino D','Quinta-feira'),(28,8,'Treino E','Sexta-feira'),(29,9,'Treino A','Segunda-feira'),(30,9,'Treino B','Quinta-feira'),(31,10,'Treino A','Segunda-feira'),(32,10,'Treino B','Quarta-feira'),(33,10,'Treino C','Sexta-feira'),(34,11,'Treino A','Segunda-feira'),(35,11,'Treino B','Terça-feira'),(36,11,'Treino C','Quinta-feira'),(37,11,'Treino D','Sexta-feira'),(38,12,'Treino A','Segunda-feira'),(39,12,'Treino B','Terça-feira'),(40,12,'Treino C','Quarta-feira'),(41,12,'Treino D','Quinta-feira'),(42,12,'Treino E','Sexta-feira');
/*!40000 ALTER TABLE `modelo_treino_dias` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `modelo_treino_exercicios`
--

LOCK TABLES `modelo_treino_exercicios` WRITE;
/*!40000 ALTER TABLE `modelo_treino_exercicios` DISABLE KEYS */;
INSERT INTO `modelo_treino_exercicios` VALUES (1,3,17,3,10,NULL,1,NULL),(2,3,18,3,10,NULL,2,NULL),(3,3,19,3,10,NULL,3,NULL),(4,3,20,3,10,NULL,4,NULL),(5,3,21,3,10,NULL,5,NULL),(6,3,22,3,10,NULL,6,NULL),(7,3,9,3,10,NULL,7,NULL),(8,3,10,3,10,NULL,8,'Só barra'),(9,3,11,3,10,NULL,9,'Peso corporal'),(10,3,12,3,10,NULL,10,NULL),(11,4,5,3,10,NULL,1,NULL),(12,4,6,3,10,NULL,2,NULL),(13,4,7,3,10,NULL,3,NULL),(14,4,8,3,10,NULL,4,NULL),(15,4,13,3,10,NULL,5,NULL),(16,4,14,3,10,NULL,6,NULL),(17,4,15,3,10,NULL,7,'Cada lado'),(18,4,16,3,10,NULL,8,NULL),(19,5,1,3,10,NULL,1,'Só barra'),(20,5,2,3,10,NULL,2,NULL),(21,5,3,3,10,NULL,3,'Cada lado'),(22,5,4,3,10,NULL,4,NULL),(32,6,9,3,10,NULL,1,NULL),(33,6,10,3,10,NULL,2,'Só barra'),(34,6,11,3,10,NULL,3,'Peso corporal'),(35,6,12,3,10,NULL,4,NULL),(36,6,20,3,10,NULL,5,NULL),(37,6,21,3,10,NULL,6,NULL),(38,6,22,3,10,NULL,7,NULL),(39,7,5,3,10,NULL,1,NULL),(40,7,6,3,10,NULL,2,NULL),(41,7,7,3,10,NULL,3,NULL),(42,7,8,3,10,NULL,4,NULL),(43,7,13,3,10,NULL,5,NULL),(44,7,14,3,10,NULL,6,NULL),(45,7,15,3,10,NULL,7,'Cada lado'),(46,7,16,3,10,NULL,8,NULL),(47,8,1,3,10,NULL,1,'Só barra'),(48,8,2,3,10,NULL,2,NULL),(49,8,3,3,10,NULL,3,'Cada lado'),(50,8,4,3,10,NULL,4,NULL),(51,9,17,3,10,NULL,1,NULL),(52,9,18,3,10,NULL,2,NULL),(53,9,19,3,10,NULL,3,NULL),(63,10,9,3,10,NULL,1,NULL),(64,10,10,3,10,NULL,2,'Só barra'),(65,10,11,3,10,NULL,3,'Peso corporal'),(66,10,12,3,10,NULL,4,NULL),(67,11,5,3,10,NULL,1,NULL),(68,11,6,3,10,NULL,2,NULL),(69,11,7,3,10,NULL,3,NULL),(70,11,8,3,10,NULL,4,NULL),(71,12,1,3,10,NULL,1,'Só barra'),(72,12,2,3,10,NULL,2,NULL),(73,12,3,3,10,NULL,3,'Cada lado'),(74,12,4,3,10,NULL,4,NULL),(75,13,17,3,10,NULL,1,NULL),(76,13,18,3,10,NULL,2,NULL),(77,13,19,3,10,NULL,3,NULL),(78,14,13,3,10,NULL,1,NULL),(79,14,14,3,10,NULL,2,NULL),(80,14,15,3,10,NULL,3,'Cada lado'),(81,14,16,3,10,NULL,4,NULL),(82,14,20,3,10,NULL,5,NULL),(83,14,21,3,10,NULL,6,NULL),(84,14,22,3,10,NULL,7,NULL),(101,17,23,1,NULL,1200,1,'20 minutos'),(102,17,25,3,10,NULL,2,'Peso corporal'),(103,17,28,3,NULL,60,3,'Tempo por série'),(104,18,24,1,NULL,1200,1,'20 minutos'),(105,18,26,3,15,NULL,2,'Peso corporal'),(106,19,27,3,10,NULL,1,'Peso corporal'),(107,19,29,3,10,NULL,2,'Peso corporal'),(108,15,23,1,NULL,1200,1,'20 minutos'),(109,15,25,3,10,NULL,2,'Peso corporal'),(110,15,28,3,NULL,60,3,'Tempo por série'),(111,15,29,3,10,NULL,4,'Peso corporal'),(112,16,24,1,NULL,1200,1,'20 minutos'),(113,16,26,3,15,NULL,2,'Peso corporal'),(114,16,27,3,10,NULL,3,'Peso corporal'),(115,20,23,1,NULL,1200,1,'20 minutos'),(116,20,25,3,10,NULL,2,'Peso corporal'),(117,21,24,1,NULL,1200,1,'20 minutos'),(118,21,26,3,15,NULL,2,'Peso corporal'),(119,22,27,3,10,NULL,1,'Peso corporal'),(120,22,29,3,10,NULL,2,'Peso corporal'),(121,23,28,3,NULL,60,1,'Tempo por série'),(122,24,23,1,NULL,1200,1,'20 minutos'),(123,24,25,3,10,NULL,2,'Peso corporal'),(124,25,24,1,NULL,1200,1,'20 minutos'),(125,26,27,3,10,NULL,1,'Peso corporal'),(126,26,28,3,NULL,60,2,'Tempo por série'),(127,27,26,3,15,NULL,1,'Peso corporal'),(128,28,29,3,10,NULL,1,'Peso corporal'),(129,31,23,1,NULL,1200,1,'20 minutos'),(130,31,29,3,10,NULL,2,'Peso corporal'),(131,32,24,1,NULL,1200,1,'20 minutos'),(132,32,28,3,NULL,60,2,'Tempo por série'),(133,33,30,3,NULL,180,1,'3 minutos por série'),(134,33,31,3,15,NULL,2,'Peso corporal'),(136,29,23,1,NULL,1200,1,'20 minutos'),(137,29,30,3,NULL,180,2,'3 minutos por série'),(138,29,28,3,NULL,60,3,'Tempo por série'),(139,30,24,1,NULL,1200,1,'20 minutos'),(140,30,29,3,10,NULL,2,'Peso corporal'),(141,30,31,3,15,NULL,3,'Peso corporal'),(143,34,23,1,NULL,1200,1,'20 minutos'),(144,34,29,3,10,NULL,2,'Peso corporal'),(145,35,24,1,NULL,1200,1,'20 minutos'),(146,36,30,3,NULL,180,1,'3 minutos por série'),(147,36,28,3,NULL,60,2,'Tempo por série'),(148,37,31,3,15,NULL,1,'Peso corporal'),(150,38,23,1,NULL,1200,1,'20 minutos'),(151,39,24,1,NULL,1200,1,'20 minutos'),(152,40,30,3,NULL,180,1,'3 minutos por série'),(153,41,28,3,NULL,60,1,'Tempo por série'),(154,41,29,3,10,NULL,2,'Peso corporal'),(155,42,31,3,15,NULL,1,'Peso corporal'),(157,1,9,3,10,NULL,1,'5 kg'),(158,1,10,3,10,NULL,2,'Só barra'),(159,1,11,3,10,NULL,3,'Peso corporal'),(160,1,5,3,10,NULL,4,'10 kg'),(161,1,7,3,10,NULL,5,'10 kg'),(162,1,2,3,10,NULL,6,NULL),(163,1,3,3,10,NULL,7,'10 kg - cada lado'),(164,1,17,3,10,NULL,8,'5 kg'),(165,1,13,3,10,NULL,9,'5 kg'),(166,1,20,3,10,NULL,10,'5 kg'),(167,1,18,3,10,NULL,11,'5 kg'),(168,2,12,3,10,NULL,1,'5 kg'),(169,2,6,3,10,NULL,2,'10 kg'),(170,2,8,3,10,NULL,3,'75 kg'),(171,2,1,3,10,NULL,4,'Só barra'),(172,2,4,3,10,NULL,5,'10 kg'),(173,2,19,3,10,NULL,6,'5 kg'),(174,2,14,3,10,NULL,7,'5 kg'),(175,2,15,3,10,NULL,8,'5 kg'),(176,2,16,3,10,NULL,9,'5 kg'),(177,2,21,3,10,NULL,10,'5 kg'),(178,2,22,3,10,NULL,11,'5 kg');
/*!40000 ALTER TABLE `modelo_treino_exercicios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `modelos_treino`
--

LOCK TABLES `modelos_treino` WRITE;
/*!40000 ALTER TABLE `modelos_treino` DISABLE KEYS */;
INSERT INTO `modelos_treino` VALUES (1,1,2,'Hipertrofia - 2 dias'),(2,1,3,'Hipertrofia - 3 dias'),(3,1,4,'Hipertrofia - 4 dias'),(4,1,5,'Hipertrofia - 5 dias'),(5,2,2,'Resistência - 2 dias'),(6,2,3,'Resistência - 3 dias'),(7,2,4,'Resistência - 4 dias'),(8,2,5,'Resistência - 5 dias'),(9,3,2,'Emagrecimento - 2 dias'),(10,3,3,'Emagrecimento - 3 dias'),(11,3,4,'Emagrecimento - 4 dias'),(12,3,5,'Emagrecimento - 5 dias');
/*!40000 ALTER TABLE `modelos_treino` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `objetivo_exercicios`
--

LOCK TABLES `objetivo_exercicios` WRITE;
/*!40000 ALTER TABLE `objetivo_exercicios` DISABLE KEYS */;
INSERT INTO `objetivo_exercicios` VALUES (15,25,2,3,10,NULL,'Peso corporal',NULL),(16,26,2,3,15,NULL,'Peso corporal',NULL),(17,27,2,3,10,NULL,'Peso corporal',NULL),(18,28,2,3,NULL,NULL,'Tempo por série',60),(19,29,2,3,10,NULL,'Peso corporal',NULL),(20,23,2,1,NULL,NULL,'20 minutos',1200),(21,24,2,1,NULL,NULL,'20 minutos',1200),(22,30,3,3,NULL,NULL,'3 minutos por série',180),(23,29,3,3,10,NULL,'Peso corporal',NULL),(24,31,3,3,15,NULL,'Peso corporal',NULL),(25,28,3,3,NULL,NULL,'Tempo por série',60),(26,23,3,1,NULL,NULL,'20 minutos',1200),(27,24,3,1,NULL,NULL,'20 minutos',1200),(28,1,1,3,10,NULL,'Só barra',NULL),(29,2,1,3,10,NULL,NULL,NULL),(30,3,1,3,10,10.00,'Cada lado',NULL),(31,4,1,3,10,10.00,NULL,NULL),(32,5,1,3,10,10.00,NULL,NULL),(33,6,1,3,10,10.00,NULL,NULL),(34,7,1,3,10,10.00,NULL,NULL),(35,8,1,3,10,75.00,NULL,NULL),(36,9,1,3,10,5.00,NULL,NULL),(37,10,1,3,10,NULL,'Só barra',NULL),(38,11,1,3,10,NULL,'Peso corporal',NULL),(39,12,1,3,10,5.00,NULL,NULL),(40,13,1,3,10,5.00,NULL,NULL),(41,14,1,3,10,5.00,NULL,NULL),(42,15,1,3,10,5.00,'Cada lado',NULL),(43,16,1,3,10,5.00,NULL,NULL),(44,17,1,3,10,5.00,NULL,NULL),(45,18,1,3,10,5.00,NULL,NULL),(46,19,1,3,10,5.00,NULL,NULL),(47,20,1,3,10,5.00,NULL,NULL),(48,21,1,3,10,5.00,NULL,NULL),(49,22,1,3,10,5.00,NULL,NULL);
/*!40000 ALTER TABLE `objetivo_exercicios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping data for table `tipos_objetivo`
--

LOCK TABLES `tipos_objetivo` WRITE;
/*!40000 ALTER TABLE `tipos_objetivo` DISABLE KEYS */;
INSERT INTO `tipos_objetivo` VALUES (3,'Emagrecimento'),(1,'Hipertrofia'),(2,'Resistência');
/*!40000 ALTER TABLE `tipos_objetivo` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-13 13:27:39
