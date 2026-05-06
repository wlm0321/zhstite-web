/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.VirtualEnterpriseQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class VirtualEnterpriseQueryBS
/*    */   extends BSSupport {
/*    */   public List<VirtualEnterpriseQueryDTO> findInfomation(String aac001, String aab004, String aae216, String aae216_1) throws AppException {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     CommonQueryBS query = new CommonQueryBS();
/* 21 */     query.setConnection(sess.connection());
/* 22 */     List<VirtualEnterpriseQueryDTO> list1 = new ArrayList<VirtualEnterpriseQueryDTO>();
/* 23 */     StringBuffer sql = new StringBuffer("select  c.aac003 aac003, c.aac004 aac004, c.aae135 aae135,a.aac076 aac076,a.aae041 aae041 ,a.aae042 aae042 ,a.ejc002 ejc002, to_char(d.aae217,'yyyy-MM-dd') aae217, a.aac080 aac080,  a.aac078 aac078, (select t.OPERATORNAME from sysuser t where t.username=d.aae011) aae011, a.aae013 aae013 from jca2 a,ac01 c,ae02 d  where a.aac001=c.aac001  and a.aaz002=d.aaz002  and a.eac071 in ('0','1','4') ");
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     if (!aab004.equals("")) {
/* 29 */       sql.append(" and  a.aac076 like '");
/* 30 */       sql.append(aab004);
/* 31 */       sql.append("'");
/*    */     } 
/* 33 */     if (!aae216.equals("")) {
/* 34 */       sql.append(" and  to_char(d.aae216)>= '");
/* 35 */       sql.append(aae216);
/* 36 */       sql.append("'");
/*    */     } 
/* 38 */     if (!aae216_1.equals("")) {
/* 39 */       sql.append(" and  to_char(d.aae216)<= '");
/* 40 */       sql.append(aae216_1);
/* 41 */       sql.append("'");
/*    */     } 
/*    */     
/* 44 */     if (!aac001.equals("")) {
/* 45 */       Long aac001_1 = Long.valueOf(aac001);
/* 46 */       sql.append(" and  a.aac001=" + aac001_1);
/*    */     } 
/* 48 */     sql.append(" order by c.aac003 ");
/* 49 */     System.out.println(sql);
/* 50 */     query.setQuerySQL(sql.toString());
/* 51 */     Vector<?> vector = query.query();
/* 52 */     Iterator<?> iterator = vector.iterator();
/* 53 */     while (iterator.hasNext()) {
/* 54 */       HashMap tmp = (HashMap)iterator.next();
/* 55 */       VirtualEnterpriseQueryDTO dto = new VirtualEnterpriseQueryDTO();
/* 56 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 57 */       list1.add(dto);
/*    */     } 
/* 59 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\VirtualEnterpriseQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
