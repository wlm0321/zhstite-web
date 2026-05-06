/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class FundEntryBackPay1BS
/*    */   extends BSSupport {
/*    */   public PerBankAccountDTO getAccountDTO(Long ead001) throws AppException {
/* 16 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 17 */     HBSession session = HBUtil.getHBSession();
/* 18 */     String sql = "select distinct sbp_public.f_Get_Codeview('AAE008',d.aae008) aae008,d.aae010,trim(d.aae009) aae009 from Ad10 a,Ab10 b,Ac43 c,Ac13 d where a.ead001=b.ead001 and b.eaz035=c.eaz035 and c.aaz308=d.aaz308 and a.ead001=" + ead001;
/* 19 */     CommonQueryBS query = new CommonQueryBS();
/* 20 */     query.setConnection(session.connection());
/* 21 */     query.setQuerySQL(sql);
/* 22 */     Vector<?> vector = query.query();
/* 23 */     Iterator<?> iterator = vector.iterator();
/* 24 */     if (iterator.hasNext()) {
/* 25 */       while (iterator.hasNext()) {
/* 26 */         HashMap tmp = (HashMap)iterator.next();
/*    */         
/* 28 */         if (tmp.get("aae008") != null)
/* 29 */           pdto.setAae008(tmp.get("aae008").toString()); 
/* 30 */         if (tmp.get("aae009") != null)
/* 31 */           pdto.setAae009(tmp.get("aae009").toString()); 
/* 32 */         if (tmp.get("aae010") != null)
/* 33 */           pdto.setAae010(tmp.get("aae010").toString()); 
/*    */       } 
/*    */     } else {
/* 36 */       sql = "select * from (select sbp_public.f_Get_Codeview('AAE008', a.aaz313) aae008 from ad18 a  where a.ead001 = " + ead001 + " and a.aaz312='AAE008') a," + 
/* 37 */         " (select a.aaz313 aae009 from ad18 a where a.ead001=" + ead001 + " and a.aaz312='AAE009') b, (select a.aaz313 aae010 from ad18 a  where a.ead001=" + ead001 + " and a.aaz312='AAE010') c";
/* 38 */       query.setConnection(session.connection());
/* 39 */       query.setQuerySQL(sql);
/* 40 */       vector = query.query();
/* 41 */       iterator = vector.iterator();
/* 42 */       if (iterator.hasNext())
/* 43 */         while (iterator.hasNext()) {
/* 44 */           HashMap tmp = (HashMap)iterator.next();
/* 45 */           if (tmp.get("aae008") != null)
/* 46 */             pdto.setAae008(tmp.get("aae008").toString()); 
/* 47 */           if (tmp.get("aae009") != null)
/* 48 */             pdto.setAae009(tmp.get("aae009").toString()); 
/* 49 */           if (tmp.get("aae010") != null) {
/* 50 */             pdto.setAae010(tmp.get("aae010").toString());
/*    */           }
/*    */         }  
/*    */     } 
/* 54 */     return pdto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FundEntryBackPay1BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
