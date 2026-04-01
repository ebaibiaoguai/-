#!/bin/bash
start_project(){
nohup java -Dfile.encoding=utf-8 \
-jar /usr/local/project/vehicle/vehicle-0.0.1-SNAPSHOT.jar \
-Xmx256M \
-Xms128M \
-XX:MaxMetaspaceSize=256M \
-XX:MetaspaceSize=128M \
--server.port=8080 \
--spring.profiles.active=vm >/usr/local/project/vehicle/vehicle.log 2>&1 &
}

stop_project(){
    jps | grep "vehicle-0.0.1-SNAPSHOT.jar" | awk '{print $1}' | xargs kill
}

case $1 in
start)
    start_project;;
stop)
    stop_project;;
*)
    echo "Usage: $0 {start|stop}"
esac