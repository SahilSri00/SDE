import { useEffect, useState } from "react";
import { api } from "@/lib/api";
import { Button } from "@/components/ui/button";
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from "@/components/ui/table";
import { Badge } from "@/components/ui/badge";
import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from "@/components/ui/dialog";

import EquipmentForm from "@/components/ui/EquipmentForm";
import type { Equipment, EquipmentType } from "@/types/equipment";

export default function EquipmentPage() {
  const [equipment, setEquipment] = useState<Equipment[]>([]);
  const [types, setTypes] = useState<EquipmentType[]>([]);
  const [selected, setSelected] = useState<Equipment | undefined>();
  const [open, setOpen] = useState(false);
  const [loading, setLoading] = useState(true);

  // Fetch equipment
  const fetchEquipment = async () => {
    const res = await api.get("/equipment");
    setEquipment(res.data);
  };

  // Fetch equipment types
  const fetchTypes = async () => {
    const res = await api.get("/equipment-types");
    setTypes(res.data);
  };

  // Initial load (ESLint-safe)
  useEffect(() => {
    const loadData = async () => {
      try {
        setLoading(true);
        await Promise.all([fetchEquipment(), fetchTypes()]);
      } finally {
        setLoading(false);
      }
    };

    loadData();
  }, []);

  const handleDelete = async (id: number) => {
    await api.delete(`/equipment/${id}`);
    fetchEquipment();
  };

  const handleSuccess = () => {
    setOpen(false);
    setSelected(undefined);
    fetchEquipment();
  };

  return (
    <div className="p-8 space-y-6">
      <div className="flex justify-between items-center">
        <h1 className="text-2xl font-bold">Equipment Management</h1>

        <Dialog
          open={open}
          onOpenChange={(isOpen) => {
            setOpen(isOpen);
            if (!isOpen) setSelected(undefined);
          }}
        >
          <DialogTrigger asChild>
            <Button>Add Equipment</Button>
          </DialogTrigger>

          <DialogContent>
            <DialogHeader>
              <DialogTitle>
                {selected ? "Edit Equipment" : "Add Equipment"}
              </DialogTitle>
            </DialogHeader>

            <EquipmentForm
              initialData={selected}
              types={types}
              onSuccess={handleSuccess}
            />
          </DialogContent>
        </Dialog>
      </div>

      {loading ? (
        <div className="text-gray-500">Loading...</div>
      ) : (
        <Table>
          <TableHeader>
            <TableRow>
              <TableHead>Name</TableHead>
              <TableHead>Type</TableHead>
              <TableHead>Status</TableHead>
              <TableHead>Last Cleaned</TableHead>
              <TableHead>Actions</TableHead>
            </TableRow>
          </TableHeader>

          <TableBody>
            {equipment.map((item) => (
              <TableRow key={item.id}>
                <TableCell>{item.name}</TableCell>
                <TableCell>{item.typeName}</TableCell>
                <TableCell>
                  <Badge>{item.status}</Badge>
                </TableCell>
                <TableCell>{item.lastCleanedDate}</TableCell>
                <TableCell className="space-x-2">
                  <Button
                    variant="outline"
                    onClick={() => {
                      setSelected(item);
                      setOpen(true);
                    }}
                  >
                    Edit
                  </Button>

                  <Button
                    variant="destructive"
                    onClick={() => handleDelete(item.id)}
                  >
                    Delete
                  </Button>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      )}
    </div>
  );
}
