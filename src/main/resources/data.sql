-- Countries
INSERT INTO countries (name, code) VALUES ('Ucraïna', 'UKR');
INSERT INTO countries (name, code) VALUES ('Rússia', 'RUS');
INSERT INTO countries (name, code) VALUES ('Estats Units', 'USA');
INSERT INTO countries (name, code) VALUES ('Regne Unit', 'GBR');
INSERT INTO countries (name, code) VALUES ('Israel', 'ISR');
INSERT INTO countries (name, code) VALUES ('Palestina', 'PSE');
INSERT INTO countries (name, code) VALUES ('Sudan', 'SDN');
INSERT INTO countries (name, code) VALUES ('Iran', 'IRN');
INSERT INTO countries (name, code) VALUES ('Síria', 'SYR');
INSERT INTO countries (name, code) VALUES ('Myanmar', 'MMR');

-- Conflicts
INSERT INTO conflicts (name, start_date, status, description) VALUES
('Guerra Rússia-Ucraïna', '2022-02-24', 'ACTIVE',
 'Invasió a gran escala de Rússia a Ucraïna iniciada el 24 de febrer de 2022, esdevenint la guerra més gran a Europa des de 1945.');

INSERT INTO conflicts (name, start_date, status, description) VALUES
('Conflicte Gaza-Israel', '2023-10-07', 'ACTIVE',
 'Operació militar israeliana a Gaza després de l''atac de Hamas del 7 d''octubre de 2023.');

INSERT INTO conflicts (name, start_date, status, description) VALUES
('Guerra Civil Sudanesa', '2023-04-15', 'ACTIVE',
 'Conflicte armat entre les Forces Armades del Sudan (SAF) i les Forces de Suport Ràpid (RSF).');

INSERT INTO conflicts (name, start_date, status, description) VALUES
('Conflicte Myanmar', '2021-02-01', 'ACTIVE',
 'Conflicte multidimensional iniciat amb el cop d''estat militar del 2021.');

INSERT INTO conflicts (name, start_date, status, description) VALUES
('Guerra Civil Síria', '2011-03-15', 'FROZEN',
 'Guerra civil iniciada amb la Primavera Àrab, actualment en estat de baixa intensitat.');

INSERT INTO conflicts (name, start_date, status, description) VALUES
('Conflicte Nagorno-Karabakh', '1988-02-20', 'ENDED',
 'Disputa territorial entre Armènia i Azerbaidjan finalitzada el setembre de 2023 amb l''ofensiva d''Azerbaidjan.');

-- Conflict-Country relationships
-- Russia-Ukraine: UKR, RUS
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (1, 1);
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (1, 2);

-- Gaza-Israel: ISR, PSE
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (2, 5);
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (2, 6);

-- Sudan: SDN
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (3, 7);

-- Myanmar: MMR
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (4, 10);

-- Syria: SYR, IRN
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (5, 9);
INSERT INTO conflict_countries (conflict_id, country_id) VALUES (5, 8);

-- Factions
INSERT INTO factions (name, conflict_id) VALUES ('Forces Armades de la Federació Russa', 1);
INSERT INTO factions (name, conflict_id) VALUES ('Forces Armades d''Ucraïna', 1);
INSERT INTO factions (name, conflict_id) VALUES ('Hamas / Brigades al-Qassam', 2);
INSERT INTO factions (name, conflict_id) VALUES ('Forces de Defensa d''Israel (FDI)', 2);
INSERT INTO factions (name, conflict_id) VALUES ('Forces Armades del Sudan (SAF)', 3);
INSERT INTO factions (name, conflict_id) VALUES ('Forces de Suport Ràpid (RSF)', 3);

-- Supporting countries for factions
-- Ucraïna recolzada per USA, GBR
INSERT INTO faction_supporting_countries (faction_id, country_id) VALUES (2, 3);
INSERT INTO faction_supporting_countries (faction_id, country_id) VALUES (2, 4);

-- Hamas recolzat per Iran
INSERT INTO faction_supporting_countries (faction_id, country_id) VALUES (3, 8);

-- Israel recolzat per USA
INSERT INTO faction_supporting_countries (faction_id, country_id) VALUES (4, 3);

-- Events
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2022-02-24', 'Kyiv', 'Inici de la invasió russa a gran escala', 1);
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2022-03-29', 'Bucha', 'Es descobreixen atrocitats de massa a Bucha', 1);
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2022-09-21', 'Moscou', 'Putin anuncia mobilització parcial', 1);
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2023-06-06', 'Kakhovka', 'Destrucció de la presa de Kakhovka', 1);

INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2023-10-07', 'Sud d''Israel', 'Atac de Hamas a Israel: 1.200 morts', 2);
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2023-10-27', 'Gaza', 'Inici de l''ofensiva terrestre israeliana', 2);
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2023-11-24', 'Gaza', 'Pausa humanitària i alliberament d''ostatges', 2);

INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2023-04-15', 'Khartum', 'Inici dels enfrontaments entre SAF i RSF', 3);
INSERT INTO events (event_date, location, description, conflict_id) VALUES
('2023-05-15', 'Darfur', 'Expansió del conflicte a la regió de Darfur', 3);
