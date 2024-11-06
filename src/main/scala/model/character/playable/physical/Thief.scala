package model.character.playable.physical

import api.Target
import model.actions.IAction
import model.character.npc.Enemy
import model.character.playable.physical.PhysPlayableChar
import model.exceptions.HpException
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents a Thief
 *
 * @param charId the id of the Thief
 * @param name the name of the Thief
 * @param hp the hp of the Thief
 * @param defense the defense of the Thief
 * @param weight the weight of the Thief
 * @param weaponSlot The weapon the Thief has equipped
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has
 */
class Thief(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: Option[IWeapon], weaponInventory: mutable.Set[IWeapon], potionInventory: mutable.Set[IPotion] ) extends PhysPlayableChar (charId,  name, hp, defense, weight, weaponSlot, weaponInventory, potionInventory){

  override def doAction(action: IAction, target: Target): Unit = {
    if (this.getHp <= 0) {
      throw new HpException(this)
    }
    val charAction: IAction = findActionById(action.id)
    charAction.executeByThief(this, target)
  }
  
  override def getActions: List[IAction] = actions
  
}
