/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.Vector;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YearPolicyParaBS
/*    */   extends BSSupport
/*    */ {
/*    */   public double getYearPolicyPara(String eaa022, Long aae003) throws AppException {
/* 32 */     HBSession session = HBUtil.getHBSession();
/* 33 */     CommonQueryBS query = new CommonQueryBS();
/* 34 */     query.setConnection(session.connection());
/* 35 */     String sql = "select a.eaa023 from Aa02 a where a.eaa022 ='" + eaa022 + "'" + " and a.eaa021 = (select max(b.eaa021) from Aa02 b where b.eaa022 ='" + eaa022 + "'" + " and b.eaa021 <=" + aae003 + ")";
/* 36 */     query.setQuerySQL(sql);
/* 37 */     Vector<?> vector = query.query();
/* 38 */     Iterator<?> iterator = vector.iterator();
/* 39 */     if (iterator.hasNext()) {
/* 40 */       HashMap tmp = (HashMap)iterator.next();
/* 41 */       Double eaa023 = Double.valueOf(tmp.get("eaa023").toString());
/* 42 */       return eaa023.doubleValue();
/*    */     } 
/*    */     
/* 45 */     throw new AppException("鍙栧緱骞村害寰佺瓥鍙傛暟澶辫触!");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\YearPolicyParaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
