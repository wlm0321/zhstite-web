/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.lemmamgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.LemmamgmtBS;
/*    */ import com.insigma.siis.local.business.injury.bs.LemmamgmtDTO;
/*    */ import com.insigma.siis.local.module.injurymgmt.lemmamgmt.LemmamgmtFormDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LemmamgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(LemmamgmtFormDTO dto) throws AppException {
/* 19 */     LemmamgmtBS lbs = new LemmamgmtBS();
/* 20 */     LemmamgmtDTO ldto = new LemmamgmtDTO();
/* 21 */     BeanUtil.propertyCopy(dto, ldto);
/* 22 */     ldto.setEaz134(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ134"))));
/* 23 */     lbs.setDto(ldto);
/* 24 */     lbs.save();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String select() throws AppException {
/* 34 */     LemmamgmtBS lbs = new LemmamgmtBS();
/* 35 */     return lbs.select();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void eab032Change(String eab032) throws AppException {
/* 43 */     LemmamgmtBS lbs = new LemmamgmtBS();
/* 44 */     lbs.eab032Change(eab032);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\lemmamgmt\LemmamgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
