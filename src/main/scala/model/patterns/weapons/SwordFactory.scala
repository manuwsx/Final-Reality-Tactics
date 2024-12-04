package model.patterns.weapons

import model.items.weapon.IWeapon
import model.items.weapon.physical.Sword

/**
 * Represents a factory for swords
 */
class SwordFactory extends IWeaponFactory {

  /**
   * Indicates the number of the next weapon created
   */
  private var number: Int = 1

  override def createObject(name: String): IWeapon = {
    val a: IWeapon = new Sword("sword".concat(number.toString), name, 70, 40, null)
    number = number + 1
    a
  }

}
