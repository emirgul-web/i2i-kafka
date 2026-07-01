package com.odev.kafka;

import com.google.gson.Gson;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class BasicProducer {
    public static void main(String[] args) {
        // 1. Kafka Bağlantı Ayarları
        Properties props = new Properties();
        props.put("bootstrap.servers", "13.60.14.138:9092"); // Kafka'nın çalıştığı adres
        props.put("key.serializer", StringSerializer.class.getName());
        props.put("value.serializer", StringSerializer.class.getName());

        KafkaProducer<String, String> producer = new KafkaProducer<>(props);
        Gson gson = new Gson();

        // 2. Özel Java Objemizi (SensorData) Oluşturuyoruz
        SensorData mySensor = new SensorData("SENS-007", 26.5);
        
        // 3. Objemizi JSON formatına (String) dönüştürüyoruz
        String jsonValue = gson.toJson(mySensor);

        // 4. Mesajı "sensor-topic" isimli kanala gönderiyoruz
        ProducerRecord<String, String> record = new ProducerRecord<>("sensor-topic", "key1", jsonValue);
        
        try {
            producer.send(record);
            System.out.println("Başarılı! Obje Kafka'ya gönderildi: " + jsonValue);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            producer.flush();
            producer.close();
        }
    }
}