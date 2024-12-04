package model.patterns.characters

import model.character.ICharacter
import model.character.npc.Enemy

/**
 * Represents a factory for enemies
 */
class EnemyFactory extends ICharacterFactory {

  /**
   * Indicates the number of the next archer created
   */
  private var number: Int = 1
  

  override def createObject(name: String): ICharacter = {
    val a= new Enemy("enemy".concat(number.toString),name,300, 40, 30, 30)
    number=number+1
    a
  }

}
