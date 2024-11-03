package model.items.potion

import model.actions.item.ConsumePotion
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.character.playable.physical.{Archer, Knight, Thief}
import model.items.potion.AbstractPotion

/**
 * Represents a Strength Potion
 *
 * @param name the name of the potion
 * @param potId the id of the potion
 */
class StrengthPotion(name: String, potId: String) extends AbstractPotion(name, potId) {

  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = {
    consumeStrengthPotion(source,action)
  }

  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = {
    consumeStrengthPotion(source, action)
  }

  override def consumePotionExecuteByArcher(source: Archer, action: ConsumePotion): Unit = {
    consumeStrengthPotion(source, action)
  }

  override def consumePotionExecuteByKnight(source: Knight, action: ConsumePotion): Unit = {
    consumeStrengthPotion(source, action)
  }

  override def consumePotionExecuteByThief(source: Thief, action: ConsumePotion): Unit = {
    consumeStrengthPotion(source, action)
  }
  
}
