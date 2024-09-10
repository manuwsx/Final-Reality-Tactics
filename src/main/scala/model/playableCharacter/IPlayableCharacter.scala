package model.playableCharacter

import api.GameObject

trait IPlayableCharacter extends GameObject{
  val name: String
}
