package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.character.playable.physical.{IPhysChar, Thief}
import model.items.weapon.physical.{Dagger, IPhysicalWeapon, Sword}
import munit.FunSuite

import scala.collection.mutable

class EquipWeaponTest extends FunSuite {

  var ultimaWeapon: IPhysicalWeapon = _
  var orichalcon: IPhysicalWeapon = _

  var zidane: IPhysChar=_

  var equiparArma: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, zidane)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)

    zidane= new Thief("thief", "zidane", 200, 30, 50, None, mutable.Set(orichalcon, ultimaWeapon), mutable.Set())

    equiparArma= new EquipWeapon("equipar", mutable.Set())
  }

  test("un ladron se puede equipar espada y daga"){
    zidane.doAction(equiparArma, orichalcon)
    assertEquals(zidane.getWeaponSlot.get, orichalcon)
    zidane.doAction(equiparArma,ultimaWeapon)
    assertEquals(zidane.getWeaponSlot.get, ultimaWeapon)
    assertNotEquals(zidane.getWeaponSlot.get, orichalcon)
  }


}
