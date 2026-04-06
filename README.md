## NFL Depth Charts
A Java implementation that will allow us to manage and work with depth charts for a Team.

## Prerequisites:
JDK17+ (required for java records)

## Data Model:

Implemented using Java records in Player.java

## Use Cases Implemented(From the problem statement):

• addPlayerToDepthChart (position, player, position_depth)
    o Adds a player to the depth chart at a given position
    o Adding a player without a position_depth would add them to the end of the depth chart at that position
    o The added player would get priority. Anyone below that player in the depth chart would get moved down a position_depth

• removePlayerFromDepthChart(position, player)
    o Removes a player from the depth chart for a given position and returns that player
    o An empty list should be returned if that player is not listed in the depth chart at that position

• getBackups (position, player)
    o For a given player and position, we want to see all players that are “Backups”, those with a lower position_depth
    o An empty list should be returned if the given player has no Backups
    o An empty list should be returned if the given player is not listed in the depth chart at that position

• getFullDepthChart()
    o Print out the full depth chart with every position on the team and every player within the Depth Chart

## Other Notes

### How should we build and run your code?

Run below commands from root of source:
- javac DepthChart.java Player.java DepthChartTesting.java
- java DepthChartTesting

Alternatively import code to IDE, compile all files and run DepthChartTesting.

### Implementation Details

Player.java : This is the class used to represent each player by jersey number and name. 
We are using Java Records as the data carrier.

DepthChart.java: This represents the depthchart for a single team of players. 
We use HashMap datastructure to represent the position as key and the list of players as values.
The list of players are stored in an ArrayList so as to handle all the mentioned operations of adding at different positions and removing any player.

DepthChartTesting.java : This is to test the DepthChart class by creating a depthchart, adding players, removing players, get backup of a player and print the depth chart.

## How do we scale the solution?
2. Adding all the NFL teams?
The current implemenation provided is for the depth chart of a single team.
To add all 32 teams in NFL, we would need below
- Constant values of 32 Team Names .
- HashMap to store all NFL Depth charts : Use HashMap with TeamName as keys and depth chart for that team as values.
eg:
```
Map<String, <DepthChart>> team1Charts = new HashMap<>();
team1Charts.put("Team1", depthChartTeam1);
```

1. Adding more Sports? MLB, NHL, NBA
To add all sports, we would need below
- Constant values of all Sport Names .
- HashMap to store all SportNames  : Use HashMap with Sportname as keys and charts of all teams as values.
eg:
```
Map<String, Map<String, DepthChart>> allcharts = new HashMap<>();
allcharts.put("NFL", team1Charts);
```
Effectively this will be thrice nested HashMap as DepthChart also is a map.