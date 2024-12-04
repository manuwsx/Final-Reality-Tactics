package model.action

import model.actions.IAction
import model.actions.item.EquipWeapon
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, IPhysChar, Knight, Thief}
import model.exceptions.{EquipWeaponException, TargetException, WeaponInventoryException}
import model.items.potion.{HealingPotion, IPotion}
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.items.weapon.physical.{Bow, Dagger, IPhysicalWeapon, Sword}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class EquipWeaponTest extends FunSuite {

  //zidane armas
  var ultimaWeapon: IPhysicalWeapon = _
  var orichalcon: IPhysicalWeapon = _
  var bowZidane:IPhysicalWeapon=_
  var staffZidane: IMagicWeapon = _
  var wandZidane: IMagicWeapon = _

  //vivi armas
  var daggerVivi: IPhysicalWeapon=_
  var wandVivi: IMagicWeapon = _
  var staffVivi: IMagicWeapon = _
  var swordVivi:IPhysicalWeapon=_
  var bowVivi: IPhysicalWeapon=_

  //garnet armas
  var bowGarnet: IPhysicalWeapon=_
  var wandGarnet: IMagicWeapon = _
  var staffGarnet: IMagicWeapon = _
  var daggerGarnet: IPhysicalWeapon=_
  var swordGarnet: IPhysicalWeapon=_


  //steiner armas
  var swordSteiner: IPhysicalWeapon=_
  var daggerSteiner: IPhysicalWeapon=_
  var bowSteiner: IPhysicalWeapon=_
  var wandSteiner: IMagicWeapon=_
  var staffSteiner: IMagicWeapon=_

  //serah armas
  var moguri: IPhysicalWeapon = _
  var swordSerah: IPhysicalWeapon=_
  var wandSerah: IMagicWeapon=_
  var daggerSerah: IPhysicalWeapon=_
  var staffSerah: IMagicWeapon = _

  //personajes
  var vivi: IPlayableCharacter = _
  var garnet: IPlayableCharacter = _
  var steiner: IPlayableCharacter = _
  var zidane: IPlayableCharacter = _
  var serah: IPlayableCharacter = _

  var equiparArma: IAction=_


  var panel:IPanel=_

  var elixir1: IPotion=_
  var elixir2: IPotion=_
  var elixir3: IPotion=_
  var elixir4: IPotion=_
  var elixir5: IPotion=_


  override def beforeEach(context: BeforeEach): Unit = {



    //zidane armas
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, zidane)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    bowZidane= new Bow("bowZidane", "bowZidane", 30, 20, zidane)
    staffZidane= new Staff("staffVivi", "staffVivi", 10, 20, 30, zidane)
    wandZidane= new Wand("wandVivi", "wandVivi", 15, 20, 50, zidane)

    //vivi armas
    wandVivi = new Wand("wandVivi", "wandVivi", 15, 20, 50, vivi)
    daggerVivi= new Dagger("daggerVivi", "daggerVivi", 200, 20, vivi)
    staffVivi = new Staff("staffVivi", "staffVivi", 10, 20, 30, vivi)
    swordVivi= new Sword("swordVivi", "swordVivi", 100, 40, vivi)
    bowVivi= new Bow("bowSteiner", "bowSteiner", 30, 20, vivi)

    //steiner armas
    daggerSteiner= new Dagger("daggerSteiner", "daggerSteiner", 200, 20, steiner)
    swordSteiner= new Sword("swordSteiner", "swordSteiner", 100, 40, steiner)
    bowSteiner= new Bow("bowSteiner", "bowSteiner", 30, 20, steiner)
    wandSteiner= new Wand("wandSteiner", "wandSteiner", 15, 20, 50, steiner)
    staffSteiner= new Staff("staffVivi", "staffVivi", 10, 20, 30, steiner)

    //garnet armas
    staffGarnet = new Staff("staffGarnet", "staffGarnet", 10, 20, 30, garnet)
    wandGarnet = new Wand("wandGarnet", "wandGarnet", 15, 20, 50, garnet)
    bowGarnet= new Bow("bowGarnet", "bowGarnet", 30, 20, garnet)
    daggerGarnet=new Dagger("daggerGarnet", "daggerGarnet", 200, 20, garnet)
    swordGarnet= new Sword("swordSerah", "swordSerah", 100, 40, garnet)


    //serah armas
    swordSerah= new Sword("swordSerah", "swordSerah", 100, 40, serah)
    wandSerah= new Wand("wandSerah", "wandSerah", 15, 20, 50, serah)
    moguri= new Bow("bow", "moguri", 30, 20, serah)
    daggerSerah= new Dagger("daggerSerah", "daggerSerah", 200, 20, serah)
    staffSerah= new Staff("staffSerah", "staffSerah", 10, 20, 30, serah)

    //
    elixir1= new HealingPotion("elixir", "elixir1")
    elixir2= new HealingPotion("elixir", "elixir2")
    elixir3= new HealingPotion("elixir", "elixir3")
    elixir4= new HealingPotion("elixir", "elixir4")
    elixir5= new HealingPotion("elixir", "elixir5")

    //personajes
    zidane= new Thief("thief", "zidane", 200, 30, 50, None, mutable.Set(orichalcon, ultimaWeapon, bowZidane, staffZidane, wandZidane), mutable.Set(elixir1))
    vivi= new BlackMage("blackMage", "vivi", 200, 10, 20, 500, None, mutable.Set(wandVivi, staffVivi, daggerVivi, bowVivi, swordVivi), mutable.Set(elixir2))
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, None, mutable.Set(staffGarnet, bowGarnet, wandGarnet, swordGarnet, daggerGarnet),mutable.Set(elixir3))
    steiner = new Knight("knight", "steiner", 400, 70, 50, None, mutable.Set(swordSteiner,daggerSteiner,bowSteiner, wandSteiner, staffSteiner), mutable.Set(elixir4))
    serah = new Archer("archer", "serah", 300, 30, 50, None, mutable.Set(moguri, wandSerah, swordSerah, staffSerah, daggerSerah),mutable.Set(elixir5))


    equiparArma= new EquipWeapon("equipar", mutable.Set())

    //panel
    panel=new Panel("panel1", 1,1)
  }

  test("un ladron se puede equipar espada y daga; y no arco, staff o wand"){
    zidane.doAction(equiparArma, orichalcon)
    intercept[WeaponInventoryException](zidane.doAction(equiparArma,daggerSerah)) //no se puede equipar una daga que no este en el inventario
    assertEquals(zidane.getWeaponSlot.get, orichalcon)
    zidane.doAction(equiparArma,ultimaWeapon)
    assertEquals(zidane.getWeaponSlot.get, ultimaWeapon)
    intercept[WeaponInventoryException](zidane.doAction(equiparArma,swordVivi)) //no se puede equipar una espada que no este en el inventario
    assertNotEquals(zidane.getWeaponSlot.get, orichalcon)
    intercept[EquipWeaponException](zidane.doAction(equiparArma, bowZidane))
    intercept[EquipWeaponException](zidane.doAction(equiparArma, staffZidane))
    intercept[EquipWeaponException](zidane.doAction(equiparArma, wandZidane))
  }

  test("un arquero se puede equipar arco, espada y wand; y no se puede equipar daga ni staff"){
    serah.doAction(equiparArma, moguri) //serah se equipa arco moguri
    assertEquals(serah.getWeaponSlot.get, moguri)
    intercept[WeaponInventoryException](serah.doAction(equiparArma,bowZidane)) //no se puede equipar un arco que no este en el inventario
    serah.doAction(equiparArma, swordSerah) //serah se equipa espada
    assertEquals(serah.getWeaponSlot.get, swordSerah)
    serah.doAction(equiparArma, wandSerah) //serah se equipa wand
    intercept[WeaponInventoryException](serah.doAction(equiparArma,wandVivi)) //no se puede equipar una varita que no este en el inventario
    assertEquals(serah.getWeaponSlot.get, wandSerah)
    assertNotEquals(serah.getWeaponSlot.get, moguri)
    intercept[WeaponInventoryException](serah.doAction(equiparArma, wandGarnet))
    intercept[WeaponInventoryException](serah.doAction(equiparArma, bowZidane)) //no se puede equipar un arco que no este en el inventario
    intercept[WeaponInventoryException](serah.doAction(equiparArma, swordVivi)) //no se puede equipar un espada que no este en el inventario
    intercept[EquipWeaponException](serah.doAction(equiparArma, daggerSerah))
    intercept[EquipWeaponException](serah.doAction(equiparArma, staffSerah))
  }

  test("un caballero se puede equipar espada, arco y daga; y no staff o wand"){
    steiner.doAction(equiparArma, swordSteiner) //steiner se equipa espada
    assertEquals(steiner.getWeaponSlot.get, swordSteiner)
    steiner.doAction(equiparArma, bowSteiner) //steiner se equipa arco
    assertEquals(steiner.getWeaponSlot.get, bowSteiner)
    steiner.doAction(equiparArma, daggerSteiner) //steiner se equipa daga
    assertEquals(steiner.getWeaponSlot.get, daggerSteiner)
    assertNotEquals(steiner.getWeaponSlot.get, swordSteiner)
    intercept[WeaponInventoryException](steiner.doAction(equiparArma, swordVivi)) //no se puede equipar un espada que no este en el inventario
    intercept[WeaponInventoryException](steiner.doAction(equiparArma, daggerSerah)) //no se puede equipar una daga que no este en el inventario
    intercept[WeaponInventoryException](steiner.doAction(equiparArma, bowZidane)) //no se puede equipar un arco que no este en el inventario
    intercept[EquipWeaponException](steiner.doAction(equiparArma, staffSteiner))
    intercept[EquipWeaponException](steiner.doAction(equiparArma, wandSteiner))
  }

  test("un mago negro se puede equipar wand, staff y daga; y no puede equiparse espada ni arco"){
    vivi.doAction(equiparArma, wandVivi) //vivi se equipa wand
    assertEquals(vivi.getWeaponSlot.get, wandVivi)
    vivi.doAction(equiparArma, staffVivi) //vivi se equipa staff
    intercept[WeaponInventoryException](vivi.doAction(equiparArma,staffGarnet)) //no se puede equipar una espada que no este en el inventario
    assertEquals(vivi.getWeaponSlot.get, staffVivi)
    vivi.doAction(equiparArma, daggerVivi) //vivi se equipa daga
    assertEquals(vivi.getWeaponSlot.get, daggerVivi)
    assertNotEquals(vivi.getWeaponSlot.get, wandVivi)
    intercept[WeaponInventoryException](vivi.doAction(equiparArma, wandGarnet)) //no se puede equipar una varita que no este en el inventario
    intercept[WeaponInventoryException](vivi.doAction(equiparArma, daggerGarnet)) //no se puede equipar una daga que no este en el inventario
    intercept[EquipWeaponException](vivi.doAction(equiparArma, bowVivi))
    intercept[EquipWeaponException](vivi.doAction(equiparArma, swordVivi))
  }

  test("un mago blanco se puede equipar wand, staff y arco; y no daga o espada") {
    garnet.doAction(equiparArma, wandGarnet) //garnet se equipa wand
    assertEquals(garnet.getWeaponSlot.get, wandGarnet)
    garnet.doAction(equiparArma, staffGarnet) //garnet se equipa staff
    assertEquals(garnet.getWeaponSlot.get, staffGarnet)
    garnet.doAction(equiparArma, bowGarnet) //garnet se equipa arco
    assertEquals(garnet.getWeaponSlot.get, bowGarnet)
    assertNotEquals(garnet.getWeaponSlot.get, wandGarnet)
    intercept[WeaponInventoryException](garnet.doAction(equiparArma, staffVivi))
    intercept[WeaponInventoryException](garnet.doAction(equiparArma, wandVivi))
    intercept[WeaponInventoryException](garnet.doAction(equiparArma, moguri))
    intercept[EquipWeaponException](garnet.doAction(equiparArma, daggerGarnet))
    intercept[EquipWeaponException](garnet.doAction(equiparArma, swordGarnet))
  }

  test("un personaje no puede equiparse un panel"){
    intercept[TargetException](zidane.doAction(equiparArma, panel))
    intercept[TargetException](steiner.doAction(equiparArma, panel))
    intercept[TargetException](serah.doAction(equiparArma, panel))
    intercept[TargetException](vivi.doAction(equiparArma, panel))
    intercept[TargetException](garnet.doAction(equiparArma, panel))
  }


  test("los personajes solo pueden equiparse especificos tipos de armas"){
    intercept[EquipWeaponException](zidane.doAction(equiparArma, bowZidane))
    intercept[EquipWeaponException](steiner.doAction(equiparArma, wandSteiner))
    intercept[EquipWeaponException](serah.doAction(equiparArma, daggerSerah))
    intercept[EquipWeaponException](vivi.doAction(equiparArma, swordVivi))
    intercept[EquipWeaponException](garnet.doAction(equiparArma, daggerGarnet))
  }

  test("los personajes no pueden equipar una pocion como arma"){
    intercept[TargetException](zidane.doAction(equiparArma, elixir1))
    intercept[TargetException](steiner.doAction(equiparArma, elixir2))
    intercept[TargetException](serah.doAction(equiparArma, elixir3))
    intercept[TargetException](vivi.doAction(equiparArma, elixir4))
    intercept[TargetException](garnet.doAction(equiparArma, elixir5))
  }

  test("no se puede equipar a un personaje como si fuera una arma") {
    intercept[TargetException](zidane.doAction(equiparArma, zidane))
    intercept[TargetException](steiner.doAction(equiparArma, zidane))
    intercept[TargetException](serah.doAction(equiparArma, zidane))
    intercept[TargetException](vivi.doAction(equiparArma, zidane))
    intercept[TargetException](garnet.doAction(equiparArma, zidane))
  }


}
