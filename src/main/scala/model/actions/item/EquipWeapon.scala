package model.actions.item

import api.Target
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.items.weapon.IWeapon
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represent the Equip Weapon Action
 * @param name the name of the action
 * @param weapons A set with the available weapons to equip
 */
class EquipWeapon(name: String, private val weapons: mutable.Set[IWeapon]) extends ItemAction(name) {
  
  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "category→EquipWeapon",
    "targets" -> JsArr(weapons.map(_.toJson))
  )

  /**
   *
   * @return A set with the available weapons to equip
   */
  def getWeapons: mutable.Set[IWeapon]= weapons

  /** the id of the action */
  override protected val actionId="4"

  override def executeByArcher(source: Archer, target: Target): Unit = {
    target.equipExecuteByArcher(source)
  }

  override def executeByThief(source: Thief, target: Target): Unit = {
    target.equipExecuteByThief(source)
  }

  override def executeByKnight(source: Knight, target: Target): Unit = {
    target.equipExecuteByKnight(source)
  }

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {
    target.equipExecuteByBlackMage(source)
  }

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {
    target.equipExecuteByWhiteMage(source)
  }
  
}
