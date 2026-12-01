<?php

require_once __DIR__ . '/../vendor/autoload.php';

use Endroid\QrCode\Builder\Builder;
use Endroid\QrCode\Writer\BinaryWriter;

class QrCodeService
{
    public function generate(int $patientId): string
    {
        if (!function_exists('imagecreatetruecolor') || !function_exists('imagejpeg')) {
            throw new RuntimeException(
                "L'extension PHP GD est requise pour générer des QR Codes en JPG."
            );
        }

        // URL ao anatinle qr code
        $url = QR_CODE_BASE_URL . $patientId;

        // chemin dossier patient ao anaty cdn
        $directory = rtrim(QR_CODE_BASE_PATH, DIRECTORY_SEPARATOR)
            . DIRECTORY_SEPARATOR . $patientId . DIRECTORY_SEPARATOR . 'qrcode' . DIRECTORY_SEPARATOR;

        if (!is_dir($directory)) {
            if (!@mkdir($directory, 0755, true) && !is_dir($directory)) {
                throw new RuntimeException("Impossible de créer le dossier : " . $directory);
            }
        }

        // anaran fichier misy le qr code
        $filePath = $directory . $patientId . '-qrcode.jpg';

        $result = (new Builder(
            writer: new BinaryWriter(),
            data: $url,
            size: 300,
            margin: 10,
        ))->build();

        $matrix = $result->getMatrix();
        $quietZone = 4;
        $moduleCount = $matrix->getBlockCount();
        $gridSize = $moduleCount + (2 * $quietZone);
        $targetSize = 300;
        $moduleSize = max(1, intdiv($targetSize, $gridSize));
        $imageSize = $gridSize * $moduleSize;

        $image = imagecreatetruecolor($imageSize, $imageSize);
        if ($image === false) {
            throw new RuntimeException("Impossible de créer l'image JPG du QR Code.");
        }

        $white = imagecolorallocate($image, 255, 255, 255);
        $black = imagecolorallocate($image, 0, 0, 0);

        if ($white === false || $black === false) {
            imagedestroy($image);
            throw new RuntimeException("Impossible d'allouer les couleurs de l'image JPG.");
        }

        imagefill($image, 0, 0, $white);

        for ($row = 0; $row < $moduleCount; $row++) {
            for ($column = 0; $column < $moduleCount; $column++) {
                if ($matrix->getBlockValue($row, $column) !== 1) {
                    continue;
                }

                $x1 = ($column + $quietZone) * $moduleSize;
                $y1 = ($row + $quietZone) * $moduleSize;
                $x2 = $x1 + $moduleSize - 1;
                $y2 = $y1 + $moduleSize - 1;
                imagefilledrectangle($image, $x1, $y1, $x2, $y2, $black);
            }
        }

        if (!imagejpeg($image, $filePath, 90)) {
            imagedestroy($image);
            throw new RuntimeException("Impossible d'enregistrer le QR Code : " . $filePath);
        }
        imagedestroy($image);

        return $filePath;
    }
}