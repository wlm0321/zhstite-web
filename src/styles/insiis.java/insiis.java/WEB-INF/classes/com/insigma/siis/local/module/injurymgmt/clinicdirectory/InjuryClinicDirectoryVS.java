/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.clinicdirectory;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryCatalogDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryClinicDirectoryBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryMedCatalogDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryMedDTO;
/*    */ 
/*    */ public class InjuryClinicDirectoryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InjuryMedCatalogDTO findAcountInfo(String ake001) throws AppException {
/* 15 */     return (new InjuryClinicDirectoryBS()).findAcountInfo(ake001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public InjuryCatalogDTO getIme(String ake002) throws AppException {
/* 26 */     return (new InjuryClinicDirectoryBS()).getIme(ake002);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(InjuryMedCatalogDTO mcDTO) throws AppException {
/* 31 */     Long aaz002 = null;
/* 32 */     Long aaz308 = null;
/* 33 */     if (mcDTO.getBiaoji().equals("1") || mcDTO.getBiaoji().equals("-1")) {
/* 34 */       aaz002 = BusinessLogBS.initializeBusLog("L10021", "2");
/*    */     } else {
/* 36 */       aaz002 = BusinessLogBS.initializeBusLog("L10022", "2");
/* 37 */     }  aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KZ05");
/* 38 */     mcDTO.setAaz002(aaz002);
/* 39 */     mcDTO.setAaz308(aaz308);
/* 40 */     InjuryClinicDirectoryBS bs = new InjuryClinicDirectoryBS();
/* 41 */     bs.save(mcDTO);
/*    */   }
/*    */   
/*    */   public String getAke001(InjuryMedDTO medDTO) throws AppException {
/* 45 */     return (new InjuryClinicDirectoryBS()).getAke001(medDTO);
/*    */   }
/*    */   
/*    */   public InjuryMedDTO getRepeat(InjuryMedDTO emdDTO) throws AppException {
/* 49 */     return (new InjuryClinicDirectoryBS()).getRepeat(emdDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\clinicdirectory\InjuryClinicDirectoryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
