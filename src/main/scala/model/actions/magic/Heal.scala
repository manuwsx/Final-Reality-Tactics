package model.actions.magic

import api.Target
import model.actions.magic.MagicAction
import model.character.playable.magic.WhiteMage

/**
 * Represents a Heal action
 *
 * @param name the name of the action
 */
class Heal(name: String) extends MagicAction(name) {

  /** the id of the action */
  override protected val actionId="7"

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {
    target.healExecuteByWhiteMage(source)
  }
  
  
}
