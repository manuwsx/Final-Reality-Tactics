# Tarea 3 - ReadMe 

Para implementar la finalización del juego, utilicé el patrón de diseño observer. 
Haciendo que cada unidad del juego sea un objeto observable (un subject) mientras que los jugadores son los observers. 

De esta forma en la clase AbstractCharacter se encuentra la implementación de los metodos que necesitan los subject (notifyObservers, attach y también  hay una lista "observers" de jugadores que vigilan al personaje). 
Mientras que en la clase Player se encuentra la implementación de los metodos que necesitan los observer (update).
Cada vez que un subject es dañado, si despues del ataque su hp llega a 0, se le notifica al jugador que posee a ese personaje que este último murió,
por lo que el jugador lo saca de su lista de unidades. Además se agregó un método defeatCheck que revisa si un jugador perdió o no (el jugador pierde cuando no le quedan unidades en su lista de unidades).
(Se testeó la funcionalidad del observer en la clase ObserverTest)

Tambien se implementó la funcionalidad en el visualizador que indica cuando un jugador es derrotado.

Para lo del patrón de diseño de factory, se crearon fábricas para cada tipo de poción, para cada tipo de arma y para cada tipo de personaje. Además se testeó la creación de objetos de las fábricas en la clase FactoryTest
Pero no se alcanzó a implementar el método del controlador que inicialice
la creación de los personajes de cada bando y sus recursos de manera aleatoria. 

