package model.patterns.weapons

import model.items.weapon.IWeapon
import model.items.weapon.magic.Wand


/**
 * Represents a factory for wands
 */
class WandFactory extends IWeaponFactory {

  /**
   * Indicates the number of the next weapon created
   */
  private var number: Int = 1

  override def createObject(name: String): IWeapon = {
    val a: IWeapon = new Wand("wand".concat(number.toString), name, 10, 30, 60, null)
    number = number + 1
    a
  }
  
}
