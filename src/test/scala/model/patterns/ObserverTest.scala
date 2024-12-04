package model.patterns

import model.actions.IAction
import model.actions.normal.Attack
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.physical.{IPhysChar, Knight, Thief}
import model.items.weapon.physical.{Dagger, IPhysicalWeapon, Sword}
import model.player.{IPlayer, Player}
import munit.FunSuite

import scala.collection.mutable



class ObserverTest extends FunSuite{

  //personajes
  var steiner: IPhysChar = _
  var zidane: IPlayableCharacter =_

  //enemigos
  var xemnas: INpc = _
  var ansem: INpc = _

  //players
  var player1: IPlayer=_
  var player2: IPlayer=_
  
  //armas
  var ultimaWeapon: IPhysicalWeapon=_
  var orichalcon: IPhysicalWeapon=_
  
  //acciones
  var atacar: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {
    //personajes
    orichalcon = new Dagger("dagger", "orichalcon", 999, 20, zidane)
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, steiner)
    
    //personajes
    steiner = new Knight("knight", "steiner", 400, 70, 50, None, mutable.Set(ultimaWeapon), mutable.Set())
    zidane = new Thief("thief", "zidane", 200, 30, 50, None, mutable.Set(orichalcon), mutable.Set())
    
    //acciones
    atacar = new Attack("atacar")
    
    //enemigos
    xemnas = new Enemy("enemy", "xemnas", 300, 999, 10, 30)
    ansem = new Enemy("enemy", "xemnas", 300, 50, 10, 30)
    
    //players
    player1= new Player("player1", false, mutable.Set(zidane,steiner))
    player2= new Player("player1", false, mutable.Set(xemnas, ansem))
  }
  
  test("test observer"){
    assertEquals(player2.getUnitList.contains(ansem), true) //el jugador 2 tiene a ansem en su lista de unidades
    zidane.doAction(atacar, ansem) //zidane ataca a ansem y lo oneshotea
    
    
  }

}
