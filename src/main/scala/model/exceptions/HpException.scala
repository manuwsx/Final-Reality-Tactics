package model.exceptions

import model.character.ICharacter

class HpException(unit: ICharacter) extends Exception(s"${unit.getName} can't do actions because it has negative Hp or 0 Hp"){

}
