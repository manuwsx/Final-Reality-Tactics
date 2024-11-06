package model.exceptions

import api.Target

/**
 * Represents an exception that is thrown when the target is incompatible with the action (for example equipping a black mage as a weapon)
 */
class TargetException extends Exception("can't use that action on this target"){

}
