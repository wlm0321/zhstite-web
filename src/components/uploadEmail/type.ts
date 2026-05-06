export declare namespace UploadAli {
  interface uploadProps {
    imgUrl: string | null;
    limit?: number;
    class: string;
    slotName: null | string;
    accept: string;
  }
  interface uploadMul {
    text: string;
    imgUrl: string;
    limit: number;
    size: number;
    accept: string;
    list?: list[];
  }
  export interface list {
    name: string;
    url: string;
    size: number;
  }
}
