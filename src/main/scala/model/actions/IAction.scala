package model.actions

import api.{GameObject, Source, Target}
import model.character.ICharacter
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}

/**
 * Interface for an Action
 */
trait IAction extends GameObject{

  /**
   * 
   * @return the name of the action
   */
  def getName: String
  
  def executeByEnemy(source: Enemy, target: Target): Unit

  def executeByArcher(source: Archer, target: Target): Unit

  def executeByKnight(source: Knight, target: Target): Unit

  def executeByThief(source: Thief, target: Target): Unit

  def executeByBlackMage(source: BlackMage, target: Target): Unit

  def executeByWhiteMage(source: WhiteMage, target: Target): Unit
  
}
