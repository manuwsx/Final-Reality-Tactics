package model.actions.magic

import api.Target
import model.actions.magic.MagicAction
import model.character.playable.magic.BlackMage

/**
 * Represents a Thunder action
 *
 * @param name the name of the action
 */
class Thunder(name: String) extends MagicAction(name) {
  /** the id of the action */
  override protected val actionId="6"

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {
    target.thunderExecuteByBlackMage(source)
  }

}
