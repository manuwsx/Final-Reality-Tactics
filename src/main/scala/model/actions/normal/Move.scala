package model.actions.normal

import api.Target
import model.actions.normal.NormalAction
import model.character.ICharacter
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.panel.IPanel

/**
 * Represents a Move action
 *
 * @param name the name of the action
 */
class Move(name:String) extends NormalAction(name) {

  /** The id of the action*/
  override protected val actionId="2"

  override def executeByEnemy(source: Enemy, target: Target): Unit = {
    target.moveExecuteByEnemy(source)
  }

  override def executeByArcher(source: Archer, target: Target): Unit = {
    target.moveExecuteByArcher(source)
  }

  override def executeByKnight(source: Knight, target: Target): Unit = {
    target.moveExecuteByKnight(source)
  }

  override def executeByThief(source: Thief, target: Target): Unit = {
    target.moveExecuteByThief(source)
  }

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {
    target.moveExecuteByBlackMage(source)
  }

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {
    target.moveExecuteByWhiteMage(source)
  }


}
