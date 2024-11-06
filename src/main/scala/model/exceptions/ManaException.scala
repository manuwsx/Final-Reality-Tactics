package model.exceptions

import model.character.playable.magic.IMagicChar

/**
 * Represents an exception that is thrown when a Mage tries to use a spell but doesn't have enough mp
 * @param unit the mage that casts a spell
 */
class ManaException(unit: IMagicChar) extends Exception(s"${unit.getName} doesn't have enough mp to cast the spell"){

}
