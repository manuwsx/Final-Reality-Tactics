package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.actions.magic.Heal
import model.actions.normal.Attack
import model.character.npc.{Enemy, INpc}
import model.character.playable.magic.{IMagicChar, WhiteMage}
import model.character.playable.physical.{IPhysChar, Thief}
import model.exceptions.{ActionException, HealException, ManaException, SpellException, TargetException}
import model.items.weapon.magic.{IMagicWeapon, Staff}
import model.items.weapon.physical.{Bow, IPhysicalWeapon}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class HealTest extends FunSuite {

  var zidane: IPhysChar = _
  var garnet: IMagicChar = _
  var xemnas: INpc = _

  var staffGarnet: IMagicWeapon = _
  var bowGarnet: IPhysicalWeapon = _

  var attack: IAction = _
  var heal: IAction = _
  var equipar: IAction=_

  var panel: IPanel = _

  override def beforeEach(context: BeforeEach): Unit = {
    staffGarnet = new Staff("staff", "staffEpico", 10, 20, 40, garnet)
    bowGarnet = new Bow("bowGarnet", "bowGarnet", 100, 20, garnet)

    zidane = new Thief("thief", "zidane", 200, 30, 30, None, mutable.Set(), mutable.Set())
    xemnas = new Enemy("enemy", "xemnas", 300, 130, 50, 30)
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet, bowGarnet), mutable.Set())
    staffGarnet.setOwner(garnet)

    attack = new Attack("atacar")
    heal = new Heal("curar")
    equipar = new EquipWeapon("equipar", mutable.Set())

    panel = new Panel("panel", 1, 1)

  }

  test("mago blanco cura a un personaje") {
    xemnas.doAction(attack, zidane) //xemnas ataca a zidane y zidane ahora tiene 100 de hp
    garnet.doAction(heal, zidane) //garnet lo cura en 50 de hp
    assertEquals(zidane.getHp, 150) //zidane ahora tiene 150 de hp
    assertEquals(garnet.getMp, 485) //garnet gasta 15 de mp
    garnet.doAction(heal, zidane) //ahora zidane tiene 200 de hp (su maxHP)
    garnet.doAction(heal, zidane) //al tratar de curar sobre 200 de hp se debe quedar en 200
    assertEquals(zidane.getHp, 200)
  }

  test("no se puede usar curar a un panel") {
    intercept[TargetException](garnet.doAction(heal, panel))
  }

  test("no se puede usar curar a un item") {
    intercept[TargetException](garnet.doAction(heal, staffGarnet))
  }

  test("no se puede curar a enemigos"){
    intercept[HealException](garnet.doAction(heal, xemnas))
  }

  test("test de ActionException (basicamente que un personaje no pueda hacer una accion en especifico, como por ejemplo que un enemigo no use heal)"){
    intercept[ActionException](xemnas.doAction(heal,zidane))
  }

  test("no se puede tirar heal si no se tienen 15 mp") {
    garnet.setMp(14)
    intercept[ManaException](garnet.doAction(heal, zidane))
  }

  test("no se puede usar purificacion si no se tiene un arma magica equipada") {
    garnet.doAction(equipar, bowGarnet)
    intercept[SpellException](garnet.doAction(heal, xemnas))
  }

}
