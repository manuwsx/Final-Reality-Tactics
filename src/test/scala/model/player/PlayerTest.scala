package model.player

import munit.FunSuite
import model.character.{IPlayableCharacter, Thief}
import model.usables.{Dagger, IUsables}
import spray.json.JsArray
import util.SprayJson.{JsArr, JsObj}

import scala.collection.mutable

class PlayerTest extends FunSuite{


  var jugador: Player = _
  var listaUnidades: mutable.Set[IPlayableCharacter] = _
  var character1 : Thief = _
  var playerStatus: Boolean = _
  var armaLadron: Dagger = _


  override def beforeEach(context: BeforeEach): Unit = {
    playerStatus= false
    armaLadron = new Dagger("daga1", "dagaepica", 10, 2, character1)
    character1= new Thief("char1",  "relm", 100, 30, 50, armaLadron, Set(armaLadron))
    listaUnidades = mutable.Set(character1)
    jugador = new Player("player1", playerStatus, mutable.Set(character1))

  }


  test("Un jugador debe saber si ha sido o no derrotado.") {
    assertEquals(jugador.getStatus, false) //jugador no ha sido derrotado
    jugador.setStatus(true) //jugador ha sido derrotado
    assertEquals(jugador.getStatus, true) //jugador ha sido derrotado
  }
  
  test("Un jugador debe tener una lista de unidades") {
    assertEquals(jugador.getUnitList, listaUnidades) //la lista de unidades del jugador es igual a listaUnidades
  }
  
  test("toJson de players"){
    assertEquals(jugador.toJson, JsObj(
      "characters" -> JsArr(
        character1.toJson
      )
    ))
    
    
  }

  test("test getter id de player"){
    assertEquals(jugador.id,"player1")
  }
  
}
