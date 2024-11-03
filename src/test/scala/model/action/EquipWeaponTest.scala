package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, IPhysChar, Knight, Thief}
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.items.weapon.physical.{Bow, Dagger, IPhysicalWeapon, Sword}
import munit.FunSuite

import scala.collection.mutable

class EquipWeaponTest extends FunSuite {

  //zidane armas
  var ultimaWeapon: IPhysicalWeapon = _
  var orichalcon: IPhysicalWeapon = _

  //vivi armas
  var daggerVivi: IPhysicalWeapon=_
  var wandVivi: IMagicWeapon = _
  var staffVivi: IMagicWeapon = _

  //garnet armas
  var bowGarnet: IPhysicalWeapon=_
  var wandGarnet: IMagicWeapon = _
  var staffGarnet: IMagicWeapon = _

  //steiner armas
  var swordSteiner: IPhysicalWeapon=_
  var daggerSteiner: IPhysicalWeapon=_
  var bowSteiner: IPhysicalWeapon=_

  //serah armas
  var moguri: IPhysicalWeapon = _
  var swordSerah: IPhysicalWeapon=_
  var wandSerah: IMagicWeapon=_

  //personajes
  var vivi: IPlayableCharacter = _
  var garnet: IPlayableCharacter = _
  var steiner: IPlayableCharacter = _
  var zidane: IPlayableCharacter = _
  var serah: IPlayableCharacter = _

  var equiparArma: IAction=_

  override def beforeEach(context: BeforeEach): Unit = {

    //zidane armas
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, zidane)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)

    //vivi armas
    wandVivi = new Wand("wandVivi", "wandVivi", 15, 20, 50, vivi)
    daggerVivi= new Dagger("daggerVivi", "daggerVivi", 200, 20, vivi)
    staffVivi = new Staff("staffVivi", "staffVivi", 10, 20, 30, vivi)

    //steiner armas
    daggerSteiner= new Dagger("daggerSteiner", "daggerSteiner", 200, 20, steiner)
    swordSteiner= new Sword("swordSteiner", "swordSteiner", 100, 40, steiner)
    bowSteiner= new Bow("bowSteiner", "bowSteiner", 30, 20, steiner)

    //garnet armas
    staffGarnet = new Staff("staffGarnet", "staffGarnet", 10, 20, 30, garnet)
    wandGarnet = new Wand("wandGarnet", "wandGarnet", 15, 20, 50, garnet)
    bowGarnet= new Bow("bowGarnet", "bowGarnet", 30, 20, garnet)

    //serah armas
    swordSerah= new Sword("swordSerah", "swordSerah", 100, 40, serah)
    wandSerah= new Wand("wandSerah", "wandSerah", 15, 20, 50, serah)
    moguri= new Bow("bow", "moguri", 30, 20, serah)

    //personajes
    zidane= new Thief("thief", "zidane", 200, 30, 50, None, mutable.Set(orichalcon, ultimaWeapon), mutable.Set())
    vivi= new BlackMage("blackMage", "vivi", 200, 10, 20, 500, None, mutable.Set(wandVivi, staffVivi, daggerVivi), mutable.Set())
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, None, mutable.Set(staffGarnet, bowGarnet, wandGarnet),mutable.Set())
    steiner = new Knight("knight", "steiner", 400, 70, 50, None, mutable.Set(swordSteiner,daggerSteiner,bowSteiner), mutable.Set())
    serah = new Archer("archer", "serah", 300, 30, 50, None, mutable.Set(moguri, wandSerah, swordSerah),mutable.Set())


    equiparArma= new EquipWeapon("equipar", mutable.Set())
  }

  test("un ladron se puede equipar espada y daga"){
    zidane.doAction(equiparArma, orichalcon)
    assertEquals(zidane.getWeaponSlot.get, orichalcon)
    zidane.doAction(equiparArma,ultimaWeapon)
    assertEquals(zidane.getWeaponSlot.get, ultimaWeapon)
    assertNotEquals(zidane.getWeaponSlot.get, orichalcon)
  }

  test("un arquero se puede equipar arco, espada y wand"){
    serah.doAction(equiparArma, moguri) //serah se equipa arco moguri
    assertEquals(serah.getWeaponSlot.get, moguri)
    serah.doAction(equiparArma, swordSerah) //serah se equipa espada
    assertEquals(serah.getWeaponSlot.get, swordSerah)
    serah.doAction(equiparArma, wandSerah) //serah se equipa wand
    assertEquals(serah.getWeaponSlot.get, wandSerah)
    assertNotEquals(serah.getWeaponSlot.get, moguri)
  }

  test("un caballero se puede equipar espada, arco y daga"){
    steiner.doAction(equiparArma, swordSteiner) //steiner se equipa espada
    assertEquals(steiner.getWeaponSlot.get, swordSteiner)
    steiner.doAction(equiparArma, bowSteiner) //steiner se equipa arco
    assertEquals(steiner.getWeaponSlot.get, bowSteiner)
    steiner.doAction(equiparArma, daggerSteiner) //steiner se equipa daga
    assertEquals(steiner.getWeaponSlot.get, daggerSteiner)
    assertNotEquals(steiner.getWeaponSlot.get, swordSteiner)
  }

  test("un mago negro se puede equipar wand, staff y daga"){
    vivi.doAction(equiparArma, wandVivi) //vivi se equipa wand
    assertEquals(vivi.getWeaponSlot.get, wandVivi)
    vivi.doAction(equiparArma, staffVivi) //vivi se equipa staff
    assertEquals(vivi.getWeaponSlot.get, staffVivi)
    vivi.doAction(equiparArma, daggerVivi) //vivi se equipa daga
    assertEquals(vivi.getWeaponSlot.get, daggerVivi)
    assertNotEquals(vivi.getWeaponSlot.get, wandVivi)
  }

  test("un mago blanco se puede equipar wand, staff y arco") {
    garnet.doAction(equiparArma, wandGarnet) //garnet se equipa wand
    assertEquals(garnet.getWeaponSlot.get, wandGarnet)
    garnet.doAction(equiparArma, staffGarnet) //garnet se equipa staff
    assertEquals(garnet.getWeaponSlot.get, staffGarnet)
    garnet.doAction(equiparArma, bowGarnet) //garnet se equipa arco
    assertEquals(garnet.getWeaponSlot.get, bowGarnet)
    assertNotEquals(garnet.getWeaponSlot.get, wandGarnet)
  }


}
