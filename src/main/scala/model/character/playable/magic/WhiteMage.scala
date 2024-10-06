package model.character.playable.magic

import model.character.playable.magic.MagicPlayableChar
import model.items.IItems
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represent a White Mage
 * @param charId the id of the White Mage
 * @param name the name of the White Mage
 * @param hp the hp of the White Mage
 * @param defense the defense of the White Mage
 * @param weight the weight of the White Mage
 * @param mp the mp of the White Mage
 * @param weaponSlot The weapon the White Mage has equipped
 * @param inventory The inventory of the White Mage
 */
class WhiteMage(charId: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot:Option[IWeapon], inventory: mutable.Set[IItems]) extends MagicPlayableChar (charId, name, hp, defense, weight, mp, weaponSlot, inventory){

}
