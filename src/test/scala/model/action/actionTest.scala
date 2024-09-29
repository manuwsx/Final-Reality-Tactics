package model.action

import model.actions.{Attack, Comet, ConsumePotion, EquipWeapon, Heal, Move, Purification, Thunder}
import model.character.Thief
import model.utilizables.{Dagger, HealingPotion}
import munit.FunSuite

import scala.collection.mutable

class actionTest extends FunSuite {

  var atacar: Attack=_
  var moverse: Move=_
  var trueno: Thunder=_
  var cometa: Comet=_
  var curar: Heal=_
  var purificar: Purification=_
  var tomarPocion: ConsumePotion=_
  var equiparArma: EquipWeapon=_

  var elixir: HealingPotion=_
  var zidane: Thief=_
  var orichalcon: Dagger=_

  override def beforeEach(context: BeforeEach): Unit = {

    elixir = new HealingPotion("elixir", "potion")
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    zidane = new Thief("thief", "setzer.gif", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))


    atacar= new Attack("atacar", "attack1")
    moverse= new Move("moverse", "move1")
    trueno= new Thunder("rayo", "thunder1")
    cometa= new Comet("meteorooooo", "comet1")
    curar= new Heal("curaa", "heal1")
    purificar= new Purification("purificar", "purification1")
    tomarPocion= new ConsumePotion("tomarPocion", "consumePotion1", mutable.Set(elixir))
    equiparArma= new EquipWeapon("equiparArma", "equipWeapon1", mutable.Set(orichalcon))


  }

  test("una accion debe tener un nombre"){
    assertEquals(atacar.name, "atacar")
    assertEquals(trueno.name, "rayo")
    assertNotEquals(tomarPocion.name, "holaaaa")
  }

  test("una accion que usa items debe tener una lista con los objetos que puede usar"){
    assertEquals(tomarPocion.usables.contains(elixir), true) //tomar pocion puede usar elixir
    assertEquals(equiparArma.usables.contains(orichalcon), true) //equipar arma  puede equipar orichalcon
    assertEquals(equiparArma.usables.contains(elixir), false) //equipar arma no tiene a elixir como usable


  }

}
