package model.actions.magic

import api.Target
import model.actions.AbstractAction
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.SourceException
import model.items.IItems
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

/**
 * Represents an abstract Magic Action
 * @param name the name of the action
 */
abstract class MagicAction(name: String) extends AbstractAction(name) with IMagicAction {
  

  override def toJson: JsObject = JsObj(
    "id" -> actionId,
    "action" -> "magic→".concat(name)
  )

  override def executeByEnemy(source: Enemy, target: Target): Unit = throw new SourceException
  override def executeByThief(source: Thief, target: Target): Unit = throw new SourceException
  override def executeByArcher(source: Archer, target: Target): Unit = throw new SourceException
  override def executeByKnight(source: Knight, target: Target): Unit = throw new SourceException
  override def executeByBlackMage(source: BlackMage, target: Target): Unit = throw new SourceException
  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = throw new SourceException

}
