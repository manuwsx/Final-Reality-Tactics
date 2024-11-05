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
  
}
