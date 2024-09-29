package model.actions

import model.utilizables.IUsables

import scala.collection.mutable

class EquipWeapon(name: String, actionId: String, usables: mutable.Set[IUsables]) extends ItemAction(name, actionId, usables){

}
