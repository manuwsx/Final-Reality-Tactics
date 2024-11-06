package model.exceptions

/**
 * Represents an exception that is thrown when a character tries to drink an incompatible potion (for example a physical character drinking a mana potion)
 */
class PotionException extends Exception("this character can't drink this type of potion"){
}
