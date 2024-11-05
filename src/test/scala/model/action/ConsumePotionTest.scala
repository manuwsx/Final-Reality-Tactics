package model.action

import model.actions.IAction
import model.actions.item.ConsumePotion
import model.actions.magic.{Comet, Purification, Thunder}
import model.actions.normal.Attack
import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.{ActionException, PotionException, PotionInventoryException, TargetException}
import model.items.potion.{HealingPotion, IPotion, MagicForcePotion, ManaPotion, StrengthPotion}
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.panel.{IPanel, Panel}
import munit.FunSuite

import scala.collection.mutable

class ConsumePotionTest extends FunSuite {

  //pociones de cura
  var heal1: IPotion=_
  var heal2: IPotion=_
  var heal3: IPotion=_
  var heal4: IPotion=_
  var heal5: IPotion=_

  //pociones de endurecer
  var strength1: IPotion=_
  var strength2: IPotion=_
  var strength3: IPotion=_
  var strength4: IPotion=_
  var strength5: IPotion=_

  //pociones de mana
  var ether1: IPotion=_
  var ether2: IPotion=_
  var ether3: IPotion=_
  var ether4: IPotion=_
  var ether5: IPotion=_
  var ether6: IPotion=_

  //pociones de fuerza magica
  var focusPot: IPotion=_
  var focusPot2: IPotion=_
  var focusPot3: IPotion=_

  //personajes y enemigos
  var vivi: IMagicChar = _
  var garnet: IMagicChar = _
  var steiner: IPlayableCharacter = _
  var zidane: IPlayableCharacter = _
  var serah: IPlayableCharacter = _
  var xemnas: INpc = _


  //arma
  var wandVivi: IMagicWeapon = _
  var staffGarnet: IMagicWeapon=_

  //Acciones
  var tomarPocion: IAction=_
  var attack: IAction=_
  var trueno: IAction=_
  var comet: IAction=_
  var purification: IAction=_

  //panel
  var panel: IPanel=_

  override def beforeEach(context: BeforeEach): Unit = {
    heal1 = new HealingPotion("heal", "heal1")
    heal2 = new HealingPotion("heal", "heal2")
    heal3 = new HealingPotion("heal", "heal3")
    heal4 = new HealingPotion("heal", "heal4")
    heal5 = new HealingPotion("heal", "heal5")

    strength1 = new StrengthPotion("strength", "strength1")
    strength2 = new StrengthPotion("strength", "strength2")
    strength3 = new StrengthPotion("strength", "strength3")
    strength4 = new StrengthPotion("strength", "strength4")
    strength5 = new StrengthPotion("strength", "strength5")

    ether1 = new ManaPotion("ether", "ether1")
    ether2 = new ManaPotion("ether", "ether2")
    ether3= new ManaPotion("ether", "ether3")
    ether4=new ManaPotion("ether", "ether4")
    ether5=new ManaPotion("ether", "ether5")
    ether6=new ManaPotion("ether", "ether5")

    focusPot = new MagicForcePotion("focus", "focus1")
    focusPot2 = new MagicForcePotion("focus", "focus2")
    focusPot3 = new MagicForcePotion("focus", "focus3")

    wandVivi = new Wand("wand", "wandEpico", 15, 20, 100, vivi)
    staffGarnet= new Staff("staff", "staffEpico", 15, 20, 100, garnet)

    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 100, Some(wandVivi), mutable.Set(wandVivi), mutable.Set(heal1,strength1, ether1, focusPot, focusPot2, ether3))
    garnet = new WhiteMage("whiteMage", "garnet", 200, 10, 20, 100, Some(staffGarnet), mutable.Set(staffGarnet), mutable.Set(heal2,strength2, ether2, focusPot3))
    steiner = new Knight("knight", "steiner", 400, 70, 50,  None, mutable.Set(), mutable.Set(heal3,strength3, ether5))
    zidane = new Thief("thief", "zidane", 200, 30, 50,  None, mutable.Set(), mutable.Set(heal4,strength4, ether4))
    serah = new Archer("archer", "serah", 300, 30, 50,  None, mutable.Set(), mutable.Set(heal5,strength5, ether6))
    xemnas = new Enemy("enemy", "xemnas", 300, 100, 10, 30)
    wandVivi.setOwner(vivi)

    attack= new Attack("atacar")
    tomarPocion= new ConsumePotion("tomar pocion", mutable.Set())
    trueno= new Thunder("trueno")
    comet=new Comet("comet")
    purification=new Purification("purificar")


