/*    */ package WEB.com.insigma.siis.local.module.common.insuredefinitionrules;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.CollectionRulesTypeBS;
/*    */ import com.insigma.siis.local.business.common.bs.InsureDefinitionRulesBS;
/*    */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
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
/*    */ public class InsureDefinitionRulesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<InsureRulesDTO> getRules(String eab014, String aab019, String aae140) throws AppException {
/* 25 */     InsureDefinitionRulesBS bs = new InsureDefinitionRulesBS();
/* 26 */     return bs.getRules(eab014, aab019, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getSpecialLogo(Long aaz289) throws AppException {
/* 33 */     CollectionRulesTypeBS bs = new CollectionRulesTypeBS();
/* 34 */     return bs.getSpecialLogo(aaz289);
/*    */   }
/*    */ 
/*    */   
/*    */   public void saveOrgInsure(InsureRulesDTO dto) throws AppException {
/* 39 */     if (dto == null)
/* 40 */       throw new AppException("娌℃湁瀹氫箟鏂拌鍒?); 
/* 41 */     InsureDefinitionRulesBS bs = new InsureDefinitionRulesBS();
/* 42 */     bs.saveorupdate(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\insuredefinitionrules\InsureDefinitionRulesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
