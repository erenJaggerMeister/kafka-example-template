Langkah Pertama (Start zookeeper)

1. Buka folder path ''C:\kafka`` (sesuaikan dengan path kafka anda)
2. Buka cmd
3. jalankan syntax ```.\bin\windows\zookeeper-server-start.bat .\config\zookeeper.properties```

Langkah Kedua (Start kafka broker)

1. Buka folder path ''C:\kafka`` (sesuaikan dengan path kafka anda)
2. Buka cmd
3. jalankan syntax ```.\bin\windows\kafka-server-start.bat .\config\server.properties```

Langkah Ketiga (Create topic)

1. Buka folder path ''C:\kafka`` (sesuaikan dengan path kafka anda)
2. Buka cmd
3. jalankan syntax ```.\bin\windows\kafka-topics.bat --create --topic {nama topik anda} --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1```

Langkah Keempat (application.yml ==> Producer.java)

```
spring:
  kafka:
    bootstrap-servers: localhost:9092
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.apache.kafka.common.serialization.StringSerializer
```

Langkah Kelima (application.yml ==> Consumer.java)

```
spring:
  kafka:
    bootstrap-servers: localhost:9092
    consumer:
      group-id: my-group
      auto-offset-reset: earliest
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.apache.kafka.common.serialization.StringDeserializer
```