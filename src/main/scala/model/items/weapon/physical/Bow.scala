package model.items.weapon.physical

import model.character.playable.IPlayableCharacter
import model.character.playable.magic.WhiteMage
import model.character.playable.physical.{Archer, Knight}
import model.exceptions.WeaponInventoryException
import model.items.weapon.physical.AbstractPhysicalWeapon

/**
 * Represents a Bow
 *
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param owner the owner of the weapon
 */
class Bow(weaponId: String, name: String, atk: Int, weight: Int, owner: IPlayableCharacter) extends AbstractPhysicalWeapon(weaponId, name, atk, weight, owner){

  override def equipExecuteByArcher(source: Archer): Unit = {
    if (!(source.getWeaponInventory contains this)){
      throw new WeaponInventoryException
    }
    source.setWeaponSlot(this)
  }

  override def equipExecuteByKnight(source: Knight): Unit = {
    if (!(source.getWeaponInventory contains this)){
      throw new WeaponInventoryException
    }
    source.setWeaponSlot(this)
  }

  override def equipExecuteByWhiteMage(source: WhiteMage): Unit = {
    if (!(source.getWeaponInventory contains this)){
      throw new WeaponInventoryException
    }
    source.setWeaponSlot(this)
  }
}
