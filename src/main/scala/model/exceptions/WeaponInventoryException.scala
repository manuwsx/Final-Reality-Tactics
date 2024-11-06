package model.exceptions

/**
 *  Represents an exception that is thrown when a character tries to equip a weapon that is not on their inventory
 */
class WeaponInventoryException extends Exception("this character doesn't have that weapon on their inventory"){

}
