/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbgzjiexi;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBgzjiexiBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBgzjiexiDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBgzjiexiVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<JBgzjiexiDTO> getPersonInfo(Long aac001, Long aaz001) throws AppException {
/* 22 */     List<JBgzjiexiDTO> list = (new JBgzjiexiBS()).getPersonInfo(aac001, aaz001);
/* 23 */     if (list == null || list.isEmpty()) {
/* 24 */       throw new AppException("鏈弬鍔犳闄╃鎴栬€呮闄╃宸茬粡缁撴伅杩囦竴娆′簡锛?);
/*    */     }
/* 26 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 27 */     for (int i = 0; i < list.size(); i++) {
/* 28 */       PeopertyDTO peopertyDTO = bs.getPeopertyDTO1(Long.valueOf(((JBgzjiexiDTO)list.get(i)).getAac001().longValue()));
/*    */     }
/*    */     
/* 31 */     return list;
/*    */   }
/*    */   
/*    */   public int PcheckAc43Aae140(Long aac001, String aae140) throws AppException {
/* 35 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 36 */     return bs.findinsurecheck(aac001, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(JBgzjiexiDTO jbdto) throws AppException {
/* 42 */     JBgzjiexiBS bs = new JBgzjiexiBS();
/*    */     
/* 44 */     bs.save(jbdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbgzjiexi\JBgzjiexiVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
