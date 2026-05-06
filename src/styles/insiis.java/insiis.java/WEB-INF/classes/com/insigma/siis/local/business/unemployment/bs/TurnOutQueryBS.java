/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.TurnOutQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class TurnOutQueryBS extends BSSupport {
/*    */   public List<TurnOutQueryDTO> findInfomation(String ead184, String aac001, String aa, String bb, String eac170, String eac071, String ejc003, String aac077) throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     CommonQueryBS query = new CommonQueryBS();
/* 19 */     query.setConnection(sess.connection());
/*    */     
/* 21 */     List<TurnOutQueryDTO> list1 = new ArrayList<TurnOutQueryDTO>();
/* 22 */     StringBuffer sql = new StringBuffer(" select a.aae005 aae005 , a.ead184 ead184, c.aac003 aac003, c.aae135 aae135, c.aac004 aac004 ,a.eac170  eac170, a.eac071 eac071,e.aab004 aac076,  a.ejc002 ejc002,   to_number(a.ejc003) ejc003, f.aae041 aae041 ,f.aae042 aae042,a.aac077, a.aac080 aac080, a.aac078 aac078,  to_char(d.aae217,'yyyy-MM-dd') aae217, a.eac072 eac072 ,(select t.OPERATORNAME from sysuser t where t.username=d.aae011) aae011, a.AAE013 aae013 from jca2 a,ac01 c,ae02 d,ae10 e ,jc21 f where a.aac001=c.aac001 and a.aaz002=d.aaz002 and f.aaz308=a.aaz308 and a.eac071 in ('2','3') and a.aaz001=e.aaz001  ");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     if (!aac001.equals("")) {
/* 29 */       Long aac001_1 = Long.valueOf(aac001);
/* 30 */       sql.append(" and  a.aac001=" + aac001_1);
/*    */     } 
/* 32 */     if (!ead184.equals("")) {
/*    */       
/* 34 */       sql.append(" and  a.ead184 like '%" + ead184);
/* 35 */       sql.append("%' ");
/*    */     } 
/* 37 */     if (!aac077.equals("")) {
/*    */       
/* 39 */       sql.append(" and  a.aac077 like '%" + aac077);
/* 40 */       sql.append("%' ");
/*    */     } 
/* 42 */     if (!aa.equals("")) {
/* 43 */       sql.append(" and  to_char(d.aae217,'yyyy-mm-dd')>= '");
/* 44 */       sql.append(aa);
/* 45 */       sql.append("'");
/*    */     } 
/* 47 */     if (!bb.equals("")) {
/* 48 */       sql.append(" and  to_char(d.aae217,'yyyy-mm-dd')<= '");
/* 49 */       sql.append(bb);
/* 50 */       sql.append("'");
/*    */     } 
/* 52 */     if (!eac170.equals("")) {
/* 53 */       sql.append(" and a.eac170= '");
/* 54 */       sql.append(eac170);
/* 55 */       sql.append("'");
/*    */     } 
/* 57 */     if (!eac071.equals("")) {
/* 58 */       sql.append(" and  a.eac071= '");
/* 59 */       sql.append(eac071);
/* 60 */       sql.append("'");
/*    */     } 
/* 62 */     if (!ejc003.equals("")) {
/* 63 */       sql.append(" and  a.ejc003= '");
/* 64 */       sql.append(ejc003);
/* 65 */       sql.append(" ' ");
/*    */     } 
/*    */     
/* 68 */     sql.append(" order by a.ead184 ");
/* 69 */     System.out.println(sql);
/* 70 */     query.setQuerySQL(sql.toString());
/* 71 */     Vector<?> vector = query.query();
/* 72 */     Iterator<?> iterator = vector.iterator();
/* 73 */     while (iterator.hasNext()) {
/* 74 */       HashMap tmp = (HashMap)iterator.next();
/* 75 */       TurnOutQueryDTO dto = new TurnOutQueryDTO();
/* 76 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*    */ 
/*    */       
/* 79 */       list1.add(dto);
/*    */     } 
/* 81 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\TurnOutQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
