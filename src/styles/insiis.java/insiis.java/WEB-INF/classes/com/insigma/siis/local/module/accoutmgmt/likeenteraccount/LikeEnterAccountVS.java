/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.likeenteraccount;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AccountBS;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeAccountDetailDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.likeenteraccount.LikeEnterAccountDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.util.List;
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
/*    */ public class LikeEnterAccountVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Object enter(LikeEnterAccountDTO dto) throws AppException {
/* 27 */     (new AccountBS()).likeEnterOldAgeAccount(dto.getAaz159(), dto.getAae228());
/* 28 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<OldAgeAccountDetailDTO> getOldAgeAccountDetail(Long aaz159) throws AppException {
/* 38 */     return (new AccountBS()).getOldAgeAccountDetail(aaz159);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 49 */     return (new PersonnelInsuranceBS()).getAaz159FromAc02(aac001, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<KeyAndValueDTO<String, String>> getAae140(String aae140s) throws AppException {
/* 59 */     return (new AccountBS()).getDataDictionary("AAE140", aae140s);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\likeenteraccount\LikeEnterAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
