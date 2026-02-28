#!/bin/sh

# When deploying, change "TOP"
# to the absolute installation path
# TOP="."
TOP="$( cd "$(dirname "$0")" ; pwd -P )"

if [ -d "${TOP}/target" ]
then
  TOP="$TOP/target"
fi



JAR=`echo ${TOP}/taller-ia-1.0-SNAPSHOT.jar`

java -Dfile.encoding=UTF-8 -jar $JAR &

