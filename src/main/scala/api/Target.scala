package api

import model.actions.item.ConsumePotion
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
  
  def moveExecuteByEnemy(source: Enemy): Unit={}
  def moveExecuteByKnight(source: Knight): Unit={}
  def moveExecuteByThief(source: Thief): Unit={}
  def moveExecuteByArcher(source: Archer): Unit={}
  def moveExecuteByBlackMage(source: BlackMage): Unit={}
  def moveExecuteByWhiteMage(source: WhiteMage): Unit={}
  
  def equipExecuteByKnight(source: Knight): Unit={}
  def equipExecuteByArcher(source: Archer): Unit={}
  def equipExecuteByThief(source: Thief): Unit={}
  def equipExecuteByBlackMage(source: BlackMage): Unit={}
  def equipExecuteByWhiteMage(source: WhiteMage): Unit={}
  
  def healExecuteByWhiteMage(source: WhiteMage): Unit={}
  def thunderExecuteByBlackMage(source: BlackMage): Unit={}
  def cometExecuteByBlackMage(source: BlackMage): Unit={}
  def purificationExecuteByWhiteMage(source: WhiteMage): Unit={}

  def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit = {}
  def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit = {}
  def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit = {}
  def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = {}
  def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = {}
}
