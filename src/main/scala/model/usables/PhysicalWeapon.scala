package model.usables

import model.character.IPlayableCharacter
import spray.json.JsObject
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

abstract class PhysicalWeapon(weaponId: String, name: String, atk: Int, weight: Int, owner:IPlayableCharacter) extends Weapon(weaponId, name, atk, weight, owner) {
}
