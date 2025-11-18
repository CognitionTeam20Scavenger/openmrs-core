# DTDs de config.xml de Módulos

Este directorio contiene las definiciones de tipo de documento XML para las diversas versiones de `config.xml`.

Más detalles sobre los elementos específicos y el historial de versiones se pueden encontrar aquí

https://wiki.openmrs.org/display/docs/Module+Config+File

## Uso
Estos archivos DTD deben agregarse al inicio de un `config.xml` para que su IDE pueda ayudarlo con la finalización/validación de código de
su configuración. Así

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE module PUBLIC "-//OpenMRS//DTD OpenMRS Config 1.0//EN"
                         "https://resources.openmrs.org/doctype/config-1.5.dtd">
<module configVersion="1.5">
...
</module>
```

## Disponibilidad pública/Compilación

Los archivos DTD de esta carpeta se sincronizan diariamente a `http://resources.openmrs.org/doctype/config-x.x.dtd`

a través de nuestro servidor CI bamboo y compilación
https://ci.openmrs.org/browse/DOC-DOC
