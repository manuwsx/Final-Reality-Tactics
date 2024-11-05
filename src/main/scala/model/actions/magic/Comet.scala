package model.actions.magic

import api.Target
import model.actions.magic.MagicAction
import model.character.playable.magic.BlackMage
import model.exceptions.SpellException

/**
 * Represents a Comet Action
 *
 * @param name the name of the action
 */
class Comet(name: String) extends MagicAction(name) {
  /** the id of the action */
  override protected val actionId="3"

  override def executeByBlackMage(source: BlackMage, target: Target): Unit = {
    if (!source.magicWeaponEquipped){ //si no tiene un arma magica equipada, source no puede tirar comet
      throw new SpellException(source)
    }
    target.cometExecuteByBlackMage(source: BlackMage)
  }

}
