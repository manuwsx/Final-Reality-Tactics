package model.actions.normal

import api.{Source, Target}
import model.actions.normal.NormalAction
import model.character.ICharacter
import model.character.npc.Enemy
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.AttackException

import scala.sys.process.ProcessBuilder

/**
 * Represents an Attack action
 *
 * @param name the name of the action
 */
class Attack(name: String) extends NormalAction(name){

  /** The id of the action*/
  override protected val actionId="1"

  override def executeByEnemy(source: Enemy, target: Target): Unit={
    target.attackExecuteByEnemy(source)
  }

  override def executeByArcher(source: Archer, target: Target): Unit = {
    if (!source.weaponEquipped){
      throw new AttackException(source)
    }
    target.attackExecuteByArcher(source)
  }

  override def executeByKnight(source: Knight, target: Target): Unit = {
    if (!source.weaponEquipped) {
      throw new AttackException(source)
    }
    target.attackExecuteByKnight(source)
  }

  override def executeByThief(source: Thief, target: Target): Unit = {
    if (!source.weaponEquipped) {
      throw new AttackException(source)
    }
    target.attackExecuteByThief(source)
  }

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {
    if (!source.weaponEquipped) {
      throw new AttackException(source)
    }
    target.attackExecuteByBlackMage(source)
  }

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {
    if (!source.weaponEquipped) {
      throw new AttackException(source)
    }
    target.attackExecuteByWhiteMage(source)
  }
}
