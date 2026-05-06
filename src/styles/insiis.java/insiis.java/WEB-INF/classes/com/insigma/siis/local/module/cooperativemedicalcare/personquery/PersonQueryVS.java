/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.personquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonQueryBS;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ 
/*    */ public class PersonQueryVS
/*    */   extends VSSupport {
/*    */   public HZYLBackDTO getBasicInformation(Long aac001) throws AppException {
/* 14 */     return (new PersonQueryBS()).getBasicInformation(aac001);
/*    */   }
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
/*    */   public ArchiveQueryDTO getInsureCollectInfo(Long aac001, String aae140, String aae003beg, String aae003end, String aae078, String aac008, String aae017) throws AppException {
/* 28 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 29 */     Long aae003begin = null;
/* 30 */     Long aae003en = null;
/* 31 */     if (aae003beg != null && !aae003beg.equalsIgnoreCase("")) {
/* 32 */       aae003begin = DateUtil.strDateToNum(aae003beg);
/*    */     }
/* 34 */     if (aae003end != null && !aae003end.equalsIgnoreCase("")) {
/* 35 */       aae003en = DateUtil.strDateToNum(aae003end);
/*    */     }
/* 37 */     return bs.getInsureCollectInfotwo(aac001, aae140, aae003begin, aae003en, aae078, aac008, aae017);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\personquery\PersonQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
