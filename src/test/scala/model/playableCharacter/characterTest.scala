package model.playableCharacter

import munit.FunSuite
import model.utilizables.{IUtilizables, sword, dagger, bow, staff, wand, healingPotion}
import model.playableCharacter.{IPlayableCharacter, blackMage,whiteMage,knight,thief,archer}

class characterTest extends FunSuite {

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

  override def beforeEach(context: BeforeEach): Unit = {
    //pociones
    elixir = new healingPotion("elixir", "potion")

    //armas
    wandVivi = new wand("wand", "wandEpico", 15, 20, 50, vivi)
    staffGarnet = new staff("staff", "staffEpico", 10, 20, 30, garnet)
    ultimaWeapon = new sword("sword", "UltimaWeapon", 100, 40, steiner)
    orichalcon = new dagger("dagger", "orichalcon", 200, 20, zidane)
    moguri = new bow("bow", "moguri", 30, 20, serah)


    vivi = new blackMage("blackMage", "setzer.gif", "vivi", 200, 10, 20, 500, wandVivi, Set(wandVivi))
    garnet = new whiteMage("whiteMage", "terra.gif", "garnet", 150, 10, 20, 500, staffGarnet, Set(staffGarnet))
    steiner = new knight("knight", "relm.gif", "steiner", 400, 70, 50, ultimaWeapon, Set(ultimaWeapon, elixir))
    zidane = new thief("thief", "setzer.gif", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))
    serah = new archer("archer", "terra.gif", "serah", 300, 30, 50, moguri, Set(moguri))
  }

  test("Un personaje debe tener nombre, hp, defensa, peso") {
    assertEquals(steiner.hp, 400) //steiner tiene 400 de hp
    assertEquals(vivi.name, "vivi") //vivi se llama vivi
    assertNotEquals(zidane.defense, 40) //deberia dar falso ya que zidane tiene 30 de defensa
    assertNotEquals(serah.weight, 70) //deberia ser falso ya que serah pesa 50
  }

  test("un personaje magico debe tener puntos de mana") {
    assertEquals(vivi.mp, 500) //vivi tiene 500 de mp
    assertNotEquals(garnet.mp, 999) //falso pues garnet tiene 500 de mp
  }

  test("un personaje debe tener un slot de arma") {
    assertEquals(zidane.weaponSlot, orichalcon) //zidane tiene a orichalcon
    assertNotEquals(serah.weaponSlot, ultimaWeapon) //serah no tiene a ultima weapon

  }

  test("un personaje debe tener un inventario de utilizables"){
    assertEquals(steiner.inventory contains elixir, true) //steiner tiene un elixir en su inventario
    assertEquals(steiner.inventory contains wandVivi, false) //steiner no tiene wandVivi en su inventario
  }

}

