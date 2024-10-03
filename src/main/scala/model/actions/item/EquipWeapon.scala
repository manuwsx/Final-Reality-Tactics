package model.actions.item

import model.items.weapon.IWeapon
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represent the Equip Weapon Action
 * @param name the name of the action
 * @param actionId the id of the action
 * @param weapons A set with the available weapons to equip
 */
class EquipWeapon(name: String, actionId: String, private val weapons: mutable.Set[IWeapon]) extends ItemAction(name, actionId) {
  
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
  
}
