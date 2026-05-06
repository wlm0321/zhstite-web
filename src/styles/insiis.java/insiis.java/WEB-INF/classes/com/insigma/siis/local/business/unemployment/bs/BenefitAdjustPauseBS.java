/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitAdjustPauseDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb4;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb4Id;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitAdjustPauseBS
/*     */ {
/*     */   private List<BenefitApplyRegDTO> benefitApplyRegDTOLst;
/*     */   
/*     */   public List<BenefitAdjustPauseDTO> retrivePerson(String eab009, String eab030) throws AppException {
/*  29 */     SysCal syscal = new SysCal();
/*     */     
/*  31 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*     */ 
/*     */     
/*  34 */     Query Jcb1Query = HBUtil.getHBSession().createQuery("select t.aac001 from Jcb3 t where t.eab036=:eab036 and t.aae002=:aae002");
/*  35 */     Jcb1Query.setString("eab036", eab009);
/*  36 */     Jcb1Query.setLong("aae002", (new Long(DateUtil.getYM(syscal.getSysdate()).intValue())).longValue());
/*  37 */     List<Long> aac001Lst = Jcb1Query.list();
/*  38 */     if (!aac001Lst.isEmpty()) {
/*  39 */       Query queryAc82 = HBUtil.getHBSession().createQuery("from Ac82 where aac001=:aac001 and eae003='50'  and aae002=:aae002 and eae014='1' ");
/*  40 */       queryAc82.setLong("aac001", ((Long)aac001Lst.get(0)).longValue());
/*  41 */       queryAc82.setLong("aae002", (new Long(DateUtil.getYM(syscal.getSysdate()).intValue())).longValue());
/*  42 */       List<Ac82> Ac82List = queryAc82.list();
/*  43 */       if (!Ac82List.isEmpty()) {
/*  44 */         throw new AppException("璇ヨ閬撳凡缁忚璐︼紝璇峰洖閫€璁拌处鍚庡啀璇曪紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  50 */     String sql = "select x.aac001,a.ejc004,a.ejc001,x.eac001,x.aac003,g.ajc097,a.eae007,a.eae008,a.ajc151,a.ajc076,(a.ajc076+a.ajc151) salary,x.aae135 from Jcb3 a,Ac01 x,Jc10 g where a.aae002<=" + 
/*     */       
/*  52 */       aae002 + " and a.aac001=g.aac001 and a.aac001=x.aac001 and a.ejc001=g.ejc001";
/*     */     
/*  54 */     if (eab009 != null && !eab009.trim().equals("")) {
/*  55 */       sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */     }
/*  57 */     if (eab030 != null && !eab030.trim().equals("")) {
/*  58 */       sql = String.valueOf(sql) + " and g.eab037='" + eab030 + "'";
/*     */     }
/*     */     
/*  61 */     sql = String.valueOf(sql) + " and a.aac001 not in (select m.aac001 from Jcb4 m where m.aae002<=" + aae002 + " and m.aae100='1' )  order by a.ejc004,a.ejc001";
/*     */     
/*  63 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*     */ 
/*     */     
/*  66 */     List<BenefitAdjustPauseDTO> benefitAdjustPauseDTOLst = new ArrayList<BenefitAdjustPauseDTO>();
/*  67 */     List<?> list = sQLQuery.list();
/*  68 */     for (int i = 0; i < list.size(); i++) {
/*  69 */       BenefitAdjustPauseDTO benefitAdjustPauseDTO = new BenefitAdjustPauseDTO();
/*  70 */       benefitAdjustPauseDTO.setAae002(aae002);
/*  71 */       benefitAdjustPauseDTO.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/*  72 */       benefitAdjustPauseDTO.setEjc004(String.valueOf(((Object[])list.get(i))[1]));
/*  73 */       benefitAdjustPauseDTO.setEjc001(String.valueOf(((Object[])list.get(i))[2]));
/*  74 */       benefitAdjustPauseDTO.setEac001(String.valueOf(((Object[])list.get(i))[3]));
/*  75 */       benefitAdjustPauseDTO.setAac003(String.valueOf(((Object[])list.get(i))[4]));
/*  76 */       benefitAdjustPauseDTO.setAjc097(Long.valueOf(String.valueOf(((Object[])list.get(i))[5])));
/*  77 */       benefitAdjustPauseDTO.setEae007(String.valueOf(((Object[])list.get(i))[6]));
/*  78 */       benefitAdjustPauseDTO.setEae008(String.valueOf(((Object[])list.get(i))[7]));
/*  79 */       benefitAdjustPauseDTO.setAjc151(Double.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/*  80 */       benefitAdjustPauseDTO.setAjc076(Double.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/*  81 */       benefitAdjustPauseDTO.setSalary(Double.valueOf(String.valueOf(((Object[])list.get(i))[10])));
/*  82 */       benefitAdjustPauseDTO.setAae135(String.valueOf(((Object[])list.get(i))[11]));
/*  83 */       benefitAdjustPauseDTOLst.add(benefitAdjustPauseDTO);
/*     */     } 
/*  85 */     return benefitAdjustPauseDTOLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String searchStreet(String aae011) throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     String hql11 = "from Sysuser  where username=:username";
/*  93 */     Query query111 = sess.createQuery(hql11);
/*  94 */     query111.setString("username", aae011);
/*  95 */     Sysuser sysuser = (Sysuser)query111.uniqueResult();
/*     */     
/*  97 */     String eab036 = sysuser.getEmpid();
/*  98 */     return eab036;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     for (int i = 0; i < this.benefitApplyRegDTOLst.size(); i++) {
/* 107 */       Long aaz308 = ((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAaz308();
/* 108 */       Long aac001 = ((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAac001();
/* 109 */       Jcb4 jcb4 = sess.createQuery("from Jcb4 m where m.id.aac001=? and m.id.aaz308=:aaz308 ").setLong("aaz308", aaz308.longValue()).setLong(0, aac001.longValue()).list().get(0);
/* 110 */       jcb4.setAae100("1");
/* 111 */       sess.update(jcb4);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 120 */     HBSession sess = HBUtil.getHBSession();
/* 121 */     List<Jcb4> jcb4Lst = new ArrayList<Jcb4>();
/* 122 */     this.benefitApplyRegDTOLst = new ArrayList<BenefitApplyRegDTO>();
/* 123 */     jcb4Lst = sess.createQuery("from Jcb4 m where m.id.aaz308=:aaz308").setLong("aaz308", aaz308.longValue()).list();
/* 124 */     for (int i = 0; i < jcb4Lst.size(); i++) {
/* 125 */       BenefitApplyRegDTO benefitApplyRegDTO = new BenefitApplyRegDTO();
/* 126 */       benefitApplyRegDTO.setAaz308(aaz308);
/* 127 */       benefitApplyRegDTO.setAac001(((Jcb4)jcb4Lst.get(i)).getId().getAac001());
/* 128 */       BeanUtil.propertyCopy(jcb4Lst.get(i), benefitApplyRegDTO);
/* 129 */       this.benefitApplyRegDTOLst.add(benefitApplyRegDTO);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 139 */     for (int i = 0; i < this.benefitApplyRegDTOLst.size(); i++) {
/* 140 */       Jcb4 jcb4 = new Jcb4();
/* 141 */       Jcb4Id id = new Jcb4Id();
/* 142 */       id.setAac001(((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAac001());
/* 143 */       id.setAaz308(((BenefitApplyRegDTO)this.benefitApplyRegDTOLst.get(i)).getAaz308());
/* 144 */       jcb4.setId(id);
/* 145 */       BeanUtil.propertyCopy(this.benefitApplyRegDTOLst.get(i), jcb4);
/* 146 */       HBSession sess = HBUtil.getHBSession();
/* 147 */       jcb4.setAae100("0");
/* 148 */       sess.save(jcb4);
/*     */     } 
/* 150 */     return null;
/*     */   }
/*     */   
/*     */   public List<BenefitApplyRegDTO> getBenefitApplyRegDTOLst() {
/* 154 */     return this.benefitApplyRegDTOLst;
/*     */   }
/*     */   
/*     */   public void setBenefitApplyRegDTOLst(List<BenefitApplyRegDTO> benefitApplyRegDTOLst) {
/* 158 */     this.benefitApplyRegDTOLst = benefitApplyRegDTOLst;
/*     */   }
/*     */   public Long retriveAaz159(Long aac001) {
/* 161 */     Long aaz159 = HBUtil.getHBSession().createQuery("select t.aaz159 from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='50'").setLong("aac001", aac001.longValue()).list().get(0);
/* 162 */     return aaz159;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitAdjustPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
