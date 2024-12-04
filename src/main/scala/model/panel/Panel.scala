package model.panel

import api.Target
import model.actions.item.ConsumePotion
import model.character.ICharacter
import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.{ManaException, MoveException, TargetException}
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
class Panel(private val panelId: String,private val x: Int, private val y: Int) extends IPanel{


  /** A set with the units on the panel */
  private val unitList: mutable.Set[ICharacter]= mutable.Set[ICharacter]()

  /** A set with the adjacent panels to this panel*/
  private val sidePanels: mutable.Set[IPanel]= mutable.Set[IPanel]()


  override def addUnit(character: ICharacter): Unit={
    unitList += character
  }

  /**
   * Checks if a unit is in an adjacent panel; returns true if the unit is in an adjacent panel, false if not
   * @param unit The unit to check
   */
  private def unitInSidePanels(unit:ICharacter): Boolean={
    for (panel <- sidePanels) {
      if (panel.getUnitList contains unit) {
        return true
      }
    }
    false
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

  /**
   * Applies the effects of a character moving to this panel
   * @param source the character that moves
   */
  private def moveToPanel(source: ICharacter): Unit={
    if (!unitInSidePanels(source)) { //si el source no esta en un panel adyacente, salta una excepcion de moverse
      throw new MoveException(this, source)
    }
    this.addUnit(source) //añade la unidad a el panel target
    for (panel <- sidePanels) {
      panel.removeUnit(source) //la saca de los adyacentes
    }
  }

  //metodos para mover unidades
  override def moveExecuteByArcher(source: Archer): Unit = {
    moveToPanel(source)
  }

  override def moveExecuteByEnemy(source: Enemy): Unit = {
    moveToPanel(source)
  }

  override def moveExecuteByThief(source: Thief): Unit = {
    moveToPanel(source)
  }

  override def moveExecuteByKnight(source: Knight): Unit = {
    moveToPanel(source)
  }

  override def moveExecuteByBlackMage(source: BlackMage): Unit = {
    moveToPanel(source)
  }

  override def moveExecuteByWhiteMage(source: WhiteMage): Unit = {
    moveToPanel(source)
  }

  override def cometExecuteByBlackMage(source: BlackMage): Unit = {
    if (source.getMp<50){
      throw new ManaException(source)
    }
    var spellDamage: Int = source.getWeaponSlot.get.getMagicAtk
    if (source.getBoost){ //si tiene boost de daño de la pocion magic force, el daño aumenta un 50%
      spellDamage=(spellDamage*1.5).floor.toInt
    }
    for (unit <- unitList) {
      if ((unit.getHp - spellDamage) < 0) { //si al hacer cometa matamos al personaje (ie lo dejamos con hp negativo)
        unit.setHp(0) //le dejamos con hp 0
      } else { //sino
        unit.setHp(unit.getHp - spellDamage) //nuevo hp es igual al antiguo menos el daño del hechizo
      }
      if (!unit.alive) { //si se muere la unidad despues del cometa, que le notifique a sus observers
        unit.notifyObservers()
      }
    }
    source.setMp(source.getMp-50) //el source usa 50 de mp
    source.setBoost(false) //se le quita el boost de daño si tenia
  }

  
  //excepciones al intentar atacar un panel check
  override def attackExecuteByEnemy(source: Enemy): Unit = throw new TargetException
  override def attackExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException
  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException
  override def attackExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def attackExecuteByKnight(source: Knight): Unit = throw new TargetException
  override def attackExecuteByThief(source: Thief): Unit = throw new TargetException
  
  //excepciones al intentar equipar un panel check
  override def equipExecuteByKnight(source: Knight): Unit= throw new TargetException
  override def equipExecuteByArcher(source: Archer): Unit= throw new TargetException
  override def equipExecuteByThief(source: Thief): Unit= throw new TargetException
  override def equipExecuteByBlackMage(source: BlackMage): Unit= throw new TargetException
  override def equipExecuteByWhiteMage(source: WhiteMage): Unit= throw new TargetException
  
  //excepciones al intentar usar hechizos que no sean comet
  override def healExecuteByWhiteMage(source: WhiteMage): Unit= throw new TargetException //check
  override def thunderExecuteByBlackMage(source: BlackMage): Unit= throw new TargetException //check
  override def purificationExecuteByWhiteMage(source: WhiteMage): Unit= throw new TargetException //check
  
  //excepciones al intentar "consumir" a un panel como si fuera pocion check
  override def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit= throw new TargetException
  override def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit= throw new TargetException
  override def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit= throw new TargetException
  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit= throw new TargetException
  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit= throw new TargetException
}
