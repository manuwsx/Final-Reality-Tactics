package model.panel

import model.character.{Archer, Thief}
import model.usables.{Bow, Dagger}
import munit.FunSuite
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal
import util.SprayJson.given_Conversion_Int_JsVal
import scala.collection.mutable


class PanelTest extends FunSuite {

  var panel1: Panel =_
  var panel2: Panel =_
  var panel3: Panel =_

  //para crear personajes
  var zidane: Thief = _
  var orichalcon: Dagger = _
  var serah: Archer = _
  var moguri: Bow = _

  override def beforeEach(context: BeforeEach): Unit = {

    //personaje que está en un panel
    orichalcon = new Dagger("dagger", "orichalcon", 200, 20, zidane)
    zidane = new Thief("thief", "zidane", 200, 30, 50, orichalcon, mutable.Set(orichalcon))

    moguri = new Bow("bow", "moguri", 30, 20, serah)
    serah = new Archer("archer", "serah", 300, 30, 50, moguri, mutable.Set(moguri))

    panel1= new Panel("p1", 1,1)
    panel2= new Panel("p2", 1,2)
    panel3= new Panel("p3", 13,27)

  }




  test("un panel debe tener coordenadas x,y ie tests de getX y getY"){
    assertEquals(panel1.getX,1)
    assertEquals(panel2.getY,2)
    assertNotEquals(panel1.getX,panel2.getY)
  }



  test("test addUnit"){
    panel1.addUnit(serah)
    assertEquals(panel1.unitList.contains(serah), true)
  }

  test("test removeUnit"){
    panel1.addUnit(serah)
    panel1.addUnit(zidane)
    panel1.removeUnit(serah)
    assertEquals(panel1.unitList.contains(serah), false)
  }

  test("un panel debe tener una lista de unidades"){
    panel1.addUnit(zidane)
    panel2.addUnit(serah)
    assertEquals(panel1.unitList.contains(zidane), true) //zidane esta en la lista de unidades del panel 1
    assertNotEquals(panel1.unitList.contains(serah), true) //serah no esta en en la lista de unidades del panel1
    assertEquals(panel2.unitList.contains(serah), true) //serah esta en en la lista de unidades del panel 2
  }

  test("test getUnitList") {
    assertEquals(panel1.getUnitList, mutable.Set())
    panel3.addUnit(zidane)
    assertEquals(panel3.getUnitList, mutable.Set(zidane))
  }


  test("test addSidePanels"){
    panel1.addSidePanel(panel2)
    assertEquals(panel1.sidePanels.contains(panel2), true )
  }

  test("un panel reconoce sus paneles adyacentes, ie test isAdjacent"){
    panel1.addSidePanel(panel2)
    panel2.addSidePanel(panel1)
    assertEquals(panel2.isAdjacent(panel1), true) //panel2 es adyacente a panel1
    assertEquals(panel1.isAdjacent(panel3), false) //panel 3 no es adyacente a panel1
  }

  test("test getSidePanels"){
    assertEquals(panel1.getSidePanels,mutable.Set())
    panel1.addSidePanel(panel2)
    assertEquals(panel1.getSidePanels, mutable.Set(panel2))
    assertNotEquals(panel1.getSidePanels,mutable.Set(panel3))
  }

  test("test getter id"){
    assertEquals(panel1.id, "p1")
    assertNotEquals(panel2.id, "p434242")
  }

  test("test toJson"){
    panel1.addUnit(zidane)
    assertEquals(panel1.toJson, JsObj(
      "id" -> "p1",
      "x" -> "1",
      "y" -> "1",
      "storage" -> JsArr(JsObj( //test para personaje fisico
        "id" -> "thief",
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> "zidane"),
          JsObj("name" -> "hp", "value" -> "200"),
          JsObj("name" -> "atk", "value" -> "200"),
          JsObj("name" -> "def", "value" -> "30")

        ),
        "img" -> "zidane.gif"
      ))
    )
    )
  }
}
