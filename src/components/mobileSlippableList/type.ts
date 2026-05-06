export declare namespace MobileSlippableListType {
  interface backTopTypes {
    backTop: boolean;
    right?: string;
    bottom?: string;
    className?: string;
    customBack: boolean;
  }
  interface defaultPorps {
    colSpan: number;
    offset: number;
    gutter: number | number[];
    successText: string;
    ifPulling: boolean;
    backTopType: backTopTypes; //是否启用回到顶部
  }
}
