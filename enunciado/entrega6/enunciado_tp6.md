# TP 6 - RavenDB

## Crónicas de la Agencia – Fragmento perdido
> _“Quienes ignoran las grietas que ellos mismos abren,_
>
> _quedan atrapados en fragmentos de una verdad que nunca fue única.”_

El invierno había llegado sin aviso. No solo a la ciudad, donde el viento cortaba y las luces titilaban en la penumbra, sino también a la realidad misma.

Todavía olía a hierro, amargo y caliente. A algo más antiguo que el tiempo. Entre las paredes de aquella aula, ahí donde la tecnología y lo arcano se entrelazaban, la huella de lo que había sido un demonio –o un portal, o un símbolo viviente– palpitaba débilmente como un eco atrapado entre dimensiones.

Lolo miró hacia la ventana cubierta de escarcha, su aliento dibujaba nubes efímeras que se deshacían en el aire frío. Afuera, la ciudad seguía su ritmo indiferente, ajena a lo que había sucedido en aquel salón. Él, sin embargo, sentía que algo se había roto. No solo en el mundo que veía, sino en las sombras que acechaban detrás de cada murmullo. 

_“¿Y si nada vuelve a ser igual?”_, murmuró, sin esperar respuesta.

<p align="center">
  <img src="lolo.jpeg" />
</p>

El contacto con los espíritus ya no era un experimento. Era una carga. Un peso invisible que desgarraba los hilos que mantenían unido el tejido del mundo. Voces que se entrelazaban con ecos de otros planos, decisiones que vibraban fuera del tiempo, sombras que caminaban paralelas a la realidad conocida.

Nadie se levantó ese día creyendo que iba a rasgar el universo. Pero cada vínculo forjado entre medium y espíritu, cada dominancia impuesta por un espíritu sobre otro, no solo era una fractura, sino que alimentaba una red oculta de corrupción que crecía sin control. 

Cada acción nacida del deseo de entender lo inentendible dejaba una marca. Y esas marcas, invisibles para los mortales, eran rastros ardientes en otro plano.

<p align="center">
  <img src="rdj.jpeg" />
</p>

𒀭𒀭𒀭

Muy lejos de aquella aula –lejos en distancia, en tiempo, en existencia– algo observaba.

La Agencia no funcionaba con jerarquías ni respondía a autoridades humanas. Su existencia se extendía por encima de la realidad lineal, y su función era tan clara como terrible: vigilar. 

Sus agentes permanecían en la penumbra, donde los ecos del mundo resonaban, sin ser tocados por la ignorancia ni la desesperación de los mortales. No eran diosas ni espectros, eran la encarnación misma de las leyes que mantienen el equilibrio entre lo que fue, lo que es y lo que podría ser.

Eran cinco.

<p align="center">
  <img src="acid_girls.jpg" />
</p>

Atomia, quien reconocía el peso irreversible de cada acto. Clarea y Constia, la dualidad indivisible: mientras una velaba por la coherencia interna de cada hilo, la otra protegía la red silenciosa que los enlazaba a todos. Isola, que tejía barreras para evitar que la corrupción cruzara entre hebras. Y Duria, quien sostenía la memoria de todo aquello que no debía perderse. 

Pero vigilar, para ellas, no era simplemente mirar. Era registrar sin interferir, entender sin precipitarse. Era presenciar el desgarro del mundo una y otra vez porque sabían que el verdadero poder no es corregir lo roto, sino entender cómo y por qué se rompió.

Por eso la Agencia reconstruye. Estudia. Simula. Repite. Replica aquellos momentos donde el mundo se dobló sobre sí mismo y observa qué sucede cuando se decide distinto.

Y solo cuando una hebra resiste, cuando no colapsa bajo su propio peso, es que las custodias comienzan a susurrarse entre sí, a decidir si esa versión del mundo merece ser protegida… o si debe desvanecerse como tantas otras, en el silencio del Tejido.

𒀭𒀭𒀭

## Funcionalidad
Cuando un espíritu domina a otro, la realidad se desestabiliza y se bifurca. Ese acto es considerado un **evento trigger** y da origen a una **Realidad Paralela**, una versión alternativa del mundo que conserva las huellas de esa decisión.

Cada una inlcuye:
- Un nombre que permita reconocer su origen. 
- Una lista de eventos que la originaron o modificaron.
- Una lista de espíritus que refleja el estado del mundo espiritual en el momento de la bifurcación.

