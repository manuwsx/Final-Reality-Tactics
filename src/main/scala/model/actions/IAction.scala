package model.actions

import api.GameObject

import scala.sys.process.ProcessBuilder.Source

/**
 * Interface for an Action
 */
trait IAction extends GameObject{

  /**
   * 
   * @return the name of the action
   */
  def getName: String
  
  def action(source: Source, target: Target): Unit
}
