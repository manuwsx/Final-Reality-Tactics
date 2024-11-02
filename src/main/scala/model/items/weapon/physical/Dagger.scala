package model.items.weapon.physical

import model.character.playable.IPlayableCharacter
import model.character.playable.magic.BlackMage
import model.character.playable.physical.{Knight, Thief}
import model.items.weapon.physical.AbstractPhysicalWeapon

/**
 * Represents a Dagger
 *
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param owner the owner of the weapon
 */
class Dagger(weaponId: String, name: String, atk: Int, weight: Int, owner: IPlayableCharacter) extends AbstractPhysicalWeapon (weaponId, name, atk, weight, owner){

  override def equipExecuteByKnight(source: Knight): Unit = source.setWeaponSlot(this)

  override def equipExecuteByThief(source: Thief): Unit = source.setWeaponSlot(this)

  override def equipExecuteByBlackMage(source: BlackMage): Unit = source.setWeaponSlot(this)
}
