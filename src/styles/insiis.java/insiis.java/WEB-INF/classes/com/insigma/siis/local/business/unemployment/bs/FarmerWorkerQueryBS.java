/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.FarmerWorkerQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class FarmerWorkerQueryBS
/*    */   extends BSSupport {
/*    */   public List<FarmerWorkerQueryDTO> findInfomation(String aac001, String aae135, String aac003, String ejc001, String aa, String bb) throws AppException {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     CommonQueryBS query = new CommonQueryBS();
/* 21 */     query.setConnection(sess.connection());
/*    */     
/* 23 */     List<FarmerWorkerQueryDTO> list1 = new ArrayList<FarmerWorkerQueryDTO>();
/* 24 */     StringBuffer sql = new StringBuffer(" select (rownum) xh,c.* from (select a.ejc004 ejc004,b.aac003  aac003,a.ejc001  ejc001 ,b.aae135 aae135,a.eac046 eac046,to_char(a.ejc007,'yyyyMMdd') ejc007,a.aae013  aae013 from jca6 a,ac01  b where a.aac001=b.aac001    ");
/*    */     
/* 26 */     if (!aac001.equals("")) {
/* 27 */       Long aac001_1 = Long.valueOf(aac001);
/* 28 */       sql.append(" and  b.aac001=" + aac001_1);
/*    */     } 
/* 30 */     if (!aa.equals("")) {
/* 31 */       sql.append(" and  to_char(a.ejc007,'yyyy-mm-dd')>= '");
/* 32 */       sql.append(aa);
/* 33 */       sql.append("'");
/*    */     } 
/* 35 */     if (!bb.equals("")) {
/* 36 */       sql.append(" and  to_char(a.ejc007,'yyyy-mm-dd')<= '");
/* 37 */       sql.append(bb);
/* 38 */       sql.append("'");
/*    */     } 
/* 40 */     if (!ejc001.equals("")) {
/* 41 */       sql.append(" and  a.ejc001 like '%" + ejc001 + "%' ");
/*    */     }
/* 43 */     sql.append(" order by a.ejc001) c");
/* 44 */     System.out.println(sql);
/* 45 */     query.setQuerySQL(sql.toString());
/* 46 */     Vector<?> vector = query.query();
/* 47 */     Iterator<?> iterator = vector.iterator();
/* 48 */     while (iterator.hasNext()) {
/* 49 */       HashMap tmp = (HashMap)iterator.next();
/* 50 */       FarmerWorkerQueryDTO dto = new FarmerWorkerQueryDTO();
/* 51 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 52 */       list1.add(dto);
/*    */     } 
/* 54 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\FarmerWorkerQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
