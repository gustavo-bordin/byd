import { Activity, Car, Home } from "lucide-react";
import { useEffect, useState } from "react";
import AppSidebar from "./components/Sidebar";
import VehicleDashboard from "./components/VehicleDashboard";
import VehicleMap from "./components/VehicleMap";
import { Badge } from "./components/ui/badge";
import {
  Breadcrumb,
  BreadcrumbItem,
  BreadcrumbLink,
  BreadcrumbList,
  BreadcrumbPage,
  BreadcrumbSeparator,
} from "./components/ui/breadcrumb";
import { Separator } from "./components/ui/separator";
import {
  SidebarInset,
  SidebarProvider,
  SidebarTrigger,
} from "./components/ui/sidebar";

function App() {
  const [activeTab, setActiveTab] = useState("meu-carro");
  const [vehicleData, setVehicleData] = useState({
    position: [-23.5505, -46.6333], // São Paulo coordinates
    batteryLevel: 85,
    speed: 0,
    powerHP: 0,
    powerKW: 0,
    rpm: 0,
  });

  // Simulate real-time data updates
  useEffect(() => {
    const interval = setInterval(() => {
      setVehicleData((prev) => ({
        ...prev,
        // Simulate small position changes (car moving)
        position: [
          prev.position[0] + (Math.random() - 0.5) * 0.0001,
          prev.position[1] + (Math.random() - 0.5) * 0.0001,
        ],
        // Simulate speed changes
        speed: Math.max(
          0,
          Math.min(120, prev.speed + (Math.random() - 0.5) * 5)
        ),
        // Simulate power changes based on speed
        powerHP: Math.round(
          Math.max(0, prev.speed * 2 + (Math.random() - 0.5) * 20)
        ),
        powerKW: Math.round(
          Math.max(0, prev.speed * 1.5 + (Math.random() - 0.5) * 15)
        ),
        // Simulate RPM
        rpm: Math.round(
          Math.max(0, prev.speed * 50 + (Math.random() - 0.5) * 200)
        ),
        // Battery slowly decreases
        batteryLevel: Math.max(0, prev.batteryLevel - 0.01),
      }));
    }, 1000); // Update every second

    return () => clearInterval(interval);
  }, []);

  return (
    <SidebarProvider>
      <AppSidebar activeTab={activeTab} setActiveTab={setActiveTab} />
      <SidebarInset>
        {/* Modern Header with Breadcrumbs */}
        <header className="flex h-16 shrink-0 items-center gap-2 border-b bg-background/95 backdrop-blur supports-[backdrop-filter]:bg-background/60">
          <div className="flex items-center gap-2 px-4">
            <SidebarTrigger className="-ml-1" />
            <Separator orientation="vertical" className="mr-2 h-4" />
            <Breadcrumb>
              <BreadcrumbList>
                <BreadcrumbItem className="hidden md:block">
                  <BreadcrumbLink href="#" className="flex items-center gap-2">
                    <Home className="h-4 w-4" />
                    Dashboard
                  </BreadcrumbLink>
                </BreadcrumbItem>
                <BreadcrumbSeparator className="hidden md:block" />
                <BreadcrumbItem>
                  <BreadcrumbPage className="flex items-center gap-2">
                    <Car className="h-4 w-4" />
                    Meu Carro
                  </BreadcrumbPage>
                </BreadcrumbItem>
              </BreadcrumbList>
            </Breadcrumb>
          </div>
          <div className="ml-auto flex items-center gap-2 px-4">
            <Badge variant="outline" className="gap-1">
              <Activity className="h-3 w-3 animate-pulse text-green-500" />
              Conectado
            </Badge>
            <div className="text-right hidden md:block">
              <p className="text-xs text-muted-foreground">
                Última atualização
              </p>
              <p className="text-xs font-medium">Agora mesmo</p>
            </div>
          </div>
        </header>

        {/* Main Content */}
        <div className="flex flex-1 flex-col gap-4 p-4 pt-0">
          <div className="flex flex-col gap-4 py-4 md:gap-6 md:py-6">
            {/* Page Title */}
            <div className="flex items-center justify-between px-2">
              <div className="space-y-1">
                <h2 className="text-2xl font-bold tracking-tight flex items-center gap-2">
                  <Car className="h-6 w-6 text-blue-500" />
                  Visão Geral do Veículo
                </h2>
                <p className="text-muted-foreground">
                  Monitore todos os dados do seu veículo em tempo real
                </p>
              </div>
            </div>

            {/* Dashboard Metrics */}
            <VehicleDashboard vehicleData={vehicleData} />

            {/* Map */}
            <VehicleMap vehicleData={vehicleData} />
          </div>
        </div>
      </SidebarInset>
    </SidebarProvider>
  );
}

export default App;
