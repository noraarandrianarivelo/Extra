<?php

class PatientApiService
{
    public function getAllPatients()
    {
        $ch = curl_init(PATIENT_API_URL);

        curl_setopt_array($ch, [
            CURLOPT_RETURNTRANSFER => true,
            CURLOPT_HTTPGET => true,
            CURLOPT_TIMEOUT => 30
        ]);

        $response = curl_exec($ch);

        if ($response === false) {
            throw new Exception(curl_error($ch));
        }

        $httpCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);

        curl_close($ch);

        if ($httpCode !== 200) {
            throw new Exception("Erreur API : HTTP " . $httpCode);
        }

        $patients = json_decode($response, true);

        if (!is_array($patients)) {
            throw new Exception("Réponse JSON invalide");
        }

        return $patients;
    }
}