**Comms**
Squeak locations can be optimized to 7 bits by taking sender loc and relative coords

**Exploration**
Cycle through known cheesemines
Perhaps we should do this when we are low on cheese. We don't want to otherwise
as we will miss a bunch of map coverage which is important for finding new mines 
and better king defense.

**Pathing**
We still get stuck on some maze maps.
Look to see if the boostally() function is buggy.



**Vision**
It is obvious where the cat waypoints are and cats follow this much more strictly now.
Sometimes our king is in the line of this.


What does Chirality do exactly and can we use it to determine symmetry?

**Attack**
Test if attacking rats are better than placing traps with King. Maybe a combo works best?
If enemies > x, then activate traps?

**Micro**
We need a good condition for detecting if we can get ratnapped given that they have same health
If there is an en


If low on cheese, play more defensive against cat

In tight spaces, we can not get flanked so dist=1 does not mean we are getting napped.

If a throw kills a rat then prioritize that throw.

If we can kill a fellow rat by attack, we should prioritize over ratnap

If we are holding a rat and we can not see any other rats we are stuck with a move cooldown
but we can still turn and scan surrounding, perhaps finding a good wall

When we throw a rat we sometimes turn our backs to enemies. 
Consider rc.turn() even if we are already looking this direction. 
However, we need to investigate if the turn cooldown can be more than regular. 
Then we obviously shouldn't do this.

Transfer cheese to baby rats that are closer to target

If we can not see an enemy and we got lost health, we know there is an enemy behind. They would likely be carrying something as otherwise they would ratnap us. 
I believe a good way to respond is to move forward and look behind. This way we are guaranteed to see the enemy. 
There is also a possibility there was a rat thrown at us, but we could kinda detect this based on the damage. However, there shouldn't be any point in computing that.

**King Ideas**
On ZeroDay the king is stuck in a box and we need to make sure the king is not blocking too many rats.
We might be able to detect holes with something simple such as if dirtcount >= infty and passable. So perhaps in canMoveNow()
we add a check if the new adjacent tiles have holes and if they do we return false.


Sponsor king attacks on baby rats

We can transfer cheese through walls. On maps like PopTheCork this is super useful
Currently the distance is 9. which means we can transfer only at one spot through a wall
We need to setup something like this:
0x0000
0xKKK0
RxKKK0
0xKKK0
0x0000

**Macro Ideas**
If a rat brings a large amount of cheese from a mine, then this mine might be worth visiting
for the rat king. This should make us really strong on maps like cheeseguardian