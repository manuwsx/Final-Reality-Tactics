package model.items.weapon

import model.character.playable.IPlayableCharacter
import model.items.weapon.IWeapon
import spray.json.JsObject
import util.SprayJson.{JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Abstract Weapon
 * @param weaponId the id of the weapon 
 * @param name the name of the weapon
 * @param atk the atk of the weapon
 * @param weight the weight of the weapon
 * @param owner the owner of the weapon
 */
abstract class AbstractWeapon(private val weaponId: String, private val name: String, private val atk: Int, private val weight: Int, private var owner:IPlayableCharacter) extends IWeapon {
    
  override def getName: String = name

  override def getAtk: Int = atk

  override def getWeight: Int = weight

  def getOwner: IPlayableCharacter = owner

  def setOwner(character: IPlayableCharacter): Unit = {
    owner = character
  }

  override def id: String = weaponId

  override def toJson: JsObject = {
    JsObj(
      "id" -> weaponId,
      "name" -> name
    )
  }

}
