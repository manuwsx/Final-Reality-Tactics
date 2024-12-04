package model.patterns.potions

import model.items.potion.{IPotion, StrengthPotion}

/**
 * Represents a factory for strength potions
 */
class StrengthPotionFactory extends IPotionFactory{

  /**
   * Indicates the number of the next potion created
   */
  private var number: Int = 1

  override def createObject(name: String): IPotion = {
    val a = new StrengthPotion(name, "focusPot".concat(number.toString))
    number = number + 1
    a
  }
  

}
