# Chat Filters
[![License](https://img.shields.io/badge/License-GPL%203.0-orangered?style=flat-square)](https://raw.githubusercontent.com/spzla/ChatFilters/refs/heads/dev/LICENSE.txt)
![Environment](https://img.shields.io/badge/Environment-client-dodgerblue?style=flat-square)

A simple mod that filters chat messages based on a list of regular expressions.

It works by not allowing the message to appear if it matches a pattern specified in the configuration (blacklist) or if it doesn't match a pattern (whitelist).

*Note: it won't remove any matching messages prior to adding a filter, nor bring back the ones already filtered even if you turn it off. It acts as if the messages never came through.*

## What are its features?
- Client-Side Chat Filtering.
- Use either a whitelist or a blacklist for chat messages.

## Future plans?
- I'd like to remake pattern matching to use a more standardized system thats supports flags input and doesn't require the user to match the whole string.

## Do I need anything else?
- [YetAnotherConfigLib](https://github.com/isXander/YetAnotherConfigLib)
- [Fabric API](https://github.com/FabricMC/fabric-api)

## How do I Report Issues?
Please use the [issue tracker](https://github.com/spzla/chatfilters/issues) linked at the top of the page to report any issues you encounter when using the mod. Include information about your mod list and attach any crash reports or logs you have.
