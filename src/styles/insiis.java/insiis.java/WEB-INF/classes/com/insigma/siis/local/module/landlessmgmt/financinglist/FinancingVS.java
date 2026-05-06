/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.financinglist;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.module.landlessmgmt.financinglist.FinancingDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Hibernate;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.transform.AliasToBeanResultTransformer;
/*    */ import org.hibernate.transform.ResultTransformer;
/*    */ import org.hibernate.type.Type;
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
/*    */ public class FinancingVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinancingDTO> getFinancingList(String aac147, String aab301, String aaf013, String aaf030, String bac150, String bab107, String sfcz) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 34 */     StringBuffer sb = new StringBuffer();
/* 35 */     sb.append("select * from ( ");
/* 36 */     sb.append(" select ");
/* 37 */     sb.append("   a.bac150 ,");
/* 38 */     sb.append("   a.aac003 ,");
/* 39 */     sb.append("   a.aac147 ,");
/* 40 */     sb.append("   sbp_public.f_Get_Codeview('AAC004',a.aac004) aac004,");
/* 41 */     sb.append("   a.bac006 ,");
/* 42 */     sb.append("   a.bac148 ,");
/* 43 */     sb.append("   a.aab301 ,");
/* 44 */     sb.append("   sbp_public.f_Get_Codeview('EAB009',b.aaf013) aaf013 ,");
/* 45 */     sb.append("   sbp_public.f_Get_Codeview('EAB030',b.aaf030) aaf030,");
/* 46 */     sb.append("   a.bab110 ,");
/* 47 */     sb.append("   b.bab107 ,");
/* 48 */     sb.append("  (case when (select count(0) from ac43 t where t.aac001=c.aac001 and aae140='12' and t.aaa121='A20999' and t.aae078='1')>0 then '鏄? else '鍚? end) sfcz ");
/* 49 */     sb.append(" from bc15 a, bb10 b,ac01 c ");
/* 50 */     sb.append("where a.baz216 = b.baz216 ");
/* 51 */     sb.append("  and a.aac147 = c.aae135 ");
/* 52 */     sb.append(") t where 1 = 1  ");
/* 53 */     if (aac147 != null && !"".equals(aac147)) {
/* 54 */       sb.append(" and t.aac147 = '" + aac147 + "' ");
/*    */     }
/* 56 */     if (aab301 != null && !"".equals(aab301)) {
/* 57 */       sb.append(" and t.aab301 = '" + aab301 + "' ");
/*    */     }
/* 59 */     if (aaf013 != null && !"".equals(aaf013)) {
/* 60 */       sb.append(" and t.aaf013 = '" + aaf013 + "' ");
/*    */     }
/* 62 */     if (aaf030 != null && !"".equals(aaf030)) {
/* 63 */       sb.append(" and t.aaf030 = '" + aaf030 + "' ");
/*    */     }
/* 65 */     if (bac150 != null && !"".equals(bac150)) {
/* 66 */       sb.append(" and t.bac150 = '" + bac150 + "' ");
/*    */     }
/* 68 */     if (bab107 != null && !"".equals(bab107)) {
/* 69 */       sb.append(" and t.bab107 = '" + bab107 + "' ");
/*    */     }
/* 71 */     if (sfcz != null && !"".equals(sfcz)) {
/* 72 */       if (sfcz.equals("1")) {
/* 73 */         sb.append(" and t.sfcz = '鏄? ");
/*    */       } else {
/* 75 */         sb.append(" and t.sfcz = '鍚? ");
/*    */       } 
/*    */     }
/*    */     
/* 79 */     Query query = sess.createSQLQuery(sb.toString())
/* 80 */       .addScalar("bac150", (Type)Hibernate.STRING)
/* 81 */       .addScalar("aac003", (Type)Hibernate.STRING)
/* 82 */       .addScalar("aac147", (Type)Hibernate.STRING)
/* 83 */       .addScalar("aac004", (Type)Hibernate.STRING)
/* 84 */       .addScalar("bac006", (Type)Hibernate.STRING)
/* 85 */       .addScalar("bac148", (Type)Hibernate.STRING)
/* 86 */       .addScalar("aab301", (Type)Hibernate.STRING)
/* 87 */       .addScalar("aaf013", (Type)Hibernate.STRING)
/* 88 */       .addScalar("aaf030", (Type)Hibernate.STRING)
/* 89 */       .addScalar("bab107", (Type)Hibernate.STRING)
/* 90 */       .addScalar("bab110", (Type)Hibernate.STRING)
/* 91 */       .addScalar("sfcz", (Type)Hibernate.STRING).setResultTransformer((ResultTransformer)new AliasToBeanResultTransformer(FinancingDTO.class));
/*    */     
/* 93 */     List<FinancingDTO> list = query.list();
/* 94 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\financinglist\FinancingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
