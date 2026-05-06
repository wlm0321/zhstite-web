/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.enterbenefitpatch2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitpatchBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitpatchInfoDTO;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.enterbenefitpatch2.EnterbenefitpatchFormDTO2;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnterbenefitpatchVS2
/*    */   extends VSSupport
/*    */ {
/*    */   public List<EnterbenefitpatchInfoDTO> loadBasicInfo(String aac001, String aaz001, String eab009, String aae008, Long aae002) throws AppException {
/* 21 */     if (aaz001 != null && !aaz001.equals("") && 
/* 22 */       !BenefitPublicBS.isUserArea(Long.valueOf(aaz001))) {
/* 23 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*    */     }
/*    */     
/* 26 */     return (new EnterbenefitpatchBS()).loadBasicInfo(aac001, aaz001, eab009, aae008, aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EnterbenefitpatchFormDTO2 formdto) throws Exception {
/* 37 */     YgDTO ygdto = new YgDTO();
/* 38 */     ygdto.setAaa121("F13");
/* 39 */     ygdto.setSyncStatus("I");
/* 40 */     ygdto.setSystemid("003");
/* 41 */     ygdto.setFromdata("0");
/* 42 */     ygdto.setEae024("0");
/* 43 */     YgBS ygbs = new YgBS();
/*    */ 
/*    */     
/* 46 */     String jsonstr = formdto.getGridAac001();
/* 47 */     if (jsonstr == null || jsonstr.equals("")) {
/* 48 */       throw new AppException("璇烽€夋嫨浜哄憳");
/*    */     }
/*    */     
/* 51 */     String[] aac001Array = jsonstr.split(",");
/*    */ 
/*    */     
/* 54 */     for (int i = 0; i < aac001Array.length; i++) {
/* 55 */       ygdto.setAac001(aac001Array[i]);
/* 56 */       ygdto.setFunctionid("F13");
/* 57 */       ygbs.jfjlshenbao(ygdto);
/* 58 */       Thread.sleep(2000L);
/* 59 */       ygdto.setFunctionid("F1301");
/* 60 */       ygbs.jfjlshouli(ygdto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\enterbenefitpatch2\EnterbenefitpatchVS2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
