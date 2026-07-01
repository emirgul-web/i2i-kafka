package com.odev.kafka;

import com.google.gson.Gson;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

public class BasicConsumer {
    public static void main(String[] args) {
        // 1. Kafka Bağlantı Ayarları
        Properties props = new Properties();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "13.60.14.138:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "sensor-group"); // Consumer grubu adı
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest"); // Geçmişteki mesajları da oku

        KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props);
        
        // 2. "sensor-topic" kanalına abone oluyoruz
        consumer.subscribe(Collections.singletonList("sensor-topic"));
        Gson gson = new Gson();

        System.out.println("Consumer çalışıyor... Mesajlar dinleniyor...");

        // 3. Sürekli döngü ile mesajları kontrol ediyoruz
        try {
            while (true) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
                for (ConsumerRecord<String, String> record : records) {
                    
                    // Gelen JSON'u tekrar SensorData Java Objesine çeviriyoruz
                    SensorData receivedData = gson.fromJson(record.value(), SensorData.class);
                    
                    System.out.println("--------------------------------");
                    System.out.println("YENİ MESAJ YAKALANDI!");
                    System.out.println("Ham JSON: " + record.value());
                    System.out.println("Java Objesi: " + receivedData.toString());
                }
            }
        } finally {
            consumer.close();
        }
    }
}