<img src="https://talk.openmrs.org/uploads/default/original/2X/f/f1ec579b0398cb04c80a54c56da219b2440fe249.jpg" alt="OpenMRS"/>

[![Build Status](https://travis-ci.org/openmrs/openmrs-core.svg?branch=master)](https://travis-ci.org/openmrs/openmrs-core) [![Coverage Status](https://coveralls.io/repos/github/openmrs/openmrs-core/badge.svg?branch=master)](https://coveralls.io/github/openmrs/openmrs-core?branch=master) [![Codacy Badge](https://api.codacy.com/project/badge/Grade/a51303ee46c34775a7c31c8d6016da6b)](https://www.codacy.com/app/openmrs/openmrs-core?utm_source=github.com&amp;utm_medium=referral&amp;utm_content=openmrs/openmrs-core&amp;utm_campaign=Badge_Grade)

api: [![API](https://snyk.io/test/github/openmrs/openmrs-core/badge.svg?targetFile=api%2Fpom.xml)](https://snyk.io/test/github/openmrs/openmrs-core?targetFile=api%2Fpom.xml)
test: [![test](https://snyk.io/test/github/openmrs/openmrs-core/badge.svg?targetFile=test%2Fpom.xml)](https://snyk.io/test/github/openmrs/openmrs-core?targetFile=test%2Fpom.xml)
tools: [![tools](https://snyk.io/test/github/openmrs/openmrs-core/badge.svg?targetFile=tools%2Fpom.xml)](https://snyk.io/test/github/openmrs/openmrs-core?targetFile=tools%2Fpom.xml)
web: [![web](https://snyk.io/test/github/openmrs/openmrs-core/badge.svg?targetFile=web%2Fpom.xml)](https://snyk.io/test/github/openmrs/openmrs-core?targetFile=web%2Fpom.xml)
webapp: [![webapp](https://snyk.io/test/github/openmrs/openmrs-core/badge.svg?targetFile=webapp%2Fpom.xml)](https://snyk.io/test/github/openmrs/openmrs-core?targetFile=webapp%2Fpom.xml)
DPGA: [![DPG Badge](https://img.shields.io/badge/Verified-DPG-3333AB?logo=data:image/svg%2bxml;base64,PHN2ZyB3aWR0aD0iMzEiIGhlaWdodD0iMzMiIHZpZXdCb3g9IjAgMCAzMSAzMyIgZmlsbD0ibm9uZSIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj4KPHBhdGggZD0iTTE0LjIwMDggMjEuMzY3OEwxMC4xNzM2IDE4LjAxMjRMMTEuNTIxOSAxNi40MDAzTDEzLjk5MjggMTguNDU5TDE5LjYyNjkgMTIuMjExMUwyMS4xOTA5IDEzLjYxNkwxNC4yMDA4IDIxLjM2NzhaTTI0LjYyNDEgOS4zNTEyN0wyNC44MDcxIDMuMDcyOTdMMTguODgxIDUuMTg2NjJMMTUuMzMxNCAtMi4zMzA4MmUtMDVMMTEuNzgyMSA1LjE4NjYyTDUuODU2MDEgMy4wNzI5N0w2LjAzOTA2IDkuMzUxMjdMMCAxMS4xMTc3TDMuODQ1MjEgMTYuMDg5NUwwIDIxLjA2MTJMNi4wMzkwNiAyMi44Mjc3TDUuODU2MDEgMjkuMTA2TDExLjc4MjEgMjYuOTkyM0wxNS4zMzE0IDMyLjE3OUwxOC44ODEgMjYuOTkyM0wyNC44MDcxIDI5LjEwNkwyNC42MjQxIDIyLjgyNzdMMzAuNjYzMSAyMS4wNjEyTDI2LjgxNzYgMTYuMDg5NUwzMC42NjMxIDExLjExNzdMMjQuNjI0MSA5LjM1MTI3WiIgZmlsbD0id2hpdGUiLz4KPC9zdmc+Cg==)](https://digitalpublicgoods.net/r/openmrs)

OpenMRS es un sistema de registro médico basado en pacientes que se enfoca en proporcionar a los proveedores un sistema de registro médico electrónico (EMR) gratuito y personalizable.

La misión de OpenMRS es mejorar la prestación de atención médica en entornos con recursos limitados mediante la coordinación de una comunidad global que crea una plataforma de sistema de registro médico de código abierto, robusta, escalable e impulsada por el usuario.

#### Tabla de Contenidos

1. [Compilación](#compilación)
   1. [Requisitos Previos](#requisitos-previos)
   2. [Comando de Compilación](#comando-de-compilación)
   3. [Despliegue](#despliegue)
2. [Compilación con Docker](#compilación-con-docker)
3. [Navegando el repositorio](#navegando-el-repositorio)
4. [Kit de Desarrollo de Software](#kit-de-desarrollo-de-software)
5. [Extendiendo OpenMRS con Módulos](#extendiendo-openmrs-con-módulos)
6. [Documentación](#documentación)
   1. [Guías para desarrolladores](#guías-para-desarrolladores)
   2. [Wiki](#wiki)
   3. [Sitio web](#sitio-web)
7. [Contribuir](#contribuir)
   1. [Código](#código)
   2. [Revisiones de Código](#revisiones-de-código)
   3. [Traducción](#traducción)
8. [Problemas](#problemas)
9. [Comunidad](#comunidad)
10. [Soporte](#soporte)
11. [Licencia](#licencia)

## Compilación

### Requisitos Previos

#### Java

OpenMRS es una aplicación Java, por lo que necesita instalar un Java JDK.

Si desea compilar la rama master, necesitará un Java JDK de versión mínima 8.

#### Maven

Instale la herramienta de compilación [Maven](https://maven.apache.org/).

Debe asegurarse de que Maven use el Java JDK necesario para la rama que desea compilar.

Para hacerlo, ejecute

```bash
mvn -version
```

que le indicará qué versión está usando Maven. Consulte la [documentación de Maven](https://maven.apache.org/configure.html) si necesita configurar Maven.

#### Git

Instale la herramienta de control de versiones [git](https://git-scm.com/) y clone este repositorio con

```bash
git clone https://github.com/openmrs/openmrs-core.git
```

### Comando de Compilación

Después de haber cumplido con los [Requisitos Previos](#requisitos-previos)

Ejecute lo siguiente

```bash
cd openmrs-core
mvn clean package
```

Esto generará la aplicación OpenMRS en `webapp/target/openmrs.war` que deberá desplegar en un servidor de aplicaciones como por ejemplo [tomcat](https://tomcat.apache.org/) o [jetty](http://www.eclipse.org/jetty/).

### Despliegue

Para propósitos de desarrollo, puede simplemente desplegar el `openmrs.war` en el servidor de aplicaciones jetty mediante

```bash
cd openmrs-core/webapp
mvn jetty:run
```

Para ejecutar Jetty en un puerto personalizado, use la propiedad `jetty.http.port`:

```bash
mvn -Djetty.http.port=8081 jetty:run
```

Para ejecutar en Cargo, use el comando `cargo:run`:

```bash
mvn cargo:run
```

Para ejecutar Cargo en un puerto personalizado, use la propiedad `cargo.servlet.port`:

```bash
mvn -Dcargo.servlet.port=8081 cargo:run
```

Si todo va bien (verifique la salida de la consola) puede acceder a la aplicación OpenMRS en `localhost:8080/openmrs`.

Consulte [Comenzando como Desarrollador - Maven](https://wiki.openmrs.org/display/docs/Maven) para obtener más información
sobre comandos útiles de Maven y opciones de compilación.

## Compilación con Docker

Las compilaciones con Docker aún están en desarrollo. Agradecemos cualquier comentario y mejora al proceso.

El único requisito previo necesario es Docker. 

Para compilar una versión de desarrollo, ejecute:
```bash 
docker compose build
```
Llama a `mvn install` por defecto. Si desea personalizar los argumentos de compilación de mvn, puede hacerlo ejecutando:
```bash
docker compose build --build-arg MVN_ARGS='install -DskipTests'
```
También es posible usar la imagen de desarrollo compilada para ejecutar jetty:
```bash
docker compose up
```

Para compilar una versión de producción, ejecute:
```bash
docker compose -f docker-compose.yml build
```
Primero compila la imagen de desarrollo y luego una imagen con Tomcat y openmrs.war. 
No tiene dependencias de desarrollo.

La versión de producción se puede ejecutar con:
```bash
docker compose -f docker-compose.yml up
```
Si desea depurar, necesita ejecutar una versión de desarrollo y conectar su depurador al puerto 8000, que está expuesto por defecto.

Desafortunadamente, en este punto cualquier cambio de código requiere un reinicio completo y reconstrucción del contenedor docker. Para acelerar el proceso,
por favor use:
```bash
docker compose build --build-arg MVN_ARGS='install -DskipTests'
docker compose up
```
Estamos trabajando para proporcionar soporte para la función de recarga automática de Spring Boot, que se documentará aquí una vez que esté lista.

También es posible desplegar una imagen compilada por nuestro CI, que se publica en 
https://hub.docker.com/r/openmrs/openmrs-core

Puede ejecutar cualquier etiqueta disponible con:
```bash
TAG=nightly docker compose -f docker-compose.yml up
```
También es posible ejecutar una versión de desarrollo de una imagen con:
```bash
TAG=dev docker compose up
```
Todas las versiones de desarrollo contienen el sufijo dev. El sufijo cache es para uso de nuestro CI.

### Ejecutando con ElasticSearch

OpenMRS puede ejecutarse con backend de ElasticSearch en lugar del índice Lucene incorporado. Puede ejecutarlo con:
```bash
docker compose -f docker-compose.yml -f docker-compose.override.yml -f docker-compose.es.yml up
```
Si cambia el backend, necesita reconstruir el índice de búsqueda yendo a Legacy UI -> Administration -> Search Index. Alternativamente, puede reconstruir el índice de búsqueda usando el endpoint REST `searchindexupdate`.

## Navegando el repositorio

El árbol del proyecto está configurado de la siguiente manera:

<table>
 <tr>
  <td>api/</td>
  <td>Archivos Java y de recursos para compilar el archivo jar de la api java.</td>
 </tr>
 <tr>
  <td>tools/</td>
  <td>Meta código usado durante la compilación y pruebas. No va en ningún binario liberado (como doclets).</td>
 </tr>
 <tr>
  <td>web/</td>
  <td>Archivos Java y de recursos que se usan en el archivo webapp/war.</td>
 </tr>
 <tr>
  <td>webapp/</td>
  <td>archivos usados en la compilación del archivo war (contiene archivos JSP en versiones antiguas).</td>
 </tr>
 <tr>
  <td>pom.xml</td>
  <td>El archivo maven principal usado para compilar y empaquetar OpenMRS.</td>
 </tr>  
</table>

## Kit de Desarrollo de Software

Para el desarrollo rápido de módulos y el código de la Plataforma OpenMRS, consulte el
increíble SDK en

https://wiki.openmrs.org/display/docs/OpenMRS+SDK

## Extendiendo OpenMRS con Módulos

OpenMRS tiene una arquitectura modular que permite a los desarrolladores extender la funcionalidad central de OpenMRS creando módulos que pueden agregarse o eliminarse fácilmente para satisfacer las necesidades de una implementación específica.

Antes de crear su propio módulo, vaya al [Repositorio de Módulos de OpenMRS](https://addons.openmrs.org/) y vea si ya existe un módulo para su caso de uso específico. Si es así, despliéguelo y pruébelo, y si falta una funcionalidad, únase a los desarrolladores del módulo para agregar una característica.

Si no ha encontrado lo que estaba buscando, consulte el [Módulo - wiki](https://wiki.openmrs.org/display/docs/Modules) para aprender cómo puede crear un nuevo módulo.

## Documentación

### Guías para desarrolladores

Si desea contribuir, consulte estos recursos

* [Comenzando como Desarrollador](https://openmrs.atlassian.net/wiki/spaces/docs/pages/25477022/Getting+Started+as+a+Developer)
* [Cómo Configurar su IDE](https://openmrs.atlassian.net/wiki/spaces/Archives/pages/25506949/How-To+Setup+And+Use+Your+IDE)
* [Cómo Hacer un Pull Request](https://wiki.openmrs.org/display/docs/Pull+Request+Tips)

### Wiki

Si está buscando guías detalladas sobre cómo instalar, configurar, contribuir y
extender OpenMRS, visite

http://wiki.openmrs.org

### Sitio web

Si está buscando más información sobre OpenMRS como organización,
consulte

http://openmrs.org

## Contribuir

¡Las contribuciones son muy bienvenidas, definitivamente podemos usar su ayuda!

OpenMRS organiza los privilegios de sus contribuyentes en etapas de desarrollador que
están documentadas [aquí](https://wiki.openmrs.org/display/RES/OpenMRS+Developer+Stages).

Lea las siguientes secciones para descubrir dónde podría ayudar.

### Código

Consulte nuestras [pautas de contribución](CONTRIBUTING.md), lea las [Guías para desarrolladores](#guías-para-desarrolladores).

Después de haber leído :eyeglasses: [tome un problema introductorio](https://openmrs.atlassian.net/wiki/x/a8GEAQ) que esté `Ready For Work`.

### Revisiones de Código

Es posible que no tenga tiempo para desarrollar usted mismo pero tenga suficiente experiencia con
OpenMRS y/o revisión de código, ¡su ayuda en las revisiones de código será muy
apreciada!

Lea

https://openmrs.atlassian.net/wiki/x/-r_EAQ

¡y comience con re-:eyes: pull requests!

### Traducción

Usamos

https://explore.transifex.com/openmrs/OpenMRS/

para gestionar nuestras traducciones.

El archivo `messages.properties` en este repositorio es nuestra única fuente de
verdad. Contiene pares clave-valor para el idioma inglés que es el
predeterminado.

Transifex obtiene actualizaciones de este archivo cada noche que luego pueden ser traducidas
por usted y por mí en el sitio web de transifex. En cualquier momento podemos extraer nuevas traducciones de transifex
de vuelta a este repositorio. Otros idiomas como por ejemplo el español estarán entonces en
el archivo `messages_es.properties`.

Si desea saber cómo ayudar con las traducciones, consulte

https://openmrs.org/get-involved/translate-openmrs/

## Problemas

Si desea ayudar a solucionar problemas existentes o encontró un error y desea informarnos, vaya a

https://issues.openmrs.org

## Comunidad

[![OpenMRS Talk](https://omrs-shields.psbrandt.io/custom/openmrs/talk/F26522?logo=openmrs)](http://talk.openmrs.org)
[![OpenMRS IRC](https://img.shields.io/badge/openmrs-irc-EEA616.svg?logo=data%3Aimage%2Fsvg%2Bxml%3Bbase64%2CPHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHdpZHRoPSI2MTIiIGhlaWdodD0iNjEyIiB2aWV3Qm94PSIwIDAgNjEyIDYxMiI%2BPHBhdGggZD0iTTE1MyAyMjkuNWMtMjEuMTMzIDAtMzguMjUgMTcuMTE3LTM4LjI1IDM4LjI1UzEzMS44NjcgMzA2IDE1MyAzMDZjMjEuMTE0IDAgMzguMjUtMTcuMTE3IDM4LjI1LTM4LjI1UzE3NC4xMzMgMjI5LjUgMTUzIDIyOS41em0xNTMgMGMtMjEuMTMzIDAtMzguMjUgMTcuMTE3LTM4LjI1IDM4LjI1UzI4NC44NjcgMzA2IDMwNiAzMDZjMjEuMTE0IDAgMzguMjUtMTcuMTE3IDM4LjI1LTM4LjI1UzMyNy4xMzMgMjI5LjUgMzA2IDIyOS41em0xNTMgMGMtMjEuMTMzIDAtMzguMjUgMTcuMTE3LTM4LjI1IDM4LjI1UzQzNy44NjcgMzA2IDQ1OSAzMDZzMzguMjUtMTcuMTE3IDM4LjI1LTM4LjI1UzQ4MC4xMzMgMjI5LjUgNDU5IDIyOS41ek0zMDYgMEMxMzcuMDEyIDAgMCAxMTkuODc1IDAgMjY3Ljc1YzAgODQuNTE0IDQ0Ljg0OCAxNTkuNzUgMTE0Ljc1IDIwOC44MjZWNjEybDEzNC4wNDctODEuMzRjMTguNTUyIDMuMDYyIDM3LjYzOCA0Ljg0IDU3LjIwMyA0Ljg0IDE2OS4wMDggMCAzMDYtMTE5Ljg3NSAzMDYtMjY3Ljc1UzQ3NS4wMDggMCAzMDYgMHptMCA0OTcuMjVjLTIyLjMzOCAwLTQzLjkxLTIuNi02NC42NDMtNy4wMmwtOTAuMDQgNTQuMTI0IDEuMjA0LTg4LjdDODMuNSA0MTQuMTMzIDM4LjI1IDM0NS41MTMgMzguMjUgMjY3Ljc1YzAtMTI2Ljc0IDExOS44NzUtMjI5LjUgMjY3Ljc1LTIyOS41czI2Ny43NSAxMDIuNzYgMjY3Ljc1IDIyOS41UzQ1My44NzUgNDk3LjI1IDMwNiA0OTcuMjV6IiBmaWxsPSIjZmZmIi8%2BPC9zdmc%2B)](http://irc.openmrs.org)
[![OpenMRS Telegram](https://img.shields.io/badge/openmrs-telegram-009384.svg?logo=data%3Aimage%2Fsvg%2Bxml%3Bbase64%2CPHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAyNDAgMjQwIj48ZGVmcz48bGluZWFyR3JhZGllbnQgaWQ9ImEiIHgxPSIuNjY3IiB5MT0iLjE2NyIgeDI9Ii40MTciIHkyPSIuNzUiPjxzdG9wIHN0b3AtY29sb3I9IiMzN2FlZTIiIG9mZnNldD0iMCIvPjxzdG9wIHN0b3AtY29sb3I9IiMxZTk2YzgiIG9mZnNldD0iMSIvPjwvbGluZWFyR3JhZGllbnQ%2BPGxpbmVhckdyYWRpZW50IGlkPSJiIiB4MT0iLjY2IiB5MT0iLjQzNyIgeDI9Ii44NTEiIHkyPSIuODAyIj48c3RvcCBzdG9wLWNvbG9yPSIjZWZmN2ZjIiBvZmZzZXQ9IjAiLz48c3RvcCBzdG9wLWNvbG9yPSIjZmZmIiBvZmZzZXQ9IjEiLz48L2xpbmVhckdyYWRpZW50PjwvZGVmcz48Y2lyY2xlIGN4PSIxMjAiIGN5PSIxMjAiIHI9IjEyMCIgZmlsbD0idXJsKCNhKSIvPjxwYXRoIGZpbGw9IiNjOGRhZWEiIGQ9Ik05OCAxNzVjLTMuODg4IDAtMy4yMjctMS40NjgtNC41NjgtNS4xN0w4MiAxMzIuMjA3IDE3MCA4MCIvPjxwYXRoIGZpbGw9IiNhOWM5ZGQiIGQ9Ik05OCAxNzVjMyAwIDQuMzI1LTEuMzcyIDYtM2wxNi0xNS41NTgtMTkuOTU4LTEyLjAzNSIvPjxwYXRoIGZpbGw9InVybCgjYikiIGQ9Ik0xMDAuMDQgMTQ0LjQxbDQ4LjM2IDM1LjczYzUuNTIgMy4wNDQgOS41IDEuNDY3IDEwLjg3Ni01LjEyNGwxOS42ODUtOTIuNzYzYzIuMDE2LTguMDgtMy4wOC0xMS43NDYtOC4zNTgtOS4zNWwtMTE1LjU5IDQ0LjU3MmMtNy44OSAzLjE2NS03Ljg0NCA3LjU2Ny0xLjQ0IDkuNTI4bDI5LjY2NCA5LjI2IDY4LjY3My00My4zMjZjMy4yNC0xLjk2NiA2LjIxNy0uOTEgMy43NzUgMS4yNTgiLz48L3N2Zz4%3D)](https://telegram.me/openmrs)
[![OpenMRS Wiki](https://img.shields.io/badge/openmrs-wiki-5B57A6.svg?logo=data%3Aimage%2Fsvg%2Bxml%3Bbase64%2CPHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHdpZHRoPSIxNjAiIGhlaWdodD0iMTQyIiB2aWV3Qm94PSIwIDAgMTYwIDE0MiI%2BPHBhdGggY2xhc3M9InN0MCIgZD0iTTExMy42MTUgOTQuNDk0Yy0yLjAxNi0zLjk3NC00LjQwNS03Ljk5LTcuMi0xMi4wNzctMi0yLjkzLTQuMTQ1LTUuNzc4LTYuMzg3LTguNTY3LS45MS0xLjEzNi0uNTMtMi41NDguMTY3LTMuMjUuNjg4LS43MDUgMS4zOC0xLjQxIDIuMDc2LTIuMTIgOS41OC05Ljc3IDE5LjQ5LTE5Ljg3MyAyNy4wOS0zMC43ODcgOC4wOC0xMS42MSAxMi41Ni0yMi42MjQgMTMuNjktMzMuOTU0LjEyLTEuMTQtLjQtMi4zNS0xLjMyLTMuMDUtLjYtLjQ2LTEuMzMtLjctMi4wNy0uNy0uNDEgMC0uODIuMDctMS4yMS4yMi03LjM3IDIuODItMTQuODUgNC45Ni0yMS42OCA2LjU1LTEuMzkuMzItMi41MSAxLjM2LTIuOTggMi42LTQuOTggMTMuNjMtMTcuNjggMjYuNjEtMzEuMDEgNDAuMi0uNTMuNTEtMS4yOCAxLjE4LTIuNSAxLjE4cy0xLjk2LS42NS0yLjUtMS4xOGMtMTMuMzMtMTMuNTktMjYuMDMtMjYuNTItMzEtNDAuMTUtLjQ2LTEuMjQtMS41OS0yLjI4LTIuOTgtMi42QzM2Ljk0IDUuMjIgMjkuNDUgMi45IDIyLjEuMDhjLS4zOTgtLjE1LS44MS0uMjI1LTEuMjItLjIyNS0uNzQgMC0xLjQ3LjI0LTIuMDcuNy0uOTQuNzE4LTEuNDQgMS44NzItMS4zMiAzLjA0OCAxLjEzIDExLjMzMiA1LjYgMjIuNDggMTMuNjg0IDM0LjA5IDcuNiAxMC45MTUgMTcuNTEgMjEuMDE3IDI3LjA5IDMwLjc4NyAxNy42NSAxNy45OTQgMzQuMzMgMzQuOTk3IDM1Ljc5IDU0LjcxMy4xMyAxLjc4IDEuNjIgMy4xNTggMy40IDMuMTU4aDIwLjc0Yy45NCAwIDEuODMtLjM4IDIuNDctMS4wNi42NS0uNjcuOTktMS41OC45NC0yLjUyLS4xOC0zLjcxLS43Mi03LjQyLTEuNTktMTEuMTZoLjAxYy0uMDI4LS4xMS0uMDQ3LS4yMi0uMDQ3LS4zMyAwLS43NS41ODgtMS4zOCAxLjM1Ny0xLjM4LjA3IDAgLjEzLjAyLjIuMDMgMTYuOTMgMi40OCAyNy42MzYgNi40NCAyNy42NSAxMC44di4wMWMwIDQuMTEtOS42MjMgMTAuMzEtMjUuMjY2IDE0Ljg1bC0uMDA1LjAxYy0xLjM5LjQtMi40MDYgMS42Ni0yLjQwNiAzLjE1IDAgMS44MSAxLjQ5MyAzLjI4IDMuMzQgMy4yOC4yNTUgMCAuNS0uMDMuNzQtLjA4IDIxLjAyNi00Ljg2IDM0Ljk2NS0xMy4wMzQgMzQuOTY1LTIyLjI2MiAwLTEwLjk1NC0xOC44NC0yMC43NC00Ni45LTI1LjE1MnpNNTguMDEgODMuODA2Yy0uNDI1LS40NDQtMS4yNzctMS4wMzgtMi40MjItMS4wMzgtMS41NDcgMC0yLjQ2NiAxLTIuODEyIDEuNTMtMi4yNjQgMy40NDQtNC4yNCA2Ljg0My01Ljk0NiAxMC4yMDhDMTguODEgOTguOTI0IDAgMTA4LjcgMCAxMTkuNjVjMCA5LjIzNyAxMy44NCAxNy4zOTQgMzQuOTA1IDIyLjI1NS4wMDMuMDAyLjAyMyAwIC4wMyAwIC4yNS4wNTguNTA0LjA5NS43Ny4wOTUgMS44NDYgMCAzLjM0LTEuNDcgMy4zNC0zLjI4IDAtMS40ODctMS4wMTctMi43My0yLjQtMy4xM2wtLjAxLS4wMjJjLTE1LjY0NS00LjU0LTI1LjI3LTEwLjc0NC0yNS4yNy0xNC44NTJ2LS4wMWMuMDE3LTQuMzUzIDEwLjY5My04LjMwNiAyNy41OC0xMC43ODcuMDYyLS4wMS4xMi0uMDIuMTgyLS4wMi43NzUgMCAxLjM2OC42MyAxLjM2OCAxLjM5IDAgLjExLS4wMi4yMy0uMDQ2LjMzbC4wMS4wMWMtLjg3IDMuNzEtMS40IDcuNDEtMS41OCAxMS4xMS0uMDUuOTMuMjkgMS44NS45NCAyLjUzLjY0LjY3IDEuNTQgMS4wNiAyLjQ4IDEuMDZoMjAuNzRjMS43OCAwIDMuMjgtMS40IDMuNDEtMy4xNy40NS02LjA3IDIuMzUtMTIuMTUgNS43OC0xOC41NCAxLjE5LTIuMjEuMjYtNC4yOS0uNDItNS4xOC0zLjQyLTQuNDMtNy41OS05LjE2LTEzLjgxLTE1LjY1eiIgZmlsbD0iI2ZmZiIvPjxwYXRoIGNsYXNzPSJzdDAiIGQ9Ik03Ny44NjggMzIuNTc4Yy44Mi43OTggMS43NS45NDcgMi4zOS45NDdoLjAwNmMuNjQyIDAgMS41Ny0uMTQ4IDIuMzktLjk0NiA3LjMxMy03LjExIDExLjI0Mi0xNS40IDEyLjEwMy0xNy43MS4xMjUtLjM0LjI1Mi0uNzMuMjUyLTEuMjYgMC0xLjg0LTEuNTQtMy4xNi0zLjE0LTMuMTYtMS4zMyAwLTUuMS4zOS0xMS41OS4zOWgtLjA1Yy02LjUgMC0xMC4yNy0uMzktMTEuNTktLjM5LTEuNjEgMC0zLjE0IDEuMzEtMy4xNCAzLjE1IDAgLjUzLjEzLjkyLjI1IDEuMjYuODYgMi4zIDQuNzkgMTAuNTkgMTIuMSAxNy43eiIgZmlsbD0iI2ZmZiIvPjwvc3ZnPg%3D%3D)](https://wiki.openmrs.org)

## Soporte

Hable con nosotros en [OpenMRS Talk](https://talk.openmrs.org/)

## Licencia

[MPL 2.0 w/ HD](http://openmrs.org/license/) © [OpenMRS Inc.](http://www.openmrs.org/)

