package model.turn

import model.character.npc.Enemy
import model.character.playable.physical.{Knight, Thief}
import model.items.potion.HealingPotion
import model.items.weapon.{Dagger, Sword}
import munit.FunSuite

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

class TurnSchedulerTest extends FunSuite {


  //weapons
  var orichalcon: Dagger = _
  var ultimaWeapon: Sword = _

  //items
  var elixir: HealingPotion = _

  //characters
  var zidane: Thief = _
  var steiner: Knight=_
  var xemnas: Enemy=_

  //turnScheduler
  var atb: TurnScheduler=_

  override def beforeEach(context: BeforeEach): Unit = {
    //items
    elixir = new HealingPotion("elixir", "potion")

    //weapons
    ultimaWeapon = new Sword("sword", "UltimaWeapon", 100, 40, steiner)
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    ultimaWeapon.setOwner(steiner)
    orichalcon.setOwner(zidane)

    //personajes
    zidane = new Thief("thief", "zidane", 200, 30, 50, orichalcon, mutable.Set(orichalcon))
    steiner = new Knight("knight", "steiner", 400, 70, 70, ultimaWeapon, mutable.Set(ultimaWeapon, elixir))
    xemnas= new Enemy("enemy", "xemnas", 300, 50, 50 ,30)

    //turnScheduler
    atb= new TurnScheduler
  }

  test("Se debe poder añadir y quitar unidades al programador de turnos (addUnit, removeUnit, getActionBars)"){
    atb.addUnit(zidane)
    atb.addUnit(steiner)
    atb.addUnit(xemnas)
    assertEquals(atb.getActionBars.contains(zidane), true)
    assertEquals(atb.getActionBars.contains(xemnas), true)
    atb.removeUnit(steiner)
    assertEquals(atb.getActionBars.contains(steiner), false)
  }

  test("El programador debe poder llevar registro de la barra de acción que llevan las unidades en batalla (getCharActionBar)"){
    atb.addUnit(zidane)
    atb.addUnit(steiner)
    atb.addUnit(xemnas)
    assertEquals(atb.getCharActionBar(zidane), 30)
    assertEquals(atb.getCharActionBar(steiner),0)
    assertEquals(atb.getCharActionBar(xemnas),70)
  }

  test("El programador debe poder calcular el máximo de la barra de acción de todas las unidades (maxActionBar)"){
    atb.addUnit(zidane) //deberia tener barra de accion 30
    atb.addUnit(steiner) //deberia tener barra de accion 0
    atb.addUnit(xemnas) //deberia tener barra de accion 70
    assertEquals(atb.maxActionBar, 70)
    assertNotEquals(atb.maxActionBar, 30)
  }

  test("El programador debe poder reiniciar la barra de acción de cada unidad (resetActionBar)" ){
    atb.addUnit(zidane) //deberia tener barra de accion 30
    atb.addUnit(xemnas) //deberia tener barra de accion 70
    atb.increaseAll(50)
    atb.resetActionBar(zidane)
    atb.resetActionBar(xemnas)
    assertEquals(atb.getCharActionBar(zidane),0)
    assertEquals(atb.getCharActionBar(xemnas),20)
  }

  test("el programador debe poder aumentar simultáneamente la barra de acción de todas las unidades en batalla en una cantidad arbitraria(increaseAll)"){
    atb.addUnit(zidane) //deberia tener barra de accion 30
    atb.addUnit(steiner) //deberia tener barra de accion 0
    atb.addUnit(xemnas) //deberia tener barra de accion 70
    atb.increaseAll(25)
    assertEquals(atb.getCharActionBar(zidane), 55)
    assertEquals(atb.getCharActionBar(steiner), 25)
    assertEquals(atb.getCharActionBar(xemnas), 95)
  }

  test("El programador debe ser capaz de señalar si una unidad completó su barra de acción. (filledActionBar)"){
    atb.addUnit(zidane) //deberia tener barra de accion 30
    atb.addUnit(steiner) //deberia tener barra de accion 0
    atb.addUnit(xemnas) //deberia tener barra de accion 70
    atb.increaseAll(40)
    assertEquals(atb.filledActionBar(xemnas), true) //xemnas tiene 110 en la barra de accion
    assertEquals(atb.filledActionBar(steiner), false) //steiner tiene 40 en la barra de accion
  }

  test("El programador debe ser capaz de entregar todas las unidades que completaron su barra de acción en orden(allReadyUnits)"){
    atb.addUnit(zidane) //deberia tener barra de accion 30
    atb.addUnit(steiner) //deberia tener barra de accion 0
    atb.addUnit(xemnas) //deberia tener barra de accion 70
    atb.increaseAll(70)
    assertEquals(atb.allReadyUnits, ArrayBuffer(xemnas, zidane)) //xemnas-140, zidane-100. Los personajes estan ordenados de mayor a menor en el arrayBuffer
  }

  test("El programador debe señalar a una única unidad a la que le corresponde el turno. (nextUnit)"){
    atb.addUnit(zidane) //deberia tener barra de accion 30
    atb.addUnit(steiner) //deberia tener barra de accion 0
    atb.addUnit(xemnas) //deberia tener barra de accion 70
    atb.increaseAll(70) //xemnas -> 140, steiner ->70, zidane -> 100
    assertEquals(atb.nextUnit, xemnas) //xemnas pues tiene la barra mas llena
  }

}
