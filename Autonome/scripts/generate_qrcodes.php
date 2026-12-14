<?php

require_once __DIR__ . '/../config/config.php';

require_once __DIR__ . '/../services/PatientApiService.php';
require_once __DIR__ . '/../services/QrCodeService.php';

try {

    $patientService = new PatientApiService();

    $patients = $patientService->getAllPatients();

    
    $qrCodeService = new QrCodeService();

    foreach ($patients as $patient) {

        if (!is_array($patient) || !isset($patient['id_patient'])) {
            throw new RuntimeException("Réponse API invalide : identifiant id_patient manquant.");
        }

        $id = filter_var($patient['id_patient'], FILTER_VALIDATE_INT);
        if ($id === false || $id <= 0) {
            throw new RuntimeException("Réponse API invalide : id_patient doit être un entier positif.");
        }

        // genere qrcode
        $path = $qrCodeService->generate($id);

        echo "QR Code du patient $id généré : $path\n";
    }

    echo "\QR Code genere avec succes !";

} catch (Throwable $e) {

    fwrite(STDERR, "Erreur : " . $e->getMessage() . PHP_EOL);
    exit(1);

}