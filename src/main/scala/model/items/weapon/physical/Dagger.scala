package model.items.weapon.physical

import model.character.playable.IPlayableCharacter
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

}
