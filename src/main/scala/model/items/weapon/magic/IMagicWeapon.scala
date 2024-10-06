package model.items.weapon.magic

import model.items.weapon.IWeapon

trait IMagicWeapon extends IWeapon{

  /**
   *
   * @return the magic atk of the weapon
   */
  def getMagicAtk: Int

}
