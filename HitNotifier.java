/**
 * HitNotifier interface for notifying HitListeners about hits.
 */
public interface HitNotifier {
    /**
     * Adds a HitListener to the notifier.
     *
     * @param hl the HitListener to be added
     */
    void addHitListener(HitListener hl);
    /**
     * Removes a HitListener from the notifier.
     *
     * @param hl the HitListener to be removed
     */
    void removeHitListener(HitListener hl);
}
