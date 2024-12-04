package model.patterns.potions

import model.items.potion.{IPotion, ManaPotion}
import model.patterns.potions.IPotionFactory

/**
 * Represents a factory for mana potions
 */
class ManaPotionFactory extends IPotionFactory{

  /**
   * Indicates the number of the next potion created
   */
  private var number: Int = 1

  override def createObject(name: String): IPotion = {
    val a = new ManaPotion(name, "ether".concat(number.toString))
    number = number + 1
    a
  }

}
