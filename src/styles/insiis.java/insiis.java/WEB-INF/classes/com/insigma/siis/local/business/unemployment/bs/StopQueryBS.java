/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.StopQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class StopQueryBS extends BSSupport {
/*    */   public List<StopQueryDTO> findInfomation(String ejc001, String aac001, String aa, String bb) throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     CommonQueryBS query = new CommonQueryBS();
/* 19 */     query.setConnection(sess.connection());
/*    */     
/* 21 */     List<StopQueryDTO> list1 = new ArrayList<StopQueryDTO>();
/* 22 */     StringBuffer sql = new StringBuffer("select a.ejc001 ejc001, d.aac003 aac003,  d.aae135 aae135,   substr(to_char(c.eae007),1,4)||'-'||substr(to_char(c.eae007),5,2) eae007,  substr(to_char(c.eae008),1,4)||'-'||substr(to_char(c.eae008),5,2) eae008, a.AJC097 ajc097,a.AJC059 ajc059,a.AAB004 aab004, decode(nvl(a.EJC007,''),'','',to_char(a.EJC007,'yyyy-MM-dd')) ejc007, a.AAE013 aae013  from jca8 a,ac60 c,ac01 d,ae02 b where a.aac001=c.aac001 and a.aac001=d.aac001 and c.eae003='50' and a.aaz002=b.aaz002 ");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     if (!aac001.equals("")) {
/* 29 */       Long aac001_1 = Long.valueOf(aac001);
/* 30 */       sql.append(" and  a.aac001=" + aac001_1);
/*    */     } 
/* 32 */     if (!ejc001.equals("")) {
/* 33 */       Long ejc001_1 = Long.valueOf(ejc001);
/* 34 */       sql.append(" and  a.ejc001=" + ejc001_1);
/*    */     } 
/* 36 */     if (!aa.equals("")) {
/* 37 */       sql.append(" and  to_char(b.aae217,'yyyy-mm-dd')>= '");
/* 38 */       sql.append(aa);
/* 39 */       sql.append("'");
/*    */     } 
/* 41 */     if (!bb.equals("")) {
/* 42 */       sql.append(" and  to_char(b.aae217,'yyyy-mm-dd')<= '");
/* 43 */       sql.append(bb);
/* 44 */       sql.append("'");
/*    */     } 
/* 46 */     sql.append(" order by a.ejc001 ");
/* 47 */     query.setQuerySQL(sql.toString());
/* 48 */     Vector<?> vector = query.query();
/* 49 */     Iterator<?> iterator = vector.iterator();
/* 50 */     while (iterator.hasNext()) {
/* 51 */       HashMap tmp = (HashMap)iterator.next();
/* 52 */       StopQueryDTO dto = new StopQueryDTO();
/* 53 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 54 */       list1.add(dto);
/*    */     } 
/* 56 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\StopQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
