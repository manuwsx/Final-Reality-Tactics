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


  //no se si esto esta bien pero el enemigo solo puede moverse y atacar
  private override val actions: List[IAction] = List(new Move("moverse","2"), new Attack("atacar", "attackId")) //no se como hacer que las acciones que esten aqui sean solamente atacar y moverse
                                                                                                                //la otra forma seria que le pase las acciones en el constructor pero en ese caso nada me impide pasarle una accion magica al enemigo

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
  

  override def findActionById(id: String): IAction = {
    for(action <- actions){
      if (action.id==id){
        return action
      }
    } //habria que hacer una excepcion en el caso de que no se encontrara la accion por id (ie el personaje no puede tener esa accion)
  }

  override def doAction(action: String, target: Target): Unit =
    val action: IAction=findActionById(action)
    action.action(this, target)
}
