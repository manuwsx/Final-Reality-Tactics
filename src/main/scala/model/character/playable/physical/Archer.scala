package model.character.playable.physical

import api.Target
import model.actions.IAction
import model.character.playable.physical.PhysPlayableChar
import model.exceptions.HpException
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents an Archer
 *
 * @param charId the id of the Archer
 * @param name the name of the Archer
 * @param hp the hp of the Archer
 * @param defense the defense of the Archer
 * @param weight the weight of the Archer
 * @param weaponSlot The weapon the Archer has equipped
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has
 */
class Archer(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: Option[IWeapon], weaponInventory: mutable.Set[IWeapon], potionInventory: mutable.Set[IPotion] ) extends PhysPlayableChar (charId, name, hp, defense, weight, weaponSlot, weaponInventory, potionInventory){

  override def doAction(action: IAction, target: Target): Unit = {
    if (this.getHp <= 0) {
      throw new HpException(this)
    }
    val charAction: IAction = findActionById(action.id)
    charAction.executeByArcher(this, target)
  }

  override def getActions: List[IAction] = actions

}
