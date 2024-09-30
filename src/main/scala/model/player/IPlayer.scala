package model.player

import api.GameObject
import model.character.IPlayableCharacter
import spray.json.JsArray

import scala.collection.mutable

trait IPlayer extends GameObject{


  
  def getStatus: Boolean 
  
  def setStatus(state: Boolean): Unit
  
  def getUnitList: mutable.Set[IPlayableCharacter]

}
