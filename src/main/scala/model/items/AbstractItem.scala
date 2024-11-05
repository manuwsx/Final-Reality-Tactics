package model.items

import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.exceptions.TargetException

abstract class AbstractItem extends IItems {

  //excepciones al intentar atacar a un item
  override def attackExecuteByEnemy(source: Enemy): Unit = throw new TargetException
  override def attackExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException
  override def attackExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException
  override def attackExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def attackExecuteByKnight(source: Knight): Unit = throw new TargetException
  override def attackExecuteByThief(source: Thief): Unit = throw new TargetException

  //excepciones al tratar de moverse a un item
  override def moveExecuteByEnemy(source: Enemy): Unit = throw new TargetException
  override def moveExecuteByKnight(source: Knight): Unit = throw new TargetException
  override def moveExecuteByThief(source: Thief): Unit = throw new TargetException
  override def moveExecuteByArcher(source: Archer): Unit = throw new TargetException
  override def moveExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException
  override def moveExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException

  //excepciones al tratar de usar hechizos sobre un item
  override def healExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException //Check
  override def thunderExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException
  override def cometExecuteByBlackMage(source: BlackMage): Unit = throw new TargetException
  override def purificationExecuteByWhiteMage(source: WhiteMage): Unit = throw new TargetException
}
