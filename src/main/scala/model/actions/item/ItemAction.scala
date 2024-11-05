package model.actions.item

import api.Target
import model.actions.AbstractAction
import model.character.npc.Enemy
import model.exceptions.SourceException
import model.items.IItems
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represents an Item Action
 * @param name the name of the action
 */
abstract class ItemAction(name: String) extends AbstractAction(name) with IItemAction {

  override def executeByEnemy(source: Enemy, target: Target): Unit = throw new SourceException
  
}
