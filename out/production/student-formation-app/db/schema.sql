DROP TABLE IF EXISTS Student;
DROP TABLE IF EXISTS Formation;

CREATE TABLE Formation (
  id   VARCHAR(50) PRIMARY KEY,
  name VARCHAR(100) NOT NULL
);

CREATE TABLE Student (
  id            VARCHAR(50) PRIMARY KEY,
  name          VARCHAR(100) NOT NULL,
  moyenne       FLOAT NOT NULL,
  formation_id  VARCHAR(50) NOT NULL,
  CONSTRAINT fk_formation FOREIGN KEY (formation_id)
    REFERENCES Formation(id) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT ck_moy CHECK (moyenne >= 0 AND moyenne <= 20)
);