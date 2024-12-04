package model.patterns.weapons

import model.items.weapon.IWeapon
import model.items.weapon.physical.Bow

/**
 * Represents a factory for bows 
 */
class BowFactory extends IWeaponFactory {

  /**
   * Indicates the number of the next weapon created
   */
  private var number: Int = 1

  override def createObject(name: String): IWeapon = {
    val a: IWeapon = new Bow("bow".concat(number.toString), name, 40, 30, null)
    number = number + 1
    a
  }
  
  

}
