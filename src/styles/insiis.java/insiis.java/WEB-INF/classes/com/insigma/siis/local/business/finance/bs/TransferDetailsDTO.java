/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.siis.local.business.finance.bs.TradeInfo;
/*    */ import java.util.List;
/*    */ import javax.xml.bind.annotation.XmlRootElement;
/*    */ 
/*    */ 
/*    */ @XmlRootElement(name = "resBody")
/*    */ public class TransferDetailsDTO
/*    */ {
/*    */   private String batchNo;
/*    */   private List<TradeInfo> bsnList;
/*    */   
/*    */   public String getBatchNo() {
/* 15 */     return this.batchNo;
/*    */   }
/*    */   public void setBatchNo(String batchNo) {
/* 18 */     this.batchNo = batchNo;
/*    */   }
/*    */   public List<TradeInfo> getBsnList() {
/* 21 */     return this.bsnList;
/*    */   }
/*    */   public void setBsnList(List<TradeInfo> bsnList) {
/* 24 */     this.bsnList = bsnList;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\TransferDetailsDTO.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
