/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.TurnInQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class TurnInQueryBS extends BSSupport {
/*    */   public List<TurnInQueryDTO> findInfomation(String ejc001, String aac001, String aa, String bb, String eac170, String eac071, String ejc003, String aac077) throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     CommonQueryBS query = new CommonQueryBS();
/* 19 */     query.setConnection(sess.connection());
/*    */     
/* 21 */     List<TurnInQueryDTO> list1 = new ArrayList<TurnInQueryDTO>();
/* 22 */     StringBuffer sql = new StringBuffer("select  c.aac003 aac003,  c.aac004 aac004, a.eac170 eac170, a.eac071 eac071, c.aae135 aae135,a.aae041 aae041 ,a.aae042 aae042  ,a.ejc002 ejc002 ,to_number(a.ejc003) ejc003 ,  a.aac076 aac076,   a.aac077 aac077, a.aac080 aac080,  a.aac078 aac078,  to_char(d.aae217,'yyyy-MM-dd') aae217,  (select t.OPERATORNAME from sysuser t where t.username=d.aae011) aae011, a.AAE013 aae013  from jca2 a,ac01 c,ae02 d where a.aac001=c.aac001  and a.aaz002=d.aaz002  and a.eac071 in ('0','1','4')  ");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 29 */     if (!aac001.equals("")) {
/* 30 */       Long aac001_1 = Long.valueOf(aac001);
/* 31 */       sql.append(" and  a.aac001=" + aac001_1);
/*    */     } 
/* 33 */     if (!ejc001.equals("")) {
/* 34 */       Long ejc001_1 = Long.valueOf(ejc001);
/* 35 */       sql.append(" and  b.ejc001=" + ejc001_1);
/*    */     } 
/* 37 */     if (!eac170.equals("")) {
/* 38 */       sql.append(" and a.eac170= '");
/* 39 */       sql.append(eac170);
/* 40 */       sql.append("'");
/*    */     } 
/* 42 */     if (!eac071.equals("")) {
/* 43 */       sql.append(" and  a.eac071= '");
/* 44 */       sql.append(eac071);
/* 45 */       sql.append("'");
/*    */     } 
/* 47 */     if (!ejc003.equals("")) {
/* 48 */       sql.append(" and  a.ejc003= '");
/* 49 */       sql.append(ejc003);
/* 50 */       sql.append(" ' ");
/*    */     } 
/* 52 */     if (!bb.equals("")) {
/* 53 */       sql.append(" and  to_char(d.aae217,'yyyy-mm-dd')<= '");
/* 54 */       sql.append(bb);
/* 55 */       sql.append("'");
/*    */     } 
/* 57 */     if (!aa.equals("")) {
/* 58 */       sql.append(" and  to_char(d.aae217,'yyyy-mm-dd')>= '");
/* 59 */       sql.append(aa);
/* 60 */       sql.append("'");
/*    */     } 
/* 62 */     if (!aac077.equals("")) {
/* 63 */       sql.append(" and  a.aac077 like '%" + aac077);
/* 64 */       sql.append("%' ");
/*    */     } 
/*    */     
/* 67 */     sql.append(" order by c.aac003 ");
/* 68 */     System.out.println(sql);
/* 69 */     query.setQuerySQL(sql.toString());
/* 70 */     Vector<?> vector = query.query();
/* 71 */     Iterator<?> iterator = vector.iterator();
/* 72 */     while (iterator.hasNext()) {
/* 73 */       HashMap tmp = (HashMap)iterator.next();
/* 74 */       TurnInQueryDTO dto = new TurnInQueryDTO();
/* 75 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 76 */       list1.add(dto);
/*    */     } 
/* 78 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\TurnInQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
