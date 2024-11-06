package model.character.playable.magic

import api.Target
import model.actions.IAction
import model.actions.item.{ConsumePotion, EquipWeapon}
import model.actions.magic.{Heal, Purification}
import model.actions.normal.{Attack, Move}
import model.character.playable.magic.MagicPlayableChar
import model.exceptions.HpException
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon

import scala.collection.mutable

/**
 * Represent a White Mage
 *
 * @param charId the id of the White Mage
 * @param name the name of the White Mage
 * @param hp the hp of the White Mage
 * @param defense the defense of the White Mage
 * @param weight the weight of the White Mage
 * @param mp the mp of the White Mage
 * @param weaponSlot The weapon the White Mage has equipped
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has
 */
class WhiteMage(charId: String, name: String, hp: Int, defense: Int, weight: Int, mp: Int, weaponSlot:Option[IWeapon], weaponInventory: mutable.Set[IWeapon], potionInventory: mutable.Set[IPotion]) extends MagicPlayableChar (charId, name, hp, defense, weight, mp, weaponSlot,weaponInventory, potionInventory){
  //un mago blanco puede atacar, moverse, equipar un arma, tomar una pocion, curar y purificar
  var actions: List[IAction] = List(new Attack("atacar"), new Move("moverse"), new Heal("cura"), new Purification("purificar"), new EquipWeapon("Equipar Arma",weaponInventory), new ConsumePotion("tomar pocion",potionInventory))

  /** Indicates if the next spell deals boosted damage; true if it does, false if not */
  private var boost: Boolean = false

  /**
   *
   * @return boost value of the next spell; true if the next spell is boosted, false if not
   */
  def getBoost: Boolean = boost

  /**
   * Sets the boost of the next spell to newBoost
   * @param newBoost the new value to set
   */
  def setBoost(newBoost: Boolean): Unit = {
    boost = newBoost
  }

  override def doAction(action: IAction, target: Target): Unit = {
    if (this.getHp <= 0) {
      throw new HpException(this)
    }
    val charAction: IAction = findActionById(action.id)
    charAction.executeByWhiteMage(this, target)
  }

  override def getActions: List[IAction] = actions
}
