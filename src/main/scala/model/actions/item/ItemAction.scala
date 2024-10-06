package model.actions.item

import model.actions.AbstractAction
import model.items.IItems
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

import scala.collection.mutable

/**
 * Represents an Item Action
 * @param name the name of the action
 * @param actionId the id of the action
 */
abstract class ItemAction(name: String, actionId: String) extends AbstractAction(name, actionId) with IItemAction {
  
}
