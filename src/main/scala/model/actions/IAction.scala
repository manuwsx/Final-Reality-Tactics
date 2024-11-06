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

  /**
   * Handles specific actions between an Enemy and a Target
   * @param source the source of the action
   * @param target the target of the action
   */
  def executeByEnemy(source: Enemy, target: Target): Unit

  /**
   * Handles specific actions between an Archer and a Target
   * @param source the source of the action
   * @param target the target of the action
   */
  def executeByArcher(source: Archer, target: Target): Unit

  /**
   * Handles specific actions between a Knight and a Target
   * @param source the source of the action
   * @param target the target of the action
   */
  def executeByKnight(source: Knight, target: Target): Unit

  /**
   * Handles specific actions between a Thief and a Target
   * @param source the source of the action
   * @param target the target of the action
   */
  def executeByThief(source: Thief, target: Target): Unit

  /**
   * Handles specific actions between a Black Mage and a Target
   * @param source the source of the action
   * @param target the target of the action
   */
  def executeByBlackMage(source: BlackMage, target: Target): Unit

  /**
   * Handles specific actions between a White Mage and a Target
   * @param source the source of the action
   * @param target the target of the action
   */
  def executeByWhiteMage(source: WhiteMage, target: Target): Unit
  
}
