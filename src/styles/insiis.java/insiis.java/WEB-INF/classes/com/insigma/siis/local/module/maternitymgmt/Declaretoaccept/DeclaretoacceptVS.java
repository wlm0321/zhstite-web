/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.Declaretoaccept;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*    */ import com.insigma.siis.local.module.maternitymgmt.Declaretoaccept.DeclaretoacceptForm;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class DeclaretoacceptVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(DeclaretoacceptForm form) throws Exception {
/* 18 */     if (form.getAac001() == null || "".equals(form.getAac001().toString())) {
/* 19 */       throw new AppException("璇峰厛閫夋嫨浜哄憳!");
/*    */     }
/* 21 */     if (form.getAaa121() == null || "".equals(form.getAaa121().toString())) {
/* 22 */       throw new AppException("璇峰厛閫夋嫨涓氬姟绫诲瀷!");
/*    */     }
/*    */     
/* 25 */     HBSession sess = HBUtil.getHBSession();
/* 26 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 27 */     query.setLong("aac001", form.getAac001().longValue());
/* 28 */     Ac01 ac01 = query.list().get(0);
/*    */ 
/*    */ 
/*    */     
/* 32 */     YgDTO dto = new YgDTO();
/* 33 */     dto.setAaa121(form.getAaa121());
/* 34 */     dto.setAac001(ac01.getAac001().toString());
/* 35 */     dto.setFunctionid(form.getAaa121());
/* 36 */     dto.setSyncStatus("I");
/* 37 */     dto.setSystemid("003");
/* 38 */     dto.setFromdata("0");
/* 39 */     dto.setEae024("0");
/* 40 */     YgBS bs = new YgBS();
/* 41 */     bs.jfjlshenbao(dto);
/*    */     
/* 43 */     Thread.sleep(2000L);
/*    */ 
/*    */ 
/*    */     
/* 47 */     YgDTO ygdto = new YgDTO();
/* 48 */     ygdto.setAaa121(form.getAaa121());
/* 49 */     ygdto.setAac001(ac01.getAac001().toString());
/* 50 */     ygdto.setEae024("0");
/* 51 */     ygdto.setFunctionid(String.valueOf(form.getAaa121()) + "01");
/* 52 */     ygdto.setFromdata("0");
/* 53 */     ygdto.setSyncStatus("I");
/* 54 */     ygdto.setSystemid("003");
/* 55 */     bs.jfjlshouli(ygdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\Declaretoaccept\DeclaretoacceptVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
