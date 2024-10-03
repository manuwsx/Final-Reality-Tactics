package model.player

import munit.FunSuite
import model.character.playable.IPlayableCharacter
import model.character.playable.physical.Thief
import model.items.IItems
import model.items.weapon.Dagger
import spray.json.JsArray
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal
import scala.collection.mutable

class PlayerTest extends FunSuite{


  var jugador: Player = _
  var listaUnidades: mutable.Set[IPlayableCharacter] = _
  var character1 : Thief = _
  var playerStatus: Boolean = _
  var armaLadron: Dagger = _
  var jugador2: Player=_


  override def beforeEach(context: BeforeEach): Unit = {
    playerStatus= false
    armaLadron = new Dagger("daga1", "dagaepica", 10, 2, character1)
    character1= new Thief("char1",  "relm", 100, 30, 50, armaLadron, mutable.Set(armaLadron))
    listaUnidades = mutable.Set(character1)
    jugador = new Player("player1", playerStatus, mutable.Set(character1))
    jugador2= new Player("player2", unitList= mutable.Set())

  }


  test("Un jugador debe saber si ha sido o no derrotado (tests setStatus y getStatus).") {
    assertEquals(jugador.getStatus, false) //jugador no ha sido derrotado
    jugador.setStatus(true) //jugador ha sido derrotado
    assertEquals(jugador.getStatus, true) //jugador ha sido derrotado
    assertEquals(jugador2.getStatus, false)
  }
  
  test("Un jugador debe tener una lista de unidades") {
    assertEquals(jugador.getUnitList, listaUnidades) //la lista de unidades del jugador es igual a listaUnidades
  }
  
  test("toJson de players"){
    assertEquals(jugador.toJson, JsObj(
      "characters" -> JsArr(JsObj(
        "id" -> "char1",
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> "relm"),
          JsObj("name" -> "hp", "value" -> "100"),
          JsObj("name" -> "atk", "value" -> "10"),
          JsObj("name" -> "def", "value" -> "30"),

        ),
        "img" -> "relm.gif"
      )
      )
    ))

    assertEquals(jugador2.toJson, JsObj(
      "characters" -> JsArr()
      ))
  }

  test("test getter id de player"){
    assertEquals(jugador.id,"player1")
  }
  
}
