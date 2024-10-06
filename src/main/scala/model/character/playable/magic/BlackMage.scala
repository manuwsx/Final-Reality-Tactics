package model.character.playable.magic

import model.character.playable.magic.MagicPlayableChar
import model.items.IItems
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents a Black Mage
 * @param charId the id of the Black Mage
 * @param name the name of the Black Mage
 * @param hp the hp of the Black Mage
 * @param defense the defense of the Black Mage
 * @param weight the weight of the Black Mage
 * @param mp the mp of the Black Mage
 * @param weaponSlot The weapon the Black Mage has equipped
 * @param inventory The inventory of the Black Mage
 */
class BlackMage(charId: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot: Option[IWeapon], inventory: mutable.Set[IItems]) extends MagicPlayableChar (charId, name, hp, defense, weight, mp, weaponSlot, inventory){

}
