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
-- Table structure for table `aceites_documentos`
--

DROP TABLE IF EXISTS `aceites_documentos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `aceites_documentos` (
  `id_aceite` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `tipo_documento` varchar(50) NOT NULL,
  `versao_documento` varchar(20) NOT NULL,
  `data_aceite` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_aceite`),
  KEY `fk_aceites_usuario` (`id_usuario`),
  CONSTRAINT `fk_aceites_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  CONSTRAINT `chk_tipo_documento` CHECK ((`tipo_documento` in (_utf8mb4'TERMOS_SERVICO',_utf8mb4'AVISO_PRIVACIDADE')))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `caracteristicas_exercicios`
--

DROP TABLE IF EXISTS `caracteristicas_exercicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `caracteristicas_exercicios` (
  `id_caracteristica` int NOT NULL AUTO_INCREMENT,
  `id_exercicio` int NOT NULL,
  `possui_impacto` tinyint(1) NOT NULL DEFAULT '0',
  `possui_salto` tinyint(1) NOT NULL DEFAULT '0',
  `exige_equilibrio` tinyint(1) NOT NULL DEFAULT '0',
  `posicao` varchar(30) DEFAULT NULL,
  `observacao` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_caracteristica`),
  UNIQUE KEY `id_exercicio` (`id_exercicio`),
  CONSTRAINT `fk_caracteristicas_exercicio` FOREIGN KEY (`id_exercicio`) REFERENCES `exercicios` (`id_exercicio`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `dias_treino`
--

DROP TABLE IF EXISTS `dias_treino`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `dias_treino` (
  `id_dias_treino` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `quantidade_dias` int NOT NULL,
  PRIMARY KEY (`id_dias_treino`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `dias_treino_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  CONSTRAINT `dias_treino_chk_1` CHECK ((`quantidade_dias` between 2 and 5))
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `execucao_treino_exercicios`
--

DROP TABLE IF EXISTS `execucao_treino_exercicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `execucao_treino_exercicios` (
  `id_execucao_exercicio` int NOT NULL AUTO_INCREMENT,
  `id_execucao` int NOT NULL,
  `id_treino_exercicio` int NOT NULL,
  `concluido` tinyint(1) NOT NULL DEFAULT '0',
  `data_conclusao` datetime DEFAULT NULL,
  PRIMARY KEY (`id_execucao_exercicio`),
  UNIQUE KEY `uk_execucao_treino_exercicio` (`id_execucao`,`id_treino_exercicio`),
  KEY `fk_execucao_exercicio_treino_exercicio` (`id_treino_exercicio`),
  CONSTRAINT `fk_execucao_exercicio_execucao` FOREIGN KEY (`id_execucao`) REFERENCES `execucoes_treino` (`id_execucao`),
  CONSTRAINT `fk_execucao_exercicio_treino_exercicio` FOREIGN KEY (`id_treino_exercicio`) REFERENCES `treino_exercicios` (`id_treino_exercicio`)
) ENGINE=InnoDB AUTO_INCREMENT=66 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `execucoes_treino`
--

DROP TABLE IF EXISTS `execucoes_treino`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `execucoes_treino` (
  `id_execucao` int NOT NULL AUTO_INCREMENT,
  `id_treino` int NOT NULL,
  `data_inicio` datetime NOT NULL,
  `data_conclusao` datetime DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'EM_ANDAMENTO',
  PRIMARY KEY (`id_execucao`),
  KEY `idx_execucao_treino` (`id_treino`),
  CONSTRAINT `fk_execucao_treino` FOREIGN KEY (`id_treino`) REFERENCES `treinos` (`id_treino`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `exercicios`
--

DROP TABLE IF EXISTS `exercicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `exercicios` (
  `id_exercicio` int NOT NULL AUTO_INCREMENT,
  `id_grupo` int NOT NULL,
  `nome_exercicio` varchar(100) NOT NULL,
  `descricao` text,
  PRIMARY KEY (`id_exercicio`),
  KEY `id_grupo` (`id_grupo`),
  CONSTRAINT `exercicios_ibfk_1` FOREIGN KEY (`id_grupo`) REFERENCES `grupos_musculares` (`id_grupo`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `grupos_musculares`
--

DROP TABLE IF EXISTS `grupos_musculares`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `grupos_musculares` (
  `id_grupo` int NOT NULL AUTO_INCREMENT,
  `nome_grupo` varchar(50) NOT NULL,
  PRIMARY KEY (`id_grupo`),
  UNIQUE KEY `nome_grupo` (`nome_grupo`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `historico_fisico`
--

DROP TABLE IF EXISTS `historico_fisico`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `historico_fisico` (
  `id_historico` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `fratura` tinyint(1) NOT NULL,
  `escoliose` tinyint(1) NOT NULL,
  `lesao` tinyint(1) NOT NULL,
  `dores` tinyint(1) NOT NULL,
  PRIMARY KEY (`id_historico`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `historico_fisico_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `limitacoes_fisicas`
--

DROP TABLE IF EXISTS `limitacoes_fisicas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `limitacoes_fisicas` (
  `id_limitacao` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `deficiencia` tinyint(1) NOT NULL,
  `mobilidade` tinyint(1) NOT NULL,
  `restricao` tinyint(1) NOT NULL,
  `outra_limitacao` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_limitacao`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `limitacoes_fisicas_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `modelo_treino_dias`
--

DROP TABLE IF EXISTS `modelo_treino_dias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `modelo_treino_dias` (
  `id_modelo_dia` int NOT NULL AUTO_INCREMENT,
  `id_modelo` int NOT NULL,
  `nome_treino` varchar(50) NOT NULL,
  `dia_semana` varchar(15) NOT NULL,
  PRIMARY KEY (`id_modelo_dia`),
  UNIQUE KEY `uq_nome_treino_modelo` (`id_modelo`,`nome_treino`),
  UNIQUE KEY `uq_dia_modelo` (`id_modelo`,`dia_semana`),
  CONSTRAINT `fk_dias_modelo` FOREIGN KEY (`id_modelo`) REFERENCES `modelos_treino` (`id_modelo`)
) ENGINE=InnoDB AUTO_INCREMENT=43 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `modelo_treino_exercicios`
--

DROP TABLE IF EXISTS `modelo_treino_exercicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `modelo_treino_exercicios` (
  `id_modelo_exercicio` int NOT NULL AUTO_INCREMENT,
  `id_modelo_dia` int NOT NULL,
  `id_exercicio` int NOT NULL,
  `series` int NOT NULL,
  `repeticoes` int DEFAULT NULL,
  `duracao_segundos` int DEFAULT NULL,
  `ordem_exercicio` int NOT NULL,
  `observacao_carga` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id_modelo_exercicio`),
  UNIQUE KEY `uq_ordem_modelo_exercicio` (`id_modelo_dia`,`ordem_exercicio`),
  KEY `fk_exercicio_modelo` (`id_exercicio`),
  CONSTRAINT `fk_exercicio_modelo` FOREIGN KEY (`id_exercicio`) REFERENCES `exercicios` (`id_exercicio`),
  CONSTRAINT `fk_exercicio_modelo_dia` FOREIGN KEY (`id_modelo_dia`) REFERENCES `modelo_treino_dias` (`id_modelo_dia`)
) ENGINE=InnoDB AUTO_INCREMENT=179 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `modelos_treino`
--

DROP TABLE IF EXISTS `modelos_treino`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `modelos_treino` (
  `id_modelo` int NOT NULL AUTO_INCREMENT,
  `id_tipo_objetivo` int NOT NULL,
  `quantidade_dias` int NOT NULL,
  `nome_modelo` varchar(100) NOT NULL,
  PRIMARY KEY (`id_modelo`),
  UNIQUE KEY `uq_modelo_objetivo_dias` (`id_tipo_objetivo`,`quantidade_dias`),
  CONSTRAINT `fk_modelos_objetivo` FOREIGN KEY (`id_tipo_objetivo`) REFERENCES `tipos_objetivo` (`id_tipo_objetivo`),
  CONSTRAINT `chk_modelo_quantidade_dias` CHECK ((`quantidade_dias` between 2 and 5))
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `objetivo_exercicios`
--

DROP TABLE IF EXISTS `objetivo_exercicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `objetivo_exercicios` (
  `id_objetivo_exercicio` int NOT NULL AUTO_INCREMENT,
  `id_exercicio` int NOT NULL,
  `id_tipo_objetivo` int NOT NULL,
  `series` int NOT NULL,
  `repeticoes` int DEFAULT NULL,
  `carga` decimal(6,2) DEFAULT NULL,
  `observacao_carga` varchar(100) DEFAULT NULL,
  `duracao_segundos` int DEFAULT NULL,
  PRIMARY KEY (`id_objetivo_exercicio`),
  UNIQUE KEY `id_exercicio` (`id_exercicio`,`id_tipo_objetivo`),
  KEY `id_tipo_objetivo` (`id_tipo_objetivo`),
  CONSTRAINT `objetivo_exercicios_ibfk_1` FOREIGN KEY (`id_exercicio`) REFERENCES `exercicios` (`id_exercicio`),
  CONSTRAINT `objetivo_exercicios_ibfk_2` FOREIGN KEY (`id_tipo_objetivo`) REFERENCES `tipos_objetivo` (`id_tipo_objetivo`)
) ENGINE=InnoDB AUTO_INCREMENT=50 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `objetivos`
--

DROP TABLE IF EXISTS `objetivos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `objetivos` (
  `id_objetivo` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `objetivo` varchar(30) NOT NULL,
  `id_tipo_objetivo` int NOT NULL,
  PRIMARY KEY (`id_objetivo`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  KEY `fk_objetivos_tipos_objetivo` (`id_tipo_objetivo`),
  CONSTRAINT `fk_objetivos_tipos_objetivo` FOREIGN KEY (`id_tipo_objetivo`) REFERENCES `tipos_objetivo` (`id_tipo_objetivo`),
  CONSTRAINT `objetivos_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  CONSTRAINT `objetivos_chk_1` CHECK ((`objetivo` in (_utf8mb4'Emagrecimento',_utf8mb4'Hipertrofia',_utf8mb4'Resistência')))
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `questionario_saude`
--

DROP TABLE IF EXISTS `questionario_saude`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `questionario_saude` (
  `id_questionario` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `diabetes` tinyint(1) NOT NULL,
  `pressao_alta` tinyint(1) NOT NULL,
  `problemas_respiratorios` tinyint(1) NOT NULL,
  `outra_condicao` tinyint(1) NOT NULL,
  `descricao_outra_condicao` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id_questionario`),
  UNIQUE KEY `id_usuario` (`id_usuario`),
  CONSTRAINT `questionario_saude_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `tipos_objetivo`
--

DROP TABLE IF EXISTS `tipos_objetivo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tipos_objetivo` (
  `id_tipo_objetivo` int NOT NULL AUTO_INCREMENT,
  `nome_objetivo` varchar(30) NOT NULL,
  PRIMARY KEY (`id_tipo_objetivo`),
  UNIQUE KEY `nome_objetivo` (`nome_objetivo`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `tokens_recuperacao_senha`
--

DROP TABLE IF EXISTS `tokens_recuperacao_senha`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tokens_recuperacao_senha` (
  `id` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `codigo_hash` varchar(255) NOT NULL,
  `data_criacao` datetime NOT NULL,
  `data_expiracao` datetime NOT NULL,
  `utilizado` tinyint(1) NOT NULL DEFAULT '0',
  `tentativas` int NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_token_usuario` (`id_usuario`),
  CONSTRAINT `fk_token_usuario` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `treino_exercicios`
--

DROP TABLE IF EXISTS `treino_exercicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `treino_exercicios` (
  `id_treino_exercicio` int NOT NULL AUTO_INCREMENT,
  `id_treino` int NOT NULL,
  `id_exercicio` int NOT NULL,
  `series` int NOT NULL,
  `repeticoes` int DEFAULT NULL,
  `carga` decimal(6,2) DEFAULT NULL,
  `observacao_carga` varchar(100) DEFAULT NULL,
  `duracao_segundos` int DEFAULT NULL,
  `ordem_exercicio` int NOT NULL,
  PRIMARY KEY (`id_treino_exercicio`),
  UNIQUE KEY `id_treino` (`id_treino`,`ordem_exercicio`),
  KEY `id_exercicio` (`id_exercicio`),
  CONSTRAINT `treino_exercicios_ibfk_1` FOREIGN KEY (`id_treino`) REFERENCES `treinos` (`id_treino`),
  CONSTRAINT `treino_exercicios_ibfk_2` FOREIGN KEY (`id_exercicio`) REFERENCES `exercicios` (`id_exercicio`)
) ENGINE=InnoDB AUTO_INCREMENT=212 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `treinos`
--

DROP TABLE IF EXISTS `treinos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `treinos` (
  `id_treino` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `id_tipo_objetivo` int NOT NULL,
  `nome_treino` varchar(50) NOT NULL,
  `dia_semana` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`id_treino`),
  KEY `id_usuario` (`id_usuario`),
  KEY `id_tipo_objetivo` (`id_tipo_objetivo`),
  CONSTRAINT `treinos_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`),
  CONSTRAINT `treinos_ibfk_2` FOREIGN KEY (`id_tipo_objetivo`) REFERENCES `tipos_objetivo` (`id_tipo_objetivo`)
) ENGINE=InnoDB AUTO_INCREMENT=56 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(100) NOT NULL,
  `data_nascimento` date NOT NULL,
  `email` varchar(150) NOT NULL,
  `telefone` varchar(20) DEFAULT NULL,
  `senha` varchar(255) NOT NULL,
  `data_cadastro` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-13 13:22:58
