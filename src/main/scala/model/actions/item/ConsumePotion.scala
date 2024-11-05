package model.actions.item

import api.Target
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.SourceException
import model.items.potion.IPotion
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represent the Consume Potion action
 * @param name the name of the action
 * @param potions A set with the available potions to drink
 */
class ConsumePotion(name: String, private val potions: mutable.Set[IPotion]) extends ItemAction(name){

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "category→DrinkPotion",
    "targets" -> JsArr(potions.map(_.toJson))
  )

  /**
   * 
   * @return A set with the available potions to drink
   */
  def getPotions: mutable.Set[IPotion]= potions

  /** the id of the action */
  override protected val actionId="5"

  override def executeByArcher(source: Archer, target: Target): Unit = {
    target.consumePotionExecuteByArcher(source,this)
  }

  override def executeByThief(source: Thief, target: Target): Unit = {
    target.consumePotionExecuteByThief(source,this)
  }

  override def executeByKnight(source: Knight, target: Target): Unit = {
    target.consumePotionExecuteByKnight(source,this)
  }

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {
    target.consumePotionExecuteByBlackMage(source,this)
  }

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {
    target.consumePotionExecuteByWhiteMage(source,this)
  }

  

}
