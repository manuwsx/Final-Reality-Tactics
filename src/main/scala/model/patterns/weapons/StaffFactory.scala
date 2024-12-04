package model.patterns.weapons

import model.items.weapon.IWeapon
import model.items.weapon.magic.Staff

/**
 * Represents a factory for staves
 */
class StaffFactory extends IWeaponFactory{

  /**
   * Indicates the number of the next weapon created
   */
  private var number: Int = 1

  override def createObject(name: String): IWeapon = {
    val a: IWeapon = new Staff("staff".concat(number.toString), name, 10, 20, 40, null)
    number = number + 1
    a
  }
  

}
