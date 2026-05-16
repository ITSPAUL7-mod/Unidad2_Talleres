INSERT INTO estudiante (
    estu_id, 
    estu_nombre,
    estu_apellido,
    estu_genero,
    estu_fecha_nacimiento
    )

VALUES(
    nextval('seq_estudiante_generado'),
    'Paul',
    'Perez', 
    'F', 
    '2009-09-26' 
    );