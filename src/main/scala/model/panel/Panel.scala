package model.panel

import api.Target
import model.character.ICharacter
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import spray.json.JsObject
import util.SprayJson.{JsArr, JsObj}
import util.SprayJson.given_Conversion_String_JsVal
import util.SprayJson.given_Conversion_Int_JsVal

import scala.collection.mutable


/**
 * Represents a Panel
 * @param panelId the panel id
 * @param x the x coordinate
 * @param y the y coordinate
 */
class Panel(private val panelId: String,private val x: Int, private val y: Int) extends IPanel with Target{


  /** A set with the units on the panel */
  private val unitList: mutable.Set[ICharacter]= mutable.Set[ICharacter]()

  /** A set with the adjacent panels to this panel*/
  private val sidePanels: mutable.Set[IPanel]= mutable.Set[IPanel]()


  override def addUnit(character: ICharacter): Unit={
    unitList += character
  }


  override def removeUnit(unit: ICharacter): Unit = {
    unitList -= unit
  }

  override def addSidePanel(panel: IPanel): Unit={
    sidePanels += panel
  }
  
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

  
  //preguntarle al fabian de esto o como organizar para que no aparezca esto
  override def attackExecuteByEnemy(source: Enemy): Unit = {}

  override def attackExecuteByBlackMage(source: BlackMage): Unit = {}

  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = {}

  override def attackExecuteByArcher(source: Archer): Unit = {}

  override def attackExecuteByKnight(source: Knight): Unit = {}

  override def attackExecuteByThief(source: Thief): Unit = {}
}
