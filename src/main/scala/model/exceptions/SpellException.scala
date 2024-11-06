package model.exceptions

import model.character.playable.magic.IMagicChar

/**
 * Represents an exception that is thrown when a mage tries to use a spell but doesn't have a magical weapon equipped
 * @param unit the mage that uses a spell
 */
class SpellException(unit: IMagicChar) extends Exception(s"${unit.getName} can't use spells because it doesn't have a magical weapon equipped"){

}
