package model.items.weapon.magic

import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.Archer
import model.exceptions.WeaponInventoryException

/**
 * Represents a Wand
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param magicAtk the magic atk of the weapon
 * @param owner the owner of the weapon
 */
class Wand(weaponId: String, name: String, atk: Int, weight: Int, magicAtk: Int, owner: IPlayableCharacter) extends AbstractMagicWeapon (weaponId, name, atk, weight, magicAtk, owner){

  override def equipExecuteByArcher(source: Archer): Unit = {
    if (!(source.getWeaponInventory contains this)){
      throw new WeaponInventoryException
    }
    source.setWeaponSlot(this)
  }

  override def equipExecuteByBlackMage(source: BlackMage): Unit = {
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
