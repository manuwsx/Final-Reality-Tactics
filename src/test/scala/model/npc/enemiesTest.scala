package model.npc


import munit.FunSuite


class enemiesTest extends FunSuite {
  var enemigo: enemies = _


  override def beforeEach(context: BeforeEach): Unit = {
    enemigo = new enemies("enemy1", "setzer.gif", "ardyn", 100, 40, 50, 30)
  }

  test("un enemigo tiene name, hp , atk , peso y defensa") {
    assertEquals(enemigo.name,  "ardyn") //el nombre sea ardyn
    assertEquals(enemigo.hp,  100) //que el hp sea 100
    assertNotEquals(enemigo.atk, 35) //que sea falso pues enemigo tiene 40 de atk y lo comparo con 35 de atk
    assertEquals(enemigo.defense, 50) //def= 50
    assertNotEquals(enemigo.weight, 35) // que el peso del enemigo que es 30 sea distinto a 35
    
  }

}
