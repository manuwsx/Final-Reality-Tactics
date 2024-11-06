package model.exceptions

import model.character.ICharacter

/**
 * Represents an exception that is thrown when a white mage tries to use heal on an enemy
 * @param unit the enemy to heal
 */
class HealException(unit: ICharacter) extends Exception(s" Can't use heal on enemy ${unit.getName}"){

}
