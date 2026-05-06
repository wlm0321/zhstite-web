/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.OtherQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class OtherQueryBS extends BSSupport {
/*    */   public List<OtherQueryDTO> findInfomation(String ejc014, String aac001, String aa, String bb) throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     CommonQueryBS query = new CommonQueryBS();
/* 19 */     query.setConnection(sess.connection());
/*    */     
/* 21 */     List<OtherQueryDTO> list1 = new ArrayList<OtherQueryDTO>();
/* 22 */     StringBuffer sql = new StringBuffer(" select  c.aac003 aac003,  c.aae135 aae135,  a.EJC014 ejc014,   a.EAC046 eac046,  to_char(d.aae217,'yyyy-MM-dd') sprq ,  to_char(d.aae217,'yyyy-MM-dd') ffrq,   (select k.operatorname from SYSUSER k  where k.username=d.aae011) aae011,   a.AAE013 aae013 from jca1 a,ac01 c,ae02 d where a.aac001=c.aac001 and a.aaz002=d.aaz002");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 28 */     if (!aac001.equals("")) {
/* 29 */       Long aac001_1 = Long.valueOf(aac001);
/* 30 */       sql.append(" and  a.aac001=" + aac001_1);
/*    */     } 
/* 32 */     if (!ejc014.equals("")) {
/* 33 */       Long ejc014_1 = Long.valueOf(ejc014);
/* 34 */       sql.append(" and  a.ejc014=" + ejc014_1);
/*    */     } 
/* 36 */     if (!aa.equals("")) {
/* 37 */       sql.append(" and  to_char(d.aae217,'yyyy-mm-dd')>= '");
/* 38 */       sql.append(aa);
/* 39 */       sql.append("'");
/*    */     } 
/* 41 */     if (!bb.equals("")) {
/* 42 */       sql.append(" and  to_char(d.aae217,'yyyy-mm-dd')<= '");
/* 43 */       sql.append(bb);
/* 44 */       sql.append("'");
/*    */     } 
/*    */     
/* 47 */     sql.append(" order by sprq ");
/*    */     
/* 49 */     query.setQuerySQL(sql.toString());
/* 50 */     Vector<?> vector = query.query();
/* 51 */     Iterator<?> iterator = vector.iterator();
/* 52 */     while (iterator.hasNext()) {
/* 53 */       HashMap tmp = (HashMap)iterator.next();
/* 54 */       OtherQueryDTO dto = new OtherQueryDTO();
/* 55 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 56 */       list1.add(dto);
/*    */     } 
/* 58 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\OtherQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
