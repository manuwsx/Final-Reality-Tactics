package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.actions.magic.Purification
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{IMagicChar, WhiteMage}
import model.character.playable.physical.Thief
import model.exceptions.{AliveException, ManaException, PurificationException, SpellException, TargetException}
import model.items.weapon.magic.{IMagicWeapon, Staff}
import model.items.weapon.physical.{Bow, IPhysicalWeapon}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class PurificationTest extends FunSuite {

  var garnet: IMagicChar=_
  var xemnas: INpc=_
  var zidane: IPlayableCharacter=_

  var staffGarnet: IMagicWeapon=_
  var bowGarnet: IPhysicalWeapon=_

  var purificar: IAction=_
  var equipar: IAction=_

  var panel: IPanel=_

  override def beforeEach(context: BeforeEach): Unit = {
    staffGarnet = new Staff("staffGarnet", "staffGarnet", 10, 20, 30, garnet)
    bowGarnet= new Bow("bowGarnet", "bowGarnet", 100, 20, garnet)

    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet, bowGarnet),mutable.Set())
    xemnas= new Enemy("enemy", "xemnas", 300, 50, 10, 30)
    staffGarnet.setOwner(garnet)
    zidane= new Thief("thief", "zidane",500,40,30,None,mutable.Set(),mutable.Set())
    purificar=new Purification("purificar")
    equipar= new EquipWeapon("equipar", mutable.Set())

    panel= new Panel("panel",1,1)
  }

  test("mago blanco purifica a enemigo"){
    garnet.doAction(purificar,xemnas) //al purificar a xemnas le quita 60 de hp
    assertEquals(xemnas.getHp,240)
    assertEquals(garnet.getMp,475) //se usan 25 mp
    garnet.doAction(purificar, xemnas) //240*0.15 + 15 = 51 de daño
    assertEquals(xemnas.getHp, 240-51)
  }

  test("no se puede purificar un panel"){
    intercept[TargetException](garnet.doAction(purificar, panel))
  }

  test("no se puede purificar a un item") {
    intercept[TargetException](garnet.doAction(purificar, staffGarnet))
  }
  
  test("no se puede usar purificacion en personajes jugables"){
    intercept[PurificationException](garnet.doAction(purificar,  zidane))
  }

  test("no se puede tirar purificacion si no se tienen 25 mp") {
    garnet.setMp(24)
    intercept[ManaException](garnet.doAction(purificar, xemnas))
  }

  test("no se puede tirar purificacion a un enemigo muerto"){
    xemnas.setHp(0)
    intercept[AliveException](garnet.doAction(purificar,xemnas))
  }

  test("no se puede usar purificacion si no se tiene un arma magica equipada"){
    garnet.doAction(equipar, bowGarnet)
    intercept[SpellException](garnet.doAction(purificar,xemnas))
  }

}
