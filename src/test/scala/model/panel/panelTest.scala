package model.panel

import model.playableCharacter.{archer, thief}
import model.utilizables.{bow, dagger}
import munit.FunSuite

import scala.collection.mutable

class panelTest extends FunSuite {

  var panel1: panel =_
  var panel2: panel =_
  var panel3: panel =_

  //para crear personajes
  var zidane: thief = _
  var orichalcon: dagger = _
  var serah: archer = _
  var moguri: bow = _

  override def beforeEach(context: BeforeEach): Unit = {

    //personaje que está en un panel
    orichalcon = new dagger("dagger", "orichalcon", 200, 20, zidane)
    zidane = new thief("thief", "setzer.gif", "zidane", 200, 30, 50, orichalcon, Set(orichalcon))

    moguri = new bow("bow", "moguri", 30, 20, serah)
    serah = new archer("archer", "terra.gif", "serah", 300, 30, 50, moguri, Set(moguri))

    panel1= new panel("p1", 1,1, mutable.Set(panel2))
    panel2= new panel("p2", 1,2, mutable.Set(panel1))
    panel3= new panel("p3", 13,27, mutable.Set())

  }




  test("un panel debe tener coordenadas x,y"){
    assertEquals(panel1.x,1)
    assertEquals(panel2.y,2)
    assertNotEquals(panel1.y,panel2.y)
  }

  test("un panel debe tener una lista de unidades"){
    panel1.addUnit(zidane)
    panel2.addUnit(serah)
    assertEquals(panel1.unitList.contains(zidane), true) //zidane esta en el panel 1
    assertNotEquals(panel1.unitList.contains(serah), true) //serah no esta en el panel1
    assertEquals(panel2.unitList.contains(serah), true) //serah esta en el panel 2
  }

  test("un panel reconoce sus paneles adyacentes"){
    assertEquals(panel2.isNextTo(panel1), true) //panel2 es adyacente a panel1
    assertEquals(panel1.isNextTo(panel3), false) //panel 3 no es adyacente a panel1


  }



}
