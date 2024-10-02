package model.panel

import model.character.ICharacter
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal
import util.SprayJson.given_Conversion_Int_JsVal

import scala.collection.mutable





class Panel(val panelId: String, val x: Int, val y: Int) extends IPanel {
  //unitList es una lista que tiene a las unidades en el panel (es un set pq una unidad no puede repetirse en el mismo panel)
  //side panels es una lista que tiene a los paneles adyacentes (es un set pq un panel no puede ser 2 veces aledaño al mismo panel)

  var unitList: mutable.Set[ICharacter]= mutable.Set[ICharacter]() //al principio está vacio
  var sidePanels: mutable.Set[IPanel]= mutable.Set[IPanel]()  //al principio está vacio

  //añade personajes al panel
  override def addUnit(character: ICharacter): Unit={
    unitList += character
  }

  //saca unidades del panel, asi como si mueren que se vayan
  override def removeUnit(unit: ICharacter): Unit = {
    unitList -= unit
  }


  //añade paneles adyacentes
  override def addSidePanel(panel: IPanel): Unit={
    sidePanels += panel
  }

  
  //revisa si un panel es adyacente
  override def isAdjacent(a: IPanel): Boolean={
    if (this.sidePanels.contains(a)){ //si a esta en la lista de paneles adyacente return true, sino false
      true
    }else{
      false
    }
  }

  override def id: String = panelId

  override def toJson: JsObject = {
    val unitsId: List[String]= unitList.map(_.id).toList
    JsObj(
      "id" -> panelId,
      "x" -> x,
      "y" -> y,
      "storage" -> JsArr(unitsId)
    )
  }

  override def getX: Int = x

  override def getY: Int = y

  override def getUnitList: mutable.Set[ICharacter] = unitList

  override def getSidePanels: mutable.Set[IPanel] = sidePanels
}
