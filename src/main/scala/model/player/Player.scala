package model.player

import model.ICharacter
import spray.json.{JsArray, JsObject}
import util.SprayJson.{JsArr, JsObj}

import scala.collection.mutable

class Player(val playerId: String, var defeated: Boolean= false, val unitList: mutable.Set[ICharacter]) extends IPlayer {
  //la idea es que unitList sea un JsArray donde cada elemento del arreglo es un characters.toJson
  
  override def id: String = playerId

  override def toJson: JsObject = {
    JsObj(
      "characters" -> JsArr(unitList.map(_.toJson))
    )
  }
  
  override def isDefeated: Boolean = {
    defeated
  }

}
