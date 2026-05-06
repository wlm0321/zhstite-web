/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitApplyRegBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemployPriceSubsidyPauseDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb6;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb6Id;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnemployPriceSubsidyPauseBS
/*     */   extends BenefitApplyRegBS
/*     */ {
/*     */   List<UnemployPriceSubsidyPauseDTO> unemploypricesubsidypauseDTOlist;
/*     */   
/*     */   public List<UnemployPriceSubsidyPauseDTO> retrivePerson(Long aae002, String eab009, String eab030) throws AppException {
/*  28 */     SysCal syscal = new SysCal();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  33 */     Query Jcb5Query = HBUtil.getHBSession().createQuery("select t.aac001 from Jcb5 t where t.eab036=:eab036 and t.aae002=:aae002");
/*  34 */     Jcb5Query.setString("eab036", eab009);
/*  35 */     Jcb5Query.setLong("aae002", aae002.longValue());
/*  36 */     List<Long> aac001Lst = Jcb5Query.list();
/*  37 */     if (!aac001Lst.isEmpty()) {
/*  38 */       Query queryAc82 = HBUtil.getHBSession().createQuery("select a from Ac82 a,Ac83 b where a.eaz047=b.eaz047 and b.aaa036='500006' and a.aac001=:aac001 and eae003='50' and aae002=:aae002 ");
/*  39 */       queryAc82.setLong("aac001", ((Long)aac001Lst.get(0)).longValue());
/*  40 */       queryAc82.setLong("aae002", (new Long(DateUtil.getYM(syscal.getSysdate()).intValue())).longValue());
/*  41 */       List<Ac82> Ac82List = queryAc82.list();
/*  42 */       if (!Ac82List.isEmpty()) {
/*  43 */         throw new AppException("璇ヨ閬撳凡缁忚璐︼紝璇峰洖閫€璁拌处鍚庡啀璇曪紒");
/*     */       }
/*     */     } 
/*     */     
/*  47 */     String sql = "select x.aac001,a.ejc004,a.ejc001,x.eac001,x.aac003,a.ajc151,a.ejc018*100 ejc018,a.ejc019,x.aae135 from Jcb5 a,Ac01 x,Jc10 g where a.aae002=" + 
/*     */       
/*  49 */       aae002 + " and a.aac001=g.aac001 and a.aac001=x.aac001 ";
/*     */     
/*  51 */     if (eab009 != null && !eab009.trim().equals("")) {
/*  52 */       sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */     }
/*  54 */     if (eab030 != null && !eab030.trim().equals("")) {
/*  55 */       sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */     }
/*     */     
/*  58 */     sql = String.valueOf(sql) + " and a.aac001 not in (select m.aac001 from Jcb6 m where m.aae002=" + aae002 + " and m.aae100='1' )  order by a.ejc004,a.ejc001";
/*     */     
/*  60 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*     */     
/*  62 */     List<UnemployPriceSubsidyPauseDTO> UnemployPriceSubsidyPauseDTOlist = new ArrayList<UnemployPriceSubsidyPauseDTO>();
/*  63 */     List<?> list = sQLQuery.list();
/*  64 */     for (int i = 0; i < list.size(); i++) {
/*  65 */       UnemployPriceSubsidyPauseDTO unemploypricesubsidypauseDTO = new UnemployPriceSubsidyPauseDTO();
/*  66 */       unemploypricesubsidypauseDTO.setAae002(aae002);
/*  67 */       unemploypricesubsidypauseDTO.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/*  68 */       unemploypricesubsidypauseDTO.setEjc004(String.valueOf(((Object[])list.get(i))[1]));
/*  69 */       unemploypricesubsidypauseDTO.setEjc001(String.valueOf(((Object[])list.get(i))[2]));
/*  70 */       unemploypricesubsidypauseDTO.setEac001(String.valueOf(((Object[])list.get(i))[3]));
/*  71 */       unemploypricesubsidypauseDTO.setAac003(String.valueOf(((Object[])list.get(i))[4]));
/*  72 */       unemploypricesubsidypauseDTO.setAjc151(Double.valueOf(String.valueOf(((Object[])list.get(i))[5])));
/*  73 */       unemploypricesubsidypauseDTO.setEjc018(Double.valueOf(String.valueOf(((Object[])list.get(i))[6])));
/*  74 */       unemploypricesubsidypauseDTO.setEjc019(Double.valueOf(String.valueOf(((Object[])list.get(i))[7])));
/*  75 */       unemploypricesubsidypauseDTO.setAae135(String.valueOf(((Object[])list.get(i))[8]));
/*  76 */       UnemployPriceSubsidyPauseDTOlist.add(unemploypricesubsidypauseDTO);
/*     */     } 
/*  78 */     return UnemployPriceSubsidyPauseDTOlist;
/*     */   }
/*     */ 
/*     */   
/*     */   public String searchStreet(String aae011) throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     String hql11 = "from Sysuser  where username=:username";
/*  85 */     Query query111 = sess.createQuery(hql11);
/*  86 */     query111.setString("username", aae011);
/*  87 */     Sysuser sysuser = (Sysuser)query111.uniqueResult();
/*     */     
/*  89 */     String eab036 = sysuser.getEmpid();
/*  90 */     return eab036;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     for (int i = 0; i < this.unemploypricesubsidypauseDTOlist.size(); i++) {
/*  99 */       Long aaz308 = ((UnemployPriceSubsidyPauseDTO)this.unemploypricesubsidypauseDTOlist.get(i)).getAaz308();
/* 100 */       Long aac001 = ((UnemployPriceSubsidyPauseDTO)this.unemploypricesubsidypauseDTOlist.get(i)).getAac001();
/* 101 */       Jcb6 jcb6 = sess.createQuery("from Jcb6 m where m.id.aac001=? and m.id.aaz308=:aaz308 ").setLong("aaz308", aaz308.longValue()).setLong(0, aac001.longValue()).list().get(0);
/* 102 */       jcb6.setAae100("1");
/* 103 */       sess.update(jcb6);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     List<Jcb6> jcb6Lst = new ArrayList<Jcb6>();
/* 114 */     this.unemploypricesubsidypauseDTOlist = new ArrayList<UnemployPriceSubsidyPauseDTO>();
/* 115 */     jcb6Lst = sess.createQuery("from Jcb6 m where m.id.aaz308=:aaz308").setLong("aaz308", aaz308.longValue()).list();
/* 116 */     for (int i = 0; i < jcb6Lst.size(); i++) {
/* 117 */       UnemployPriceSubsidyPauseDTO unemploypricesubsidypause = new UnemployPriceSubsidyPauseDTO();
/* 118 */       unemploypricesubsidypause.setAaz308(aaz308);
/* 119 */       unemploypricesubsidypause.setAac001(((Jcb6)jcb6Lst.get(i)).getId().getAac001());
/* 120 */       BeanUtil.propertyCopy(jcb6Lst.get(i), unemploypricesubsidypause);
/* 121 */       this.unemploypricesubsidypauseDTOlist.add(unemploypricesubsidypause);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 130 */     for (int i = 0; i < this.unemploypricesubsidypauseDTOlist.size(); i++) {
/* 131 */       Jcb6 jcb6 = new Jcb6();
/* 132 */       Jcb6Id id = new Jcb6Id();
/* 133 */       id.setAac001(((UnemployPriceSubsidyPauseDTO)this.unemploypricesubsidypauseDTOlist.get(i)).getAac001());
/* 134 */       id.setAaz308(((UnemployPriceSubsidyPauseDTO)this.unemploypricesubsidypauseDTOlist.get(i)).getAaz308());
/* 135 */       jcb6.setId(id);
/* 136 */       BeanUtil.propertyCopy(this.unemploypricesubsidypauseDTOlist.get(i), jcb6);
/* 137 */       HBSession sess = HBUtil.getHBSession();
/* 138 */       jcb6.setAae100("0");
/* 139 */       sess.save(jcb6);
/*     */     } 
/* 141 */     return null;
/*     */   }
/*     */   
/*     */   public List<UnemployPriceSubsidyPauseDTO> getUnemploypricesubsidypauseDTOlist() {
/* 145 */     return this.unemploypricesubsidypauseDTOlist;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUnemploypricesubsidypauseDTOlist(List<UnemployPriceSubsidyPauseDTO> unemploypricesubsidypauseDTOlist) {
/* 150 */     this.unemploypricesubsidypauseDTOlist = unemploypricesubsidypauseDTOlist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemployPriceSubsidyPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
