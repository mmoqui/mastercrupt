# MasterCrüpt

This is a small playground for candidates. The goal is to see how they
are confident with refactoring, as well as their own way of reasoning 
when solving the issues.

## Scenario

Pasta Software is a small family-owned company. By good luck and
coincidence, their pride and joy MasterCrüpt (TM), has been sold to a
new customer.

But now, problems arise. The very, very secret obfuscation algorithm in
the application cannot be exposed between the old customer Gargantua
Inc and the new customer, Stranger Eons Ltd.

Without really knowing it, Pasta Software has just put themselves into
technical debt by changing their business model, i.e getting a customer
with slightly different needs. They did not see this coming and the code
isn’t flexible enough to offer an easy way out. The design has to change
so that confidential information doesn’t leak between their customers.
That would be the end of their business.

## The goal

The obfuscation algorithm for Stranger Eons Ltd is different from that
for Gargantua Inc. In the requirements, the algorithm must replace any 'S'
character with '5' and the obfuscation algorithm for Gargantua Inc must
not be delivered to the new customer (for security and privacy reasons).

Refactor the project so that the application for Gargantua Inc. is
different from the one delivered to Stranger Eons Ltd, but by avoiding 
any duplication of codes in order to kept simple the maintenance of the
applications.