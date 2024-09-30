package model.actions

import model.usables.IUsables

import scala.collection.mutable

class ConsumePotion(name: String, actionId: String, usables: mutable.Set[IUsables]) extends ItemAction(name, actionId, usables){
  

}
