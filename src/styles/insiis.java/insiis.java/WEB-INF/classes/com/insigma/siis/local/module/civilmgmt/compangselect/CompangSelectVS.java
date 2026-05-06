/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.compangselect;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.module.civilmgmt.compangselect.CompangSelectDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.compangselect.MxDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.compangselect.PeopleDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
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
/*    */ public class CompangSelectVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CompangSelectDTO canChange(Long aab001, String aae002) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     CompangSelectDTO dto = new CompangSelectDTO();
/* 35 */     Ab01 Ab01 = (Ab01)sess.createQuery("from Ab01 where aab001 = '" + aab001 + "'").uniqueResult();
/* 36 */     if (Ab01 != null) {
/* 37 */       BeanUtil.propertyCopy(Ab01, dto);
/*    */     }
/*    */     
/* 40 */     Ae10 ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = " + dto.getAaz001()).uniqueResult();
/* 41 */     if (ae10 != null) {
/* 42 */       dto.setAab004(ae10.getAab004());
/*    */     }
/*    */     
/* 45 */     ArrayList<PeopleDTO> pp = new ArrayList<PeopleDTO>();
/* 46 */     CommonQueryBS query_person = new CommonQueryBS();
/* 47 */     query_person.setConnection(sess.connection());
/* 48 */     String sql1 = "select b.eac001,b.aac003,b.aae135,a.eae003,a.eae007,a.eae008,a.aae116 from df04 a,ac01 b where a.aac001 = b.aac001 and a.aaz001 = " + 
/* 49 */       dto.getAaz001() + 
/* 50 */       " and a.eae007=" + aae002 + " group by b.eac001,b.aac003,b.aae135,a.eae003,a.eae007,a.eae008,a.aae116";
/* 51 */     query_person.setQuerySQL(sql1);
/* 52 */     Vector<?> vector_person = query_person.query();
/* 53 */     Iterator<?> iterator_person = vector_person.iterator();
/* 54 */     while (iterator_person.hasNext()) {
/* 55 */       HashMap tmp = (HashMap)iterator_person.next();
/*    */       
/* 57 */       PeopleDTO pp1 = new PeopleDTO();
/* 58 */       CopyIgnoreProperty.copyHashMap(tmp, pp1);
/* 59 */       pp.add(pp1);
/*    */     } 
/*    */     
/* 62 */     dto.setPpData(pp);
/*    */     
/* 64 */     ArrayList<MxDTO> mx = new ArrayList<MxDTO>();
/* 65 */     CommonQueryBS query_person1 = new CommonQueryBS();
/* 66 */     query_person1.setConnection(sess.connection());
/* 67 */     String sql2 = "select b.aae002,d.aaa037,b.eae003,b.eae014,b.eac046,b.aae008,b.aae010,c.aae019 from  df82 b, df83 c, df02 d where  b.eaz047 = c.eaz047  and b.aaz308 = d.aaz308 and b.aaz001 =" + 
/*    */       
/* 69 */       dto.getAaz001() + " and d.aae041=" + aae002 + 
/* 70 */       " group by b.aae002,d.aaa037," + 
/* 71 */       "b.eae003,b.eae014,b.eac046,b.aae008,b.aae010,c.aae019";
/* 72 */     query_person1.setQuerySQL(sql2);
/* 73 */     Vector<?> vector_person1 = query_person1.query();
/* 74 */     Iterator<?> iterator_person1 = vector_person1.iterator();
/* 75 */     while (iterator_person1.hasNext()) {
/* 76 */       HashMap tmp = (HashMap)iterator_person1.next();
/*    */       
/* 78 */       MxDTO mx1 = new MxDTO();
/* 79 */       CopyIgnoreProperty.copyHashMap(tmp, mx1);
/* 80 */       mx.add(mx1);
/*    */     } 
/*    */     
/* 83 */     dto.setMxData(mx);
/*    */     
/* 85 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\compangselect\CompangSelectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
