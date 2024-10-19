package model.exceptions

import model.character.ICharacter

class HealException(unit: ICharacter) extends Exception(s" Can't use heal on enemy ${unit.getName}"){

}
