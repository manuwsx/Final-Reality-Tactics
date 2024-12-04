package model.patterns.potions

import model.items.potion.IPotion

/**
 * Interface for a factory of characters
 */
trait IPotionFactory {

  /**
   * Creates a potion
   *
   * @return the potion created
   */
  def createObject(name: String): IPotion

}
