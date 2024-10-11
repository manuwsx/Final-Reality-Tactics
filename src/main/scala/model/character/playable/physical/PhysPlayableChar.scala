package model.character.playable.physical

import model.character.playable.AbstractPlayableChar
import model.items.IItems
import model.items.weapon.IWeapon
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represents a Physical Playable Character
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 * @param weaponSlot The weapon the character has equipped as an Option
 * @param inventory The inventory of the character
 */
abstract class PhysPlayableChar(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: Option[IWeapon], inventory: mutable.Set[IItems]) extends AbstractPlayableChar(charId, name, hp, defense, weight, weaponSlot, inventory) with IPhysChar {
  
  override def toJson: JsObject = {
    if (this.getWeaponSlot.isDefined) {
      JsObj(
        "id" -> charId,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> name),
          JsObj("name" -> "hp", "value" -> hp.toString),
          JsObj("name" -> "atk", "value" -> weaponSlot.get.getAtk.toString),
          JsObj("name" -> "def", "value" -> defense.toString),
        ),
        "img" -> (name + ".gif")
      )
    }else{
      JsObj(
        "id" -> charId,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> name),
          JsObj("name" -> "hp", "value" -> hp.toString),
          JsObj("name" -> "atk", "value" -> "0"),
          JsObj("name" -> "def", "value" -> defense.toString),
        ),
        "img" -> (name + ".gif")
      )
    }
  }
  
}
