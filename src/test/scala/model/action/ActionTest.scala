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
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon), mutable.Set())
    orichalcon.setOwner(zidane)
    ultimaWeapon.setOwner(zidane)


    atacar= new Attack("atacar")
    moverse= new Move("moverse")
    trueno= new Thunder("rayo")
    cometa= new Comet("meteoro")
    curar= new Heal("cura")
    purificar= new Purification("purificar")
    tomarPocion= new ConsumePotion("tomarPocion", mutable.Set(elixir))
    equiparArma= new EquipWeapon("equiparArma", mutable.Set(orichalcon))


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
    assertEquals(cometa.id, "3")
    assertEquals(trueno.id, "6")
  }

  test("toJson de actions con utilizables"){
    assertEquals(equiparArma.toJson, JsObj(
      "id" -> "4",
      "action" -> "category→EquipWeapon",
      "targets" -> JsArr(JsObj(
        "id" -> "dagger",
        "name" -> "orichalcon"
      ))
    ) )
    assertEquals(tomarPocion.toJson, JsObj(
      "id" -> "5",
      "action" -> "category→DrinkPotion",
      "targets" -> JsArr(JsObj(
        "id" -> "potion",
        "name" -> "elixir"
      ))
    ))

  }

  test("test toJson de acciones sin utilizable"){
    assertEquals(purificar.toJson, JsObj(
      "id" -> "8",
      "action" -> "magic→purificar"
    ))

    assertEquals(moverse.toJson, JsObj(
      "id" -> "2",
      "action" -> "Attack/Move→moverse"
    ))

  }

  
}
