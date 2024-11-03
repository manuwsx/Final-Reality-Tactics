package model.actions

import api.Target
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}

/**
 * Represents an Abstract Action
 *
 * @param name the name of the action
 * @param actionId the id of the action
 */
abstract class AbstractAction(private val name: String) extends IAction {

  protected val actionId: String
  
  override def id: String = actionId
  
  
  override def getName: String= name

  
  //al final esto deberia borrarse, solo lo tengo para poder correr los tests hay que cambiarlo por exceptions
  override def executeByEnemy(source: Enemy, target: Target): Unit ={}

  override def executeByArcher(source: Archer, target: Target): Unit = {}

  override def executeByKnight(source: Knight, target: Target): Unit = {}

  override def executeByThief(source: Thief, target: Target): Unit = {}

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {}

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {}
  
}
