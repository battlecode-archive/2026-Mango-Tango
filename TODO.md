**Comms**
Squeak if we see nearby enemy to warn of possible flanks.
Test without the catbaiter

**Exploration**
Cycle through known cheesemines


**Vision**
What does Chirality do exactly and can we use it to determine symmetry?

**Attack**
Test if attacking rats are better than placing traps with King. Maybe a combo works best?
If enemies > x, then activate traps?

**Micro**
If we can kill a fellow rat by attack, we should prioritize over ratnap

If we are holding a rat and we can not see any other rats we are stuck with a move cooldown
but we can still turn and scan surrounding, perhaps finding a good wall

When we throw a rat we sometimes turn our backs to enemies. 
Consider rc.turn() even if we are already looking this direction. 
However, we need to investigate if the turn cooldown can be more than regular. 
Then we obviously shouldn't do this.

Transfer cheese to baby rats that are closer to target

If we can not see an enemy and we got lost health, we know there is an enemy behind. But they would ratnap us instead of attack

**King Ideas**
Update kingmicro to new standards, compare function is still old

Sponsor king attacks on baby rats
King needs to be able to break dirt for path finding
We can transfer cheese through walls. On maps like pop the cork this is super useful

**Macro Ideas**
If a rat brings a large amount of cheese from a mine, then this mine might be worth visiting
for the rat king. This should make us really strong on maps like cheeseguardian