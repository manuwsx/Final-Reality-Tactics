package model.action

import model.actions.IAction
import model.actions.magic.Thunder
import model.character.npc.{Enemy, INpc}
import model.character.playable.magic.{BlackMage, IMagicChar}
import model.items.weapon.magic.{IMagicWeapon, Wand}
import munit.FunSuite

import scala.collection.mutable

class ThunderTest extends  FunSuite {
  //personaje y enemigo
  var xemnas: INpc=_
  var vivi: IMagicChar = _

  //arma
  var wandVivi: IMagicWeapon = _

  //accion
  var trueno: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 100, vivi)

    vivi=new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi), mutable.Set())
    xemnas = new Enemy("enemy", "xemnas", 300, 50, 10, 30)

    trueno= new Thunder("thunder")
  }

  test("blackmage usa trueno sobre un enemigo"){
    vivi.doAction(trueno,xemnas) //le hace 100 de daño magico a xemnas
    assertEquals(xemnas.getHp, 200)
    assertEquals(vivi.getMp,480)
    vivi.doAction(trueno,xemnas) //xemnas tiene 100 de hp
    vivi.doAction(trueno,xemnas) //xemnas tiene 0 de hp
    vivi.doAction(trueno,xemnas) //xemnas sigue teniendo 0 de hp
  }
}
