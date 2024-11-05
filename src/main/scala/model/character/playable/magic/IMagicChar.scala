package model.character.playable.magic

import model.character.playable.IPlayableCharacter

trait IMagicChar extends IPlayableCharacter {

  /**
   * 
   * @return The mp of the magic character
   */
  def getMp: Int

  /**
   * Sets the mp of a magic character
   * @param newMp The new value of mp
   */
  def setMp(newMp: Int): Unit

  /**
   * 
   * @return The max mp of a magic character
   */
  def getMaxMp: Int

  /**
   *
   * @return boost value of the next spell
   */
  def getBoost: Boolean 

  /**
   * Sets the boost of the next spell to newBoost
   *
   * @param newBoost the new value to set
   */
  def setBoost(newBoost: Boolean): Unit

  /**
   * Checks if a character has a magical weapon equipped
   * @return True if it does, false if not
   */
  def magicWeaponEquipped: Boolean
}
