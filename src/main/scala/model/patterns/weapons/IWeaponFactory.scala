package model.patterns.weapons

import model.items.weapon.IWeapon


/**
 * Interface for a factory of weapons
 */
trait IWeaponFactory {

  /**
   * Creates a weapon
   *
   * @return the weapon created
   */
  def createObject(name: String): IWeapon

}
