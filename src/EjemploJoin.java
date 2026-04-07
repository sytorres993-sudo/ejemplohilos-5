public class EjemploJoin {
    public static void main(String[] args) {
        Thread tareaLarga = new Thread(() -> {
            for(int i=1; i<=3; i++) {
                System.out.println("Trabajando... " + i);
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
        });

        tareaLarga.start();

        try {
            System.out.println("Principal: Esperando a que la tarea termine...");
            tareaLarga.join(); // Bloquea el hilo principal
            System.out.println("Principal: Tarea finalizada, continúo.");
        } catch (InterruptedException e) {
            System.err.println("El hilo principal fue interrumpido mientras esperaba.");
        }
    }
}