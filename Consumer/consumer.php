<?php

declare(strict_types=1);

require_once __DIR__ . '/config/config.php';

require_once __DIR__ . '/services/QrCodeService.php';


require __DIR__ . '/vendor/autoload.php';

use PhpAmqpLib\Connection\AMQPStreamConnection;
use Endroid\QrCode\Builder\Builder;
use PhpAmqpLib\Message\AMQPMessage;

$host = getenv('RABBITMQ_HOST') ?: 'localhost';
$port = (int) (getenv('RABBITMQ_PORT') ?: 5672);
$user = getenv('RABBITMQ_USER') ?: 'guest';
$password = getenv('RABBITMQ_PASSWORD') ?: 'guest';
$vhost = getenv('RABBITMQ_VHOST') ?: '/';
$queue = getenv('RABBITMQ_QUEUE') ?: 'patient';

$qrCodeService = new QrCodeService();

$connection = new AMQPStreamConnection($host, $port, $user, $password, $vhost);
$channel = $connection->channel();

// La file durable correspond à celle déclarée par le producer Java.
$channel->queue_declare($queue, false, true, false, false);

// Traiter un message à la fois et ne le confirmer qu'après son traitement.
$channel->basic_qos(null, 1, null);
$channel->basic_consume(
    $queue,
    '',
    false,
    false,
    false,
    false,
    static function (AMQPMessage $message) use ($qrCodeService): void {
        try {
            echo sprintf("Message reçu : %s\n", $message->getBody());
            $id = intval($message->getBody());
            $path = $qrCodeService->generate($id);
            echo sprintf("QR Code généré : %s\n", $path);
            $message->ack();
        } catch (Throwable $exception) {
            fwrite(STDERR, sprintf("Erreur de traitement : %s\n", $exception->getMessage()));
            $message->nack(false, true);
        }
    }
);

echo sprintf("En écoute sur la file '%s' (%s:%d). Ctrl+C pour arrêter.\n", $queue, $host, $port);

try {
    while ($channel->is_consuming()) {
        $channel->wait();
    }
} finally {
    $channel->close();
    $connection->close();
}
