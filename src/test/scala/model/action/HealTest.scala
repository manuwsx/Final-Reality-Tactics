package model.action

import model.actions.IAction
import model.actions.magic.Heal
import model.actions.normal.Attack
import model.character.npc.{Enemy, INpc}
import model.character.playable.magic.{IMagicChar, WhiteMage}
import model.character.playable.physical.{IPhysChar, Thief}
import model.items.weapon.magic.{IMagicWeapon, Staff}
import munit.FunSuite

import scala.collection.mutable

class HealTest extends FunSuite {

  var zidane: IPhysChar=_
  var garnet: IMagicChar=_
  var xemnas: INpc=_

  var staffGarnet: IMagicWeapon=_

  var attack: IAction=_
  var heal: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    staffGarnet=new Staff("staff", "staffEpico", 10, 20, 40, garnet)

    zidane= new Thief("thief", "zidane", 200, 30, 30, None, mutable.Set(),mutable.Set())
    xemnas= new Enemy("enemy", "xemnas", 300, 130, 50 ,30)
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet), mutable.Set())
    staffGarnet.setOwner(garnet)

    attack= new Attack("atacar")
    heal= new Heal("curar")


  }

  test("mago blanco cura a un personaje"){
    xemnas.doAction(attack, zidane) //xemnas ataca a zidane y zidane ahora tiene 100 de hp
    garnet.doAction(heal, zidane) //garnet lo cura en 50 de hp
    assertEquals(zidane.getHp, 150) //zidane ahora tiene 150 de hp
    assertEquals(garnet.getMp, 485) //garnet gasta 15 de mp
    garnet.doAction(heal, zidane) //ahora zidane tiene 200 de hp (su maxHP)
    garnet.doAction(heal, zidane) //al tratar de curar sobre 200 de hp se debe quedar en 200
    assertEquals(zidane.getHp, 200)
  }

}
