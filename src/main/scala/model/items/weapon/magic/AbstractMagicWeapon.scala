package model.items.weapon.magic

import model.character.playable.IPlayableCharacter
import model.items.weapon.AbstractWeapon
import spray.json.JsObject
import util.SprayJson.{JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Abstract Magical Weapon
 * @param weaponId the id of the weapon
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param magicAtk the magic atk of the weapon
 * @param owner the owner of the weapon
 */
abstract class AbstractMagicWeapon(weaponId: String, name: String, atk: Int, weight: Int, protected val magicAtk: Int, owner: IPlayableCharacter) extends AbstractWeapon(weaponId, name, atk, weight, owner) with IMagicWeapon {

  /**
   * 
   * @return the magic atk of the weapon
   */
  override def getMagicAtk: Int= magicAtk

  override def isMagicWeapon: Boolean = true

}
