package controller

import api.{GameApi, IGameController, Target}
import model.actions.IAction
import model.actions.item.{ConsumePotion, EquipWeapon}
import model.actions.magic.{Comet, Heal, Purification, Thunder}
import model.actions.normal.{Attack, Move}
import model.character.ICharacter
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Knight, Thief}
import model.exceptions.{ActionException, AliveException, AttackException, EquipWeaponException, HealException, HpException, ManaException, MoveException, PotionException, PotionInventoryException, PurificationException, SpellException, TargetException, WeaponInventoryException}
import model.items.weapon.magic.{Staff, Wand}
import model.items.weapon.physical.{Dagger, Sword}
import model.items.weapon.IWeapon
import model.panel.{IPanel, Panel}
import model.player.{IPlayer, Player}
import model.turn.{ITurnScheduler, TurnScheduler}
import spray.json.JsValue
import util.Json.{*, given}

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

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
  character3= new BlackMage("c3", "Terra", 200, 20, 20,200, Some(wandTerra), mutable.Set(wandTerra),mutable.Set())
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
  panel1.addSidePanel(panel2)
  panel1.addSidePanel(panel4)
  panel2.addSidePanel(panel1)
  panel2.addSidePanel(panel3)
  panel3.addSidePanel(panel2)
  panel3.addSidePanel(panel4)
  panel4.addSidePanel(panel1)
  panel4.addSidePanel(panel3)

  var allSources: List[ICharacter] = List(character1, character2, character3, enemy1)
  var allTargets: List[Target] = List(character1, character2, character3, enemy1, panel1, panel2, panel3, panel4, daggerRelm, swordSetzer, wandTerra)

  var player1: IPlayer= new Player("player1",unitList= mutable.Set(character1, character2, character3))
  var player2: IPlayer= new Player("player2", unitList = mutable.Set(enemy1))

  var atb: ITurnScheduler= new TurnScheduler
  atb.addUnit(character1)
  atb.addUnit(character2)
  atb.addUnit(character3)
  atb.addUnit(enemy1)


  override def getPlayers: JsValue = JsArr(player1.toJson, player2.toJson)

  override def getGamePanels: JsValue = JsArr(panel1.toJson,panel2.toJson,panel3.toJson, panel4.toJson)

  override def getCurrentGameUnitId: String = {
    if (atb.nextUnit.isDefined) {
      atb.nextUnit.get.id
    }else{
      decideNextGameUnitId
    }
  }

  override def decideNextGameUnitId: String = {
    var a: Option[ICharacter] = atb.nextUnit //a es el posible siguiente personaje a actuar
    while (a.isEmpty){ //si no hay ningun posible personaje a actuar aumentamos la barra de accion de todos los personajes hasta que uno pueda actuar
      atb.increaseAll(10.0)
      a=atb.nextUnit
    }
    a.get.id //luego sacamos el id del proximo personaje a actuar
  }

  override def doAction(actionId: String, sourceId: String, targetId: String): String = {
    try{
      val source: ICharacter= findSourceByUnitId(sourceId)
      val target: Target= findTargetByTargetId(targetId)
      val action: IAction= findActionByActionId(actionId)
      source.doAction(action, target)
      atb.resetActionBar(source)
      "Accion hecha"
    }
    catch{

      case e: ActionException=> "El personaje no puede ejecutar esa accion"
      case e: AliveException => "El objetivo ya esta muerto y no puede recibir la accion"
      case e: AttackException => "El personaje no tiene arma equipada para atacar"
      case e: EquipWeaponException => "El personaje no puede equiparse esa arma"
      case e: HealException => "El personaje no puede curar a enemigo"
      case e: HpException => {
        val source: ICharacter= findSourceByUnitId(sourceId)
        atb.removeUnit(source)
        "El personaje ya esta muerto y no puede seguir actuando"}

      case e: ManaException => "El personaje no tiene suficiente mp"
      case e: MoveException => "El personaje no se puede mover a un panel no adyacente"
      case e: PotionException => "El personaje no puede tomar esa pocion"
      case e: PotionInventoryException => "El personaje no tiene esa pocion en su inventario"
      case e: PurificationException => "El personaje no puede purificar aliados"
      case e: SpellException => "El personaje no tiene una arma magica equipada para usar hechizos"
      case e: TargetException => "El personaje no puede realizar la accion sobre ese objetivo"
      case e: WeaponInventoryException => "El personaje no tiene esa arma en su inventario"
    }
  }

  override def findActionsByGameUnitId(id: String): Option[JsValue] ={
    for (char <- allSources){
      if (id==char.id){
        return Some(JsObj("actions"->JsArr(char.getActions.map(_.toJson))))
      }
    }
    None
  }

  override def reset(): Unit ={
    character1 = new Thief("c1", "Relm", 100, 30, 20, Some(daggerRelm), mutable.Set(daggerRelm), mutable.Set())
    character2 = new Knight("c2", "Setzer", 150, 10, 30, Some(swordSetzer), mutable.Set(swordSetzer), mutable.Set())
    character3 = new BlackMage("c3", "Terra", 200, 20, 20, 200, Some(wandTerra), mutable.Set(wandTerra), mutable.Set())
    enemy1 = new Enemy("enemy1", "Nohrabbit", 300, 50, 10, 30)
    daggerRelm.setOwner(character1)
    swordSetzer.setOwner(character2)
    wandTerra.setOwner(character3)

    panel1= new Panel("p1", 1, 1)
    panel1.addUnit(character1)
    panel2= new Panel("p2", 2, 1)
    panel2.addUnit(character2)
    panel3= new Panel("p3", 2, 2)
    panel4= new Panel("p4", 1, 2)
    panel4.addUnit(character3)
    panel3.addUnit(enemy1)

    player1 = new Player("player1", unitList = mutable.Set(character1, character2, character3))
    player2 = new Player("player2", unitList = mutable.Set(enemy1))

    atb = new TurnScheduler
    atb.addUnit(character1)
    atb.addUnit(character2)
    atb.addUnit(character3)
    atb.addUnit(enemy1)
    panel1.addSidePanel(panel2)
    panel1.addSidePanel(panel4)
    panel2.addSidePanel(panel1)
    panel2.addSidePanel(panel3)
    panel3.addSidePanel(panel2)
    panel3.addSidePanel(panel4)
    panel4.addSidePanel(panel1)
    panel4.addSidePanel(panel3)
  }

  private def findSourceByUnitId(sourceId: String): ICharacter={
    for (char <- allSources){
      if (char.id==sourceId){
        return char
      }
    }
    null
  }

  private def findTargetByTargetId(targetId: String): Target={
    for (target <- allTargets) {
      if (target.id == targetId) {
        return target
      }
    }
    null
  }

  private def findActionByActionId(actionId: String): IAction={
    val actions: List[IAction]=List(new Attack("attack"), new Move("move"), new Comet("comet"), new EquipWeapon("equip",mutable.Set()), new ConsumePotion("drink potion", mutable.Set()), new Thunder("thunder"), new Heal("heal"), new Purification("purify"))
    actions(actionId.toInt -1)
  }

  def main(args: Array[String]): Unit = {

    GameApi.run(args)

  }

}