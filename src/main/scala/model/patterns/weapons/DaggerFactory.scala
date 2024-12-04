package model.patterns.weapons

import model.items.weapon.IWeapon
import model.items.weapon.physical.Dagger

/**
 * Represents a factory for daggers
 */
class DaggerFactory extends IWeaponFactory {

  /**
   * Indicates the number of the next weapon created
   */
  private var number: Int = 1

  override def createObject(name: String): IWeapon = {
    val a: IWeapon = new Dagger("dagger".concat(number.toString), name, 30, 10, null)
    number = number + 1
    a
  }

}
