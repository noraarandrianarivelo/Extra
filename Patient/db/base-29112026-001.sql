create database extra_patient;

create table patient (
    id_patient serial primary key,
    nom varchar(50) not null,
    prenom varchar(50) not null,
    sexe varchar(1) not null,
    domicile varchar(100) not null,
    lieu_naissance varchar(50) not null,
    date_naissance date not null,
    situation_matrimoniale varchar(20) not null -- celibataire, marié, divorcé, veuf
);