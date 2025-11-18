# Contribuyendo a OpenMRS

## Recursos para Comenzar

Sus contribuciones son las que hacen de OpenMRS un increíble sistema de TI de salud en países en desarrollo. Queremos hacer que sea lo más fácil y divertido posible para usted contribuir al proyecto e interactuar con la comunidad. Antes de comenzar a contribuir a OpenMRS, le recomendamos que lea tanto nuestra [Guía de Desarrolladores de OpenMRS](http://om.rs/newdev) como nuestra página wiki [Comenzando como Desarrollador](https://wiki.openmrs.org/x/MQAJ).

## Reportando Errores

1. Por favor verifique si está ejecutando la última versión de OpenMRS; el error puede que ya esté resuelto. Si está ejecutando una versión antigua, puede que ya no esté soportada. Consulte nuestra página de [Versiones No Soportadas](https://wiki.openmrs.org/x/2RAz) para más detalles.

2. Busque problemas similares usando la [Búsqueda Global de OpenMRS](http://search.openmrs.org); puede que ya sea un problema identificado.

3. Asegúrese de poder reproducir su problema en nuestro sitio de demostración en [demo.openmrs.org](http://demo.openmrs.org).

4. Si sabe que el problema está relacionado con la función o el rendimiento de un módulo complementario específico que está ejecutando, consulte el [Repositorio de Módulos](http://modules.openmrs.org) y la documentación de ese módulo sobre cómo obtener soporte.

5. Si cree que el problema es con OpenMRS en sí, o si honestamente no está seguro, puede [presentar el informe de error en el proyecto OpenMRS Trunk en JIRA](https://tickets.openmrs.org/secure/CreateIssue.jspa?pid=10000&issuetype=1&Create=Create). Necesitará tener un [OpenMRS ID](http://id.openmrs.org) para hacerlo. Recibirá actualizaciones por correo electrónico a medida que se investigue y resuelva el error.

### Contenido del informe de error

Independientemente de si está reportando el error al equipo central de OpenMRS o a un desarrollador de módulos, para ayudar a esos desarrolladores a entender el problema, incluya tanta información como sea posible:

1. Una descripción clara de cómo recrear el error, incluyendo cualquier mensaje de error mostrado.
2. La versión de OpenMRS que está usando.
3. El tipo y versión de la base de datos que está usando, si se conoce.
4. Si está usando módulos adicionales, plantillas personalizadas, hojas de estilo o mensajes, por favor enumérelos.
5. Si es aplicable, por favor copie y pegue el rastreo completo de la pila de Java.
6. Si ya se ha comunicado con un desarrollador sobre este problema, por favor proporcione su nombre.


## Solicitando Nuevas Características

1. Le recomendamos que discuta sus ideas de características con nuestra comunidad antes de crear un problema de Nueva Característica en nuestro rastreador de problemas. Use nuestra [búsqueda global de OpenMRS](http://search.openmrs.org) para ver si alguien ya ha propuesto características similares. Si no, use nuestras [listas de correo](http://go.openmrs.org/lists) o [OpenMRS Talk](http://talk.openmrs.org) para discutir sus ideas con nosotros.

2. Proporcione una explicación clara y detallada de la característica que desea y por qué es importante agregarla. La característica debe aplicarse a una amplia gama de usuarios de OpenMRS; para características más pequeñas y específicas "únicas", podría considerar escribir un módulo complementario para OpenMRS. También puede proporcionarnos documentación anticipada sobre la característica, lo que ayudará a la comunidad a comprender mejor dónde encajará.

3. Si es un programador avanzado, construya la característica usted mismo (consulte la sección "Contribuyendo (Paso a paso)" a continuación).

## Contribuyendo (Paso a paso)

1. Después de encontrar un problema de JIRA para el error o característica "Ready for Work" en el que le gustaría trabajar, reclame el problema haciendo clic en el botón "Claim Issue". Esto le asignará el problema y cambiará su estado a "In Progress".

2. [Haga un fork del repositorio](http://help.github.com/fork-a-repo) en el que está trabajando, clone su repositorio forkeado a su computadora local y configure el remoto upstream:

        git clone git://github.com/YourGitHubUserName/openmrs-core.git
        git remote add upstream https://github.com/openmrs/openmrs-core.git

3. Cambie a una nueva rama local basada en su master y actualícela a la última. La convención es nombrar la rama según el ticket actual, por ejemplo TRUNK-123:

        git checkout -b TRUNK-123 master
        git clean -df
        git pull --rebase upstream master

 > Por favor mantenga su código limpio. Nombre su rama según el problema de JIRA u otra descripción del trabajo que se está realizando. Si encuentra otro error que desea corregir mientras está en una nueva rama, por favor corríjalo en una rama separada.


4. Empuje la rama a su fork. Trátelo como una copia de seguridad.

        git push origin TRUNK-123

5. Código
  * Adhiérase a las convenciones comunes que ve en el código existente
  * Incluya pruebas y asegúrese de que pasen
  * Busque para ver si su nueva funcionalidad ha sido discutida usando nuestra [búsqueda global de OpenMRS](http://search.openmrs.org), e incluya actualizaciones según corresponda

6. Siga las [Convenciones de Codificación descritas en nuestro wiki](https://wiki.openmrs.org/x/MxEz).

  > Sin embargo, tenga en cuenta que **los pull requests que consisten enteramente en cambios de estilo no son bienvenidos en este proyecto**. Los cambios de estilo en el contexto de pull requests que también refactorizan código, corrigen errores, mejoran la funcionalidad *son* bienvenidos.

7. Commit

  Para cada commit, escriba un resumen corto (máximo 72 caracteres) en la primera línea seguido de una línea en blanco y luego descripciones más detalladas del cambio. Use sintaxis markdown para estilos simples. Por favor incluya cualquier número de problema de JIRA en su resumen.
  
        git commit -m "TRUNK-123: Ponga el resumen del cambio aquí (puede ser un título de ticket)"

  **¡NUNCA deje el mensaje de commit en blanco!** ¡Proporcione una descripción detallada, clara y completa de su commit!

8. Emitir un Pull Request

  Antes de enviar un pull request, actualice su rama al código más reciente.
  
        git pull --rebase upstream master

  Si ha realizado muchos commits, le pedimos que los comprima en unidades atómicas de trabajo. La mayoría de los tickets deben tener solo un commit, especialmente las correcciones de errores, lo que los hace más fáciles de portar.

        git checkout master
        git pull --rebase upstream master
        git checkout TRUNK-123
        git rebase -i master

  Asegúrese de que todas las pruebas unitarias aún pasen:

        mvn clean package

  Empuje los cambios a su fork:

        git push -f

  Para hacer un pull request,
  * Navegue al repositorio de OpenMRS al que acaba de empujar (por ejemplo, https://github.com/your-user-name/openmrs-core)
  * Haga clic en "Pull Request".
  * Escriba el nombre de su rama en el campo de rama (esto se llena con "master" por defecto)
  * Haga clic en "Update Commit Range".
  * Asegúrese de que los conjuntos de cambios que introdujo estén incluidos en la pestaña "Commits".
  * Asegúrese de que los "Files Changed" incorporen todos sus cambios.
  * Complete algunos detalles sobre su parche potencial, incluyendo un título significativo.
  * Haga clic en "Send pull request".
  * En JIRA, abra su problema y haga clic en el botón "Request Code Review" para cambiar el estado del problema a "Code Review". Agregue un comentario con el enlace a la URL del pull request.


  ¡Gracias por eso! Llegaremos a su pull request lo antes posible. ¡Nos encantan los pull requests!

## Respondiendo a Comentarios

  El equipo de OpenMRS puede recomendar ajustes a su código. Parte de interactuar con una comunidad de código abierto saludable requiere que esté abierto a aprender nuevas técnicas y estrategias; *¡no se desanime!* Recuerde: si el equipo de OpenMRS sugiere cambios a su código, **les importa lo suficiente su trabajo como para querer incluirlo**, y esperan que pueda ayudar implementando esas revisiones por su cuenta.

  > Aunque le pedimos que limpie su historial y comprima commits antes de enviar un pull-request, por favor no cambie ningún commit que ya haya enviado (ya que otro trabajo podría estar construido encima).

## Otros Recursos

* Si aún no lo ha hecho, obtenga un [OpenMRS ID](https://id.openmrs.org)
* Asegúrese de tener una [cuenta de GitHub](https://github.com/signup/free)
* Envíe o seleccione un [problema de JIRA](https://issues.openmrs.org) o elija entre los problemas introductorios en nuestra página [Comenzando como Desarrollador](https://wiki.openmrs.org/x/MQAJ).
* Haga fork de [openmrs-core](https://github.com/openmrs/openmrs-core/) o del repositorio del módulo en el que está trabajando

### Interactuar con la comunidad

* Chatee en vivo con desarrolladores en [IRC](http://irc.openmrs.org) dentro de #openmrs en freenode
* Únase a nuestra [lista de correo de desarrolladores](https://wiki.openmrs.org/x/lwLn)
* Pase el rato con otros miembros de la comunidad en [OpenMRS Talk](http://talk.openmrs.org)

### Recursos Adicionales

* [Rastreador de problemas (JIRA)](https://issues.openmrs.org)
* [Documentación general de GitHub](http://help.github.com/)
* [Documentación de pull request de GitHub](http://help.github.com/send-pull-requests/)
