package model.panel

import api.GameObject
import model.character.ICharacter

import scala.collection.mutable

trait IPanel extends GameObject{
  
  def getX: Int

  def getY: Int
  
  def getUnitList: mutable.Set[ICharacter]
  
  def getSidePanels: mutable.Set[IPanel]

}
