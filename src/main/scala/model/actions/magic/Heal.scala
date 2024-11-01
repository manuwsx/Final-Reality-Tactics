package model.actions.magic

import model.actions.magic.MagicAction

/**
 * Represents a Heal action
 *
 * @param name the name of the action
 */
class Heal(name: String) extends MagicAction(name) {

  /** the id of the action */
  override protected val actionId="7"

}
