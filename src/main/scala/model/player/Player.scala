package model.player

import model.character.ICharacter
import model.character.playable.IPlayableCharacter
import spray.json.{JsArray, JsObject}
import util.SprayJson.{JsArr, JsObj}

import scala.collection.mutable


/**
 * Represents a player
 * @param playerId the player id
 * @param status the player status (true if the player is defeated, false if not)
 * @param unitList A set with the player's characters
 */
class Player(private val playerId: String, private var status: Boolean= false, private val unitList: mutable.Set[ICharacter]) extends IPlayer {
  for (unit <- unitList){
    unit.attach(this) //que el jugador se suscriba a cada unidad en su lista de unidades
  }
  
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
  override def getUnitList: mutable.Set[ICharacter] = unitList

  override def update(subject: ICharacter): Unit = {
    unitList -= subject
    this.defeatCheck()
  }

  /**
   * Checks if a player is defeated and changes it's status to defeated (true)
   */
  private def defeatCheck(): Unit={
    if (unitList.isEmpty){
      this.setStatus(true)
    }
  }
}
