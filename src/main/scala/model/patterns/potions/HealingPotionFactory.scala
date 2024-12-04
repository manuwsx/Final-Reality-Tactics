package model.patterns.potions

import model.character.ICharacter
import model.items.potion.{HealingPotion, IPotion}
import model.patterns.potions.IPotionFactory

/**
 * Represents a factory for healing potions
 */
class HealingPotionFactory extends IPotionFactory {

  /**
   * Indicates the number of the next potion created
   */
  private var number: Int = 1

  override def createObject(name: String): IPotion = {
    val a= new HealingPotion(name, "elixir".concat(number.toString))
    number=number+1
    a
  }
  

}
