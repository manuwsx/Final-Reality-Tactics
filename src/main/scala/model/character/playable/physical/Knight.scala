package model.character.playable.physical

import model.character.playable.physical.PhysPlayableChar
import model.items.IItems
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents a Knight
 * @param charId the id of the Knight
 * @param name the name of the Knight
 * @param hp the hp of the Knight
 * @param defense the defense of the Knight
 * @param weight the weight of the Knight
 * @param weaponSlot The weapon the Knight has equipped
 * @param inventory The inventory of the Knight
 */
class Knight(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: Option[IWeapon], inventory:mutable.Set[IItems]) extends PhysPlayableChar (charId, name, hp, defense, weight, weaponSlot, inventory){

}
