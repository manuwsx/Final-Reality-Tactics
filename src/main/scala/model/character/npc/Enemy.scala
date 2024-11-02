package model.character.npc

import api.Target
import model.actions.IAction
import model.actions.normal.{Attack, Move}
import model.character.AbstractCharacter
import model.character.npc.INpc
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj, given_Conversion_String_JsVal}

/**
 * Represents an Enemy
 * @param charId the id of the enemy
 * @param name the name of the enemy
 * @param hp the hp of the enemy
 * @param atk the atk of the enemy
 * @param defense the defense of the enemy
 * @param weight the weight of the enemy
 */
class Enemy(charId: String, name: String, hp: Int,private val atk: Int, defense: Int, weight: Int) extends AbstractCharacter(charId, name, hp, defense, weight) with INpc{


  //enemigo solo puede moverse y atacar
  var actions: List[IAction] = List(new Move("moverse"), new Attack("atacar"))


  override def getAtk: Int= atk

  override def toJson: JsObject = {
    JsObj(
      "id" -> charId,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("name" -> "hp", "value" -> hp.toString),
        JsObj("name" -> "atk", "value" -> atk.toString),
        JsObj("name" -> "def", "value" -> defense.toString),
        JsObj("name" -> "weight", "value" -> weight.toString)
      ),
      "img" -> (name+".gif")
    )
  }

  override def getTotalWeight: Double = weight

  override def doAction(action: IAction, target: Target): Unit = {
    val charAction: IAction = findActionById(action.id)
    charAction.executeByEnemy(this,target)
  }

}
