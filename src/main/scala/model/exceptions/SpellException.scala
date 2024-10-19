package model.exceptions

import model.character.playable.magic.IMagicChar

class SpellException(unit: IMagicChar) extends Exception(s"${unit.getName} can't use spells because it doesn't have a magical weapon equipped"){

}
