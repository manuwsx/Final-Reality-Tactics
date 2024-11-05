package model.action

import model.actions.normal.{Attack, INormalAction}
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.character.playable.physical.{Archer, IPhysChar, Knight, Thief}
import model.exceptions.TargetException
import model.items.weapon.IWeapon
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.items.weapon.physical.{Bow, Dagger, IPhysicalWeapon, Sword}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class AttackTest extends FunSuite {

  //personajes y enemigos
  var vivi: IMagicChar = _
  var garnet: IMagicChar = _
  var steiner: IPhysChar = _
  var zidane: IPlayableCharacter = _
  var serah: IPhysChar = _
  var xemnas: INpc = _

  //armas
  var wandVivi: IMagicWeapon = _
  var staffGarnet: IMagicWeapon = _
  var ultimaWeapon: IPhysicalWeapon = _
  var orichalcon: IPhysicalWeapon = _
  var moguri: IPhysicalWeapon = _

  //accion
  var attack: INormalAction = _

  //panel
  var panel1: IPanel=_

  override def beforeEach(context: BeforeEach): Unit = {
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 50, vivi)
    staffGarnet = new Staff("staff", "staffEpico", 10, 20, 30, garnet)
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, steiner)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    moguri = new Bow("bow", "moguri", 30, 20, serah)

    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi), mutable.Set())
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet), mutable.Set())
    steiner = new Knight("knight", "steiner", 400, 70, 50, Some(ultimaWeapon), mutable.Set(ultimaWeapon), mutable.Set())
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon), mutable.Set())
    serah = new Archer("archer", "serah", 300, 30, 50, Some(moguri), mutable.Set(moguri), mutable.Set())


    xemnas = new Enemy("enemy", "xemnas", 300, 50, 10, 30)

    attack = new Attack("atacar")

    panel1= new Panel("panel1", 1 ,1)

  }

  test("enemigo ataca a un personaje jugable") {
    xemnas.doAction(attack, zidane)
    assertEquals(zidane.getHp, 180)
  }

  test("ladron ataca a enemigo") {
    zidane.doAction(attack, xemnas)
    assertEquals(xemnas.getHp, 110) //(300-(200-10))
  }

  test("caballero ataca a enemigo") {
    steiner.doAction(attack, xemnas)
    assertEquals(xemnas.getHp, 210) //(300-(100-10))
  }

  test("arquero ataca a enemigo") {
    serah.doAction(attack, xemnas)
    assertEquals(xemnas.getHp, 280) //(300-(30-10))
  }

  test("mago negro ataca a enemigo") {
    vivi.doAction(attack, xemnas)
    assertEquals(xemnas.getHp, 295) //(300-(15-10))
  }

  test("mago blanco ataca a enemigo"){
    garnet.doAction(attack, xemnas)
    assertEquals(xemnas.getHp, 300) //(300-(10-10))
  }

  test("no se puede atacar a un panel"){
    intercept[TargetException](xemnas.doAction(attack, panel1))
    intercept[TargetException](zidane.doAction(attack, panel1))
    intercept[TargetException](steiner.doAction(attack, panel1))
    intercept[TargetException](serah.doAction(attack, panel1))
    intercept[TargetException](vivi.doAction(attack, panel1))
    intercept[TargetException](garnet.doAction(attack, panel1))
  }

  test("no se puede atacar a un arma"){
    intercept[TargetException](xemnas.doAction(attack, orichalcon))
    intercept[TargetException](zidane.doAction(attack, orichalcon))
    intercept[TargetException](steiner.doAction(attack, orichalcon))
    intercept[TargetException](serah.doAction(attack, orichalcon))
    intercept[TargetException](vivi.doAction(attack, orichalcon))
    intercept[TargetException](garnet.doAction(attack, orichalcon))
  }
  
}
