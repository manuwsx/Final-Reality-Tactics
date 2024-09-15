package model.panel

import model.ICharacter
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal

import scala.collection.mutable





class panel (val panelId: String, val x: Int, val y: Int, var sidePanels: mutable.Set[panel]) extends IPanel {

  //side panels es una lista que tiene a los paneles adyacentes (es un set pq un panel no puede ser 2 veces aledaño al mismo panel)

  //unitList es una lista que tiene a las unidades en el panel (es un set pq una unidad no puede repetirse en el mismo panel)

  var unitList: mutable.Set[ICharacter]= mutable.Set[ICharacter]() //al principio está vacio

  //añade personajes al panel
  def addUnit(personaje: ICharacter): Unit={
    unitList += personaje
  }

  //revisa si un panel es adyacente
  def isNextTo(a: panel): Boolean={
    if (this.sidePanels.contains(a)){ //si a esta en la lista de paneles adyacente return true, sino false
      true
    }else{
      false
    }
  }

  override def id: String = panelId

  override def toJson: JsObject = JsObj(
    "id" -> panelId,
    "x" -> x.toString,
    "y" -> y.toString,
    "storage" -> JsArr(
      unitList.map(_.toJson)
    )
  )

}