    panel=new Panel("panel1", 1,1)
    panel.addUnit(xemnas)


  }
  test("mago negro puede tomar de las 4 tipos pociones"){
    xemnas.doAction(attack, vivi) // xemnas ataca a vivi y le hace 100-10 de daño
    vivi.doAction(tomarPocion, heal1) //vivi se toma su pocion heal1 y recupera 40 de hp
    assertEquals(vivi.getHp, 150)
    vivi.doAction(tomarPocion, strength1) //vivi se toma su pocion de endurecer
    assertEquals(vivi.getDefense, 11)
    vivi.doAction(tomarPocion, focusPot) //vivi se toma su pocion de fuerza magica
    vivi.doAction(trueno, xemnas) //vivi le hace un daño amplificado de 150hp a xemnas (en vez de 100)
    assertEquals(xemnas.getHp, 150)
    vivi.doAction(tomarPocion, ether1) //vivi se toma la pocion de mana y recupera 30 de mana pues (el 30% de 100mp es 30 mp)
    assertEquals(vivi.getMp, 100)
    vivi.doAction(tomarPocion, focusPot2) //vivi se toma otra pocion de fuerza magica
    vivi.doAction(comet,panel) //vivi tira cometa sobre el panel donde esta xemnas y le hace 150 de daño
    assertEquals(xemnas.getHp,0)
    vivi.doAction(tomarPocion,ether3) //se toma ether y recupera 30 de mp
    assertEquals(vivi.getMp, 80)
    assertEquals(vivi.getPotionInventory, mutable.Set())
  }

  test("mago blanco puede tomar de 4 tipos de pociones"){
    xemnas.doAction(attack, garnet)
    garnet.doAction(tomarPocion, heal2)
    assertEquals(garnet.getHp, 150)
    garnet.setMp(50)
    garnet.doAction(tomarPocion,ether2)
    assertEquals(garnet.getMp,80)
    garnet.doAction(tomarPocion, strength2)
    assertEquals(garnet.getDefense, 11)
    garnet.doAction(tomarPocion, focusPot3)
    garnet.doAction(purification,xemnas)
    assertEquals(xemnas.getHp,158)
    assertEquals(garnet.getPotionInventory, mutable.Set())
  }

  test("caballero puede tomar pociones de endurecer y cura"){
    xemnas.doAction(attack, steiner)
    steiner.doAction(tomarPocion, heal3)
    assertEquals(steiner.getHp,400)
    steiner.doAction(tomarPocion, strength3)
    assertEquals(steiner.getDefense, 80)
  }

  test("ladron puede tomar pociones de endurecer y cura") {
    xemnas.doAction(attack, zidane)
    zidane.doAction(tomarPocion, heal4)
    assertEquals(zidane.getHp, 170)
    zidane.doAction(tomarPocion, strength4)
    assertEquals(zidane.getDefense, 34)
  }

  test("arquero puede tomar pociones de endurecer y cura") {
    xemnas.doAction(attack, serah)
    serah.doAction(tomarPocion, heal5)
    assertEquals(serah.getHp, 290)
    serah.doAction(tomarPocion, strength5)
    assertEquals(serah.getDefense, 34)
  }

  test("un personaje no puede consumir un panel como si fuera una pocion"){
    intercept[TargetException](zidane.doAction(tomarPocion, panel))
    intercept[TargetException](steiner.doAction(tomarPocion, panel))
    intercept[TargetException](serah.doAction(tomarPocion, panel))
    intercept[TargetException](vivi.doAction(tomarPocion, panel))
    intercept[TargetException](garnet.doAction(tomarPocion, panel))
  }

  test("no se puede consumir un arma como si fuera una pocion"){
    intercept[TargetException](zidane.doAction(tomarPocion, wandVivi))
    intercept[TargetException](steiner.doAction(tomarPocion, wandVivi))
    intercept[TargetException](serah.doAction(tomarPocion, wandVivi))
    intercept[TargetException](vivi.doAction(tomarPocion, wandVivi))
    intercept[TargetException](garnet.doAction(tomarPocion, wandVivi))
  }

  test("no se puede consumir un personaje como si fuera una pocion"){
    intercept[TargetException](zidane.doAction(tomarPocion, zidane))
    intercept[TargetException](steiner.doAction(tomarPocion, zidane))
    intercept[TargetException](serah.doAction(tomarPocion, zidane))
    intercept[TargetException](vivi.doAction(tomarPocion, zidane))
    intercept[TargetException](garnet.doAction(tomarPocion, zidane))
  }

  test("personajes fisicos no pueden tomar pociones magicas"){
    intercept[PotionException](zidane.doAction(tomarPocion, ether4))
    intercept[PotionException](steiner.doAction(tomarPocion, ether5))
    intercept[PotionException](serah.doAction(tomarPocion, ether6))
  }

  test("no se pueden tomar pociones que no estan en el inventario"){
    intercept[PotionInventoryException](zidane.doAction(tomarPocion, heal1))
    intercept[PotionInventoryException](zidane.doAction(tomarPocion, strength1))
    intercept[PotionInventoryException](vivi.doAction(tomarPocion,ether4))
    intercept[PotionInventoryException](vivi.doAction(tomarPocion,focusPot3))
  }

  test("un enemigo no puede tomar pociones"){
    intercept[ActionException](xemnas.doAction(tomarPocion, ether2))
  }



}