## Corrupción
La corrupción representa el deterioro de una realidad como producto del desequilibrio espiritual ocasionado por cada dominación. Se calcula observando el estado de los espíritus en la Realidad Paralela correspondiente. El efecto varía según el tipo de espíritu dominante:

- Por cada **demoníaco** dominante, se aumenta el nivel de corrupción en 20.
- Por cada **angelical** dominante, se reduce el nivel de corrupción en 10.

El resultado será un balance entre ambas fuerzas que nunca podrá ser menor que cero ni mayor que cien. 

## What-if-Engine
Las custodias no se conforman con registrar lo que ya fue, ellas **simulan lo que podría ser**. Cada Realidad Paralela puede ser modificada con eventos adicionales que permiten explorar escenarios hipotéticos sin alterar el estado de la realidad original (_aquella que se conserva en SQL_).

Un evento what-if puede:
- Simular una nueva dominación entre espíritus (sin validaciones).
- Ser agregado a una realidad ya existente.
- Alterar el nivel de corrupción de esa realidad.

## Servicios
A partir de esta entrega, el metodo `dominar` en `EspirituService` deberá modificar su firma para retornar una RealidadParalela. 

```diff
- void dominar(Long espirituDominanteId, Long espirituADominarId)
+ RealidadParalela dominar(Long espirituDominanteId, Long espirituADominarId)
```

Este método seguirá validando las condiciones de dominancia como en entregas anteriores, pero ahora también deberá crear un evento trigger, bifurcar la realidad actual y persistir tanto la nueva Realidad Paralela como el Evento en **RavenDB**, nuestro archivo paralelo de simulación.

## RealidadService
Se deberán implementar los siguientes métodos:
- Métodos `CRUD` + `recuperarTodos`
- `RealidadParalela bifurcarRealidad(Evento trigger)` – Dado un evento trigger se genera una nueva RealidadParalela con el formato pedido. 
- `Corrupcion calcularCorrupcion(String realidadId)` – Devuelve un objeto de tipo Corrupcion que indica el nivel de corrupción actual de una realidad. Además, deberá contener la cantidad de demonios y ángeles dominantes.
- `RealidadParalela simularDominar(String realidadId, Espiritu dominante, Long dominadoId)` – Permite agregar un evento _what-if_ a una realidad ya existente, simulando el método dominar _sin alterar SQL_.

Una vez incorporada la funcionalidad de simulación, se debe modificar el cálculo de corrupción para considerar también el impacto que los eventos _what-if_ tienen en esa realidad.

## Revisions
RavenDB permite registrar cada modificación que sufre un documento mediante el sistema de _Revisions_. Gracias a esta funcionalidad, podemos consultar los distintos momentos clave que atravesó una realidad: desde su bifurcación original hasta las simulaciones aplicadas en orden cronológico. 

Por lo tanto, se pide agregar los siguientes métodos al RealidadService:
- `List<RealidadParalela> lineaTemporal(String realidadId)` – Devuelve todas las revisiones registradas de una realidad.
- `RealidadParalela restaurarEstadoPrevio(String realidadId)` – Regresa a la versión anterior de una realidad.
- `LocalDateTime ultimaModificacion(String realidadId)` – Obtiene la fecha y hora en la que se registró la última modificación de una realidad.

## *~~Bonus~~* Comparar realidades
Se incorpora un nuevo método al `RealidadService` para facilitar la comparación entre dos realidades paralelas:

- `Comparacion compararRealidades(String realidadIdA, String realidadIdB)`

El resultado debe permitir observar, para cada realidad:
- Nivel de corrupción.
- Cantidad de espíritus demoníacos dominantes.
- Cantidad de espíritus angelicales dominantes.
- Un análisis que interprete los datos y permita entender el equilibrio espiritual de ambas realidades.

## *~~Bonus del bonus~~* Front fachero ψ(｀∇´)ψ
Como complemento visual, se propone desarrollar una interfaz que permita:

- Explorar una línea temporal interactiva, que muestre las bifurcaciones entre realidades y los eventos que las desencadenaron.
- Simular eventos y observar cómo afectan a una realidad específica.

Además, puede incluir las funcionaldiades básicas, como la creación de espíritus, médiums y ubicaciones, que se plantearon en entregas anteriores.
