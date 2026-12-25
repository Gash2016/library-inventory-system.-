#include <iostream>
#include <string>
#include <vector>
#include <iomanip>

struct Asset {
    std::string assetTag;
    std::string name;
    std::string department;
    int quantity;
    std::string condition;
};

class InventoryAuditor {
private:
    std::vector<Asset> assets;
    int lowStockThreshold;

public:
    explicit InventoryAuditor(int threshold) : lowStockThreshold(threshold) {}

    void addAsset(const Asset& a) {
        assets.push_back(a);
    }

    void generateAuditReport() const {
        std::cout << "=== MoLSA Asset Audit Report (Threshold: " << lowStockThreshold << ") ===\n";
        std::cout << std::left << std::setw(16) << "Asset Tag"
                  << std::setw(28) << "Item Name"
                  << std::setw(10) << "Qty"
                  << std::setw(14) << "Condition"
                  << "Alert\n";
        std::cout << std::string(78, '-') << "\n";

        for (const auto& a : assets) {
            std::string alert = "OK";
            if (a.condition == "NEEDS_REPAIR" || a.condition == "RETIRED") {
                alert = "MAINTENANCE";
            } else if (a.quantity < lowStockThreshold) {
                alert = "LOW_STOCK";
            }

            std::cout << std::left << std::setw(16) << a.assetTag
                      << std::setw(28) << a.name
                      << std::setw(10) << a.quantity
                      << std::setw(14) << a.condition
                      << alert << "\n";
        }
    }
};

int main() {
    InventoryAuditor auditor(5);
    auditor.addAsset({"MOLSA-IT-001", "Desktop Computer (Core i7)", "IT Directorate", 15, "GOOD"});
    auditor.addAsset({"MOLSA-IT-002", "Network Laser Printer", "HR & Admin", 4, "NEEDS_REPAIR"});
    auditor.addAsset({"MOLSA-FUR-010", "Ergonomic Office Chair", "Social Affairs", 25, "NEW"});
    auditor.addAsset({"MOLSA-SUP-003", "Toner Cartridge", "IT Directorate", 3, "GOOD"});

    auditor.generateAuditReport();
    return 0;
}
