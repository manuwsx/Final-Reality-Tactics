package model.character.playable.physical

import model.character.playable.physical.PhysPlayableChar
import model.items.IItems
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents an Archer
 * @param charId the id of the Archer
 * @param name the name of the Archer
 * @param hp the hp of the Archer
 * @param defense the defense of the Archer
 * @param weight the weight of the Archer
 * @param weaponSlot The weapon the Archer has equipped
 * @param inventory The inventory of the Archer
 */
class Archer(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: Option[IWeapon], inventory:mutable.Set[IItems]) extends PhysPlayableChar (charId, name, hp, defense, weight, weaponSlot, inventory){

  

}
