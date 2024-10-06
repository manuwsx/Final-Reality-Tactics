package model.items.weapon.physical

import model.character.playable.IPlayableCharacter
import model.items.weapon.physical.AbstractPhysicalWeapon

/**
 * Represents a Sword
 *
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param owner the owner of the weapon
 */
class Sword(weaponId: String, name: String, atk: Int, weight: Int, owner: IPlayableCharacter) extends AbstractPhysicalWeapon (weaponId, name, atk, weight, owner) {

}
