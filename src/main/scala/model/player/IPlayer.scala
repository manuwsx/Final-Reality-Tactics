package model.player

import api.GameObject
import spray.json.JsArray

trait IPlayer extends GameObject{

  val playerId: String
  var defeated: Boolean
  val unitList: JsArray
  
  def isDefeated: Boolean 

}
