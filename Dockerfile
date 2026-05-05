FROM openjdk:21-rc-slim-bookworm

RUN adduser --system --disabled-login --home /home/bootable bootable
#PDF o grafici
RUN apt-get update && apt-get install -y fontconfig libfreetype6 && rm -rf /var/lib/apt/lists/*

COPY --chown=bootable:0 ./target/meteo-api*.jar /home/bootable/bootable.jar

USER bootable
WORKDIR /home/bootable

ENTRYPOINT [ "java", "-jar", "/home/bootable/bootable.jar", "-Xms512m", "-Djava.net.preferIPv4Stack=true", "-Djava.awt.headless=true", "-b=0.0.0.0" ]