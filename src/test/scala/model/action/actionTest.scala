package model.action

import model.actions.{attack, comet, consumePotion, equipWeapon, heal, move, purification, thunder}
import model.playableCharacter.thief
import model.utilizables.{dagger, healingPotion}
import munit.FunSuite

import scala.collection.mutable

class actionTest extends FunSuite {

  var atacar: attack=_
  var moverse: move=_
  var trueno: thunder=_
  var cometa: comet=_
  var curar: heal=_
  var purificar: purification=_
  var tomarPocion: consumePotion=_
  var equiparArma: equipWeapon=_

  var elixir: healingPotion=_
  var zidane: thief=_
  var orichalcon: dagger=_

  override def beforeEach(context: BeforeEach): Unit = {

    elixir = new healingPotion("elixir", "potion")
    orichalcon = new dagger("dagger", "orichalcon", 200, 20, zidane)
    zidane = new thief("thief", "setzer.gif", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))


    atacar= new attack("atacar", "attack1")
    moverse= new move("moverse", "move1")
    trueno= new thunder("rayo", "thunder1")
    cometa= new comet("meteorooooo", "comet1")
    curar= new heal("curaa", "heal1")
    purificar= new purification("purificar", "purification1")
    tomarPocion= new consumePotion("tomarPocion", "consumePotion1", mutable.Set(elixir))
    equiparArma= new equipWeapon("equiparArma", "equipWeapon1", mutable.Set(orichalcon))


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
