# Consumer RabbitMQ Patient

Ce script PHP écoute la file `patient` et affiche le contenu de chaque message
envoyé par le producer Java.

## Installation

Depuis ce répertoire, installe la dépendance avec Composer :

```sh
composer install
```

## Démarrage

Démarre RabbitMQ, puis lance le consumer :

```sh
php consumer.php
```

Par défaut, la connexion utilise `localhost:5672`, l'utilisateur `guest`, le
mot de passe `guest`, le virtual host `/` et la file `patient`. Ces valeurs
peuvent être remplacées par les variables d'environnement du fichier
`.env.example` (à exporter dans le shell avant le démarrage).
