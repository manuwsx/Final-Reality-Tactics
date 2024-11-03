package model.items.potion

import model.actions.item.ConsumePotion
import model.character.playable.magic.{BlackMage, WhiteMage}
import model.items.potion.AbstractPotion

/**
 * Represents a Mana Potion
 *
 * @param name the name of the potion
 * @param potId the id of the potion
 */
class ManaPotion(name: String, potId: String) extends AbstractPotion(name, potId) {

  //solo pueden tomar pociones de mana los magos
  override def consumePotionExecuteByBlackMage(source: BlackMage, action: ConsumePotion): Unit = {
    consumeManaPotion(source, action)
  }

  override def consumePotionExecuteByWhiteMage(source: WhiteMage, action: ConsumePotion): Unit = {
    consumeManaPotion(source,action)
  }

}