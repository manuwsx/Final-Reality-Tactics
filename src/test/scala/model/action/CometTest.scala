package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.actions.magic.Comet
import model.character.npc.{Enemy, INpc}
import model.character.playable.magic.{BlackMage, IMagicChar}
import model.character.playable.physical.{IPhysChar, Thief}
import model.exceptions.{ManaException, SpellException, TargetException}
import model.items.weapon.magic.{IMagicWeapon, Wand}
import model.items.weapon.physical.{Dagger, IPhysicalWeapon}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class CometTest extends FunSuite {
  var xemnas: INpc = _
  var vivi: IMagicChar = _
  var zidane: IPhysChar = _

  var wandVivi: IMagicWeapon = _
  var daggerVivi: IPhysicalWeapon=_

  var panel1: IPanel = _
  var panel2: IPanel = _

  var meteorito: IAction = _
  var equipar: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 100, vivi)
    daggerVivi = new Dagger("daggerVivi", "daggerVivi", 200, 20, vivi)
    
    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi,daggerVivi), mutable.Set())
    xemnas = new Enemy("enemy", "xemnas", 300, 50, 10, 30)
    zidane = new Thief("thief", "zidane", 200, 30, 50, None, mutable.Set(), mutable.Set())

    wandVivi.setOwner(vivi)

    meteorito = new Comet("meteorito")
    equipar= new EquipWeapon("equipar", mutable.Set())

    panel1 = new Panel("p1", 1, 1)
    panel2 = new Panel("p2", 1, 2)
    panel1.addSidePanel(panel2)
    panel2.addSidePanel(panel1)
    panel1.addUnit(vivi)
    panel2.addUnit(zidane)
    panel2.addUnit(xemnas)
  }

  test("mago negro usa meteorito sobre un panel") {
    vivi.doAction(meteorito, panel2) //vivi usa cometa sobre panel2 y le hace 100 de daño a todas las unidades del panel
    assertEquals(xemnas.getHp, 200)
    assertEquals(zidane.getHp, 100)
    assertEquals(vivi.getMp, 450)
    vivi.doAction(meteorito, panel2) //tira otra meteorito y zidane->0 hp xemnas->100 hp
    vivi.doAction(meteorito, panel2) //tira otro meteorioto y zidane->0 hp xemnas->0 hp
    assertEquals(xemnas.getHp, 0)
    assertEquals(zidane.getHp, 0)
  }

  test("no se puede usar comet sobre un item") {
    intercept[TargetException](vivi.doAction(meteorito, wandVivi))
  }

  test("no se puede usar comet sobre un personaje como si fuera un panel"){
    intercept[TargetException](vivi.doAction(meteorito, xemnas))
  }

  test("no se puede tirar comet si no se tienen 50 mp") {
    vivi.setMp(49)
    intercept[ManaException](vivi.doAction(meteorito, panel2))
  }

  test("no se puede tirar comet si no se tiene un arma magica equipada") {
    vivi.doAction(equipar, daggerVivi)
    intercept[SpellException](vivi.doAction(meteorito, xemnas))
  }

}
