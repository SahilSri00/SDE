export interface EquipmentType {
  id: number;
  name: string;
}

export interface Equipment {
  id: number;
  name: string;
  status: string;
  lastCleanedDate: string;
  typeId: number;
  typeName: string;
}
