package model.player

import api.GameObject
import spray.json.JsArray

trait IPlayer extends GameObject{


  
  def isDefeated: Boolean 

}
