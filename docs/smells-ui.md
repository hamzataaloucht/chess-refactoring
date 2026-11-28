# Code smells: user interface

Line numbers are from the original code (tag `original`).

| ID | Problem | Where | Principle | Fix |
|----|---------|-------|-----------|-----|
| U1 | ChessFrame does everything (1155 lines) | ChessFrame | SRP | Split into classes |
| U2 | One method handles every button (250 lines) | ChessFrame 528-776 | SRP | One handler per action |
| U3 | Buttons are recognised by their text, even by spaces | ChessFrame 531-763, SettingsFrame actionPerformed | Fragile | Separate listeners |
| U4 | ChessFrame is a global singleton | ChessFrame 75-82 | DIP | Dependency injection |
| U5 | All settings are static | SettingsFrame 24-50 | Global state | Settings object |
| U6 | Settings window redraws the board through the singleton | SettingsFrame actionPerformed | DIP | Observer |
| U7 | Sound code lives in the window | ChessFrame 798-846 | SRP | SoundPlayer |
| U8 | Save and load logic is inside the window | ChessFrame 544-636, Replay | SRP | Controller |
| U9 | Thread.sleep used to wait for threads | ChessFrame 616, 670 | Bug-prone | State |
| U10 | Name check written twice | ChessFrame 655-667 | DRY | One method |
| U11 | Square buttons compute their own highlights | SquareButton 40-90 | Wrong place | Ask the controller |
| U12 | Promotion dialog creates pieces itself | PromotionDialog 18-21 | SRP | Factory |
| U13 | Same window setup in three windows | AboutFrame, RuleFrame, SettingsFrame | DRY | Shared helper method (low priority) |
| U14 | Rules text is one huge string | RuleFrame 31 | Readability | Load it from a text file (low priority) |