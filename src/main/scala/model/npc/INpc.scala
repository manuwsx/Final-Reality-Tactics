package model.npc

import api.GameObject

trait INpc extends GameObject{

  val charId: String
  val image: String
  val name: String
  var hp: Int
  val atk: Int
  val defense: Int
  val weight: Int

}
