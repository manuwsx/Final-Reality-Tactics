package model.patterns

import model.actions.IAction
import model.actions.magic.{Purification, Thunder}
import model.actions.normal.Attack
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.character.playable.physical.{IPhysChar, Knight, Thief}
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.items.weapon.physical.{Dagger, IPhysicalWeapon, Sword}
import model.player.{IPlayer, Player}
import munit.FunSuite

import scala.collection.mutable



class ObserverTest extends FunSuite{

  //personajes
  var steiner: IPhysChar = _
  var zidane: IPlayableCharacter =_
  var vivi: IMagicChar=_
  var garnet: IMagicChar=_

  //enemigos
  var xemnas: INpc = _
  var ansem: INpc = _

  //players
  var player1: IPlayer=_
  var player2: IPlayer=_

  //armas
  var ultimaWeapon: IPhysicalWeapon=_
  var orichalcon: IPhysicalWeapon=_
  var wandVivi: IMagicWeapon = _
  var staffGarnet: IMagicWeapon = _

  //acciones
  var atacar: IAction=_
  var trueno: IAction=_
  var purify: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    //armas
    orichalcon = new Dagger("dagger", "orichalcon", 999, 20, zidane)
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, steiner)
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 999, vivi)
    staffGarnet = new Staff("staff", "staffEpico", 10, 20, 999, garnet)

    //personajes
    steiner = new Knight("knight", "steiner", 400, 70, 50, Some(ultimaWeapon), mutable.Set(ultimaWeapon), mutable.Set())
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon), mutable.Set())
    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi), mutable.Set())
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet), mutable.Set())

    //acciones
    atacar = new Attack("atacar")
    trueno= new Thunder("thunder")
    purify= new Purification("purify")

    //enemigos
    xemnas = new Enemy("enemy", "xemnas", 300, 999, 10, 30)
    ansem = new Enemy("enemy", "xemnas", 300, 50, 10, 30)

    //players
    player1= new Player("player1", false, mutable.Set(zidane,steiner,garnet,vivi))
    player2= new Player("player2", false, mutable.Set(xemnas, ansem))
  }

  test("test observer al usar atacar; ademas se prueba que un jugador sea derrotado"){
    assertEquals(player2.getUnitList.contains(ansem), true) //el jugador 2 tiene a ansem en su lista de unidades
    zidane.doAction(atacar, ansem) //zidane ataca a ansem y lo oneshotea, por lo tanto ansem le dice a su observer que lo saque de su lista de unidades
    assertEquals(ansem.getHp,0)
    assertEquals(player2.getUnitList.contains(ansem), false)
    xemnas.doAction(atacar, steiner) //xemnas ataca a steiner y lo oneshotea, por lo tanto steiner le dice a su observer que lo saque de su lista de unidades
    assertEquals(player1.getUnitList.contains(steiner), false)
    zidane.doAction(atacar, xemnas) //zidane ataca a xemnas y lo oneshotea, luego el player2 se queda sin unidades y pierde
    assertEquals(player2.getStatus, true) //player2 ha sido derrotado
  }

  test("test observer al usar trueno y purificacion; ademas se prueba que un jugador sea derrotado") {
    assertEquals(player2.getUnitList.contains(ansem), true) //el jugador 2 tiene a ansem en su lista de unidades
    vivi.doAction(trueno, ansem) //vivi tira trueno a ansem y lo oneshotea, por lo tanto ansem le dice a su observer que lo saque de su lista de unidades
    assertEquals(ansem.getHp, 0)
    assertEquals(player2.getUnitList.contains(ansem), false)
    garnet.doAction(purify, xemnas) //garnet purifica a xemnas y lo oneshotea, luego el player2 se queda sin unidades y pierde
    assertEquals(player2.getStatus, true) //player2 ha sido derrotado
  }

}
