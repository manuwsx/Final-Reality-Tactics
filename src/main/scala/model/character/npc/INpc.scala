package model.character.npc

import model.character.ICharacter

/**
 * Interface for a Non-Playable Character
 */
trait INpc extends ICharacter{

  /**
   * 
   * @return The attack from the npc
   */
  def getAtk: Int

  /**
   * 
   * @return the max hp of an enemy
   */
  def getMaxHp: Int
}
