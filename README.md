Love Palmqvist lp222we, Viktor Eriksson ve222gz, Simon Nyberg sn223rx

The code should be able to run as normal with gradle, but we only had some points of interest we thought could be good to mention. We have built and tested gradle run plain and it works.

The first one is that we did struggle a bit with git, so we did a quite manual merge from the Viktor branch into the main branch.

Also worth mentioning that out of all things in the code, storing the contracts in that many places makes them harder to get rid off, it also makes it harder to keep track off. Given more time a change here probably would have been made.

SuppressFBWarnings are something we have in our code currently. We got findbugs with "may expose internal representation by storing an externally muteable object into ...". We believe that we could do this solution since a lot of the time we have our reasons to do so design wise. For example, and item with an owner should both be mutable in this context and not copies, as this would have ruined the point.