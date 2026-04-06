package FanduelChallenge;

import java.util.List;
import java.util.Optional;

/**
 * Demo for all sample DepthChart operations as given in the problem statement.
 */
public class DepthChartTesting {

    public static void main(String[] args) {

        DepthChart depthChart = new DepthChart();

        Player TomBrady     = new Player(12, "Tom Brady");
        Player BlaineGabbert = new Player(11,  "Blaine Gabbert");
        Player KyleTrask    = new Player(2,  "Kyle Trask");

        Player MikeEvans    = new Player(13, "Mike Evans");
        Player JaelonDarden  = new Player(1, "Jaelon Darden");
        Player ScottMiller = new Player(10, "Scott Miller");

        // QB Position
        depthChart.addPlayerToDepthChart("QB", TomBrady, 0); 
        depthChart.addPlayerToDepthChart("QB", BlaineGabbert, 1);
        depthChart.addPlayerToDepthChart("QB", KyleTrask, 2);

        // LWR Position
        depthChart.addPlayerToDepthChart("LWR", MikeEvans, 0);
        depthChart.addPlayerToDepthChart("LWR", JaelonDarden, 1);        
        depthChart.addPlayerToDepthChart("LWR", ScottMiller, 2);

        depthChart.getFullDepthChart();

        List<Player> TomBradyBackups = depthChart.getBackups("QB", TomBrady);
        System.out.println("Backups for Tom Brady at QB: " + TomBradyBackups);
        List<Player> BlaineGabbertBackups = depthChart.getBackups("QB", BlaineGabbert);
        System.out.println("Backups for Blaine Gabbert at QB: " + BlaineGabbertBackups);
        List<Player> KyleTraskBackups = depthChart.getBackups("QB", KyleTrask);
        System.out.println("Backups for Kyle Trask at QB: " + KyleTraskBackups);


        List<Player> MikeEvansBackups = depthChart.getBackups("LWR", MikeEvans);
        System.out.println("Backups for Mike Evans at LWR: " + MikeEvansBackups);
        List<Player> JaelonDardenBackups = depthChart.getBackups("LWR", JaelonDarden);
        System.out.println("Backups for Jaelon Darden at LWR: " + JaelonDardenBackups);


        // Remove MikeEvans from LWR
        Optional<Player> remMikeEvans = depthChart.removePlayerFromDepthChart("LWR", MikeEvans);
        System.out.println("removing Evans from LWR: " + remMikeEvans);

        System.out.println("Depth chart after removal of Mike Evans:");
        depthChart.getFullDepthChart();
    }
}