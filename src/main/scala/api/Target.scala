package api

import model.character.npc.Enemy
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}

trait Target extends GameObject {

  def attackExecuteByEnemy(source: Enemy): Unit
  
  def attackExecuteByArcher(source: Archer): Unit
  
  def attackExecuteByKnight(source: Knight): Unit

  def attackExecuteByThief(source: Thief): Unit

  def attackExecuteByBlackMage(source: BlackMage): Unit
  
  def attackExecuteByWhiteMage(source: WhiteMage): Unit
}
