package model.character

import model.actions.magic.{Heal, Thunder}
import model.character.playable.IPlayableCharacter
import model.character.playable.magic.{BlackMage, IMagicChar, WhiteMage}
import model.character.playable.physical.{Archer, IPhysChar, Knight, Thief}
import munit.FunSuite
import model.items.IItems
import model.items.potion.{HealingPotion, IPotion}
import model.items.weapon.magic.{IMagicWeapon, Staff, Wand}
import model.items.weapon.physical.{Bow, Dagger, IPhysicalWeapon, Sword}
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable

class CharacterTest extends FunSuite {

  //personajes
  var vivi: IMagicChar = _
  var garnet: IMagicChar = _
  var steiner: IPhysChar = _
  var zidane: IPhysChar = _
  var serah: IPhysChar = _
  var riku: IPhysChar=_
  var aqua: IMagicChar=_

  //armas
  var wandVivi: IMagicWeapon = _
  var staffGarnet: IMagicWeapon = _
  var ultimaWeapon: IPhysicalWeapon = _
  var orichalcon: IPhysicalWeapon = _
  var moguri: IPhysicalWeapon = _



  //pociones
  var elixir: IPotion = _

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
    vivi = new BlackMage("blackMage", "vivi", 200, 10, 20, 500, Some(wandVivi), mutable.Set(wandVivi),mutable.Set())
    garnet = new WhiteMage("whiteMage", "garnet", 150, 10, 20, 500, Some(staffGarnet), mutable.Set(staffGarnet), mutable.Set())
    steiner = new Knight("knight", "steiner", 400, 70, 50, Some(ultimaWeapon), mutable.Set(ultimaWeapon), mutable.Set(elixir))
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon),mutable.Set())
    serah = new Archer("archer",  "serah", 300, 30, 50, Some(moguri), mutable.Set(moguri),mutable.Set())
    riku= new Knight(charId = "knight2", name = "riku", hp = 800, defense = 40, weight = 70, weaponSlot = None, weaponInventory = mutable.Set(), potionInventory = mutable.Set())
    aqua=new BlackMage("aqua", "aqua", 150, 10, 20, 500, None, mutable.Set(), mutable.Set())


  }

  test("Un personaje debe tener nombre, hp, defensa y peso (getHp, setHP, getName, getDefense, getWeight)") {

    assertEquals(steiner.getHp, 400) //steiner tiene 400 de hp
    steiner.setHp(150)
    assertEquals(steiner.getHp, 150) //steiner tiene ahora 150 de hp
    assertEquals(vivi.getHp,200) //vivi tiene 200 de hp
    vivi.setHp(-220)
    assertEquals(vivi.getHp, 0) //vivi ahora tiene 0 de hp porque le hicieron mas daño que la vida que tiene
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
    assertEquals(vivi.getMp,400) //vivi ahora tiene 400 de mp
    vivi.setMp(-200)
    assertEquals(vivi.getMp,0) //vivi tiene mp 0 al intentar settear algo negativo
  }

  test("un personaje debe tener un slot de arma") {
    assertEquals(zidane.getWeaponSlot.get, orichalcon) //zidane tiene a orichalcon
    assertNotEquals(serah.getWeaponSlot.get, ultimaWeapon) //serah no tiene a ultima weapon
    assertEquals(vivi.getWeaponSlot.get, wandVivi)
    assertEquals(steiner.getWeaponSlot.get, ultimaWeapon)
    assertEquals(riku.getWeaponSlot, None)
  }

  test("getAtk"){
    assertEquals(riku.getAtk,0)
    assertEquals(vivi.getAtk,15)

  }

  test("un personaje debe tener un inventario de utilizables (en este caso lo separamas en 2, uno de armas y otro de pociones)"){
    assertEquals(steiner.getPotionInventory contains elixir, true) //steiner tiene un elixir en su inventario
    assertEquals(steiner.getWeaponInventory contains wandVivi, false) //steiner no tiene wandVivi en su inventario
    assertEquals(vivi.getWeaponInventory contains wandVivi, true)
    assertEquals(garnet.getWeaponInventory, mutable.Set(staffGarnet))
  }


  test("getter de weapons de personajes") {
    assertEquals(zidane.getWeaponSlot.get, orichalcon)
    assertNotEquals(garnet.getWeaponSlot.get, ultimaWeapon)
  }

  test("test getTotalWeight de playable chars"){
    assertEquals(steiner.getTotalWeight,50+(0.5*40))
    assertEquals(zidane.getTotalWeight,60.0)
    assertEquals(riku.getTotalWeight,70.0)
  }
  
  test("test getWeaponInventory y getPotionInventory"){
    assertEquals(steiner.getPotionInventory, mutable.Set(elixir))
    assertNotEquals(vivi.getWeaponInventory, mutable.Set(orichalcon))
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
        JsObj("name" -> "hp", "value" -> "300/300"),
        JsObj("name" -> "atk", "value" -> "30"),
        JsObj("name" -> "def", "value" -> "30")
        
      ),
      "img" -> "serah.gif"
    ))

    assertEquals(garnet.toJson,JsObj(
      "id" -> "whiteMage",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "garnet"),
        JsObj("name" -> "hp", "value" -> "150/150" ),
        JsObj("name" -> "atk", "value" -> "10"),
        JsObj("name" -> "def", "value" -> "10"),
        JsObj("name" -> "mp", "value" -> "500/500")
      ),
      "img" -> "garnet.gif"
    ) )

    assertEquals(aqua.toJson,JsObj(
      "id" -> "aqua",
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> "aqua"),
        JsObj("name" -> "hp", "value" -> "150/150" ),
        JsObj("name" -> "atk", "value" -> "0"),
        JsObj("name" -> "def", "value" -> "10"),
        JsObj("name" -> "mp", "value" -> "500/500")
      ),
      "img" -> "aqua.gif"
    ) )
  }

  test("getActions"){
    assertEquals(zidane.getActions.isEmpty, false)
    assertEquals(zidane.getActions contains new Heal("cura"), false)
    assertEquals(steiner.getActions.isEmpty, false)
    assertEquals(steiner.getActions contains new Heal("cura"), false)
    assertEquals(serah.getActions.isEmpty, false)
    assertEquals(serah.getActions contains new Heal("cura"), false)
    assertEquals(vivi.getActions.isEmpty, false)
    assertEquals(vivi.getActions contains new Heal("cura"), false)
    assertEquals(garnet.getActions.isEmpty, false)
    assertEquals(garnet.getActions contains new Thunder("trueno"), false)

  }
}

