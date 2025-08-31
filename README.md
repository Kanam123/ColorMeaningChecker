A simple Java-based console application where users can enter a color name and get its associated meaning or personality traits.  
This project demonstrates **Java basics** such as user input handling, conditional statements, loops, and clean console interaction.  
It also supports **case-insensitive input** and optional **colorful output** using ANSI escape codes.  

Features:
- Accepts color name input from the user  
- Matches input with predefined meanings:  
  - **Red** → Passion, Energy, Confidence  
  - **Blue** → Calmness, Trust, Intelligence  
  - **Green** → Growth, Balance, Harmony  
  - **Yellow** → Happiness, Optimism, Creativity  
  - **Black** → Power, Mystery, Elegance  
  - **White** → Purity, Simplicity, Peace  
- Case-insensitive input (e.g., `Red`, `RED`, `red` all work)  
- Graceful handling for invalid colors  
- Option to check multiple colors (loop until user types "no")  
- Colorful output in supported terminals using ANSI codes  

Tools & Concepts:
- Language: Java (SE 8 or higher)  
- IDE: IntelliJ IDEA / Eclipse / BlueJ / VS Code / Replit  
- Java Classes Used:
  - `Scanner` for user input  
  - String methods (`toLowerCase()`, `equalsIgnoreCase()`)  
  - Optional ANSI codes for colored text output  

Run the program:
java ColorMeaningChecker

Sample Output:
Enter a color name (Red, Blue, Green, Yellow, Black, White): red
Red → Passion, Energy, Confidence
Do you want to check another color? (yes/no): yes

Enter a color name (Red, Blue, Green, Yellow, Black, White): blue
Blue → Calmness, Trust, Intelligence
Do you want to check another color? (yes/no): no

Thank you for using Color Meaning Checker!
