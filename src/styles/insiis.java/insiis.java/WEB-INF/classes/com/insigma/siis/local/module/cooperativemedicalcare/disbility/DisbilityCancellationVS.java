/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.disbility;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.DisbilityCancellationBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.DisbilityCancellationDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acna;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acnb;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class DisbilityCancellationVS extends VSSupport {
/*    */   private Long aaz002;
/*    */   
/*    */   public DisbilityCancellationDTO check(String aae135, String ald001) throws AppException {
/* 18 */     DisbilityCancellationBS bs = new DisbilityCancellationBS();
/* 19 */     DisbilityCancellationDTO dto = new DisbilityCancellationDTO();
/* 20 */     if (aae135 != null && !aae135.equals("")) {
/* 21 */       Ac01 ac01 = bs.checkPelperExist(aae135);
/* 22 */       if (ac01 != null) {
/* 23 */         Acna acna = bs.checkDisbilityExist1(ac01.getAac001());
/* 24 */         Acnb acnb = bs.checkDisbilityState(ac01.getAac001());
/* 25 */         if (acna != null)
/* 26 */           CopyIgnoreProperty.copy(acna, dto); 
/* 27 */         if (acnb != null)
/* 28 */           CopyIgnoreProperty.copy(acnb, dto); 
/* 29 */         CopyIgnoreProperty.copy(ac01, dto);
/* 30 */         return dto;
/* 31 */       }  return null;
/* 32 */     }  if (ald001 != null && !ald001.equals("")) {
/* 33 */       Acna acna = bs.checkDisbilityExist(ald001);
/* 34 */       if (acna != null) {
/* 35 */         Ac01 ac01 = bs.checkPelperExist(acna.getAac001());
/* 36 */         Acnb acnb = bs.checkDisbilityState(ac01.getAac001());
/* 37 */         CopyIgnoreProperty.copy(ac01, dto);
/* 38 */         CopyIgnoreProperty.copy(acna, dto);
/* 39 */         if (acnb != null) {
/* 40 */           CopyIgnoreProperty.copy(acnb, dto);
/*    */         }
/* 42 */         return dto;
/*    */       } 
/* 44 */       return null;
/* 45 */     }  return null;
/*    */   } private Long aaz308;
/*    */   public void cancellationDisbility(DisbilityCancellationDTO dto) throws AppException {
/*    */     try {
/* 49 */       this.aaz002 = BusinessLogBS.initializeBusLog("A78788", "1");
/* 50 */       this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "ACNB");
/* 51 */     } catch (Exception e) {
/* 52 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 54 */     dto.setAaz308(this.aaz308);
/* 55 */     dto.setAaz002(this.aaz002);
/* 56 */     Acnb acnb = new Acnb();
/* 57 */     if (dto != null) {
/* 58 */       CopyIgnoreProperty.copy(dto, acnb);
/*    */     }
/* 60 */     DisbilityCancellationBS bs = new DisbilityCancellationBS();
/* 61 */     bs.cancellationDisbility(acnb);
/* 62 */     AuditManager.addAudit(this.aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\disbility\DisbilityCancellationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
