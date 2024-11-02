package model.items.potion

import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.items.potion.IPotion
import spray.json.JsObject
import util.SprayJson.{JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Abstract potion
 * @param name the name of the potion
 * @param potId the id of the potion
 */
abstract class AbstractPotion(private val name: String, private val potId: String) extends IPotion {

  override def getName: String = name

  override def id: String = potId

  override def toJson: JsObject =  {
    JsObj(
      "id" -> potId,
      "name" -> name
    )
  }

  override def attackExecuteByEnemy(source: Enemy): Unit = {}

  override def attackExecuteByBlackMage(source: BlackMage): Unit = {}

  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = {}

  override def attackExecuteByArcher(source: Archer): Unit = {}

  override def attackExecuteByKnight(source: Knight): Unit = {}

  override def attackExecuteByThief(source: Thief): Unit = {}
}
