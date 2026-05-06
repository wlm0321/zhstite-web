/*    */ package WEB.com.insigma.siis.local.module.maternitymgmt.birthindustrytcdeclare;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.birthindustrytcdeclare.bs.BirthindustrytcdeclareBS;
/*    */ import com.insigma.siis.local.module.maternitymgmt.birthindustrytcdeclare.birthindustrytcdeclareDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class birthindustrytcdeclareVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List getPersonAlterInfo(String aae036) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     StringBuffer buff = new StringBuffer("select t.aae111,t.aae006,t.aab004a,t.eae281,t.eae283,t.eac09001,t.aae18001,t.eac09002,t.aae18002,t.eac09003,t.aae18003,t.eac09004,t.aae18004, t.eac09005,t.aae18005,t.eac09006,t.aae18006,t.eac09007,t.aae18007,t.eac09008,t.aae18008, t.eac09009,t.aae18009,t.eac09010,t.aae18010,t.eac09011,t.aae18011,t.eac09012,t.aae18012,t.aae036  from ba_18002 t where t.aae016 is null and  t.aae111 not in (select a.aae111 from ba18002 a ) ");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 31 */     if (aae036 != null && !"".equalsIgnoreCase(aae036)) {
/* 32 */       buff.append(" and to_char(t.aae036,'yyyy-mm-dd')='" + aae036 + "'");
/*    */     }
/* 34 */     buff.append(" order by t.aae036");
/* 35 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 36 */     List list = sQLQuery.list();
/* 37 */     if (list.size() <= 0) {
/* 38 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*    */     }
/*    */     
/* 41 */     return list;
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
/*    */   public void save(birthindustrytcdeclareDTO dto) throws AppException {
/* 55 */     BirthindustrytcdeclareBS bs = new BirthindustrytcdeclareBS();
/* 56 */     bs.save(dto);
/*    */   }
/*    */   
/*    */   public void saveFail(birthindustrytcdeclareDTO dto) throws AppException {
/* 60 */     BirthindustrytcdeclareBS bs = new BirthindustrytcdeclareBS();
/* 61 */     bs.saveFail(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\maternitymgmt\birthindustrytcdeclare\birthindustrytcdeclareVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
