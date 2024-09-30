package model.usables

import model.character.IPlayableCharacter
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class MagicWeapon(weaponId: String, name: String, atk: Int, weight: Int, val magicAtk: Int, owner: IPlayableCharacter) extends Weapon(weaponId, name, atk, weight, owner) {

  def getMagicAtk: Int= magicAtk

}
