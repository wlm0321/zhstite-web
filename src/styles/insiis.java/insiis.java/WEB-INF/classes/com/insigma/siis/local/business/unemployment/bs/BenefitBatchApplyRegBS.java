/*    */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.BenefitBatchApplyRegDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitBatchApplyRegBS
/*    */   extends BenefitApplyRegBS
/*    */ {
/*    */   public List<BenefitBatchApplyRegDTO> retrivePerson(String eab009, String eab030) throws AppException {
/* 27 */     SysCal syscal = new SysCal();
/*    */     
/* 29 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*    */ 
/*    */     
/* 32 */     Query Jcb1Query = HBUtil.getHBSession().createQuery("select t.aac001 from Jcb1 t where t.eab036=:eab036 and t.aae002=:aae002");
/* 33 */     Jcb1Query.setString("eab036", eab009);
/* 34 */     Jcb1Query.setLong("aae002", (new Long(DateUtil.getYM(syscal.getSysdate()).intValue())).longValue());
/* 35 */     List<Long> aac001Lst = Jcb1Query.list();
/* 36 */     if (!aac001Lst.isEmpty()) {
/* 37 */       Query queryAc82 = HBUtil.getHBSession().createQuery("from Ac82 where aac001=:aac001 and eae003='50'  and aae002=:aae002 ");
/* 38 */       queryAc82.setLong("aac001", ((Long)aac001Lst.get(0)).longValue());
/* 39 */       queryAc82.setLong("aae002", (new Long(DateUtil.getYM(syscal.getSysdate()).intValue())).longValue());
/* 40 */       List<Ac82> Ac82List = queryAc82.list();
/* 41 */       if (!Ac82List.isEmpty()) {
/* 42 */         throw new AppException("璇ヨ閬撳凡缁忚璐︼紝璇峰洖閫€璁拌处鍚庡啀璇曪紒");
/*    */       }
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 49 */     String sql = "select x.aac001,a.ejc004,a.ejc001,x.eac001,x.aac003,g.ajc097,a.eae007,a.eae008,a.ajc151,a.ajc076,a.ajc151 salary,x.aae135 from Jcb1 a,Ac01 x,Jc10 g where a.aae002=" + 
/*    */       
/* 51 */       aae002 + " and a.aac001=g.aac001 and a.aac001=x.aac001 and a.ejc001=g.ejc001";
/*    */     
/* 53 */     if (eab009 != null && !eab009.trim().equals("")) {
/* 54 */       sql = String.valueOf(sql) + " and g.eab036='" + eab009 + "'";
/*    */     }
/* 56 */     if (eab030 != null && !eab030.trim().equals("")) {
/* 57 */       sql = String.valueOf(sql) + " and g.eab037='" + eab030 + "'";
/*    */     }
/*    */     
/* 60 */     sql = String.valueOf(sql) + " and a.aac001 not in (select m.aac001 from Jca4 m where m.aae002=" + aae002 + " and m.aae100='1' )  order by a.ejc004,a.ejc001";
/*    */     
/* 62 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*    */ 
/*    */     
/* 65 */     List<BenefitBatchApplyRegDTO> benefitBatchApplyRegDTOLst = new ArrayList<BenefitBatchApplyRegDTO>();
/* 66 */     List<?> list = sQLQuery.list();
/* 67 */     for (int i = 0; i < list.size(); i++) {
/* 68 */       BenefitBatchApplyRegDTO benefitBatchApplyRegDTO = new BenefitBatchApplyRegDTO();
/* 69 */       benefitBatchApplyRegDTO.setAae002(aae002);
/* 70 */       benefitBatchApplyRegDTO.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 71 */       benefitBatchApplyRegDTO.setEjc004(String.valueOf(((Object[])list.get(i))[1]));
/* 72 */       benefitBatchApplyRegDTO.setEjc001(String.valueOf(((Object[])list.get(i))[2]));
/* 73 */       benefitBatchApplyRegDTO.setEac001(String.valueOf(((Object[])list.get(i))[3]));
/* 74 */       benefitBatchApplyRegDTO.setAac003(String.valueOf(((Object[])list.get(i))[4]));
/* 75 */       benefitBatchApplyRegDTO.setAjc097(Long.valueOf(String.valueOf(((Object[])list.get(i))[5])));
/* 76 */       benefitBatchApplyRegDTO.setEae007(String.valueOf(((Object[])list.get(i))[6]));
/* 77 */       benefitBatchApplyRegDTO.setEae008(String.valueOf(((Object[])list.get(i))[7]));
/* 78 */       benefitBatchApplyRegDTO.setAjc151(Double.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/* 79 */       benefitBatchApplyRegDTO.setAjc076(Double.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/* 80 */       benefitBatchApplyRegDTO.setSalary(Double.valueOf(String.valueOf(((Object[])list.get(i))[10])));
/* 81 */       benefitBatchApplyRegDTO.setAae135(String.valueOf(((Object[])list.get(i))[11]));
/* 82 */       benefitBatchApplyRegDTOLst.add(benefitBatchApplyRegDTO);
/*    */     } 
/* 84 */     return benefitBatchApplyRegDTOLst;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String searchStreet(String aae011) throws AppException {
/* 90 */     HBSession sess = HBUtil.getHBSession();
/* 91 */     String hql11 = "from Sysuser  where username=:username";
/* 92 */     Query query111 = sess.createQuery(hql11);
/* 93 */     query111.setString("username", aae011);
/* 94 */     Sysuser sysuser = (Sysuser)query111.uniqueResult();
/*    */     
/* 96 */     String eab036 = sysuser.getEmpid();
/* 97 */     return eab036;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitBatchApplyRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
