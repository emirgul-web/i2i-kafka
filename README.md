# Kafka Java Producer & Consumer Projesi

Apache Kafka ve Java kullanarak hazırladığım temel producer ve consumer örneği. Projede sensör verilerini (`SensorData`) Gson kütüphanesiyle JSON string formatına çevirip Kafka üzerindeki topic'e gönderiyoruz, consumer tarafında ise bu mesajları dinleyip tekrar Java nesnesine deserialize ediyoruz.

### İçerik
* `docker-compose.yml`: Kafka'yı tek container olarak ayağa kaldırmak için yapılandırma.
* `SensorData.java`: Sensör ID ve sıcaklık değerini tutan veri modeli.
* `BasicProducer.java`: Sensör verisini oluşturup `sensor-topic` kanalına ileten producer sınıfı.
* `BasicConsumer.java`: `sensor-topic` kanalını dinleyip gelen JSON mesajlarını yakalayan consumer sınıfı.

### Nasıl Çalıştırılır?
1. Kafka'yı başlatmak için:
```bash
docker-compose up -d
```
2. Projeyi derledikten sonra önce `BasicConsumer` sınıfını çalıştırıp dinlemeyi başlatın.
3. Ardından `BasicProducer` sınıfını çalıştırarak topic'e örnek veri gönderin. Consumer ekranında gelen mesajı görebilirsiniz.
