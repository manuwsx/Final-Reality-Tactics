package model.turn

import model.character.npc.{Enemy, INpc}
import model.character.playable.IPlayableCharacter
import model.character.playable.physical.{Knight, Thief}
import model.items.potion.{HealingPotion, IPotion}
import model.items.weapon.IWeapon
import model.items.weapon.physical.{Dagger, Sword}
import munit.FunSuite

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer

class TurnSchedulerTest extends FunSuite {


  //weapons
  var orichalcon: IWeapon = _
  var ultimaWeapon: IWeapon = _

  //items
  var elixir: IPotion = _

  //characters
  var zidane: IPlayableCharacter = _
  var steiner: IPlayableCharacter=_
  var xemnas: INpc=_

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
    zidane = new Thief("thief", "zidane", 200, 30, 50, Some(orichalcon), mutable.Set(orichalcon),mutable.Set())
    steiner = new Knight("knight", "steiner", 400, 70, 70, Some(ultimaWeapon), mutable.Set(ultimaWeapon), mutable.Set(elixir))
    xemnas= new Enemy("enemy", "xemnas", 300, 50, 50 ,30)

    //turnScheduler
    atb= new TurnScheduler
  }

  test("Se debe poder añadir y quitar unidades al programador de turnos (addUnit, removeUnit, getActionBars, getMaxActionBars)"){
    atb.addUnit(zidane)
    atb.addUnit(steiner)
    atb.addUnit(xemnas)
    assertEquals(atb.getActionBars.contains(zidane), true)
    assertEquals(atb.getMaxActionBars.contains(zidane), true)
    assertEquals(atb.getActionBars.contains(xemnas), true)
    assertEquals(atb.getMaxActionBars.contains(xemnas), true)
    atb.removeUnit(steiner)
    assertEquals(atb.getActionBars.contains(steiner), false)
    assertEquals(atb.getMaxActionBars.contains(steiner), false)
  }

  test("El programador debe poder llevar registro de la barra de acción que llevan las unidades en batalla (getCharActionBar)"){
    atb.addUnit(zidane)
    atb.addUnit(steiner)
    atb.addUnit(xemnas)
    assertEquals(atb.getCharActionBar(zidane), 0.0) //todos parten con la barra de accion vacia
    assertEquals(atb.getCharActionBar(steiner),0.0)
    assertEquals(atb.getCharActionBar(xemnas), 0.0)
  }

  test("El programador debe poder calcular el máximo de la barra de acción de todas las unidades (getCharMaxActionBar)"){
    atb.addUnit(zidane) //deberia tener barra de accion maxima 60
    atb.addUnit(steiner) //deberia tener barra de accion maxima 90
    atb.addUnit(xemnas) //deberia tener barra de accion maxima 30
    assertEquals(atb.getCharMaxActionBar(zidane), 60.0)
    assertEquals(atb.getCharMaxActionBar(xemnas), 30.0)
  }

  test("el programador debe poder aumentar simultáneamente la barra de acción de todas las unidades en batalla en una cantidad arbitraria(increaseAll)") {
    atb.addUnit(zidane)
    atb.addUnit(steiner)
    atb.addUnit(xemnas)
    atb.increaseAll(25)
    assertEquals(atb.getCharActionBar(zidane), 25.0)
    assertEquals(atb.getCharActionBar(steiner), 25.0)
    assertEquals(atb.getCharActionBar(xemnas), 25.0)
  }

  test("El programador debe poder reiniciar la barra de acción de cada unidad (resetActionBar)" ){
    atb.addUnit(zidane)
    atb.addUnit(xemnas)
    atb.increaseAll(50)
    atb.resetActionBar(zidane)
    atb.resetActionBar(xemnas)
    assertEquals(atb.getCharActionBar(zidane),0.0)
    assertEquals(atb.getCharActionBar(xemnas),0.0)
  }



  test("El programador debe ser capaz de señalar si una unidad completó su barra de acción. (filledActionBar)"){
    atb.addUnit(zidane) //deberia tener barra de accion maxima 60
    atb.addUnit(steiner) //deberia tener barra de accion maxima 90
    atb.addUnit(xemnas) //deberia tener barra de accion maxima 30
    atb.increaseAll(40)
    assertEquals(atb.filledActionBar(xemnas), true) //xemnas tiene 40 en la barra de accion
    assertEquals(atb.filledActionBar(steiner), false) //steiner tiene 40 en la barra de accion
  }

  test("El programador debe ser capaz de entregar todas las unidades que completaron su barra de acción en orden(allReadyUnits)"){
    atb.addUnit(zidane) //deberia tener barra de accion maxima 60
    atb.addUnit(steiner) //deberia tener barra de accion 90
    atb.addUnit(xemnas) //deberia tener barra de accion 30
    atb.increaseAll(70)
    assertEquals(atb.allReadyUnits, ArrayBuffer(xemnas, zidane)) //Los personajes estan ordenados de mayor a menor en el arrayBuffer
  }

  test("El programador debe señalar a una única unidad a la que le corresponde el turno. (nextUnit)"){
    atb.addUnit(zidane) //deberia tener barra de accion maxima 60
    atb.addUnit(steiner) //deberia tener barra de accion 90
    atb.addUnit(xemnas) //deberia tener barra de accion 30
    atb.increaseAll(70)
    assertEquals(atb.nextUnit.get, xemnas) //xemnas pues tiene la barra mas llena
  }

  test("El programador debe señalar a una única unidad a la que le corresponde el turno parte 2. (nextUnit)") {
    atb.addUnit(zidane) //deberia tener barra de accion maxima 60
    atb.addUnit(steiner) //deberia tener barra de accion 90
    atb.addUnit(xemnas) //deberia tener barra de accion 30
    atb.increaseAll(20.0)
    assertEquals(atb.nextUnit, None) //xemnas pues tiene la barra mas llena
  }

}
