package model.player

import api.GameObject
import model.character.ICharacter
import model.character.playable.IPlayableCharacter
import spray.json.JsArray

import scala.collection.mutable

/**
 * Interface for players in the game
 */
trait IPlayer extends GameObject{

  /**
   * Returns the status of the player
   * @return true if the player is defeated, false if not
   */
  def getStatus: Boolean

  /**
   * Sets the status of the player
   * @param state the status of the player (true if defeated, false if not)
   */
  def setStatus(state: Boolean): Unit

  /**
   * 
   * @return A set with the player's characters
   */
  def getUnitList: mutable.Set[ICharacter]

  /**
   * updates the program according to the changes to the subject
   *
   * @param subject the subject that this observer is watching
   */
  def update(subject: ICharacter): Unit
}
