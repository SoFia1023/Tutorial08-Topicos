-- Nutricionistas
INSERT INTO nutricionista (nombre, apellido, numero_licencia, especialidad, email, telefono, activo)
VALUES ('Ana', 'Garcia', 'NUT-2023-001', 'Nutricion Deportiva', 'ana.garcia@ejemplo.com', '555-1234', true);

INSERT INTO nutricionista (nombre, apellido, numero_licencia, especialidad, email, telefono, activo)
VALUES ('Carlos', 'Rodriguez', 'NUT-2023-002', 'Nutricion Clinica', 'carlos.rodriguez@ejemplo.com', '555-2345', true);

-- Pacientes (asociados a Ana id=1)
INSERT INTO paciente (nombre, apellido, fecha_nacimiento, email, telefono, activo, nutricionista_id)
VALUES ('Juan', 'PPerez', '1985-05-15', 'juan.perez@ejemplo.com', '555-1001', true, 1);

INSERT INTO paciente (nombre, apellido, fecha_nacimiento, email, telefono, activo, nutricionista_id)
VALUES ('Laura', 'Martinez', '1990-07-22', 'laura.martinez@ejemplo.com', '555-1002', true, 1);

-- Notas para Juan (paciente_id = 1, nutricionista_id = 1)
INSERT INTO nota (titulo, contenido, fecha_creacion, tipo_nota, paciente_id, nutricionista_id)
VALUES ('Evaluacion inicial', 'Paciente con sobrepeso leve. IMC: 27.5', '2023-01-15T10:30:00', 'Evaluacion', 1, 1);

INSERT INTO nota (titulo, contenido, fecha_creacion, tipo_nota, paciente_id, nutricionista_id)
VALUES ('Plan alimenticio', 'Dieta hipocalorica con restriccion moderada de carbohidratos', '2023-01-15T11:00:00', 'Plan', 1, 1);

-- Mediciones de Juan
INSERT INTO medicion (fecha, peso, altura, circunferencia_cintura, circunferencia_cadera, porcentaje_grasa_corporal, paciente_id, nutricionista_id)
VALUES ('2023-01-15', 85.5, 176.0, 98.0, 102.0, 24.5, 1, 1);

INSERT INTO medicion (fecha, peso, altura, circunferencia_cintura, circunferencia_cadera, porcentaje_grasa_corporal, paciente_id, nutricionista_id)
VALUES ('2023-02-15', 83.0, 176.0, 96.5, 101.0, 23.8, 1, 1);
