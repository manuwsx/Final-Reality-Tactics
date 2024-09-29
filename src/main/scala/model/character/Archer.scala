package model.character

import model.utilizables.IUsables

class Archer(charId: String, image: String, name: String, hp: Int, defense: Int, weight: Int, weaponSlot: IUsables, inventory:Set[IUsables]) extends PhysPlayableChar (charId, image, name, hp, defense, weight, weaponSlot, inventory){

  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Archer]) {
      val objArcher= obj.asInstanceOf[Archer]
      objArcher.charId == charId

    }else {
      false
    }


  }

}
