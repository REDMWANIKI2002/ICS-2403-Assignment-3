class FailoverSystem:
    def __init__(self, primary, backup):
        self.primary = primary
        self.backup = backup
        self.is_primary_alive = True

    def check_health(self, node_status):
        if node_status == "Crash" or node_status == "Omission":
            print(f"ALERT: {self.primary} failed. Switching to {self.backup}.")
            self.is_primary_alive = False
        else:
            print(f"System stable. {self.primary} is active.")

# Example from dataset
failover = FailoverSystem("Edge2", "Edge1")
failover.check_health("Omission")