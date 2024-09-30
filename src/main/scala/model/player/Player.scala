package model.player
import model.character.IPlayableCharacter
import spray.json.{JsArray, JsObject}
import util.SprayJson.{JsArr, JsObj}

import scala.collection.mutable

class Player(val playerId: String, var status: Boolean= false, val unitList: mutable.Set[IPlayableCharacter]) extends IPlayer {
  //status es el estado del jugador, false es que no ha sido derrotado. True si ha sido derrotado
  override def id: String = playerId

  override def toJson: JsObject = {
    JsObj(
      "characters" -> JsArr(unitList.map(_.toJson))
    )
  }
  override def getStatus: Boolean = {
    status
  }
  override def setStatus(state: Boolean): Unit = {
    status= state
  }
  override def getUnitList: mutable.Set[IPlayableCharacter] = unitList
  
  
  

}
