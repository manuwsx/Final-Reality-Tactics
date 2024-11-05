package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.actions.magic.Thunder
import model.character.npc.{Enemy, INpc}
import model.character.playable.magic.{BlackMage, IMagicChar}
import model.exceptions.{AliveException, ManaException, SpellException, TargetException}
import model.items.weapon.magic.{IMagicWeapon, Wand}
import model.items.weapon.physical.{Dagger, IPhysicalWeapon}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class ThunderTest extends  FunSuite {
  //personaje y enemigo
  var xemnas: INpc=_
  var vivi: IMagicChar = _
  var vivi2: IMagicChar = _

  //arma
  var wandVivi: IMagicWeapon = _
  var daggerVivi: IPhysicalWeapon=_

  //accion
  var trueno: IAction=_
  var equipar: IAction=_
  
  var panel:IPanel=_

  override def beforeEach(context: BeforeEach): Unit = {
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 100, vivi)
    daggerVivi= new Dagger("daggerVivi", "daggerVivi", 200, 20, vivi)

    vivi=new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi, daggerVivi), mutable.Set())
    vivi2=new BlackMage("blackMage2", "vivi2", 200, 10, 20, 500, None, mutable.Set(), mutable.Set())
    xemnas = new Enemy("enemy", "xemnas", 300, 50, 10, 30)

    trueno= new Thunder("thunder")
    equipar= new EquipWeapon("equipar", mutable.Set())
    
    panel=new Panel("panel",1,1)
  }

  test("blackmage usa trueno sobre un enemigo"){
    vivi.doAction(trueno,xemnas) //le hace 100 de daño magico a xemnas
    assertEquals(xemnas.getHp, 200)
    assertEquals(vivi.getMp,480)
    vivi.doAction(trueno,xemnas) //xemnas tiene 100 de hp
    vivi.doAction(trueno,xemnas) //xemnas tiene 0 de hp
  }
  
  test("no se puede usar trueno sobre un panel"){
    intercept[TargetException](vivi.doAction(trueno, panel))
  }

  test("no se puede usar trueno sobre un item") {
    intercept[TargetException](vivi.doAction(trueno, wandVivi))
  }

  test("no se puede usar trueno sobre un aliado (personaje jugable)"){
    intercept[TargetException](vivi.doAction(trueno, vivi))
  }
  
  test("no se puede tirar trueno si no se tienen 20 mp"){
    vivi.setMp(19)
    intercept[ManaException](vivi.doAction(trueno, xemnas))
  }
  
  test("no se puede tirar thunder a un enemigo muerto"){
    xemnas.setHp(0)
    intercept[AliveException](vivi.doAction(trueno, xemnas))
  }

  test("no se puede tirar thunder si no se tiene un arma magica equipada o si no tiene un arma equipada"){
    vivi.doAction(equipar, daggerVivi)
    intercept[SpellException](vivi.doAction(trueno, xemnas))
    intercept[SpellException](vivi2.doAction(trueno, xemnas))
  }
}
