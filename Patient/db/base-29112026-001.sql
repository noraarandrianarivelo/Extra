create database extra_patient;

create table situation_matrimoniale (
    id_situation_matrimoniale serial primary key,
    libelle varchar(20) not null -- celibataire, marié, divorcé, veuf
);

insert into situation_matrimoniale (libelle) values ('celibataire');
insert into situation_matrimoniale (libelle) values ('marié(e)');
insert into situation_matrimoniale (libelle) values ('divorcé(e)');
insert into situation_matrimoniale (libelle) values ('veuf(ve)');

create table patient (
    id_patient serial primary key,
    nom varchar(50) not null,
    prenom varchar(50) not null,
    sexe varchar(1) not null,
    domicile varchar(100) not null,
    lieu_naissance varchar(50) not null,
    date_naissance date not null,
    id_situation_matrimoniale int references situation_matrimoniale(id_situation_matrimoniale) not null, -- celibataire, marié, divorcé, veuf
    telephone varchar(15) not null
);

insert into patient (nom, prenom, sexe, domicile, lieu_naissance, date_naissance, id_situation_matrimoniale, telephone) values ('Rakoto', 'Jean', 'M', 'Antananarivo', 'Antananarivo', '1990-01-01', 1, '0341234567');