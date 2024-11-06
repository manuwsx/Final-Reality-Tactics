package model.character.playable.magic

import api.Target
import model.actions.IAction
import model.actions.item.{ConsumePotion, EquipWeapon}
import model.actions.magic.{Comet, Heal, Purification, Thunder}
import model.actions.normal.{Attack, Move}
import model.character.playable.magic.MagicPlayableChar
import model.exceptions.HpException
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represents a Black Mage
 *
 * @param charId the id of the Black Mage
 * @param name the name of the Black Mage
 * @param hp the hp of the Black Mage
 * @param defense the defense of the Black Mage
 * @param weight the weight of the Black Mage
 * @param mp the mp of the Black Mage
 * @param weaponSlot The weapon the Black Mage has equipped
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has
 */
class BlackMage(charId: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot: Option[IWeapon], weaponInventory: mutable.Set[IWeapon], potionInventory: mutable.Set[IPotion]) extends MagicPlayableChar (charId, name, hp, defense, weight, mp, weaponSlot, weaponInventory, potionInventory){
  //un mago negro puede atacar, moverse, equipar un arma, tomar una pocion, usar trueno y cometa
  var actions: List[IAction] = List(new Attack("atacar"), new Move("moverse"), new Thunder("trueno"), new Comet("cometa"), new EquipWeapon("Equipar Arma",weaponInventory), new ConsumePotion("tomar pocion", potionInventory))

  /** Indicates if the next spell deals boosted damage; true if it does, false if not*/
  private var boost: Boolean=false

  /**
   *
   * @return boost value of the next spell; true if the next spell is boosted, false if not
   */
  def getBoost: Boolean= boost

  /**
   * Sets the boost of the next spell to newBoost
   * @param newBoost the new value to set
   */
  def setBoost(newBoost: Boolean):Unit={
    boost=newBoost
  }

  override def doAction(action: IAction, target: Target): Unit = {
    if (this.getHp <= 0) {
      throw new HpException(this)
    }
    val charAction: IAction = findActionById(action.id)
    charAction.executeByBlackMage(this, target)
  }

  override def getActions: List[IAction] = actions
  
}
