package Membership;

import core.Facility;

public class VIPMembership extends Membership {

    public VIPMembership() {
        this.type = "VIP";
    }

    @Override
    public boolean canAccess(Facility facility) {
        return true;
    }
}
