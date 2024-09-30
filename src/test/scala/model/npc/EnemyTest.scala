package model.npc


import munit.FunSuite
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal


class EnemyTest extends FunSuite {
  var enemigo: Enemy = _


  override def beforeEach(context: BeforeEach): Unit = {
    enemigo = new Enemy("enemy1", "ardyn", 100, 40, 50, 30)
  }

  test("un enemigo tiene name, hp , atk , peso y defensa") {
    assertEquals(enemigo.name,  "ardyn") //el nombre sea ardyn
    assertEquals(enemigo.hp,  100) //que el hp sea 100
    assertNotEquals(enemigo.atk, 35) //que sea falso pues enemigo tiene 40 de atk y lo comparo con 35 de atk
    assertEquals(enemigo.defense, 50) //def= 50
    assertNotEquals(enemigo.weight, 35) // que el peso del enemigo que es 30 sea distinto a 35
    
  }

  test("test getter id"){
    assertEquals(enemigo.id, "enemy1")
  }

  test("test toJson Enemy"){
    assertEquals(enemigo.toJson, JsObj(
      "id" -> "enemy1",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "ardyn"),
        JsObj("name" -> "hp", "value" -> "100"),
        JsObj("name" -> "atk", "value" -> "40"),
        JsObj("name" -> "def", "value" -> "50"),
        JsObj("name" -> "weight", "value" -> "30")
      ),
      "img" -> "ardyn.gif"
    ))

  }
}
