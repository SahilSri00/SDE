import { useState } from "react";
import { api } from "@/lib/api";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "@/components/ui/select";
import { Label } from "@/components/ui/label";

import type { Equipment, EquipmentType } from "@/types/equipment";

interface EquipmentFormProps {
  initialData?: Equipment;
  types: EquipmentType[];
  onSuccess: () => void;
}

export default function EquipmentForm({
  initialData,
  types,
  onSuccess,
}: EquipmentFormProps) {
  const [name, setName] = useState(initialData?.name ?? "");
  const [status, setStatus] = useState(initialData?.status ?? "Inactive");
  const [lastCleanedDate, setLastCleanedDate] = useState(
    initialData?.lastCleanedDate ?? "",
  );
  const [typeId, setTypeId] = useState(initialData?.typeId?.toString() ?? "");

  const [error, setError] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async () => {
    try {
      setLoading(true);
      setError(null);

      const payload = {
        name,
        status,
        lastCleanedDate,
        typeId: Number(typeId),
      };

      if (initialData) {
        await api.put(`/equipment/${initialData.id}`, payload);
      } else {
        await api.post("/equipment", payload);
      }

      onSuccess();
    } catch (err: unknown) {
      if (typeof err === "object" && err !== null && "response" in err) {
        const axiosError = err as {
          response?: { data?: { message?: string } };
        };

        setError(axiosError.response?.data?.message ?? "Something went wrong");
      } else {
        setError("Something went wrong");
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="space-y-4">
      {error && <div className="text-red-600 text-sm font-medium">{error}</div>}

      <div>
        <Label>Name</Label>
        <Input value={name} onChange={(e) => setName(e.target.value)} />
      </div>

      <div>
        <Label>Status</Label>
        <Select value={status} onValueChange={setStatus}>
          <SelectTrigger>
            <SelectValue />
          </SelectTrigger>
          <SelectContent>
            <SelectItem value="Active">Active</SelectItem>
            <SelectItem value="Inactive">Inactive</SelectItem>
          </SelectContent>
        </Select>
      </div>

      <div>
        <Label>Last Cleaned Date</Label>
        <Input
          type="date"
          value={lastCleanedDate}
          onChange={(e) => setLastCleanedDate(e.target.value)}
        />
      </div>

      <div>
        <Label>Type</Label>
        <Select value={typeId} onValueChange={setTypeId}>
          <SelectTrigger>
            <SelectValue placeholder="Select type" />
          </SelectTrigger>
          <SelectContent>
            {types.map((type) => (
              <SelectItem key={type.id} value={type.id.toString()}>
                {type.name}
              </SelectItem>
            ))}
          </SelectContent>
        </Select>
      </div>

      <Button onClick={handleSubmit} disabled={loading}>
        {loading ? "Saving..." : "Save"}
      </Button>
    </div>
  );
}
