package model.character

import munit.FunSuite
import model.usables.{Bow, Dagger, HealingPotion, IUsables, Staff, Sword, Wand}
import model.character.{Archer, BlackMage, IPlayableCharacter, Knight, Thief, WhiteMage}
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

class CharacterTest extends FunSuite {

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

  override def beforeEach(context: BeforeEach): Unit = {
    //pociones
    elixir = new HealingPotion("elixir", "potion")

    //armas
    wandVivi = new Wand("wand", "wandEpico", 15, 20, 50, vivi)
    staffGarnet = new Staff("staff", "staffEpico", 10, 20, 30, garnet)
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, steiner)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    moguri = new Bow("bow", "moguri", 30, 20, serah)


    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, wandVivi, Set(wandVivi))
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, staffGarnet, Set(staffGarnet))
    steiner = new Knight("knight", "steiner", 400, 70, 50, ultimaWeapon, Set(ultimaWeapon, elixir))
    zidane = new Thief("thief", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))
    serah = new Archer("archer",  "serah", 300, 30, 50, moguri, Set(moguri))
  }

  test("Un personaje debe tener nombre, hp, defensa, peso") {
    assertEquals(steiner.hp, 400) //steiner tiene 400 de hp
    assertEquals(vivi.hp,200)
    assertEquals(steiner.name, "steiner")
    assertEquals(vivi.name, "vivi") //vivi se llama vivi
    assertEquals(garnet.defense,10)
    assertNotEquals(zidane.defense, 40) //deberia dar falso ya que zidane tiene 30 de defensa
    assertNotEquals(serah.weight, 70) //deberia ser falso ya que serah pesa 50
    assertEquals(garnet.weight,20)
  }

  test("un personaje magico debe tener puntos de mana") {
    assertEquals(vivi.mp, 500) //vivi tiene 500 de mp
    assertNotEquals(garnet.mp, 999) //falso pues garnet tiene 500 de mp
  }

  test("un personaje debe tener un slot de arma") {
    assertEquals(zidane.weaponSlot, orichalcon) //zidane tiene a orichalcon
    assertNotEquals(serah.weaponSlot, ultimaWeapon) //serah no tiene a ultima weapon
    assertEquals(vivi.weaponSlot, wandVivi)
    assertEquals(steiner.weaponSlot, ultimaWeapon)
  }

  test("un personaje debe tener un inventario de utilizables"){
    assertEquals(steiner.inventory contains elixir, true) //steiner tiene un elixir en su inventario
    assertEquals(steiner.inventory contains wandVivi, false) //steiner no tiene wandVivi en su inventario
    assertEquals(vivi.inventory contains wandVivi, true)
    assertEquals(garnet.inventory, Set(staffGarnet))
  }

  test("setWeapon de personajes"){
    zidane.setWeaponSlot(ultimaWeapon)
    assertEquals(zidane.weaponSlot, ultimaWeapon)
    vivi.setWeaponSlot(staffGarnet)
    assertEquals(vivi.weaponSlot, staffGarnet)
  }

  test("getter de weapons de personajes") {
    assertEquals(zidane.getWeaponSlot, orichalcon)
    assertNotEquals(garnet.getWeaponSlot, ultimaWeapon)
  }



  test("test getter id"){
    assertEquals(vivi.id,"blackMage")
    assertEquals(zidane.id, "thief")

  }

  test("test toJson de personajes"){
    assertEquals(serah.toJson, JsObj( //test para personaje fisico
      "id" -> "archer",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "serah"),
        JsObj("name" -> "hp", "value" -> "300"),
        JsObj("name" -> "def", "value" -> "30"),
        JsObj("name" -> "weight", "value" -> "50")
      ),
      "img" -> "serah.gif"
    ))

    assertEquals(garnet.toJson,JsObj(
      "id" -> "whiteMage",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "garnet"),
        JsObj("name" -> "hp", "value" -> "150" ),
        JsObj("name" -> "def", "value" -> "10"),
        JsObj("name" -> "weight", "value" -> "20"),
        JsObj("name" -> "mp", "value" -> "500")
      ),
      "img" -> "garnet.gif"
    ) )
  }

  
}

