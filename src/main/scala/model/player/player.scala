package model.player

import spray.json.{JsArray, JsObject}
import util.SprayJson.JsObj

class player (val playerId: String,var defeated: Boolean= false, val unitList: JsArray) extends IPlayer {
  //la idea es que unitList sea un JsArray donde cada elemento del arreglo es un characters.toJson
  
  override def id: String = playerId

  override def toJson: JsObject = {
    JsObj(
      "characters" -> unitList
    )
  }
  
  override def isDefeated: Boolean = {
    defeated
  }

}
