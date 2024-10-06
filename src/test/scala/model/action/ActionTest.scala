package model.action

import model.actions.magic.{Comet, Heal, IMagicAction, Purification, Thunder}
import model.actions.normal.{Attack, INormalAction, Move}
import model.actions.item.{ConsumePotion, EquipWeapon}
import model.character.playable.IPlayableCharacter
import model.character.playable.physical.Thief
import model.items.potion.{HealingPotion, IPotion}
import model.items.weapon.IWeapon
import model.items.weapon.physical.{Dagger, Sword}
import munit.FunSuite
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable

class ActionTest extends FunSuite {

  var atacar: INormalAction=_
  var moverse: INormalAction=_
  var trueno: IMagicAction=_
  var cometa: IMagicAction=_
  var curar: IMagicAction=_
  var purificar: IMagicAction=_
  var tomarPocion: ConsumePotion=_
  var equiparArma: EquipWeapon=_

  var elixir: IPotion=_
  var zidane: IPlayableCharacter=_
  var orichalcon: IWeapon=_
  var ultimaWeapon: IWeapon=_

  override def beforeEach(context: BeforeEach): Unit = {

    elixir = new HealingPotion("elixir", "potion")
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    ultimaWeapon= new Sword("sword", "ultimaWeapon", 200, 200, zidane)
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon))
    orichalcon.setOwner(zidane)
    ultimaWeapon.setOwner(zidane)


    atacar= new Attack("atacar", "attack1")
    moverse= new Move("moverse", "move1")
    trueno= new Thunder("rayo", "thunder1")
    cometa= new Comet("meteoro", "comet1")
    curar= new Heal("cura", "heal1")
    purificar= new Purification("purificar", "purification1")
    tomarPocion= new ConsumePotion("tomarPocion", "consumePotion1", mutable.Set(elixir))
    equiparArma= new EquipWeapon("equiparArma", "equipWeapon1", mutable.Set(orichalcon))


  }

  test("una accion debe tener un nombre"){
    assertEquals(atacar.getName, "atacar")
    assertEquals(trueno.getName, "rayo")
    assertNotEquals(tomarPocion.getName, "holaaaa")
  }

  test("una accion que usa items debe tener una lista con los objetos que puede usar"){
    assertEquals(tomarPocion.getPotions.contains(elixir), true) //tomar pocion puede usar elixir
    assertEquals(equiparArma.getWeapons.contains(orichalcon), true) //equipar arma  puede equipar orichalcon
    assertEquals(equiparArma.getWeapons.contains(ultimaWeapon), false) //equipar arma no tiene a ultimaweapon como usable
  }

  test("test getter id"){
    assertEquals(cometa.id, "comet1")
    assertEquals(trueno.id, "thunder1")
  }

  test("toJson de actions con utilizables"){
    assertEquals(equiparArma.toJson, JsObj(
      "id" -> "equipWeapon1",
      "action" -> "category→EquipWeapon",
      "targets" -> JsArr(JsObj(
        "id" -> "dagger",
        "name" -> "orichalcon"
      ))
    ) )
    assertEquals(tomarPocion.toJson, JsObj(
      "id" -> "consumePotion1",
      "action" -> "category→DrinkPotion",
      "targets" -> JsArr(JsObj(
        "id" -> "potion",
        "name" -> "elixir"
      ))
    ))

  }

  test("test toJson de acciones sin utilizable"){
    assertEquals(purificar.toJson, JsObj(
      "id" -> "purification1",
      "action" -> "magic→purificar"
    ))

    assertEquals(moverse.toJson, JsObj(
      "id" -> "move1",
      "action" -> "Attack/Move→moverse"
    ))

  }

}
