package model.exceptions

import model.character.playable.magic.IMagicChar

class ManaException(unit: IMagicChar) extends Exception(s"${unit.getName} doesn't have enough mp to cast the spell"){

}
