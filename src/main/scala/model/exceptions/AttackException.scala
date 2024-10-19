package model.exceptions

import model.character.playable.IPlayableCharacter

class AttackException(unit:IPlayableCharacter) extends Exception(s"${unit.getName} can't attack because it doesn't have a weapon equipped"){

}
