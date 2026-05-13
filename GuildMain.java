public class GuildMain {
    public static void main(String[] args) {
        // Polymorphism (Upcasting)
        Agent[] guildAgents = {
            new Hacker("ZeroOne", 100),
            new Cyborg("Unit-77", 150)
        };

        System.out.println("--- Memulai Operasi Neo-Medan City ---");

        for (Agent agent : guildAgents) {
            // Eksekusi Ultimate Skill secara dinamis
            agent.ultimateSkill();

            // Pengecekan tipe dengan instanceof dan Downcasting
            if (agent instanceof Hackable) {
                ((Hackable) agent).bypassFirewall();
            }
            System.out.println("------------------------------------");
        }

        // Uji coba Setter HP dengan Try-Catch
        System.out.println("\nUji Coba Sistem Keamanan HP:");
        try {
            System.out.println("Mensimulasikan serangan berat ke " + guildAgents[1].name + "...");
            guildAgents[1].setHp(-10); // Menyerang sampai HP minus
        } catch (DeadAgentException e) {
            System.err.println("ALERT: " + e.getMessage());
        }

        System.out.println("\nSistem Pertahanan tetap berjalan.");
    }
}