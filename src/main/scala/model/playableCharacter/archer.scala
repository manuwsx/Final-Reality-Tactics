package model.playableCharacter

import model.utilizables.IUtilizables

class archer (charId: String, image: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: IUtilizables, inventory:Set[IUtilizables]) extends physPlayableChar (charId, image, name, hp, defense, weight, weaponSlot, inventory){

  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[archer]) {
      val objArcher= obj.asInstanceOf[archer]
      objArcher.charId == charId

    }else {
      false
    }


  }

}
