package model.utilizables

import munit.FunSuite
import model.utilizables.{IUsables, Sword, Dagger, Bow, Staff, Wand, HealingPotion, StrengthPotion,MagicForcePotion,ManaPotion}
import model.character.{IPlayableCharacter, BlackMage, WhiteMage, Knight, Thief, Archer}

class utilizablesTest extends FunSuite {

  //personajes
  var vivi: BlackMage = _
  var garnet: WhiteMage = _
  var steiner: Knight = _
  var zidane: Thief = _
  var serah: Archer = _

  //armas
  var wandVivi: Wand = _
  var staffGarnet: Staff = _
  var ultimaWeapon: Sword = _
  var orichalcon: Dagger = _
  var moguri: Bow = _

  //pociones
  var elixir: HealingPotion = _
  var focusPotion: MagicForcePotion=_
  var endurecer: StrengthPotion = _
  var ether: ManaPotion=_

  override def beforeEach(context: BeforeEach): Unit = {
    //pociones
    elixir = new HealingPotion("elixir", "pot1")
    focusPotion = new MagicForcePotion("focus", "pot2")
    endurecer = new StrengthPotion("endurecer", "pot3")
    ether = new ManaPotion("ether", "pot4")

    //armas
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 50, vivi)
    staffGarnet = new Staff("staff", "staffEpico", 10, 20, 30, garnet)
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, steiner)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    moguri = new Bow("bow", "moguri", 30, 20, serah)


    vivi = new BlackMage("blackMage", "setzer.gif", "vivi", 200, 10, 20, 500, wandVivi, Set(wandVivi, ether))
    garnet = new WhiteMage("whiteMage", "terra.gif", "garnet", 150, 10, 20, 500, staffGarnet, Set(staffGarnet, focusPotion))
    steiner = new Knight("knight", "relm.gif", "steiner", 400, 70, 50, ultimaWeapon, Set(ultimaWeapon, elixir))
    zidane = new Thief("thief", "setzer.gif", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))
    serah = new Archer("archer", "terra.gif", "serah", 300, 30, 50, moguri, Set(moguri))

  }

  test("una pocion debe tener un nombre"){
    assertEquals(elixir.name, "elixir")
    assertNotEquals(focusPotion.name, "panacea") //falso pq focuspotion se llama focus
    assertEquals(endurecer.name, "endurecer")
    assertNotEquals(ether.name, "hola") //falso pq ether se llama ether

  }

  test("un arma debe tener un nombre, puntos de ataque, peso y un dueno") {
    assertEquals(ultimaWeapon.name, "UltimaWeapon")
    assertNotEquals(orichalcon.atk, 999) //falso pq orichalcon tiene 200 de atk
    assertEquals(wandVivi.weight, 20)
    //assert(serah.equals(moguri.owner)) el dueño de moguri es serah     TODO
    //assertNotEquals(staffGarnet.owner, zidane) //el dueño de staff garnet no es zidane  TODO
  }
}
