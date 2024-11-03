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
  
}
