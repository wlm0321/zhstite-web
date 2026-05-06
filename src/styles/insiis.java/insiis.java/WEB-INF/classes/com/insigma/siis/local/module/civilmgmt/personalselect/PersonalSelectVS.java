/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.personalselect;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df04;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.module.civilmgmt.personalselect.MxDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.personalselect.PersonalSelectDTO;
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
/*    */ public class PersonalSelectVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PersonalSelectDTO canChange(Long aac001) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     PersonalSelectDTO dto = new PersonalSelectDTO();
/*    */     
/* 43 */     List<Df04> li_df04 = sess.createQuery("from Df04 where aae116='0' and aac001=" + aac001 + " order by aae003 desc").list();
/* 44 */     if (li_df04.size() > 0) {
/* 45 */       BeanUtil.propertyCopy(li_df04.get(0), dto);
/*    */     }
/* 47 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = " + aac001).uniqueResult();
/* 48 */     if (ac01 != null) {
/* 49 */       BeanUtil.propertyCopy(ac01, dto);
/*    */     }
/*    */     
/* 52 */     Ab01 ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = " + ((Df04)li_df04.get(0)).getAaz001()).uniqueResult();
/* 53 */     if (ab01 != null) {
/* 54 */       dto.setAab001(ab01.getAab001());
/*    */     }
/*    */     
/* 57 */     Ae10 ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = " + ((Df04)li_df04.get(0)).getAaz001()).uniqueResult();
/* 58 */     if (ae10 != null) {
/* 59 */       dto.setAab004(ae10.getAab004());
/*    */     }
/*    */     
/* 62 */     ArrayList<MxDTO> mx = new ArrayList<MxDTO>();
/* 63 */     CommonQueryBS query_person = new CommonQueryBS();
/* 64 */     query_person.setConnection(sess.connection());
/* 65 */     String sql1 = "select a.aae002,a.eae003,a.eae014,a.eac046,a.eic013,a.aae145,a.aae008,a.aae010,b.aae019,c.aaa037 from df82 a,df83 b ,aa17 c where a.eaz047 = b.eaz047 and b.aaa036 = c.aaa036 and a.aac001 = " + 
/*    */       
/* 67 */       aac001;
/* 68 */     query_person.setQuerySQL(sql1);
/* 69 */     Vector<?> vector_person = query_person.query();
/* 70 */     Iterator<?> iterator_person = vector_person.iterator();
/* 71 */     while (iterator_person.hasNext()) {
/* 72 */       HashMap tmp = (HashMap)iterator_person.next();
/*    */       
/* 74 */       MxDTO mx1 = new MxDTO();
/* 75 */       CopyIgnoreProperty.copyHashMap(tmp, mx1);
/* 76 */       mx.add(mx1);
/*    */     } 
/*    */     
/* 79 */     dto.setMxData(mx);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 88 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\personalselect\PersonalSelectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
