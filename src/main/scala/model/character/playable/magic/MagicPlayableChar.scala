package model.character.playable.magic

import model.character.playable.AbstractPlayableChar
import model.items.IItems
import model.items.potion.IPotion
import model.items.weapon.IWeapon
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represents a Magical Playable Character
 *
 * @param charId the id of the character
 * @param name the name of the character
 * @param hp the hp of the character
 * @param defense the defense of the character
 * @param weight the weight of the character
 * @param mp the mp of the character
 * @param weaponSlot The weapon the character has equipped
 * @param weaponInventory The weapons a character has
 * @param potionInventory The potions a character has
 */
abstract class MagicPlayableChar(charId: String, name: String, hp: Int, defense: Int, weight: Int,protected var mp: Int, weaponSlot: Option[IWeapon], weaponInventory: mutable.Set[IWeapon], potionInventory: mutable.Set[IPotion]) extends AbstractPlayableChar(charId, name, hp, defense, weight, weaponSlot, weaponInventory, potionInventory) with IMagicChar{

  /** The max Mp of a character*/
  private val maxMp:Int=mp
  
  override def getMaxMp:Int=maxMp
  
  override def getMp: Int= mp
  
  override def setMp(newMp: Int): Unit={
    if (newMp>=0){
      mp=newMp
    }else{
      mp=0
    }
    
  }

  override def toJson: JsObject = {
    if (this.getWeaponSlot.isDefined) {
      JsObj(
        "id" -> charId,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> name),
          JsObj("name" -> "hp", "value" -> getHp.toString.concat("/").concat(getMaxHp.toString)),
          JsObj("name" -> "atk", "value" -> getWeaponSlot.get.getAtk.toString),
          JsObj("name" -> "def", "value" -> getDefense.toString),
          JsObj("name" -> "mp", "value" -> getMp.toString.concat("/").concat(getMaxMp.toString))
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
          JsObj("name" -> "mp", "value" -> getMp.toString.concat("/").concat(getMaxMp.toString))
        ),
        "img" -> (name + ".gif")
      )
    }
  }

  override def magicWeaponEquipped: Boolean = //es un double dispatch entre personaje magico y su arma
    if (getWeaponSlot.isDefined) { //si es un some(weapon) le preguntamos al arma si es magica o no
      getWeaponSlot.get.isMagicWeapon
    } else {
      false //si no hay arma equipada, entonces falso
    }

}
