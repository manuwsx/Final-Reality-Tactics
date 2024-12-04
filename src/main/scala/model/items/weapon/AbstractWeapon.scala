package model.items.weapon

import model.actions.item.ConsumePotion
import model.character.npc.Enemy
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.{EquipWeaponException, TargetException}
import model.items.AbstractItem
import model.items.weapon.IWeapon
import model.items.weapon.magic.{Staff, Wand}
import model.items.weapon.physical.{Bow, Dagger, Sword}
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
abstract class AbstractWeapon(private val weaponId: String, private val name: String, private val atk: Int, private val weight: Int, private var owner:IPlayableCharacter) extends AbstractItem with IWeapon {
    
  override def getName: String = name

  override def getAtk: Int = atk

  override def getWeight: Int = weight

  override def getOwner: IPlayableCharacter = owner

  override def setOwner(character: IPlayableCharacter): Unit = {
    owner = character
  }

  override def id: String = weaponId

  override def toJson: JsObject = {
    JsObj(
      "id" -> weaponId,
      "name" -> name
    )
  }

  //excepcion general cuando un personaje trata de equiparse un arma que no puede
  override def equipExecuteByArcher(source: Archer): Unit = throw new EquipWeaponException(source,this)
  override def equipExecuteByKnight(source: Knight): Unit = throw new EquipWeaponException(source,this)
  override def equipExecuteByThief(source: Thief): Unit = throw new EquipWeaponException(source,this)
  override def equipExecuteByBlackMage(source: BlackMage): Unit = throw new EquipWeaponException(source,this)
  override def equipExecuteByWhiteMage(source: WhiteMage): Unit =throw new EquipWeaponException(source,this)

  //excepciones al intentar consumir un arma check
  override def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit = throw new TargetException
  override def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit = throw new TargetException
  override def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit = throw new TargetException
  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = throw new TargetException
  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = throw new TargetException

  override def isMagicWeapon: Boolean = this match {
    case b:Bow => return false
    case s:Sword => return false
    case d:Dagger => return false
    case st: Staff => return true
    case w: Wand => return true
  }
}
