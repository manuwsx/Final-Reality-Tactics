package model.character

import model.actions.IAction
import model.actions.magic.Heal
import model.character.npc.Enemy
import munit.FunSuite
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}


class EnemyTest extends FunSuite {
  var enemigo: Enemy = _


  override def beforeEach(context: BeforeEach): Unit = {
    enemigo = new Enemy("enemy1", "ardyn", 100, 40, 50, 30)
  }

  test("un enemigo tiene name, hp , atk , peso y defensa (getName, getHp, getAtk, getWeight, getDefense, getMaxHp)") {
    assertEquals(enemigo.getName,  "ardyn") //el nombre sea ardyn
    assertEquals(enemigo.getHp,  100) //que el hp sea 100
    assertNotEquals(enemigo.getAtk, 35) //que sea falso pues enemigo tiene 40 de atk y lo comparo con 35 de atk
    assertEquals(enemigo.getDefense, 50) //def= 50
    assertNotEquals(enemigo.getWeight, 35) // que el peso del enemigo que es 30 sea distinto a 35
    enemigo.setHp(25)
    assertEquals(enemigo.getMaxHp, 100)
    
  }

  test("test getTotalWeight"){
    assertEquals(enemigo.getTotalWeight,30.0)
  }

  test("test getter id"){
    assertEquals(enemigo.id, "enemy1")
  }

  test("test toJson Enemy"){
    assertEquals(enemigo.toJson, JsObj(
      "id" -> "enemy1",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "ardyn"),
        JsObj("name" -> "hp", "value" -> "100/100"),
        JsObj("name" -> "atk", "value" -> "40"),
        JsObj("name" -> "def", "value" -> "50"),
        JsObj("name" -> "weight", "value" -> "30")
      ),
      "img" -> "ardyn.gif"
    ))

  }

  test("test getActions"){
    val a: List[IAction]=enemigo.getActions
    assertEquals(a.isEmpty , false)
    assertEquals(a contains new Heal("cura"), false) //enemigo no tiene cura como accion disponible
  }
}
