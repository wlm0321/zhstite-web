export declare namespace UploadAli {
  interface uploadProps {
    imgUrl: string | null;
    limit?: number;
    class: string;
    slotName: null | string;
    accept: string;
    validFormat?: string[];
  }
  interface uploadMul {
    text: string;
    imgUrl: string;
    limit: number;
    size: number;
    accept: string;
    list?: list[];
    download: any;
    insurance: any;
    insuranceIsView: any;
  }
  export interface list {
    name: string;
    url: string;
    size: number;
  }
}
