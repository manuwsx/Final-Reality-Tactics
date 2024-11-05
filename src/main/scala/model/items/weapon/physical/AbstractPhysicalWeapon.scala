package model.items.weapon.physical

import model.character.playable.IPlayableCharacter
import model.items.weapon.AbstractWeapon
import spray.json.JsObject
import util.SprayJson.{JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Abstract Physical Weapon
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param owner the owner of the weapon
 */
abstract class AbstractPhysicalWeapon(weaponId: String, name: String, atk: Int, weight: Int, owner:IPlayableCharacter) extends AbstractWeapon(weaponId, name, atk, weight, owner) with IPhysicalWeapon {

  override def getMagicAtk: Int = 0

  override def isMagicWeapon: Boolean = false
}
