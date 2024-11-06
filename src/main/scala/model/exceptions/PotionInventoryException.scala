package model.exceptions

/**
 * Represents an exception that is thrown when a character tries drinking a potion that is not in their inventory
 */
class PotionInventoryException extends Exception("this character doesn't have that potion on its inventory"){

}
