package model.items.weapon.magic

import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}

/**
 * Represents a Staff
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param magicAtk the magic atk of the weapon
 * @param owner the owner of the weapon
 */
class Staff(weaponId: String, name: String, atk: Int, weight: Int, magicAtk: Int, owner:IPlayableCharacter) extends AbstractMagicWeapon (weaponId, name, atk, weight, magicAtk, owner) {

  override def equipExecuteByBlackMage(source: BlackMage): Unit = source.setWeaponSlot(this)

  override def equipExecuteByWhiteMage(source: WhiteMage): Unit = source.setWeaponSlot(this)


}
