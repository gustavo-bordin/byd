import { Badge } from "@/components/ui/badge";
import {
  Sidebar,
  SidebarContent,
  SidebarFooter,
  SidebarGroup,
  SidebarGroupContent,
  SidebarHeader,
  SidebarMenu,
  SidebarMenuButton,
  SidebarMenuItem,
} from "@/components/ui/sidebar";
import { Car } from "lucide-react";
import { ModeToggle } from "./mode-toggle";

export default function AppSidebar({ activeTab, setActiveTab }) {
  return (
    <Sidebar>
      <SidebarHeader>
        <div className="flex items-center gap-3 px-2 py-2">
          <div className="w-10 h-10 bg-gradient-to-br from-blue-500 to-purple-600 rounded-lg flex items-center justify-center shadow-sm">
            <Car className="w-6 h-6 text-white" />
          </div>
          <div>
            <h1 className="text-xl font-bold text-foreground">Spark</h1>
            <div className="flex items-center gap-2">
              <p className="text-xs text-muted-foreground">Vehicle Monitor</p>
              <Badge variant="secondary" className="text-[10px] px-1 py-0 h-4">
                Beta
              </Badge>
            </div>
          </div>
        </div>
      </SidebarHeader>

      <SidebarContent>
        <SidebarGroup>
          <SidebarGroupContent>
            <SidebarMenu>
              <SidebarMenuItem>
                <SidebarMenuButton
                  isActive={activeTab === "meu-carro"}
                  onClick={() => setActiveTab("meu-carro")}
                >
                  <Car className="w-5 h-5" />
                  <span>Meu carro</span>
                </SidebarMenuButton>
              </SidebarMenuItem>
            </SidebarMenu>
          </SidebarGroupContent>
        </SidebarGroup>
      </SidebarContent>

      <SidebarFooter>
        <div className="flex items-center justify-between px-2 pb-2">
          <div className="flex items-center gap-2">
            <span className="text-xs text-muted-foreground">v1.0.0</span>
            <Badge variant="outline" className="text-[10px] px-1.5 py-0 h-5">
              🟢 Online
            </Badge>
          </div>
          <ModeToggle />
        </div>
      </SidebarFooter>
    </Sidebar>
  );
}
