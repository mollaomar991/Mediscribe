-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Jan 24, 2025 at 12:34 PM
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `Mediscribe`
--

-- --------------------------------------------------------

--
-- Table structure for table `chat_history`
--

CREATE TABLE `chat_history` (
  `id` int(11) NOT NULL,
  `doctor_id` varchar(50) NOT NULL,
  `patient_id` varchar(50) NOT NULL,
  `sender` varchar(10) NOT NULL,
  `message` text NOT NULL,
  `timestamp` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `chat_history`
--

INSERT INTO `chat_history` (`id`, `doctor_id`, `patient_id`, `sender`, `message`, `timestamp`) VALUES
(1, 'doctor1', 'patient1', 'patient', 'hi', '2025-01-24 11:32:03'),
(2, 'doctor1', 'patient1', 'patient', 'hi', '2025-01-24 11:32:03'),
(3, 'doctor1', 'patient1', 'doctor', 'hlw', '2025-01-24 11:32:12'),
(4, 'doctor1', 'patient1', 'doctor', 'hlw', '2025-01-24 11:32:12'),
(5, 'doctor1', 'patient1', 'doctor', 'ki koro', '2025-01-24 11:32:28'),
(6, 'doctor1', 'patient1', 'doctor', 'ki koro', '2025-01-24 11:32:28'),
(7, 'doctor1', 'patient1', 'patient', 'bose asi', '2025-01-24 11:32:34'),
(8, 'doctor1', 'patient1', 'patient', 'bose asi', '2025-01-24 11:32:34');

-- --------------------------------------------------------

--
-- Table structure for table `doctor`
--

CREATE TABLE `doctor` (
  `Name` varchar(50) NOT NULL,
  `Email` varchar(50) NOT NULL,
  `Password` varchar(50) NOT NULL,
  `Designation` varchar(50) NOT NULL,
  `Gender` varchar(10) DEFAULT NULL,
  `DOB` varchar(50) DEFAULT NULL,
  `Department` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `doctor`
--

INSERT INTO `doctor` (`Name`, `Email`, `Password`, `Designation`, `Gender`, `DOB`, `Department`) VALUES
('Gaddafy', 'gaddafy@gmail.com', '123456', 'M.B.B.S', 'Male', '9/26/2021', 'Neurologist'),
('Hridoy', 'nddiufe', '123456', 'MBBS', 'Male', '29/01/2025', 'CSE'),
('Molla', 'mollaomar@gmail.com', '1234567', 'Omar', NULL, NULL, NULL),
('Testses', 'test1@gmail.com', '1234', 'MBBS', 'Male', '18/01/2025', 'CSE'),
('Molla Omar', 'mollaomar@gmail.com', '1234', 'Mbbs', 'Male', '16/01/2025', 'Parhologi'),
('', '', '', '', NULL, NULL, NULL),
('alamin khan', 'test123', '12345', 'MBBS', 'Male', '2025-01-16', NULL),
('test test', 'test123', '123456', 'MS', 'Male', '2025-01-30', NULL),
('', '', '123456', '', NULL, '', 'Mss'),
('', '', '12345', '', NULL, '', 'Fcps'),
('Shakib Khan', 'shakib@khan', '1234', 'MD', 'Male', '2023-01-10', NULL),
('Molla Omar', 'mollaomar120@gmail.com', '12345', 'MBBS', 'Male', '2025-01-10', 'Dermatology'),
('Mola ert', 'm123', '1234', 'FCPS', 'Male', '2025-01-11', 'Dermatology');

-- --------------------------------------------------------

--
-- Table structure for table `medicine`
--

CREATE TABLE `medicine` (
  `Name` varchar(20) DEFAULT NULL,
  `Generic` varchar(20) DEFAULT NULL,
  `Details` varchar(50) DEFAULT NULL,
  `doctor` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `medicine`
--

INSERT INTO `medicine` (`Name`, `Generic`, `Details`, `doctor`) VALUES
('Napa', 'emp13', NULL, ''),
('Napa', '3245', NULL, ''),
('Napa', 'gtgt', NULL, ''),
('Napa120', 'nama', NULL, ''),
('napa120', '3erfw', NULL, ''),
('gg3', 'fgt5', NULL, ''),
('napa1000', 'nnnaa', NULL, NULL),
('napa1000', 'nnnaa', NULL, NULL),
('Molla123', 'Omar32', 'dfsgbfd', 'test123'),
('napa100', 'fsdgh', 'sgdfhfj', 'test1@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `patient`
--

CREATE TABLE `patient` (
  `ID` varchar(20) DEFAULT NULL,
  `Name` varchar(20) NOT NULL,
  `Age` varchar(20) NOT NULL,
  `Phone` varchar(20) NOT NULL,
  `Email` varchar(20) NOT NULL,
  `DOB` varchar(20) NOT NULL,
  `Gender` varchar(20) NOT NULL,
  `Doctor` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patient`
--

INSERT INTO `patient` (`ID`, `Name`, `Age`, `Phone`, `Email`, `DOB`, `Gender`, `Doctor`) VALUES
('53704', 'Alamin', '24', '01233456', 'alamin@123', '07/01/2025', 'Male', 'borhan'),
('768796', 'Alamin', '24', '01233456', 'alamin@123', '07/01/2025', 'Male', 'borhan'),
('207720', 'Molla', '12', '01650083516', 'molla@omar', '01/01/2025', 'Male', 'test'),
('576195', 'Hamza', '24', '011111', 'moladad', '10/02/2000', 'Male', 'molla@omar'),
('825749', 'dnfsdjfi', '90', '345435647', 'gfbdfs', '04/04/1996', 'Female', 'test1'),
('24682', 'ALAMIN', '20', 'R3R45', 'GFF', '11/01/2025', 'Male', 'test1'),
('209899', 'Borhan Uddin', '14', '987t6r54e', 'da,fsn', '16/01/2025', 'Female', 'test1@gmail.com'),
('769453', 'Borhan Uddin1', '14', '987t6r54e', 'da,fsn', '16/01/2025', 'Female', 'test1@gmail.com'),
('272019', 'Alamin', '34', '32435465', '243567r', '09/01/2025', 'Female', 'test123'),
('715280', 'Molla', '12', '213456', 'molla', '08/01/2025', 'Male', 'test123'),
('422405', 'sf mdsjkg', '43', '12345', 'gdfhj', '09/01/2025', 'Male', 'test123'),
('161566', 'Molla', '43', '324567', 'sfdgh', '08/01/2025', 'Male', 'test123');

-- --------------------------------------------------------

--
-- Table structure for table `prescription`
--

CREATE TABLE `prescription` (
  `Pt_name` varchar(30) DEFAULT NULL,
  `Pt_ID` varchar(20) DEFAULT NULL,
  `doctor` varchar(50) DEFAULT NULL,
  `Medicine_name` varchar(20) DEFAULT NULL,
  `Dose` varchar(20) DEFAULT NULL,
  `Advice` varchar(20) DEFAULT NULL,
  `Duration` varchar(20) DEFAULT NULL,
  `Strength` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `prescription`
--

INSERT INTO `prescription` (`Pt_name`, `Pt_ID`, `doctor`, `Medicine_name`, `Dose`, `Advice`, `Duration`, `Strength`) VALUES
('Alamin', '53704', 'test', 'Napa', '1+0+1', 'Take Daily', '2', '12'),
('Alamin', '53704', 'test', 'Napa', '1+0+1', 'Take Daily', '2', '12'),
('Alamin', '53704', 'test', 'Napa', '1+0+1', 'Take Daily', '2', '12'),
('Alamin', '53704', 'test', 'Napa', '1+0+1', 'daily', '7 days', '1'),
('dnfsdjfi', '825749', 'test1', 'Napa', '1+1+1', 'take it regular', '3 days', '120'),
('Alamin', '53704', 'test1', 'Napa', '34', 'fsdf', '342', '23'),
('Borhan Uddin1', '769453', 'test1@gmail.com', 'Napa', 'fsergdthy', 'faesgrdhty', 'afesgrhty', 'efwgrht'),
('Borhan Uddin1', '769453', 'test1@gmail.com', 'Napa', 'fsergdthy', 'faesgrdhty', 'afesgrhty', 'efwgrht'),
('Alamin', '53704', 'test123', 'Napa', 'dawfesgrd', 'adwers', 'dwaefs', 'swdefsdg'),
('Alamin', '53704', 'test123', 'Molla123', 'fdg', 'sgfdb', 'sfgd', 'rr453'),
('Borhan Uddin', '209899', 'test1@gmail.com', 'napa100', '1+0+1', 'take regularly', '3 days', '1000');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `chat_history`
--
ALTER TABLE `chat_history`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `patient`
--
ALTER TABLE `patient`
  ADD UNIQUE KEY `ID` (`ID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `chat_history`
--
ALTER TABLE `chat_history`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
