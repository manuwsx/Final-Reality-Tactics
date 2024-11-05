package model.items

import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import munit.FunSuite
import model.items.IItems
import model.items.potion.{HealingPotion, IPotion, MagicForcePotion, ManaPotion, StrengthPotion}
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.items.weapon.physical.{Bow, Dagger, IPhysicalWeapon, Sword}
import util.SprayJson.JsObj
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable

class ItemsTest extends FunSuite {

  //personajes
  var vivi: IPlayableCharacter = _
  var garnet: IPlayableCharacter = _
  var steiner: IPlayableCharacter = _
  var zidane: IPlayableCharacter = _
  var serah: IPlayableCharacter = _


  //armas
  var wandVivi: IMagicWeapon = _
  var staffGarnet: IMagicWeapon = _
  var ultimaWeapon: IPhysicalWeapon = _
  var orichalcon: IPhysicalWeapon = _
  var moguri: IPhysicalWeapon = _




  //pociones
  var elixir: IPotion = _
  var focusPotion: IPotion=_
  var endurecer: IPotion = _
  var ether: IPotion=_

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





    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi), mutable.Set(ether))
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet),mutable.Set(focusPotion))
    steiner = new Knight("knight", "steiner", 400, 70, 50, Some(ultimaWeapon), mutable.Set(ultimaWeapon), mutable.Set(elixir))
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon), mutable.Set())
    serah = new Archer("archer", "serah", 300, 30, 50, Some(moguri), mutable.Set(moguri),mutable.Set())
  }

  test("una pocion debe tener un nombre (getName)"){
    assertEquals(elixir.getName, "elixir")
    assertNotEquals(focusPotion.getName, "panacea") //falso pq focuspotion se llama focus
    assertEquals(endurecer.getName, "endurecer")
    assertNotEquals(ether.getName, "hola") //falso pq ether se llama ether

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
    assertEquals(wandVivi.getOwner, garnet)
  }

  test("test getOwner de weapons"){
    wandVivi.setOwner(vivi)
    assertEquals(wandVivi.getOwner, vivi)
    assertNotEquals(wandVivi.getOwner, serah)
  }

  test("un arma debe tener un nombre, puntos de ataque, peso y un dueno (getName, getAtk, getWeight, getOwner, setOwner)") {
    wandVivi.setOwner(vivi)
    ultimaWeapon.setOwner(steiner)
    //name
    assertEquals(ultimaWeapon.getName, "UltimaWeapon")
    assertEquals(wandVivi.getName, "wandEpico")
    //atk
    assertNotEquals(orichalcon.getAtk, 999) //falso pq orichalcon tiene 200 de atk
    assertEquals(staffGarnet.getAtk, 10)
    //peso
    assertEquals(moguri.getWeight, 20)
    assertEquals(wandVivi.getWeight, 20)
    //dueño
    assertEquals(wandVivi.getOwner, vivi)
    assertEquals(ultimaWeapon.getOwner, steiner)
  }

  test("un arma magica debe tener puntos de ataque magico (getMagicAtk)"){
    assertEquals(wandVivi.getMagicAtk,50)
    assertNotEquals(staffGarnet.getMagicAtk,999)
    assertEquals(orichalcon.getMagicAtk,0)

  }

  test("getter id de armas"){
    assertEquals(ultimaWeapon.id, "sword")
    assertEquals(staffGarnet.id, "staff")
  }

  test("toJson de armas") {
    assertEquals(orichalcon.toJson, JsObj(
      "id" -> "dagger",
      "name" -> "orichalcon"
    ))

    assertEquals(wandVivi.toJson, JsObj(
      "id" -> "wand",
      "name" -> "wandEpico"
    ))
  }
  

}
