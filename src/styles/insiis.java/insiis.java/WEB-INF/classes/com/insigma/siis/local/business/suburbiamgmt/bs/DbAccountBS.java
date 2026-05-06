/*    */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict3;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ict3Id;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DbAccountBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private List<BankAccountInfoDTO> items;
/*    */   
/*    */   public List<BankAccountInfoDTO> getItems() {
/* 27 */     return this.items;
/*    */   }
/*    */   
/*    */   public void setItems(List<BankAccountInfoDTO> items) {
/* 31 */     this.items = items;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 46 */     HBSession session = HBUtil.getHBSession();
/* 47 */     for (BankAccountInfoDTO dto : this.items) {
/* 48 */       Ict3 ict3 = new Ict3();
/* 49 */       Ict3Id ict3id = new Ict3Id();
/* 50 */       BeanUtil.propertyCopy(dto, ict3id);
/* 51 */       ict3id.setAab301s(dto.getAAB301S());
/* 52 */       ict3id.setAac003(dto.getAAC003());
/* 53 */       ict3id.setAae002s(dto.getAAE002S());
/* 54 */       ict3id.setAae135(dto.getAAE135());
/* 55 */       ict3id.setAae135s(dto.getAAE135S());
/* 56 */       ict3id.setEac068(dto.getEac068());
/* 57 */       ict3.setId(ict3id);
/* 58 */       session.save(ict3);
/*    */     } 
/*    */     
/* 61 */     return null;
/*    */   }
/*    */   public BankAccountInfoDTO checkAccountInfo(BankAccountInfoDTO dto) throws AppException {
/* 64 */     HBSession session = HBUtil.getHBSession();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 77 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<BankAccountInfoDTO> checkAccountInfoIsRight1(List<BankAccountInfoDTO> items) {
/* 83 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 85 */     return items;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\DbAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
