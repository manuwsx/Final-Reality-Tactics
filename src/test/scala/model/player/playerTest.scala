package model.player

import munit.FunSuite
import model.playableCharacter.{IPlayableCharacter, thief}
import model.utilizables.{IUtilizables, dagger}
import spray.json.JsArray
import util.SprayJson.{JsArr, JsObj}

class playerTest extends FunSuite{


  var jugador: player = _
  var listaUnidades: JsArray = _
  var character1 : thief = _
  var playerStatus: Boolean = _
  var armaLadron: dagger = _


  override def beforeEach(context: BeforeEach): Unit = {
    playerStatus= false
    armaLadron = new dagger("daga1", "dagaepica", 10, 2, character1)
    character1= new thief("char1", "relm.gif", "relm", 100, 30, 50, armaLadron, Set(armaLadron))
    listaUnidades = JsArr(character1.toJson)
    jugador = new player("player1", playerStatus, JsArr(character1.toJson))

  }


  test("Un jugador debe saber si ha sido o no derrotado.") {
    assertEquals(jugador.isDefeated, false) //jugador no ha sido derrotado
    jugador.defeated= true //jugador ha sido derrotado
    assertEquals(jugador.isDefeated, true) //jugador ha sido derrotado
  }
  
  test("Un jugador debe tener una lista de unidades") {
    assertEquals(jugador.unitList, listaUnidades) //la lista de unidades del jugador es igual a listaUnidades
  }
  
  
}
