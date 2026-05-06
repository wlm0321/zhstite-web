/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.bs.PersoninsurerulesDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ea34;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersoninsurerulesBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<PersoninsurerulesDTO> getRules() throws AppException {
/* 25 */     StringBuffer sql = new StringBuffer();
/* 26 */     sql.append("select a.* from Ea34 a order by a.eac066");
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     CommonQueryBS query = new CommonQueryBS();
/* 29 */     query.setConnection(sess.connection());
/* 30 */     query.setQuerySQL(sql.toString());
/* 31 */     Vector<?> vector = query.query();
/* 32 */     Iterator<?> iterator = vector.iterator();
/* 33 */     List<PersoninsurerulesDTO> dtolst = new ArrayList<PersoninsurerulesDTO>();
/* 34 */     while (iterator.hasNext()) {
/* 35 */       HashMap tmp = (HashMap)iterator.next();
/* 36 */       PersoninsurerulesDTO dto = new PersoninsurerulesDTO();
/* 37 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 38 */       dtolst.add(dto);
/*    */     } 
/* 40 */     return dtolst;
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
/*    */ 
/*    */   
/*    */   public List<PersoninsurerulesDTO> getInsureRules(String eac066, String aae140) throws AppException {
/* 56 */     StringBuffer sql = new StringBuffer();
/* 57 */     sql.append("select a.* from Ea34 a where a.eac066=" + eac066);
/* 58 */     if (aae140 != null && !aae140.equals(""))
/* 59 */       sql.append(" and a.aae140=" + aae140); 
/* 60 */     HBSession sess = HBUtil.getHBSession();
/* 61 */     CommonQueryBS query = new CommonQueryBS();
/* 62 */     query.setConnection(sess.connection());
/* 63 */     query.setQuerySQL(sql.toString());
/* 64 */     Vector<?> vector = query.query();
/* 65 */     Iterator<?> iterator = vector.iterator();
/* 66 */     List<PersoninsurerulesDTO> dtolst = new ArrayList<PersoninsurerulesDTO>();
/* 67 */     while (iterator.hasNext()) {
/* 68 */       HashMap tmp = (HashMap)iterator.next();
/* 69 */       PersoninsurerulesDTO dto = new PersoninsurerulesDTO();
/* 70 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 71 */       dtolst.add(dto);
/*    */     } 
/* 73 */     return dtolst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PersoninsurerulesDTO dto) throws AppException {
/* 84 */     HBSession sess = HBUtil.getHBSession();
/* 85 */     Ea34 ea34 = new Ea34();
/* 86 */     CopyEventBeanExtends.copy(dto, ea34);
/* 87 */     ea34.setEaz130(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ130"))));
/* 88 */     sess.save(ea34);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void update(PersoninsurerulesDTO dto) throws AppException {
/* 96 */     HBSession sess = HBUtil.getHBSession();
/* 97 */     Ea34 ea34 = new Ea34();
/* 98 */     CopyEventBeanExtends.copy(dto, ea34);
/* 99 */     sess.update(ea34);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\PersoninsurerulesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
