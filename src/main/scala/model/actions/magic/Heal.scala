package model.actions.magic

import api.Target
import model.actions.magic.MagicAction
import model.character.playable.magic.WhiteMage
import model.exceptions.SpellException

/**
 * Represents a Heal action
 *
 * @param name the name of the action
 */
class Heal(name: String) extends MagicAction(name) {

  /** the id of the action */
  override protected val actionId="7"

  override def executeByWhiteMage(source: WhiteMage, target: Target): Unit = {
    if (!source.magicWeaponEquipped) { //si no tiene un arma magica equipada, source no puede tirar heal
      throw new SpellException(source)
    }
    target.healExecuteByWhiteMage(source)
  }
  
  
}
