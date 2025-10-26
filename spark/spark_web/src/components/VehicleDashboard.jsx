import { Badge } from "@/components/ui/badge";
import {
  Card,
  CardAction,
  CardContent,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import { Progress } from "@/components/ui/progress";
import {
  Activity,
  Battery,
  Gauge,
  TrendingDown,
  TrendingUp,
  Zap,
} from "lucide-react";

export default function VehicleDashboard({ vehicleData }) {
  const {
    batteryLevel = 85,
    speed = 0,
    powerHP = 0,
    powerKW = 0,
    rpm = 0,
  } = vehicleData || {};

  // Battery gets special treatment with the new card design
  const batteryTrend = batteryLevel > 85 ? 2.5 : -1.2;

  const metrics = [
    {
      title: "Velocidade",
      value: (
        <div className="space-y-2">
          <div className="flex items-center justify-between">
            <span className="text-2xl font-bold">{Math.round(speed)}</span>
            <span className="text-sm text-muted-foreground">km/h</span>
          </div>
          {speed > 0 && (
            <Badge variant="outline" className="w-fit">
              {speed > 80
                ? "🚀 Rápido"
                : speed > 40
                ? "🚗 Movimento"
                : "🐢 Devagar"}
            </Badge>
          )}
        </div>
      ),
      icon: Gauge,
      color: "text-blue-500",
      bgColor: "bg-blue-50",
    },
    {
      title: "Potência",
      value: (
        <div className="space-y-2">
          <div className="flex items-baseline gap-2">
            <span className="text-2xl font-bold">{Math.round(powerHP)}</span>
            <span className="text-sm text-muted-foreground">HP</span>
          </div>
          <div className="flex items-center justify-between">
            <span className="text-sm text-muted-foreground">
              {Math.round(powerKW)} kW
            </span>
            {powerHP > 100 && <Badge variant="secondary">⚡ Alta</Badge>}
          </div>
        </div>
      ),
      icon: Zap,
      color: "text-purple-500",
      bgColor: "bg-purple-50",
    },
    {
      title: "Rotação do Motor",
      value: (
        <div className="space-y-2">
          <div className="flex items-center justify-between">
            <span className="text-2xl font-bold">
              {Math.round(rpm).toLocaleString()}
            </span>
            <span className="text-sm text-muted-foreground">RPM</span>
          </div>
          <Progress value={Math.min((rpm / 6000) * 100, 100)} className="h-1" />
        </div>
      ),
      icon: Activity,
      color: "text-orange-500",
      bgColor: "bg-orange-50",
    },
  ];

  return (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
      {/* Battery Card - Special Design */}
      <Card className="@container/card">
        <CardHeader>
          <CardDescription className="flex items-center gap-2">
            <Battery className="h-4 w-4" />
            Nível da Bateria
          </CardDescription>
          <CardTitle className="text-2xl font-semibold tabular-nums @[250px]/card:text-3xl">
            {Math.round(batteryLevel)}%
          </CardTitle>
          <CardAction>
            <Badge
              variant={
                batteryLevel > 50
                  ? "default"
                  : batteryLevel > 20
                  ? "secondary"
                  : "destructive"
              }
              className={`gap-1 ${batteryLevel > 50 ? "bg-green-500" : ""}`}
            >
              {batteryTrend > 0 ? (
                <TrendingUp className="h-3 w-3" />
              ) : (
                <TrendingDown className="h-3 w-3" />
              )}
              {Math.abs(batteryTrend)}%
            </Badge>
          </CardAction>
        </CardHeader>
        <CardContent>
          <Progress value={batteryLevel} className="h-2" />
        </CardContent>
        <CardFooter className="flex-col items-start gap-1.5 text-sm">
          <div className="line-clamp-1 flex gap-2 font-medium">
            {batteryLevel > 50
              ? "Carga ótima"
              : batteryLevel > 20
              ? "Carga média"
              : "Bateria baixa"}
            <Battery className="size-4" />
          </div>
          <div className="text-muted-foreground">
            {batteryLevel > 50 ? "Autonomia completa" : "Considere recarregar"}
          </div>
        </CardFooter>
      </Card>

      {/* Other Metrics */}
      {metrics.map((metric, index) => {
        const Icon = metric.icon;
        return (
          <Card
            key={index}
            className="hover:shadow-lg transition-shadow border"
          >
            <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
              <CardTitle className="text-sm font-medium">
                {metric.title}
              </CardTitle>
              <div
                className={`${metric.color} p-2 rounded-lg bg-opacity-10 dark:bg-opacity-20`}
                style={{
                  backgroundColor: `${metric.color.replace("text-", "")}`,
                }}
              >
                <Icon className="h-4 w-4" />
              </div>
            </CardHeader>
            <CardContent>
              {typeof metric.value === "string" ? (
                <div className="text-2xl font-bold">{metric.value}</div>
              ) : (
                metric.value
              )}
            </CardContent>
          </Card>
        );
      })}
    </div>
  );
}
