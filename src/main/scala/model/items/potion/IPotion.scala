package model.items.potion

import model.items.IItems

/**
 * Interface for Potions
 */
trait IPotion extends IItems {

  /**
   * 
   * @return The name of the potion
   */
  def getName: String

}
