package controller

import api.{GameApi, IGameController}
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Knight, Thief}
import model.items.weapon.magic.{Staff, Wand}
import model.items.weapon.physical.{Dagger, Sword}
import model.items.weapon.IWeapon
import model.panel.{IPanel, Panel}
import model.player.{IPlayer, Player}
import model.turn.{ITurnScheduler, TurnScheduler}
import spray.json.JsValue
import util.Json.{*, given}

import scala.collection.mutable

object GameController extends IGameController{

  //creamos personajes
  var character1: IPlayableCharacter=_
  var character2: IPlayableCharacter=_
  var character3: IPlayableCharacter=_
  var enemy1: INpc=_

  var daggerRelm: IWeapon= new Dagger("dagger1", "Relm dagger", 50, 10, character1)
  var swordSetzer: IWeapon= new Sword("sword1", "Setzer sword", 40, 50, character2)
  var wandTerra: IWeapon= new Wand("wand1", "Terra Wand", 30, 20,90, character3)

  character1= new Thief("c1", "Relm", 100, 30, 20, Some(daggerRelm), mutable.Set(daggerRelm), mutable.Set())
  character2= new Knight("c2", "Setzer", 150, 10, 30, Some(swordSetzer), mutable.Set(swordSetzer),mutable.Set())
  character3= new BlackMage("c3", "Terra", 200, 20, 20,20, Some(wandTerra), mutable.Set(wandTerra),mutable.Set())
  enemy1 = new Enemy("enemy1", "Nohrabbit", 300, 50, 10, 30)
  daggerRelm.setOwner(character1)
  swordSetzer.setOwner(character2)
  wandTerra.setOwner(character3)

  var panel1: IPanel= new Panel("p1",1,1)
  panel1.addUnit(character1)
  var panel2: IPanel=new Panel("p2", 2,1)
  panel2.addUnit(character2)
  var panel3: IPanel= new Panel("p3", 2,2)
  var panel4: IPanel= new Panel("p4", 1,2)
  panel4.addUnit(character3)
  panel3.addUnit(enemy1)

  val player1: IPlayer= new Player("player1",unitList= mutable.Set(character1, character2, character3))
  val player2: IPlayer= new Player("player2", unitList = mutable.Set(enemy1))

  val atb: ITurnScheduler= new TurnScheduler
  atb.addUnit(character1)
  atb.addUnit(character2)
  atb.addUnit(character3)
  atb.addUnit(enemy1)
  atb.increaseAll(30.0)


  override def getPlayers: JsValue = JsArr(player1.toJson, player2.toJson)

  override def getGamePanels: JsValue = JsArr(panel1.toJson,panel2.toJson,panel3.toJson, panel4.toJson)

  override def getCurrentGameUnitId: String = {
    atb.nextUnit.get.id
  }

  override def decideNextGameUnitId: String = ???

  override def doAction(actionId: String, sourceId: String, targetId: String): String = ???

  override def findActionsByGameUnitId(id: String): Option[JsValue] = ???

  override def reset(): Unit = ???

  def main(args: Array[String]): Unit = {

    GameApi.run(args)

  }

}