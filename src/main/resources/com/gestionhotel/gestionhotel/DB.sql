/*==============================================================*/
/* Script adapté pour SQLite avec Identifiants UUID             */
/*==============================================================*/

PRAGMA foreign_keys = ON; -- Active la vérification des clés étrangères dans SQLite

DROP TABLE IF EXISTS Sejour;
DROP TABLE IF EXISTS Reservation;
DROP TABLE IF EXISTS Client;
DROP TABLE IF EXISTS Chambre;

/*==============================================================*/
/* Table : Chambre                                              */
/*==============================================================*/
CREATE TABLE Chambre
(
    idChambre            TEXT NOT NULL, -- UUID généré par Java
    numeroCh             INTEGER,
    type                 TEXT,
    prixNuite            REAL,
    etat                 TEXT,
    PRIMARY KEY (idChambre)
);

/*==============================================================*/
/* Table : Client                                               */
/*==============================================================*/
CREATE TABLE Client
(
    idClient             TEXT NOT NULL, -- UUID généré par Java
    nom                  TEXT,
    prenom               TEXT,
    telephone            INTEGER,
    cniPasseport         TEXT,
    PRIMARY KEY (idClient)
);

/*==============================================================*/
/* Table : Reservation                                          */
/*==============================================================*/
CREATE TABLE Reservation
(
    idReservation        TEXT NOT NULL, -- UUID généré par Java
    idChambre            TEXT NOT NULL, -- Référence l'idChambre (TEXT/UUID)
    idClient             TEXT NOT NULL, -- Référence l'idClient (TEXT/UUID)
    dateDebut            TEXT,
    dateFin              TEXT,
    statut               TEXT,
    PRIMARY KEY (idReservation),
    FOREIGN KEY (idChambre) REFERENCES Chambre (idChambre) ON DELETE RESTRICT ON UPDATE RESTRICT,
    FOREIGN KEY (idClient) REFERENCES Client (idClient) ON DELETE RESTRICT ON UPDATE RESTRICT
);

/*==============================================================*/
/* Table : Sejour                                               */
/*==============================================================*/
CREATE TABLE Sejour
(
    idSejour             TEXT NOT NULL, -- UUID généré par Java
    idChambre            TEXT NOT NULL, -- Référence l'idChambre (TEXT/UUID)
    idClient             TEXT NOT NULL, -- Référence l'idClient (TEXT/UUID)
    dateHeureCheckIn     TEXT,
    dateHeureCheckOut    TEXT,
    montantTotal         REAL,
    estPayer             INTEGER,       -- 0 pour faux, 1 pour vrai
    PRIMARY KEY (idSejour),
    FOREIGN KEY (idClient) REFERENCES Client (idClient) ON DELETE RESTRICT ON UPDATE RESTRICT,
    FOREIGN KEY (idChambre) REFERENCES Chambre (idChambre) ON DELETE RESTRICT ON UPDATE RESTRICT
);