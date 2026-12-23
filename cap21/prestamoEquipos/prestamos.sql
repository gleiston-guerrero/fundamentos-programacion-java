CREATE TABLE equipo (
	codigo VARCHAR(10) PRIMARY KEY,
	nombre VARCHAR(60) NOT NULL,
	disponible BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE prestamo (
	id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
	codigo VARCHAR(10) NOT NULL REFERENCES equipo(codigo),
	persona VARCHAR(60) NOT NULL CHECK (persona <> ''),
	entregado DATE NOT NULL DEFAULT CURRENT_DATE,
	devuelto DATE
);

INSERT INTO equipo (codigo, nombre) VALUES
	('E01', 'Proyector'), ('E02', 'Cámara');
