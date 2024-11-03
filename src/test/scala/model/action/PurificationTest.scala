package model.action

import model.actions.IAction
import model.actions.magic.Purification
import model.character.npc.{Enemy, INpc}
import model.character.playable.magic.{IMagicChar, WhiteMage}
import model.items.weapon.magic.{IMagicWeapon, Staff}
import munit.FunSuite

import scala.collection.mutable

class PurificationTest extends FunSuite {

  var garnet: IMagicChar=_
  var xemnas: INpc=_

  var staffGarnet: IMagicWeapon=_

  var purificar: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    staffGarnet = new Staff("staffGarnet", "staffGarnet", 10, 20, 30, garnet)

    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet),mutable.Set())
    xemnas= new Enemy("enemy", "xemnas", 300, 50, 10, 30)
    staffGarnet.setOwner(garnet)

    purificar=new Purification("purificar")


  }

  test("mago blanco purifica a enemigo"){
    garnet.doAction(purificar,xemnas) //al purificar a xemnas le quita 60 de hp
    assertEquals(xemnas.getHp,240)
    assertEquals(garnet.getMp,475) //se usan 25 mp
    garnet.doAction(purificar, xemnas) //240*0.15 + 15 = 51 de daño
    assertEquals(xemnas.getHp, 240-51)
  }

}
