package model.actions.magic

import model.actions.magic.MagicAction

/**
 * Represents a Purification Action
 *
 * @param name the name of the action
 */
class Purification(name: String) extends MagicAction(name) {
  /** the id of the action */
  override protected val actionId="8"

}
