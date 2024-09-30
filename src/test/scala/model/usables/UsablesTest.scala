package model.usables

import munit.FunSuite
import model.usables.{Bow, Dagger, HealingPotion, IUsables, MagicForcePotion, ManaPotion, Staff, StrengthPotion, Sword, Wand}
import model.character.{Archer, BlackMage, IPlayableCharacter, Knight, Thief, WhiteMage}
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

class UsablesTest extends FunSuite {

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


    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, wandVivi, Set(wandVivi, ether))
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, staffGarnet, Set(staffGarnet, focusPotion))
    steiner = new Knight("knight", "steiner", 400, 70, 50, ultimaWeapon, Set(ultimaWeapon, elixir))
    zidane = new Thief("thief", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))
    serah = new Archer("archer", "serah", 300, 30, 50, moguri, Set(moguri))

  }

  test("una pocion debe tener un nombre"){
    assertEquals(elixir.name, "elixir")
    assertNotEquals(focusPotion.name, "panacea") //falso pq focuspotion se llama focus
    assertEquals(endurecer.name, "endurecer")
    assertNotEquals(ether.name, "hola") //falso pq ether se llama ether

  }

  test("getter id de potions"){
    assertEquals(elixir.id,"pot1")
  }

  test("toJson de potions"){
    assertEquals(elixir.toJson, JsObj(
      "id" -> "pot1",
      "name" -> "elixir"
    ))
  }

  test("test setOwner de weapons"){
    wandVivi.setOwner(garnet)
    assertEquals(wandVivi.owner, garnet)
  }

  test("test getOwner de weapons"){
    wandVivi.setOwner(vivi)
    assertEquals(wandVivi.getOwner, vivi)
    assertNotEquals(wandVivi.owner, serah)
  }

  test("un arma debe tener un nombre, puntos de ataque, peso y un dueno") {
    wandVivi.setOwner(vivi)
    ultimaWeapon.setOwner(steiner)
    //name
    assertEquals(ultimaWeapon.name, "UltimaWeapon")
    assertEquals(wandVivi.name, "wandEpico")
    //atk
    assertNotEquals(orichalcon.atk, 999) //falso pq orichalcon tiene 200 de atk
    assertEquals(staffGarnet.atk, 10)
    //peso
    assertEquals(moguri.weight, 20)
    assertEquals(wandVivi.weight, 20)
    //dueño
    assertEquals(wandVivi.getOwner, vivi)
    assertEquals(ultimaWeapon.getOwner, steiner)
  }

  test("getter id de armas"){
    assertEquals(ultimaWeapon.id, "sword")
    assertEquals(staffGarnet.id, "staff")
  }

  test("toJson de armas"){
    assertEquals(orichalcon.toJson, JsObj(
      "id" -> "dagger",
      "name" -> "orichalcon"
    ))

    assertEquals(wandVivi.toJson,JsObj(
      "id" -> "wand",
      "name" -> "wandEpico"
    ))
  }

}
