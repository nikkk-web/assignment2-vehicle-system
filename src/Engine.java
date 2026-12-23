/** Part of a Vehicle (composition). Package-private: default access. */
class Engine {
    boolean running;   // default access: visible within the same package

    void start() {
        running = true;
    }

    void stop() {
        running = false;
    }
}
