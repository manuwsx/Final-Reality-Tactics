package model.utilizables

import munit.FunSuite
import model.utilizables.{IUtilizables, sword, dagger, bow, staff, wand, healingPotion, strengthPotion,magicForcePotion,manaPotion}
import model.playableCharacter.{IPlayableCharacter, blackMage, whiteMage, knight, thief, archer}

class utilizablesTest extends FunSuite {

  //personajes
  var vivi: blackMage = _
  var garnet: whiteMage = _
  var steiner: knight = _
  var zidane: thief = _
  var serah: archer = _

  //armas
  var wandVivi: wand = _
  var staffGarnet: staff = _
  var ultimaWeapon: sword = _
  var orichalcon: dagger = _
  var moguri: bow = _

  //pociones
  var elixir: healingPotion = _
  var focusPotion: magicForcePotion=_
  var endurecer: strengthPotion = _
  var ether: manaPotion=_

  override def beforeEach(context: BeforeEach): Unit = {
    //pociones
    elixir = new healingPotion("elixir", "pot1")
    focusPotion = new magicForcePotion("focus", "pot2")
    endurecer = new strengthPotion("endurecer", "pot3")
    ether = new manaPotion("ether", "pot4")

    //armas
    wandVivi = new wand("wand", "wandEpico", 15, 20, 50, vivi)
    staffGarnet = new staff("staff", "staffEpico", 10, 20, 30, garnet)
    ultimaWeapon = new sword("sword", "UltimaWeapon", 100, 40, steiner)
    orichalcon = new dagger("dagger", "orichalcon", 200, 20, zidane)
    moguri = new bow("bow", "moguri", 30, 20, serah)


    vivi = new blackMage("blackMage", "setzer.gif", "vivi", 200, 10, 20, 500, wandVivi, Set(wandVivi, ether))
    garnet = new whiteMage("whiteMage", "terra.gif", "garnet", 150, 10, 20, 500, staffGarnet, Set(staffGarnet, focusPotion))
    steiner = new knight("knight", "relm.gif", "steiner", 400, 70, 50, ultimaWeapon, Set(ultimaWeapon, elixir))
    zidane = new thief("thief", "setzer.gif", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))
    serah = new archer("archer", "terra.gif", "serah", 300, 30, 50, moguri, Set(moguri))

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
