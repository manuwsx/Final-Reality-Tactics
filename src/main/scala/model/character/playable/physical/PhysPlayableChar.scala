package model.character.playable.physical

import model.actions.IAction
import model.actions.item.{ConsumePotion, EquipWeapon}
import model.actions.normal.{Attack, Move}
import model.character.playable.AbstractPlayableChar
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represents a Physical Playable Character
 *
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 * @param weaponSlot The weapon the character has equipped as an Option
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has
 */
abstract class PhysPlayableChar(charId: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: Option[IWeapon], weaponInventory: mutable.Set[IWeapon], potionInventory: mutable.Set[IPotion] ) extends AbstractPlayableChar(charId, name, hp, defense, weight, weaponSlot, weaponInventory, potionInventory) with IPhysChar {
  
  //los personajes fisicos pueden moverse, atacar, equipar armas y consumir pociones
  var actions: List[IAction]= List(new Attack("atacar"), new Move("moverse"), new EquipWeapon("Equipar Arma", weaponInventory), new ConsumePotion("Tomar Pocion", potionInventory))
  
  
  override def toJson: JsObject = {
    if (this.getWeaponSlot.isDefined) {
      JsObj(
        "id" -> charId,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> name),
          JsObj("name" -> "hp", "value" -> getHp.toString.concat("/").concat(getMaxHp.toString)),
          JsObj("name" -> "atk", "value" -> getWeaponSlot.get.getAtk.toString),
          JsObj("name" -> "def", "value" -> getDefense.toString),
        ),
        "img" -> (name + ".gif")
      )
    }else{
      JsObj(
        "id" -> charId,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> name),
          JsObj("name" -> "hp", "value" -> getHp.toString.concat("/").concat(getMaxHp.toString)),
          JsObj("name" -> "atk", "value" -> "0"),
          JsObj("name" -> "def", "value" -> getDefense.toString),
        ),
        "img" -> (name + ".gif")
      )
    }
  }
  
}
