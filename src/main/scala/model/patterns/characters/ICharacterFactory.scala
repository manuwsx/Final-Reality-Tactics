package model.patterns.characters

import model.character.ICharacter

/**
 * Interface for a factory of characters
 */
trait ICharacterFactory {

  /**
   * Creates a character
   * @return the character created
   */
  def createObject(name: String): ICharacter
  
  

}
