package model.actions.magic

import model.actions.magic.MagicAction

/**
 * Represents a Thunder action
 *
 * @param name the name of the action
 */
class Thunder(name: String) extends MagicAction(name) {
  /** the id of the action */
  override protected val actionId="6"

}
