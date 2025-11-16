-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 16-11-2025 a las 18:01:30
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `gimnasio`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `administrador`
--

CREATE TABLE `administrador` (
  `id_administrador` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `rol` varchar(50) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `dni` varchar(20) NOT NULL,
  `email` varchar(100) NOT NULL,
  `Entrenador_id_entrenador` int(11) NOT NULL,
  `Socio_id_socio` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `claseentrenamiento`
--

CREATE TABLE `claseentrenamiento` (
  `id_clase` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `dia` date NOT NULL,
  `hora` time NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `claseentrenamiento`
--

INSERT INTO `claseentrenamiento` (`id_clase`, `nombre`, `dia`, `hora`) VALUES
(1, 'Yoga', '2025-07-10', '09:00:00'),
(2, 'Funcional', '2025-06-12', '14:00:00'),
(4, 'Spinning', '2025-06-18', '19:00:00');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `entrenador`
--

CREATE TABLE `entrenador` (
  `id_entrenador` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `especializacion` varchar(100) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `dni` varchar(20) NOT NULL,
  `email` varchar(100) NOT NULL,
  `PlanEntrenamiento_id_plan` int(11) DEFAULT NULL,
  `ClaseEntrenamiento_id_clase` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `entrenador`
--

INSERT INTO `entrenador` (`id_entrenador`, `nombre`, `apellido`, `especializacion`, `fecha_nacimiento`, `dni`, `email`, `PlanEntrenamiento_id_plan`, `ClaseEntrenamiento_id_clase`) VALUES
(1, 'Carlos', 'Pérez', 'Musculación', '1990-01-01', '30111222', 'carlos@gimnasio.com', 1, 1),
(4, 'Martín', 'Rojas', 'HIIT', '1995-04-22', '40987655', 'martin@gimnasio.com', 4, 4),
(5, 'Liam', 'Galla', 'Funcional', '1990-10-09', '35123456', 'liamg@gmail.com', NULL, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `planentrenamiento`
--

CREATE TABLE `planentrenamiento` (
  `id_plan` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` text NOT NULL,
  `duracion` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `planentrenamiento`
--

INSERT INTO `planentrenamiento` (`id_plan`, `nombre`, `descripcion`, `duracion`) VALUES
(1, 'Plan Básico', 'Entrenamiento general 3 veces por semana', 4),
(3, 'Plan Avanzado', 'Rutina especializada para atletas', 12),
(4, 'Plan Funcional', 'Enfoque en movilidad y fuerza', 6);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `socio`
--

CREATE TABLE `socio` (
  `id_socio` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `fecha_nacimiento` date NOT NULL,
  `dni` varchar(20) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `email` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `socio`
--

INSERT INTO `socio` (`id_socio`, `nombre`, `apellido`, `fecha_nacimiento`, `dni`, `telefono`, `email`) VALUES
(2, 'Marcos', 'López', '1998-03-20', '40222444', '1166778899', 'marcos@gimnasio.com'),
(3, 'Sofía', 'Martínez', '1995-07-30', '40333555', '1199887766', 'sofia@gimnasio.com'),
(4, 'Pedro', 'Ramírez', '1989-10-15', '40444666', '1133224455', 'pedro@gimnasio.com'),
(5, 'David', 'Fedor', '1991-11-10', '36123456', '297123456', 'david@fedor.com'),
(6, 'Federico', 'Ruiz', '1993-01-02', '36123456', '297012345', 'fede@ruiz.com');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `socio_clase`
--

CREATE TABLE `socio_clase` (
  `id` int(11) NOT NULL,
  `id_socio` int(11) NOT NULL,
  `id_clase` int(11) NOT NULL,
  `fecha` date DEFAULT NULL,
  `hora` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `socio_clase`
--

INSERT INTO `socio_clase` (`id`, `id_socio`, `id_clase`, `fecha`, `hora`) VALUES
(1, 5, 1, '2025-10-09', '12:00'),
(2, 5, 1, '2025-01-02', '12:30'),
(5, 5, 1, '2025-01-02', '14:30');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `socio_plan`
--

CREATE TABLE `socio_plan` (
  `id` int(11) NOT NULL,
  `id_socio` int(11) NOT NULL,
  `id_plan` int(11) NOT NULL,
  `fecha` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `socio_plan`
--

INSERT INTO `socio_plan` (`id`, `id_socio`, `id_plan`, `fecha`) VALUES
(1, 5, 1, '2025-12-12');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `administrador`
--
ALTER TABLE `administrador`
  ADD PRIMARY KEY (`id_administrador`),
  ADD KEY `fk_Administrador_Entrenador1_idx` (`Entrenador_id_entrenador`),
  ADD KEY `fk_Administrador_Socio1_idx` (`Socio_id_socio`);

--
-- Indices de la tabla `claseentrenamiento`
--
ALTER TABLE `claseentrenamiento`
  ADD PRIMARY KEY (`id_clase`);

--
-- Indices de la tabla `entrenador`
--
ALTER TABLE `entrenador`
  ADD PRIMARY KEY (`id_entrenador`),
  ADD KEY `fk_Entrenador_PlanEntrenamiento1_idx` (`PlanEntrenamiento_id_plan`),
  ADD KEY `fk_Entrenador_ClaseEntrenamiento1_idx` (`ClaseEntrenamiento_id_clase`);

--
-- Indices de la tabla `planentrenamiento`
--
ALTER TABLE `planentrenamiento`
  ADD PRIMARY KEY (`id_plan`);

--
-- Indices de la tabla `socio`
--
ALTER TABLE `socio`
  ADD PRIMARY KEY (`id_socio`);

--
-- Indices de la tabla `socio_clase`
--
ALTER TABLE `socio_clase`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_clase` (`id_clase`),
  ADD KEY `fk_socio_clase_socio` (`id_socio`);

--
-- Indices de la tabla `socio_plan`
--
ALTER TABLE `socio_plan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_plan` (`id_plan`),
  ADD KEY `fk_SocioPlan_Socio` (`id_socio`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `administrador`
--
ALTER TABLE `administrador`
  MODIFY `id_administrador` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `claseentrenamiento`
--
ALTER TABLE `claseentrenamiento`
  MODIFY `id_clase` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `entrenador`
--
ALTER TABLE `entrenador`
  MODIFY `id_entrenador` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `planentrenamiento`
--
ALTER TABLE `planentrenamiento`
  MODIFY `id_plan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT de la tabla `socio`
--
ALTER TABLE `socio`
  MODIFY `id_socio` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `socio_clase`
--
ALTER TABLE `socio_clase`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `socio_plan`
--
ALTER TABLE `socio_plan`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `administrador`
--
ALTER TABLE `administrador`
  ADD CONSTRAINT `fk_Administrador_Entrenador1` FOREIGN KEY (`Entrenador_id_entrenador`) REFERENCES `entrenador` (`id_entrenador`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  ADD CONSTRAINT `fk_Administrador_Socio1` FOREIGN KEY (`Socio_id_socio`) REFERENCES `socio` (`id_socio`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Filtros para la tabla `entrenador`
--
ALTER TABLE `entrenador`
  ADD CONSTRAINT `fk_Entrenador_ClaseEntrenamiento1` FOREIGN KEY (`ClaseEntrenamiento_id_clase`) REFERENCES `claseentrenamiento` (`id_clase`) ON DELETE NO ACTION ON UPDATE NO ACTION,
  ADD CONSTRAINT `fk_Entrenador_PlanEntrenamiento1` FOREIGN KEY (`PlanEntrenamiento_id_plan`) REFERENCES `planentrenamiento` (`id_plan`) ON DELETE NO ACTION ON UPDATE NO ACTION;

--
-- Filtros para la tabla `socio_clase`
--
ALTER TABLE `socio_clase`
  ADD CONSTRAINT `fk_socio_clase_clase` FOREIGN KEY (`id_clase`) REFERENCES `claseentrenamiento` (`id_clase`),
  ADD CONSTRAINT `fk_socio_clase_socio` FOREIGN KEY (`id_socio`) REFERENCES `socio` (`id_socio`);

--
-- Filtros para la tabla `socio_plan`
--
ALTER TABLE `socio_plan`
  ADD CONSTRAINT `fk_SocioPlan_Plan` FOREIGN KEY (`id_plan`) REFERENCES `planentrenamiento` (`id_plan`),
  ADD CONSTRAINT `fk_SocioPlan_Socio` FOREIGN KEY (`id_socio`) REFERENCES `socio` (`id_socio`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
