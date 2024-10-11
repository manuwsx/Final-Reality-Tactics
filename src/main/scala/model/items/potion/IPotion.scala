package model.items.potion

import api.Target
import model.items.IItems

/**
 * Interface for Potions
 */
trait IPotion extends IItems with Target{

  /**
   * 
   * @return The name of the potion
   */
  def getName: String

}
