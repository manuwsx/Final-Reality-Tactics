package model.character

import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import munit.FunSuite
import model.items.IItems
import model.items.potion.HealingPotion
import model.items.weapon.{Bow, Dagger, Staff, Sword, Wand}
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable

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

    //personajes
    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, wandVivi, mutable.Set(wandVivi))
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, staffGarnet, mutable.Set(staffGarnet))
    steiner = new Knight("knight", "steiner", 400, 70, 50, ultimaWeapon, mutable.Set(ultimaWeapon, elixir))
    zidane = new Thief("thief", "zidane", 200, 30, 50, orichalcon, mutable.Set(orichalcon))
    serah = new Archer("archer",  "serah", 300, 30, 50, moguri, mutable.Set(moguri))
  }

  test("Un personaje debe tener nombre, hp, defensa y peso (getHp, setHP, getName, getDefense, getWeight)") {

    assertEquals(steiner.getHp, 400) //steiner tiene 400 de hp
    steiner.setHp(150)
    assertEquals(steiner.getHp, 150)
    assertEquals(vivi.getHp,200)
    vivi.setHp(-200)
    assertEquals(vivi.getHp, 0)
    assertEquals(steiner.getName, "steiner")
    assertEquals(vivi.getName, "vivi") //vivi se llama vivi
    assertEquals(garnet.getDefense,10)
    assertNotEquals(zidane.getDefense, 40) //deberia dar falso ya que zidane tiene 30 de defensa
    assertNotEquals(serah.getWeight, 70) //deberia ser falso ya que serah pesa 50
    assertEquals(garnet.getWeight,20)
  }

  test("un personaje magico debe tener puntos de mana (getMp, setMp)") {
    assertEquals(vivi.getMp, 500) //vivi tiene 500 de mp
    assertNotEquals(garnet.getMp, 999) //falso pues garnet tiene 500 de mp
    vivi.setMp(400)
    assertEquals(vivi.getMp,400)
  }

  test("un personaje debe tener un slot de arma") {
    assertEquals(zidane.getWeaponSlot, orichalcon) //zidane tiene a orichalcon
    assertNotEquals(serah.getWeaponSlot, ultimaWeapon) //serah no tiene a ultima weapon
    assertEquals(vivi.getWeaponSlot, wandVivi)
    assertEquals(steiner.getWeaponSlot, ultimaWeapon)
  }

  test("un personaje debe tener un inventario de utilizables"){
    assertEquals(steiner.getInventory contains elixir, true) //steiner tiene un elixir en su inventario
    assertEquals(steiner.getInventory contains wandVivi, false) //steiner no tiene wandVivi en su inventario
    assertEquals(vivi.getInventory contains wandVivi, true)
    assertEquals(garnet.getInventory, mutable.Set(staffGarnet))
  }

  test("setWeapon de personajes"){
    zidane.setWeaponSlot(ultimaWeapon)
    assertEquals(zidane.getWeaponSlot, ultimaWeapon)
    vivi.setWeaponSlot(staffGarnet)
    assertEquals(vivi.getWeaponSlot, staffGarnet)
  }

  test("getter de weapons de personajes") {
    assertEquals(zidane.getWeaponSlot, orichalcon)
    assertNotEquals(garnet.getWeaponSlot, ultimaWeapon)
  }

  test("test getTotalWeight de playable chars"){
    assertEquals(steiner.getTotalWeight,50+40)
    assertNotEquals(zidane.getTotalWeight,80)
  }
  
  test("test getInventory"){
    assertEquals(steiner.getInventory, mutable.Set(ultimaWeapon,elixir))
    assertNotEquals(vivi.getInventory, mutable.Set(orichalcon))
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
        JsObj("name" -> "atk", "value" -> "30"),
        JsObj("name" -> "def", "value" -> "30")
        
      ),
      "img" -> "serah.gif"
    ))

    assertEquals(garnet.toJson,JsObj(
      "id" -> "whiteMage",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "garnet"),
        JsObj("name" -> "hp", "value" -> "150" ),
        JsObj("name" -> "atk", "value" -> "10"),
        JsObj("name" -> "def", "value" -> "10"),
        JsObj("name" -> "mp", "value" -> "500")
      ),
      "img" -> "garnet.gif"
    ) )
  }

  
}

