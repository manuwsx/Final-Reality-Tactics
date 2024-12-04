package model.patterns.potions

import model.items.potion.{IPotion, MagicForcePotion, ManaPotion}


/**
 * Represents a factory for magic force potions
 */
class MagicForcePotionFactory extends IPotionFactory{

  /**
   * Indicates the number of the next potion created
   */
  private var number: Int = 1

  override def createObject(name: String): IPotion = {
    val a = new MagicForcePotion(name, "focusPot".concat(number.toString))
    number = number + 1
    a
  }

}
