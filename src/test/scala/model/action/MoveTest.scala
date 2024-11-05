package model.action
import model.actions.IAction
import model.actions.normal.Move
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.character.playable.physical.{Archer, IPhysChar, Knight, Thief}
import model.exceptions.{MoveException, TargetException}
import model.items.weapon.physical.{Dagger, IPhysicalWeapon}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class MoveTest extends FunSuite {

  var panel1: IPanel = _
  var panel2: IPanel = _
  var panel3: IPanel = _


  var vivi: IMagicChar = _
  var garnet: IMagicChar = _
  var steiner: IPhysChar = _
  var zidane: IPlayableCharacter = _
  var serah: IPhysChar = _
  var xemnas: INpc = _

  var mover: IAction = _

  var orichalcon: IPhysicalWeapon = _

  override def beforeEach(context: BeforeEach): Unit = {

    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, None, mutable.Set(), mutable.Set())
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, None, mutable.Set(), mutable.Set())
    steiner = new Knight("knight", "steiner", 400, 70, 50, None, mutable.Set(), mutable.Set())
    zidane = new Thief("thief", "zidane", 200, 30, 50, None, mutable.Set(), mutable.Set())
    serah = new Archer("archer", "serah", 300, 30, 50, None, mutable.Set(), mutable.Set())
    xemnas = new Enemy("enemy", "xemnas", 300, 50, 10, 30)

    panel1 = new Panel("p1", 1, 1)
    panel2 = new Panel("p2", 1, 2)
    panel3= new Panel("p3",23,45) //claramente panel3 no es adyacente a ninguno de los otros paneles
    panel1.addSidePanel(panel2)
    panel2.addSidePanel(panel1)
    panel1.addUnit(zidane)
    panel1.addUnit(vivi)
    panel1.addUnit(garnet)
    panel1.addUnit(steiner)
    panel1.addUnit(serah)
    panel1.addUnit(xemnas)

    mover = new Move("moverse")
  }

  test("ladron se mueve de panel") {
    zidane.doAction(mover, panel2)
    assertEquals(panel2.getUnitList.contains(zidane), true)
    assertEquals(panel1.getUnitList.contains(zidane), false)
  }

  test("caballero se mueve de panel") {
    steiner.doAction(mover, panel2)
    assertEquals(panel2.getUnitList.contains(steiner), true)
    assertEquals(panel1.getUnitList.contains(steiner), false)
  }

  test("arquero se mueve de panel") {
    serah.doAction(mover, panel2)
    assertEquals(panel2.getUnitList.contains(serah), true)
    assertEquals(panel1.getUnitList.contains(serah), false)
  }

  test("enemigo se mueve de panel") {
    xemnas.doAction(mover, panel2)
    assertEquals(panel2.getUnitList.contains(xemnas), true)
    assertEquals(panel1.getUnitList.contains(xemnas), false)
  }

  test("mago negro se mueve de panel") {
    vivi.doAction(mover, panel2)
    assertEquals(panel2.getUnitList.contains(vivi), true)
    assertEquals(panel1.getUnitList.contains(vivi), false)
  }

  test("mago blanco se mueve de panel") {
    garnet.doAction(mover, panel2)
    assertEquals(panel2.getUnitList.contains(garnet), true)
    assertEquals(panel1.getUnitList.contains(garnet), false)
  }

  test("un personaje no se puede mover a un arma"){
    intercept[TargetException](xemnas.doAction(mover, orichalcon))
    intercept[TargetException](zidane.doAction(mover, orichalcon))
    intercept[TargetException](steiner.doAction(mover, orichalcon))
    intercept[TargetException](serah.doAction(mover, orichalcon))
    intercept[TargetException](vivi.doAction(mover, orichalcon))
    intercept[TargetException](garnet.doAction(mover, orichalcon))
  }

  test("no se puede mover hacia un personaje como si fuera un panel"){
    intercept[TargetException](xemnas.doAction(mover, xemnas))
    intercept[TargetException](zidane.doAction(mover, xemnas))
    intercept[TargetException](steiner.doAction(mover, xemnas))
    intercept[TargetException](serah.doAction(mover, xemnas))
    intercept[TargetException](vivi.doAction(mover, xemnas))
    intercept[TargetException](garnet.doAction(mover, xemnas))
  }

  test("una unidad no se puede mover a un panel que no sea aledaño al de donde está"){
    intercept[MoveException](xemnas.doAction(mover, panel3))
    intercept[MoveException](zidane.doAction(mover, panel3))
    intercept[MoveException](steiner.doAction(mover, panel3))
    intercept[MoveException](serah.doAction(mover, panel3))
    intercept[MoveException](vivi.doAction(mover, panel3))
    intercept[MoveException](garnet.doAction(mover, panel3))
  }
}
