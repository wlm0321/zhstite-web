/*      */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.odin.framework.util.DateUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac57;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.dependant.bs.BenefitOncePayDTO;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*      */ import com.insigma.siis.local.business.oldage.entity.Iaa3;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ica6;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Calendar;
/*      */ import java.util.Date;
/*      */ import java.util.GregorianCalendar;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ public class TerminationPaymentBS extends BenefitChangeEventBS {
/*      */   public BenefitOncePaySaveDTO getBenefitOncePaySaveDTO() {
/*   50 */     return this.benefitOncePaySaveDTO;
/*      */   }
/*      */   private BenefitOncePaySaveDTO benefitOncePaySaveDTO;
/*      */   
/*      */   public void setBenefitOncePaySaveDTO(BenefitOncePaySaveDTO benefitOncePaySaveDTO) {
/*   55 */     this.benefitOncePaySaveDTO = benefitOncePaySaveDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<String, String>> getEac044() throws AppException {
/*   72 */     HBSession sess = HBUtil.getHBSession();
/*   73 */     String hql = "from Aa10 where aaa100='EAC044' and aaa105='0'";
/*   74 */     Query query = sess.createQuery(hql);
/*   75 */     List<Aa10> list = query.list();
/*   76 */     List<KeyAndValueDTO<String, String>> eac044list = new ArrayList<KeyAndValueDTO<String, String>>();
/*   77 */     for (int i = 0; i < list.size(); i++) {
/*   78 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*   79 */       dto.setKey(((Aa10)list.get(i)).getAaa102());
/*   80 */       dto.setValue(((Aa10)list.get(i)).getAaa103());
/*   81 */       eac044list.add(dto);
/*      */     } 
/*   83 */     return eac044list;
/*      */   }
/*      */ 
/*      */   
/*      */   public void selectIc30(String aac001) throws AppException {
/*   88 */     HBSession sess = HBUtil.getHBSession();
/*   89 */     Ic30 ic30 = (Ic30)sess.createQuery("from  Ic30 where aac001 = " + aac001).uniqueResult();
/*   90 */     if (ic30 == null) {
/*   91 */       throw new AppException("璇峰厛鍔炵悊杞満鍏充繚涓氬姟锛?);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getEad184(Long aac001) throws AppException {
/*   99 */     Date today = HBUtil.getSysdate();
/*  100 */     Calendar c = new GregorianCalendar(2009, 3, 1);
/*  101 */     if (today.before(c.getTime())) {
/*  102 */       return "";
/*      */     }
/*      */     
/*  105 */     HBSession session = HBUtil.getHBSession();
/*  106 */     CommonQueryBS query = new CommonQueryBS();
/*  107 */     query.setConnection(session.connection());
/*  108 */     query.setQuerySQL("select a.opseno opseno from sbds_userlog a where a.functionid='5a14680b7d4a10815182618a415b841f' and a.aac001='" + 
/*  109 */         aac001 + "' and a.eae024='1' and to_char(a.eae125,'yyyyMM')=" + DateUtil.getYM(today));
/*      */     
/*  111 */     Vector<?> vector = query.query();
/*  112 */     Iterator<?> iterator = vector.iterator();
/*  113 */     String opseno = null;
/*  114 */     if (iterator.hasNext()) {
/*  115 */       HashMap obj = (HashMap)iterator.next();
/*  116 */       opseno = (String)obj.get("opseno");
/*      */     } 
/*      */     
/*  119 */     String hql = "select max(a.ead184) from Ic05 a where a.ead184 like 'L" + DateUtil.getYM(today) + "%'";
/*  120 */     Query query_ead184 = session.createQuery(hql);
/*  121 */     Iterator<?> iterator_ead184 = query_ead184.iterate();
/*  122 */     String ead184 = null;
/*  123 */     if (iterator_ead184.hasNext()) {
/*  124 */       ead184 = (String)iterator_ead184.next();
/*      */     }
/*      */     
/*  127 */     if (opseno == null) {
/*  128 */       if (ead184 == null || ead184.trim().equals("")) {
/*  129 */         return "L" + DateUtil.getYM(today) + "0001";
/*      */       }
/*  131 */       long l = Long.parseLong(ead184.substring(1, 11));
/*  132 */       l++;
/*  133 */       return "L" + l;
/*      */     } 
/*      */     
/*  136 */     if (ead184 == null || ead184.trim().equals("")) {
/*  137 */       return "L" + DateUtil.getYM(today) + "0001(H)";
/*      */     }
/*  139 */     long next = Long.parseLong(ead184.substring(1, 11));
/*  140 */     next++;
/*  141 */     return "L" + next + "(H)";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getAaz159(Long aac001) throws AppException {
/*  149 */     HBSession sess = HBUtil.getHBSession();
/*  150 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13','16') and a.aae116<>'2' ";
/*  151 */     Query query = sess.createQuery(hql);
/*  152 */     query.setLong("aac001", aac001.longValue());
/*  153 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  154 */     if (ac60 == null) {
/*  155 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  158 */     if (ac60.getId().getEae003().equals("10")) {
/*  159 */       String hql1 = " from Ac02 a where  a.aae140 in ('10','13')  and a.aac001=:aac001";
/*  160 */       Query query1 = sess.createQuery(hql1);
/*  161 */       query1.setLong("aac001", aac001.longValue());
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  173 */     if (ac60.getId().getEae003().equals("13")) {
/*      */       
/*  175 */       List<Ac60> list = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.aae116<>'2' and a.id.eae003='12'").setLong("aac001", aac001.longValue()).list();
/*  176 */       if (list.size() > 0)
/*      */       {
/*  178 */         throw new AppException("璇峰厛缁堟璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€佷繚闄╁緟閬囷紒");
/*      */       }
/*      */     } 
/*  181 */     return ac60.getAaz159();
/*      */   }
/*      */ 
/*      */   
/*      */   public Long getAaz159s(Long aac001) throws AppException {
/*  186 */     Long aa = new Long(1L);
/*  187 */     HBSession sess = HBUtil.getHBSession();
/*  188 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13','16') and a.aae116<>'2'";
/*  189 */     Query query = sess.createQuery(hql);
/*  190 */     query.setLong("aac001", aac001.longValue());
/*  191 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  192 */     if (ac60 == null) {
/*  193 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  196 */     if (ac60.getId().getEae003().equals("10")) {
/*  197 */       String hql_ic10 = "from Ic10 a where a.id.aae140='10' and a.id.aac001=:aac001 and a.eic081 is not null";
/*  198 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  199 */       query_ic10.setLong("aac001", aac001.longValue());
/*  200 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  208 */       String hql1 = " from Ac02 a where  a.aae140 in ('10','13')  and a.aac001=:aac001";
/*  209 */       Query query1 = sess.createQuery(hql1);
/*  210 */       query1.setLong("aac001", aac001.longValue());
/*      */       
/*  212 */       if (ic10 == null && query1.list().size() >= 2) {
/*  213 */         String hql2 = " from Ic10 b where to_char(b.aic162,'yyyyMM')<200601 and b.id.aae140 in ('10','13') and b.id.aac001=:aac001 and b.id.aac001 not in (SELECT a.aac001 FROM YLZHCW a)";
/*      */         
/*  215 */         Query query2 = sess.createQuery(hql2);
/*  216 */         query2.setLong("aac001", aac001.longValue());
/*  217 */         if (!query2.list().isEmpty()) {
/*  218 */           aa = new Long(2L);
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  224 */     return aa;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveInsureDTO getAic161(ArchiveInsureDTO dto) throws AppException {
/*  245 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  248 */     Long aae002 = (new SysCal()).getPyym();
/*  249 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1001' and a.aae002=" + aae002;
/*  250 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  251 */     query_acd7.setLong("aac001", dto.getAac001().longValue());
/*  252 */     query_acd7.setString("eae003", dto.getAae140());
/*  253 */     List<Acd7> Acd7List = query_acd7.list();
/*      */     
/*  255 */     if (!Acd7List.isEmpty()) {
/*  256 */       throw new AppException("璇ヤ汉鍛樻湰鏈堝仛杩囨殏鍋滀笟鍔?璇峰厛鍥為€€鍚庡啀缁堟锛?);
/*      */     }
/*      */     
/*  259 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003=:eae003 and a.aae116 in ('0','1')";
/*  260 */     Query query = sess.createQuery(hql);
/*  261 */     query.setLong("aac001", dto.getAac001().longValue());
/*  262 */     query.setString("eae003", dto.getAae140());
/*  263 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  264 */     if (ac60 == null) {
/*  265 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  268 */     if (ac60.getAae116().equals("1")) {
/*  269 */       dto.setFlag("1");
/*      */     }
/*      */ 
/*      */     
/*  273 */     String hql_ac82 = "from Ac82 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eae014='1' and a.aae145='11' and a.aae002=" + (new SysCal()).getPyym();
/*  274 */     Query query_ac82 = sess.createQuery(hql_ac82);
/*  275 */     query_ac82.setLong("aac001", dto.getAac001().longValue());
/*  276 */     query_ac82.setString("eae003", dto.getAae140());
/*      */     
/*  278 */     List<Ac82> ac82List = query_ac82.list();
/*  279 */     if (!ac82List.isEmpty()) {
/*  280 */       dto.setFlagPay("1");
/*      */     } else {
/*  282 */       dto.setFlagPay("0");
/*      */     } 
/*      */     
/*  285 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  286 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  287 */     dto.setAaz001(ac60.getAaz001());
/*  288 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/*  289 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*      */ 
/*      */ 
/*      */     
/*  293 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=:aae140";
/*  294 */     query = sess.createQuery(hql);
/*  295 */     query.setLong("aac001", dto.getAac001().longValue());
/*  296 */     query.setString("aae140", dto.getAae140());
/*  297 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*      */     
/*  299 */     if (ic10 == null) {
/*  300 */       throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*      */     }
/*      */     
/*  303 */     dto.setAic161(ic10.getAic161());
/*  304 */     dto.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  305 */     dto.setEae007(ac60.getEae007());
/*  306 */     dto.setEic019(ic10.getEic019());
/*  307 */     dto.setEic020(ic10.getEic020());
/*  308 */     dto.setAae030(ic10.getAae030());
/*  309 */     dto.setAae031(ic10.getAae031());
/*      */     
/*  311 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkAlreadyConfirm(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  316 */     HBSession sess = HBUtil.getHBSession();
/*  317 */     String hql = "from Ic05 ic where ic.aac001=:aac001 and ic.aaz159=:aaz159";
/*  318 */     Query query = sess.createQuery(hql);
/*  319 */     query.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  320 */     query.setLong("aaz159", benefitCalculateDTO.getAaz159().longValue());
/*  321 */     Ic05 ic05 = (Ic05)query.uniqueResult();
/*      */     
/*  323 */     if (ic05 != null) {
/*  324 */       throw new AppException("宸茬粡鍔炵悊杩囧吇鑰佺粓姝竴娆℃€ф敮浠橈紒");
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO benifitInitialization(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  330 */     benefitCalculateDTO.setAae200(new Long(0L));
/*  331 */     benefitCalculateDTO.setAae201(new Long(0L));
/*  332 */     benefitCalculateDTO.setEic014(Double.valueOf(0.0D));
/*  333 */     benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  334 */     benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  335 */     benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*  336 */     benefitCalculateDTO.setEic008(Double.valueOf(0.0D));
/*  337 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/*  338 */       benefitCalculateDTO.setAic249(Double.valueOf(0.0D));
/*  339 */       benefitCalculateDTO.setAic250(Double.valueOf(0.0D));
/*      */     } 
/*  341 */     benefitCalculateDTO.setEic015(Double.valueOf(0.0D));
/*  342 */     benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*  343 */     benefitCalculateDTO.setEac046(Double.valueOf(0.0D));
/*  344 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calcPersonalAccountBenefit(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  350 */     HBSession sess = HBUtil.getHBSession();
/*  351 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  352 */     if (benefitCalculateDTO.getEac070().equals("0")) {
/*  353 */       List<StatAccountMaintainDTO> list = new ArrayList<StatAccountMaintainDTO>();
/*  354 */       if (!benefitCalculateDTO.getAae140().equals("13")) {
/*  355 */         list = PersonnelCollectBS.getIncumbencyPersonnelAccount(benefitCalculateDTO.getAaz159());
/*  356 */         if (list == null || list.isEmpty()) {
/*  357 */           throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*      */         }
/*      */       } else {
/*  360 */         list = null;
/*      */       } 
/*  362 */       if (list != null && !list.isEmpty()) {
/*  363 */         StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*  364 */         benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2)));
/*      */         
/*  366 */         double eic005 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/*  367 */         eic005 = Arith.add(eic005, statAccountMaintainDTO.getEac027().doubleValue());
/*  368 */         eic005 = Arith.add(eic005, statAccountMaintainDTO.getEac029().doubleValue());
/*  369 */         benefitCalculateDTO.setEic005(Double.valueOf(Arith.round(eic005, 2)));
/*  370 */         benefitCalculateDTO.setEic007(benefitCalculateDTO.getEic005());
/*      */       } else {
/*  372 */         benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  373 */         benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  374 */         benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*      */       } 
/*      */       
/*  377 */       benefitCalculateDTO.setEic008(bs.getEic008all(benefitCalculateDTO.getAac001(), "13"));
/*      */     }
/*      */     else {
/*      */       
/*  381 */       String hql_ic10 = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=:aae140";
/*  382 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  383 */       query_ic10.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  384 */       query_ic10.setString("aae140", benefitCalculateDTO.getAae140());
/*  385 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */       
/*  387 */       if (ic10 == null) {
/*  388 */         throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*      */       }
/*      */       
/*  391 */       String eac045 = null;
/*  392 */       if (ic10.getId().getAae140().equals("10")) {
/*  393 */         if (ic10.getAic161().equals("10") || ic10.getAic161().equals("11") || ic10.getAic161().equals("12") || ic10.getAic161().equals("13")) {
/*  394 */           if (ic10.getEae035() != null && ic10.getEae035().trim().equals("1")) {
/*  395 */             eac045 = "1004";
/*      */           } else {
/*  397 */             eac045 = "1005";
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  404 */           List<PeopleInsuranceDTO> temp = (new PersonnelCollectBS()).getPersonInsureInfoByStatus2(benefitCalculateDTO.getAac001());
/*  405 */           if (temp.size() == 2) {
/*  406 */             eac045 = "1002";
/*      */           }
/*  408 */           else if (ic10.getAae199().intValue() == 1169) {
/*  409 */             eac045 = "1003";
/*      */           } else {
/*  411 */             eac045 = "1001";
/*      */           }
/*      */         
/*      */         }
/*      */       
/*  416 */       } else if (ic10.getId().getAae140().equals("13")) {
/*      */         
/*  418 */         if (ic10.getEae028() == null) {
/*  419 */           eac045 = "1008";
/*  420 */         } else if (ic10.getEae028().equals("0")) {
/*  421 */           eac045 = "1006";
/*  422 */         } else if (ic10.getEae028().equals("1")) {
/*  423 */           eac045 = "1007";
/*      */         } else {
/*  425 */           eac045 = "1008";
/*      */         } 
/*  427 */       } else if (ic10.getId().getAae140().equals("16")) {
/*  428 */         eac045 = "1009";
/*      */       }
/*  430 */       else if (ic10.getAic161().equals("10") || ic10.getAic161().equals("11") || ic10.getAic161().equals("12") || ic10.getAic161().equals("13")) {
/*  431 */         eac045 = "1102";
/*      */       }
/*  433 */       else if (ic10.getEac152().equals("1")) {
/*  434 */         eac045 = "1001";
/*      */       } else {
/*  436 */         eac045 = "1101";
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  441 */       benefitCalculateDTO.setEac045(eac045);
/*      */ 
/*      */ 
/*      */       
/*  445 */       if (eac045.equals("1001") || eac045.equals("1002") || eac045.equals("1003")) {
/*  446 */         List<RetirePersonnelAccountDTO> list = PersonnelCollectBS.getRetirePersonnelAccount(benefitCalculateDTO.getAaz159());
/*  447 */         if (list == null || list.isEmpty()) {
/*      */           
/*  449 */           benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  450 */           benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  451 */           benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*  452 */           if (ic10.getAic165().doubleValue() > 0.0D) {
/*  453 */             benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(ic10.getAic165().doubleValue() * ic10.getAic167().doubleValue(), 2)));
/*  454 */             benefitCalculateDTO.setEic005(ic10.getAic165());
/*  455 */             benefitCalculateDTO.setEic007(Double.valueOf(Arith.round(ic10.getAic165().doubleValue() * ic10.getAic167().doubleValue(), 2)));
/*      */           } 
/*      */         } else {
/*  458 */           RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/*  459 */           Double aic202 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/*  460 */                   Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*      */           
/*  462 */           if (benefitCalculateDTO.getAae042().intValue() == (new SysCal()).getPyym().intValue()) {
/*  463 */             String hql_ac61 = "from Ac61 a where a.aac001=:aac001 and a.aaa036='101020'";
/*  464 */             Query query_ac61 = sess.createQuery(hql_ac61);
/*  465 */             query_ac61.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  466 */             Ac61 ac61 = (Ac61)query_ac61.uniqueResult();
/*  467 */             if (ac61 != null && 
/*  468 */               aic202.doubleValue() >= ac61.getAae019().doubleValue()) {
/*  469 */               aic202 = Double.valueOf(Arith.sub(aic202.doubleValue(), ac61.getAae019().doubleValue()));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/*  474 */           benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(Arith.mul(aic202.doubleValue(), ic10.getAic167().doubleValue()), 2)));
/*  475 */           benefitCalculateDTO.setEic005(Double.valueOf(Arith.round(aic202.doubleValue(), 2)));
/*  476 */           benefitCalculateDTO.setEic007(benefitCalculateDTO.getEic006());
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  481 */       if (eac045.equals("1006") || eac045.equals("1007")) {
/*  482 */         double eic008, salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*      */         
/*  484 */         if (eac045.equals("1007")) {
/*  485 */           eic008 = Arith.round(Arith.sub(2000.0D, salary), 2);
/*      */         } else {
/*  487 */           eic008 = Arith.round(Arith.sub(8000.0D, salary), 2);
/*      */         } 
/*      */         
/*  490 */         if (eic008 < 0.0D) {
/*  491 */           benefitCalculateDTO.setEic008(new Double(0.0D));
/*      */         } else {
/*  493 */           benefitCalculateDTO.setEic008(Double.valueOf(eic008));
/*      */         } 
/*      */       } 
/*      */       
/*  497 */       if (eac045.equals("1008") || eac045.equals("1002")) {
/*      */ 
/*      */         
/*  500 */         LandlessInfoDTO landlessInfoDTO = calPersonaccounts(benefitCalculateDTO.getAac001(), ic10.getEac115());
/*      */         
/*  502 */         long num = 0L;
/*      */         
/*  504 */         if (ic10.getEic081() != null && ic10.getEic081().equals("06")) {
/*  505 */           String hql_tmp = "from Ac60 a where a.id.eae003='13' and a.id.aac001=:aac001";
/*  506 */           Query query_tmp = sess.createQuery(hql_tmp);
/*  507 */           query_tmp.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  508 */           Ac60 ac60_tmp = (Ac60)query_tmp.uniqueResult();
/*      */           
/*  510 */           if (benefitCalculateDTO.getAae042().intValue() >= ac60_tmp.getEae007().intValue()) {
/*  511 */             num = (DateUtil.monthsBetween(ac60_tmp.getEae007().intValue(), benefitCalculateDTO.getAae042().intValue()) + 1);
/*      */           
/*      */           }
/*      */         }
/*  515 */         else if (benefitCalculateDTO.getAae042().intValue() >= benefitCalculateDTO.getEae007().intValue()) {
/*  516 */           num = (DateUtil.monthsBetween(benefitCalculateDTO.getEae007().intValue(), benefitCalculateDTO.getAae042().intValue()) + 1);
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  521 */         double eic008 = 0.0D;
/*  522 */         if (ic10.getEic081() != null && ic10.getEic081().equals("08")) {
/*  523 */           String hql_ic10_tmp = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='13'";
/*  524 */           Query query_ic10_tmp = sess.createQuery(hql_ic10_tmp);
/*  525 */           query_ic10_tmp.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  526 */           Ic10 ic10_tmp = (Ic10)query_ic10_tmp.uniqueResult();
/*  527 */           double salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), ic10_tmp.getId().getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*      */           
/*  529 */           if (ic10_tmp.getEae028().equals("0")) {
/*  530 */             eic008 = Arith.round(Arith.sub(8000.0D, salary), 2);
/*      */           } else {
/*  532 */             eic008 = Arith.round(Arith.sub(2000.0D, salary), 2);
/*      */           } 
/*      */         } else {
/*  535 */           eic008 = Arith.round(Arith.sub(landlessInfoDTO.getAae022().doubleValue(), Arith.mul(landlessInfoDTO.getAae026().doubleValue(), num)), 2);
/*      */         } 
/*      */         
/*  538 */         System.out.println(landlessInfoDTO.getAae022() + " ; " + landlessInfoDTO.getAae026() + " ; " + num + " ; " + eic008);
/*      */         
/*  540 */         if (eic008 < 0.0D) {
/*  541 */           benefitCalculateDTO.setEic008(new Double(0.0D));
/*      */         } else {
/*  543 */           benefitCalculateDTO.setEic008(Double.valueOf(eic008));
/*      */         } 
/*      */       } 
/*      */       
/*  547 */       if (eac045.equals("1009")) {
/*  548 */         double salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*  549 */         double eic007 = Arith.round(Arith.sub(4000.0D, Arith.mul(salary, 0.2D)), 2);
/*  550 */         if (eic007 < 0.0D) {
/*  551 */           benefitCalculateDTO.setEic007(new Double(0.0D));
/*      */         } else {
/*  553 */           benefitCalculateDTO.setEic007(Double.valueOf(eic007));
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  560 */       if (ic10.getId().getAae140().equals("10")) {
/*  561 */         Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='20' and a.aac008='1'");
/*  562 */         query_ac02.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  563 */         List<Ac02> list_ac02 = query_ac02.list();
/*  564 */         if (list_ac02.size() <= 0) {
/*  565 */           benefitCalculateDTO.setAic282(new Double(0.0D));
/*      */         } else {
/*  567 */           HashMap hp = MedicalAccountBS.computeMedAccount(benefitCalculateDTO.getAac001(), "20");
/*  568 */           Double principal_d = (Double)hp.get("principal_d");
/*  569 */           Double principal_l = (Double)hp.get("principal_l");
/*  570 */           Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/*  571 */           Double interest = (Double)hp.get("interest");
/*  572 */           Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/*      */           
/*  574 */           String sql_ac57 = "from Ac57 a where a.aac001=:aac001 and a.send='1' and a.flag='0' and (a.aae030>" + 
/*  575 */             benefitCalculateDTO.getAae042() + " or (a.aae030<=" + benefitCalculateDTO.getAae042() + " and a.aae031>" + benefitCalculateDTO.getAae042() + "))";
/*  576 */           Query query_ac57 = sess.createQuery(sql_ac57);
/*  577 */           query_ac57.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  578 */           List<Ac57> ac57List = query_ac57.list();
/*  579 */           double qtje = 0.0D;
/*  580 */           for (Ac57 ac57 : ac57List) {
/*  581 */             int month = 0;
/*  582 */             if (ac57.getAae030().intValue() <= benefitCalculateDTO.getAae042().intValue()) {
/*  583 */               month = DateUtil.monthsBetween(benefitCalculateDTO.getAae042().intValue(), ac57.getAae031().intValue());
/*      */             } else {
/*  585 */               month = ac57.getEac003().intValue();
/*      */             } 
/*  587 */             double aae019 = Arith.div(ac57.getCostNum().doubleValue(), ac57.getEac003().longValue(), 2);
/*  588 */             qtje = Arith.add(qtje, Arith.mul(aae019, month));
/*      */           } 
/*      */ 
/*      */           
/*  592 */           money = Double.valueOf(Arith.round(Arith.sub(money.doubleValue(), qtje), 2));
/*      */           
/*  594 */           if (money.doubleValue() > 0.0D) {
/*  595 */             benefitCalculateDTO.setFlag2("1");
/*      */           } else {
/*  597 */             benefitCalculateDTO.setFlag2("0");
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  603 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateRetireSalary(Long aac001, String eae003, String flag, Long aae042) throws AppException {
/*  609 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  612 */     SysCal sysCal = new SysCal();
/*  613 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*      */     
/*  615 */     String hql = "";
/*  616 */     if (flag.equals("0") || flag.equals("1")) {
/*  617 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  618 */         ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')";
/*      */       
/*  620 */       if (aae042.intValue() >= 201108) {
/*  621 */         hql = String.valueOf(hql) + " and a.aaa036 <> '101444' ";
/*      */       }
/*  623 */     } else if (flag.equals("2")) {
/*  624 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  625 */         ym + "<=a.aae042 or a.aae042 is null) and (a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')" + 
/*  626 */         " or a.aaa036 in ('111126','111010'))";
/*  627 */     } else if (flag.equals("3")) {
/*  628 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  629 */         ym + "<=a.aae042 or a.aae042 is null) and (a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')" + 
/*  630 */         " or a.aaa036 in ('111120','111121','111122'))";
/*  631 */       if (aae042.intValue() >= 201108) {
/*  632 */         hql = String.valueOf(hql) + " and a.aaa036 not in('111115','111117','111113')";
/*      */       }
/*      */     } else {
/*  635 */       return Double.valueOf(0.0D);
/*      */     } 
/*      */     
/*  638 */     Query query = sess.createQuery(hql);
/*  639 */     query.setLong("aac001", aac001.longValue());
/*  640 */     query.setString("eae003", eae003);
/*      */     
/*  642 */     Iterator<?> iterator = query.iterate();
/*  643 */     Double salary = null;
/*  644 */     while (iterator.hasNext()) {
/*  645 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  648 */     if (flag.equals("1") || flag.equals("0")) {
/*  649 */       salary = Double.valueOf(Arith.round(Arith.sub(salary.doubleValue(), 119.0D), 2));
/*      */       
/*  651 */       if (aac001.longValue() == 1239777L || aac001.longValue() == 1239776L) {
/*  652 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 210.0D), 2));
/*  653 */       } else if (aac001.longValue() == 1240572L) {
/*  654 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 230.0D), 2));
/*  655 */       } else if (aac001.longValue() == 1239775L || aac001.longValue() == 1263882L || aac001.longValue() == 1271149L || aac001.longValue() == 1271550L || aac001.longValue() == 1271147L || 
/*  656 */         aac001.longValue() == 1271148L || aac001.longValue() == 1239774L || aac001.longValue() == 1239590L || aac001.longValue() == 1239649L || aac001.longValue() == 1239075L || 
/*  657 */         aac001.longValue() == 1239587L || aac001.longValue() == 1239650L || aac001.longValue() == 1239653L || aac001.longValue() == 1239773L || aac001.longValue() == 1239651L || aac001.longValue() == 1239652L) {
/*  658 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 270.0D), 2));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  663 */       if (aae042.intValue() >= 201108) {
/*  664 */         String hql_ic10 = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'";
/*  665 */         Query query_ic10 = sess.createQuery(hql_ic10);
/*  666 */         query_ic10.setLong("aac001", aac001.longValue());
/*  667 */         Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*  668 */         if (ic10 == null) {
/*  669 */           throw new AppException("璇ョ浼戜汉鍛樺熀鏈。妗堜笉瀛樺湪锛?);
/*      */         }
/*  671 */         if (ic10.getAac020() == null || ic10.getAac020().equals("") || ic10.getAac020().equals("0"))
/*  672 */           throw new AppException("璇ヤ汉鍛樿鏀跨骇鍒笉瀛樺湪锛?); 
/*  673 */         if (ic10.getAac020().equals("060")) {
/*  674 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 170.0D));
/*  675 */         } else if (ic10.getAac020().equals("070")) {
/*  676 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 140.0D));
/*  677 */         } else if (ic10.getAac020().equals("080")) {
/*  678 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 130.0D));
/*  679 */         } else if (ic10.getAac020().equals("090")) {
/*  680 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 110.0D));
/*  681 */         } else if (ic10.getAac020().equals("100")) {
/*  682 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 100.0D));
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/*  688 */       String hql_ic10 = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='11'";
/*  689 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  690 */       query_ic10.setLong("aac001", aac001.longValue());
/*  691 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */       
/*  693 */       Calendar c = new GregorianCalendar(1993, 9, 1);
/*  694 */       if (ic10.getAic162().after(c.getTime())) {
/*  695 */         String hql_s = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  696 */           ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='11' and t.eae004='0')" + 
/*  697 */           " and a.aaa036 not in ('119061','119062','111801')";
/*      */         
/*  699 */         Query query_s = sess.createQuery(hql_s);
/*  700 */         query_s.setLong("aac001", aac001.longValue());
/*      */         
/*  702 */         Iterator<?> iterator_s = query_s.iterate();
/*  703 */         Double salarys = null;
/*  704 */         if (iterator_s.hasNext()) {
/*  705 */           salarys = (Double)iterator_s.next();
/*  706 */           return Double.valueOf(Arith.round(Arith.sub(salarys.doubleValue(), 119.0D), 2));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  711 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateLandRetireSalary(Long aac001) throws AppException {
/*  717 */     HBSession sess = HBUtil.getHBSession();
/*  718 */     SysCal sysCal = new SysCal();
/*  719 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*      */     
/*  721 */     String hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  722 */       ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13' and t.eae004='0')";
/*      */     
/*  724 */     Query query = sess.createQuery(hql);
/*  725 */     query.setLong("aac001", aac001.longValue());
/*      */     
/*  727 */     Iterator<?> iterator = query.iterate();
/*  728 */     Double salary = null;
/*  729 */     while (iterator.hasNext()) {
/*  730 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  733 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateAlreadySalary(Long aac001, String eae003, Long aae042) throws AppException {
/*  739 */     HBSession sess = HBUtil.getHBSession();
/*  740 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064<=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003)";
/*      */ 
/*      */     
/*  743 */     Query query = sess.createQuery(hql);
/*  744 */     query.setLong("aac001", aac001.longValue());
/*  745 */     query.setString("eae003", eae003);
/*  746 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  748 */     Iterator<?> iterator = query.iterate();
/*  749 */     Double salary = null;
/*  750 */     while (iterator.hasNext()) {
/*  751 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  754 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LandlessInfoDTO calPersonaccounts(Long aac001, String eac115) throws AppException {
/*  760 */     LandlessInfoDTO landlessInfoDTO = new LandlessInfoDTO();
/*      */     
/*  762 */     if (eac115 != null && !eac115.equals("0") && !eac115.equals("2")) {
/*      */       
/*  764 */       if (eac115.equals("1")) {
/*  765 */         HBSession hBSession1 = HBUtil.getHBSession();
/*  766 */         String str1 = "from Ac43 a where a.aac001=:aac001 and a.aae140='13' and a.aae078<>'0' and a.aae017='0'";
/*  767 */         Query query2 = hBSession1.createQuery(str1);
/*  768 */         query2.setLong("aac001", aac001.longValue());
/*  769 */         List<Ac43> list = query2.list();
/*      */         
/*  771 */         if (list.isEmpty()) {
/*  772 */           throw new AppException("娌℃湁璇ュ埌榫勪汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */         }
/*      */         
/*  775 */         double aae022 = 0.0D;
/*  776 */         long eic020 = 0L;
/*  777 */         for (Ac43 a : list) {
/*      */           
/*  779 */           aae022 = Arith.add(a.getAae022().doubleValue(), aae022);
/*  780 */           eic020 = a.getEac003().longValue() + eic020;
/*      */         } 
/*      */         
/*  783 */         aae022 = Arith.mul(aae022, 0.3D);
/*  784 */         landlessInfoDTO.setAae022(Double.valueOf(aae022));
/*  785 */         landlessInfoDTO.setAae026(Double.valueOf(Arith.div(aae022, eic020, 2)));
/*      */         
/*  787 */         return landlessInfoDTO;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  794 */       HBSession hBSession = HBUtil.getHBSession();
/*  795 */       String str = "from Ica6 a where a.aac001=:aac001";
/*  796 */       Query query1 = hBSession.createQuery(str);
/*  797 */       query1.setLong("aac001", aac001.longValue());
/*  798 */       Ica6 ica61 = (Ica6)query1.uniqueResult();
/*  799 */       if (ica61 == null) {
/*  800 */         landlessInfoDTO.setAae022(ica61.getEae026());
/*  801 */         landlessInfoDTO.setAae026(ica61.getAae026());
/*  802 */         return landlessInfoDTO;
/*      */       } 
/*  804 */       throw new AppException("娌℃湁璇ユ柊澧炰汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */     } 
/*      */ 
/*      */     
/*  808 */     HBSession sess = HBUtil.getHBSession();
/*  809 */     String hql = "from Ica6 a where a.aac001=:aac001";
/*  810 */     Query query = sess.createQuery(hql);
/*  811 */     query.setLong("aac001", aac001.longValue());
/*  812 */     Ica6 ica6 = (Ica6)query.uniqueResult();
/*  813 */     if (ica6 == null) {
/*  814 */       CommonQueryBS query_c = new CommonQueryBS();
/*  815 */       query_c.setConnection(sess.connection());
/*  816 */       String sql = "select nvl(sum(a.aae022),0) aae022,nvl(sum(a.eac003),0) eac003 from Ac43 a where a.aac001=" + aac001 + " and a.aae140='13' and a.aae078<>'0' and a.aae017='0'";
/*  817 */       query_c.setQuerySQL(sql);
/*  818 */       Vector<?> vector = query_c.query();
/*  819 */       Iterator<?> iterator = vector.iterator();
/*  820 */       Double eic006 = null;
/*  821 */       Long eic020 = null;
/*  822 */       while (iterator.hasNext()) {
/*  823 */         HashMap tmp = (HashMap)iterator.next();
/*  824 */         eic006 = Double.valueOf(tmp.get("aae022").toString());
/*  825 */         eic006 = Double.valueOf(Arith.mul(eic006.doubleValue(), 0.3D));
/*  826 */         eic020 = Long.valueOf(tmp.get("eac003").toString());
/*      */       } 
/*      */       
/*  829 */       landlessInfoDTO.setAae022(eic006);
/*  830 */       if (eic020 != null && eic020.longValue() != 0L) {
/*  831 */         landlessInfoDTO.setAae026(Double.valueOf(Arith.div(eic006.doubleValue(), eic020.longValue(), 2)));
/*      */       } else {
/*  833 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */       } 
/*  835 */       return landlessInfoDTO;
/*      */     } 
/*  837 */     landlessInfoDTO.setAae022(ica6.getEae026());
/*  838 */     landlessInfoDTO.setAae026(ica6.getAae026());
/*  839 */     return landlessInfoDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long calculateAlreadySalaryMonth(Long aac001, Long aae042) throws AppException {
/*  846 */     HBSession sess = HBUtil.getHBSession();
/*  847 */     String hql = "select nvl(count(distinct b.eac064),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064<=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13')";
/*      */ 
/*      */     
/*  850 */     Query query = sess.createQuery(hql);
/*  851 */     query.setLong("aac001", aac001.longValue());
/*  852 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  854 */     Iterator<?> iterator = query.iterate();
/*  855 */     Long num = null;
/*  856 */     while (iterator.hasNext()) {
/*  857 */       num = (Long)iterator.next();
/*      */     }
/*      */     
/*  860 */     return num;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculatePay(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  867 */     HBSession sess = HBUtil.getHBSession();
/*  868 */     if (!benefitCalculateDTO.getEac044().equals("05")) {
/*  869 */       return benefitCalculateDTO;
/*      */     }
/*      */     
/*  872 */     String hql = "from Iaa3 a where a.eac045=:eac045 and aae041<=" + benefitCalculateDTO.getAae042() + 
/*  873 */       " and (aae042 is null or aae042>=" + benefitCalculateDTO.getAae042() + ")";
/*  874 */     Query query = sess.createQuery(hql);
/*  875 */     query.setString("eac045", benefitCalculateDTO.getEac045());
/*  876 */     Iaa3 iaa3 = (Iaa3)query.uniqueResult();
/*      */     
/*  878 */     String sql = "select nvl(eaa023,0) from aa02 where eaa022='03' and round((eaa021/100),0)=" + benefitCalculateDTO.getAae042().toString().substring(0, 4) + 
/*  879 */       " and eaa021<=" + benefitCalculateDTO.getAae042();
/*      */ 
/*      */     
/*  882 */     CommonQueryBS queryBYG = new CommonQueryBS();
/*  883 */     queryBYG.setConnection(sess.connection());
/*  884 */     queryBYG.setQuerySQL("Select a.szf szf From Adf6 a, Ac01 b Where De_Cardid = b.Aae135  And a.Clbz = '1'銆€and a.szf>0 and b.aac001=" + benefitCalculateDTO.getAac001());
/*  885 */     Vector<?> vector = queryBYG.query();
/*  886 */     Iterator<?> iterator = vector.iterator();
/*  887 */     if (iterator.hasNext()) {
/*  888 */       iaa3.setAic249(Double.valueOf(0.0D));
/*  889 */       HashMap tmp = (HashMap)iterator.next();
/*  890 */       if (tmp.get("szf") != null) {
/*  891 */         benefitCalculateDTO.setSzf_byg(Double.valueOf(tmp.get("szf").toString()));
/*      */       }
/*      */     } 
/*  894 */     benefitCalculateDTO.setAic249(iaa3.getAic249());
/*  895 */     if (benefitCalculateDTO.getEac045().equals("1004")) {
/*  896 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "10", "1", benefitCalculateDTO.getAae042());
/*  897 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  898 */       benefitCalculateDTO.setCzavg(new Double((String)sess.createSQLQuery(sql).uniqueResult()));
/*      */ 
/*      */       
/*  901 */       if (benefitCalculateDTO.getAae042().intValue() >= 201108)
/*      */       {
/*  903 */         benefitCalculateDTO.setAic250(Double.valueOf(Arith.add(benefitCalculateDTO.getAic250().doubleValue(), Arith.mul(benefitCalculateDTO.getCzavg().doubleValue(), 2.0D))));
/*      */       }
/*  905 */     } else if (benefitCalculateDTO.getEac045().equals("1005")) {
/*      */       
/*  907 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "10", "0", benefitCalculateDTO.getAae042());
/*  908 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*      */       
/*  910 */       benefitCalculateDTO.setCzavg(new Double((String)sess.createSQLQuery(sql).uniqueResult()));
/*      */ 
/*      */       
/*  913 */       if (benefitCalculateDTO.getAae042().intValue() >= 201108)
/*      */       {
/*  915 */         benefitCalculateDTO.setAic250(Double.valueOf(Arith.add(benefitCalculateDTO.getAic250().doubleValue(), Arith.mul(benefitCalculateDTO.getCzavg().doubleValue(), 2.0D))));
/*      */       }
/*  917 */     } else if (benefitCalculateDTO.getEac045().equals("1101")) {
/*  918 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "11", "2", benefitCalculateDTO.getAae042());
/*  919 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  920 */     } else if (benefitCalculateDTO.getEac045().equals("1102")) {
/*      */       
/*  922 */       benefitCalculateDTO.setCzavg(new Double((String)sess.createSQLQuery(sql).uniqueResult()));
/*      */       
/*  924 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "11", "3", benefitCalculateDTO.getAae042());
/*  925 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*      */ 
/*      */       
/*  928 */       if (benefitCalculateDTO.getAae042().intValue() >= 201108) {
/*  929 */         benefitCalculateDTO.setAic250(Double.valueOf(Arith.add(benefitCalculateDTO.getAic250().doubleValue(), Arith.mul(benefitCalculateDTO.getCzavg().doubleValue(), 2.0D))));
/*      */       }
/*      */     } else {
/*      */       
/*  933 */       benefitCalculateDTO.setAic250(iaa3.getAic250());
/*      */       
/*  935 */       if (!benefitCalculateDTO.getEac045().equals("1006") && 
/*  936 */         !benefitCalculateDTO.getEac045().equals("1007") && 
/*  937 */         !benefitCalculateDTO.getEac045().equals("1008") && 
/*  938 */         !benefitCalculateDTO.getEac045().equals("1009")) {
/*  939 */         Long eic022 = benefitCalculateDTO.getEic022();
/*  940 */         Long aae042 = benefitCalculateDTO.getAae042();
/*  941 */         if (aae042.longValue() >= 201401L) {
/*  942 */           Double aic250 = Double.valueOf(0.0D);
/*  943 */           if (eic022.longValue() < 12L && eic022.longValue() > 0L) {
/*  944 */             aic250 = Double.valueOf(2000.0D);
/*  945 */           } else if (eic022.longValue() <= 180L) {
/*  946 */             aic250 = Double.valueOf(10000.0D);
/*  947 */           } else if (eic022.longValue() > 180L) {
/*  948 */             Double temp = Double.valueOf(Math.ceil((eic022.longValue() - 180L) / 12.0D) * 1000.0D);
/*  949 */             if (temp.doubleValue() > 15000.0D) {
/*  950 */               aic250 = Double.valueOf(25000.0D);
/*      */             } else {
/*  952 */               aic250 = Double.valueOf(temp.doubleValue() + 10000.0D);
/*      */             } 
/*      */           } 
/*  955 */           benefitCalculateDTO.setAic250(aic250);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  962 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateAnnuities(Long aac001, String aae140, Long aae042) throws AppException {
/*  968 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  970 */     String hql = "";
/*  971 */     if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201101L && aae042.longValue() <= 201103L) {
/*  972 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and (b.eac064>:eac064  or a.aaz308 in (27796371,27795805,27796089,27835562,27835917,27836059))  and a.aaz308<>24994728and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 <> '102075' )";
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  977 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() == 201104L) {
/*  978 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036<>'105040' and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 <> '102075' )";
/*      */     
/*      */     }
/*  981 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201111L && aae042.longValue() <= 201112L) {
/*  982 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('101962','111962') )";
/*      */     }
/*      */     else {
/*      */       
/*  986 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('102075','101888','119067') )";
/*      */     } 
/*      */ 
/*      */     
/*  990 */     Query query = sess.createQuery(hql);
/*  991 */     query.setLong("aac001", aac001.longValue());
/*  992 */     query.setString("aae140", aae140);
/*  993 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  995 */     Iterator<?> iterator = query.iterate();
/*  996 */     Double eic015 = null;
/*  997 */     while (iterator.hasNext()) {
/*  998 */       eic015 = (Double)iterator.next();
/*      */     }
/*      */     
/* 1001 */     return Double.valueOf(eic015.doubleValue() * -1.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculateMonth(Long aac001, String aae140, Long aae042) throws AppException {
/* 1007 */     HBSession sess = HBUtil.getHBSession();
/* 1008 */     CommonQueryBS query = new CommonQueryBS();
/* 1009 */     query.setConnection(sess.connection());
/* 1010 */     StringBuffer sql = new StringBuffer();
/* 1011 */     sql.append("select count(t.eac064) eac064,nvl(SUM(aae019),0) cnt from (select b.eac064,sum(b.aae019) aae019  from Ac82 a,Ac83 b where a.eaz047=b.eaz047 and aaa036 in (select t.aaa036 from Aa17 t where t.aae140='" + 
/*      */         
/* 1013 */         aae140 + "') and a.aac001=" + aac001 + 
/* 1014 */         " and b.eac064>" + aae042 + " group by eac064 having sum(b.aae019)>0) t");
/* 1015 */     BenefitCalculateDTO dto = new BenefitCalculateDTO();
/*      */     
/* 1017 */     query.setQuerySQL(sql.toString());
/* 1018 */     Vector<?> vector = query.query();
/* 1019 */     Iterator<?> iterator = vector.iterator();
/* 1020 */     while (iterator.hasNext()) {
/* 1021 */       HashMap tmp = (HashMap)iterator.next();
/* 1022 */       dto.setAic281(Long.valueOf(tmp.get("eac064").toString()));
/* 1023 */       dto.setAic282(Double.valueOf(tmp.get("cnt").toString()));
/*      */     } 
/* 1025 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<BenefitItemDTO> queryAnnuitiesItems(Long aac001, String aae140, Long aae042) throws AppException {
/* 1031 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1033 */     String hql = "";
/* 1034 */     if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201101L && aae042.longValue() <= 201103L) {
/*      */       
/* 1036 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064   or a.aaz308 in (27796371,27795805,27796089,27835562,27835917,27836059))  and a.aaz308<>24994728and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140) group by b.aaa036";
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1041 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() == 201104L) {
/* 1042 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036<>'105040' and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140) group by b.aaa036";
/*      */     
/*      */     }
/* 1045 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201111L && aae042.longValue() <= 201112L) {
/* 1046 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('101962','111962')) group by b.aaa036";
/*      */     }
/*      */     else {
/*      */       
/* 1050 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('102075','101888','119067')) group by b.aaa036";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1055 */     Query query = sess.createQuery(hql);
/* 1056 */     query.setLong("aac001", aac001.longValue());
/* 1057 */     query.setString("aae140", aae140);
/* 1058 */     query.setLong("eac064", aae042.longValue());
/*      */     
/* 1060 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*      */     
/* 1062 */     BenefitItemDTO dto = null;
/* 1063 */     Iterator<?> iterator = query.iterate();
/* 1064 */     while (iterator.hasNext()) {
/* 1065 */       dto = new BenefitItemDTO();
/* 1066 */       Object[] tmp = (Object[])iterator.next();
/* 1067 */       dto.setAaa036((String)tmp[0]);
/* 1068 */       dto.setAaa037(((Long)tmp[1]).toString());
/* 1069 */       items.add(dto);
/*      */     } 
/*      */     
/* 1072 */     return items;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculateBenefit(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/* 1089 */     benefitCalculateDTO = benifitInitialization(benefitCalculateDTO);
/* 1090 */     benefitCalculateDTO = calcPersonalAccountBenefit(benefitCalculateDTO);
/*      */     
/* 1092 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/* 1093 */       benefitCalculateDTO = calculatePay(benefitCalculateDTO);
/*      */     }
/*      */     
/* 1096 */     if (benefitCalculateDTO.getEac070().equals("2") || benefitCalculateDTO.getEac070().equals("4")) {
/* 1097 */       benefitCalculateDTO.setEic015(
/* 1098 */           calculateAnnuities(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()));
/*      */       
/* 1100 */       BenefitCalculateDTO dto = calculateMonth(benefitCalculateDTO.getAac001(), 
/* 1101 */           benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042());
/* 1102 */       benefitCalculateDTO.setAic281(dto.getAic281());
/* 1103 */       benefitCalculateDTO.setAic282(dto.getAic282());
/*      */       
/* 1105 */       HBSession sess = HBUtil.getHBSession();
/* 1106 */       Query query_ac61 = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036='111801' and a.aae042 is null");
/* 1107 */       query_ac61.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/* 1108 */       List<Ac61> list = query_ac61.list();
/* 1109 */       if (list.isEmpty()) {
/* 1110 */         benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */       }
/* 1112 */       else if (benefitCalculateDTO.getAae042().longValue() >= 201201L) {
/* 1113 */         long month = benefitCalculateDTO.getAae042().longValue() % 100L;
/* 1114 */         if (month != 12L) {
/* 1115 */           double aic251 = getIaa6Para(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae042());
/* 1116 */           benefitCalculateDTO.setAic251(Double.valueOf(Math.ceil(Arith.mul(Arith.div(aic251, 12.0D, 2), month))));
/*      */         } else {
/* 1118 */           benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */         } 
/*      */       } else {
/*      */         
/* 1122 */         benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1128 */     Double eac046 = Double.valueOf(Arith.add(benefitCalculateDTO.getAic249().doubleValue(), benefitCalculateDTO.getAic250().doubleValue()));
/* 1129 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic007().doubleValue()));
/* 1130 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic008().doubleValue()));
/* 1131 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic015().doubleValue()));
/* 1132 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getAic251().doubleValue()));
/* 1133 */     benefitCalculateDTO.setEac046(eac046);
/*      */     
/* 1135 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double getIaa6Para(Long aac001, Long eaa021) throws AppException {
/* 1146 */     HBSession session = HBUtil.getHBSession();
/* 1147 */     List<Ic10> ic10List = session.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='11'").setLong("aac001", aac001.longValue()).list();
/* 1148 */     Ic10 ic10 = ic10List.get(0);
/* 1149 */     String sql = null;
/*      */     
/* 1151 */     if (ic10.getEic090() != null && !ic10.getEic090().equals("")) {
/* 1152 */       sql = "select a.eie005 from Iaa6 a where a.aaa100 ='EIC090' and a.aaa102='" + ic10.getEic090() + "' and a.eaa021 = (select max(b.eaa021) from Iaa6 b where b.aaa100 ='EIC090' and b.aaa102='" + ic10.getEic090() + "' and b.eaa021 <=" + eaa021 + ")";
/* 1153 */     } else if (ic10.getEic091() != null && !ic10.getEic091().equals("")) {
/* 1154 */       sql = "select a.eie005 from Iaa6 a where a.aaa100 ='EIC091' and a.aaa102='" + ic10.getEic091() + "' and a.eaa021 = (select max(b.eaa021) from Iaa6 b where b.aaa100 ='EIC091' and b.aaa102='" + ic10.getEic091() + "' and b.eaa021 <=" + eaa021 + ")";
/*      */     } else {
/* 1156 */       sql = "select a.eie005 from Iaa6 a where a.aaa100 ='EIC092' and a.aaa102='" + ic10.getEic092() + "' and a.eaa021 = (select max(b.eaa021) from Iaa6 b where b.aaa100 ='EIC092' and b.aaa102='" + ic10.getEic092() + "' and b.eaa021 <=" + eaa021 + ")";
/*      */     } 
/*      */     
/* 1159 */     CommonQueryBS query = new CommonQueryBS();
/* 1160 */     query.setConnection(session.connection());
/* 1161 */     query.setQuerySQL(sql);
/* 1162 */     Vector<?> vector = query.query();
/* 1163 */     Iterator<?> iterator = vector.iterator();
/* 1164 */     if (iterator.hasNext()) {
/* 1165 */       HashMap tmp = (HashMap)iterator.next();
/* 1166 */       Double eie005 = Double.valueOf(tmp.get("eie005").toString());
/* 1167 */       return eie005.doubleValue();
/*      */     } 
/* 1169 */     return 0.0D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object save() throws AppException {
/* 1183 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1184 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1185 */       super.save();
/*      */     }
/*      */     
/* 1188 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 1191 */     Ic05 ic05 = new Ic05();
/* 1192 */     BeanUtil.propertyCopy(this.benefitOncePaySaveDTO, ic05);
/* 1193 */     sess.save(ic05);
/* 1194 */     sess.flush();
/*      */ 
/*      */     
/* 1197 */     Ac72 ac72 = new Ac72();
/* 1198 */     BeanUtil.propertyCopy(this.benefitOncePaySaveDTO, ac72);
/* 1199 */     sess.save(ac72);
/*      */     
/* 1201 */     Ac73Id id = null;
/* 1202 */     Ac73 ac73 = null;
/*      */ 
/*      */     
/* 1205 */     if (this.benefitOncePaySaveDTO.getAic249().doubleValue() != 0.0D) {
/* 1206 */       id = new Ac73Id();
/* 1207 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1208 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/* 1209 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1210 */           id.setAaa036("111330");
/* 1211 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1212 */           id.setAaa036("131930");
/* 1213 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1214 */           id.setAaa036("161930");
/*      */         } else {
/* 1216 */           id.setAaa036("101930");
/*      */         }
/*      */       
/* 1219 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1220 */         id.setAaa036("111330");
/* 1221 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1222 */         id.setAaa036("131930");
/* 1223 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1224 */         id.setAaa036("161930");
/*      */       } else {
/* 1226 */         id.setAaa036("109010");
/*      */       } 
/*      */       
/* 1229 */       ac73 = new Ac73();
/* 1230 */       ac73.setId(id);
/* 1231 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic249());
/* 1232 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1235 */     if (this.benefitOncePaySaveDTO.getAic250().doubleValue() != 0.0D) {
/* 1236 */       id = new Ac73Id();
/* 1237 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1238 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/* 1239 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1240 */           id.setAaa036("111340");
/* 1241 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1242 */           id.setAaa036("131930");
/* 1243 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1244 */           id.setAaa036("161930");
/*      */         } else {
/* 1246 */           id.setAaa036("101940");
/*      */         }
/*      */       
/* 1249 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1250 */         id.setAaa036("111340");
/* 1251 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1252 */         id.setAaa036("131930");
/* 1253 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1254 */         id.setAaa036("161930");
/*      */       } else {
/* 1256 */         id.setAaa036("109020");
/*      */       } 
/*      */       
/* 1259 */       ac73 = new Ac73();
/* 1260 */       ac73.setId(id);
/* 1261 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic250());
/* 1262 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1265 */     if (this.benefitOncePaySaveDTO.getEic007().doubleValue() != 0.0D) {
/* 1266 */       id = new Ac73Id();
/* 1267 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1268 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/* 1269 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1270 */           id.setAaa036("111320");
/* 1271 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1272 */           id.setAaa036("139030");
/* 1273 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1274 */           id.setAaa036("169030");
/*      */         } else {
/* 1276 */           id.setAaa036("109030");
/*      */         }
/*      */       
/* 1279 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1280 */         id.setAaa036("111320");
/* 1281 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1282 */         id.setAaa036("139030");
/* 1283 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1284 */         id.setAaa036("169030");
/*      */       } else {
/* 1286 */         id.setAaa036("109031");
/*      */       } 
/*      */       
/* 1289 */       ac73 = new Ac73();
/* 1290 */       ac73.setId(id);
/* 1291 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic007());
/* 1292 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1295 */     if (this.benefitOncePaySaveDTO.getEic014().doubleValue() != 0.0D) {
/* 1296 */       id = new Ac73Id();
/* 1297 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1298 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1299 */         id.setAaa036("119060");
/*      */       } else {
/* 1301 */         id.setAaa036("109060");
/*      */       } 
/* 1303 */       ac73 = new Ac73();
/* 1304 */       ac73.setId(id);
/* 1305 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic007());
/* 1306 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1309 */     if (this.benefitOncePaySaveDTO.getAic251().doubleValue() != 0.0D) {
/* 1310 */       id = new Ac73Id();
/* 1311 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1312 */       id.setAaa036("111803");
/* 1313 */       ac73 = new Ac73();
/* 1314 */       ac73.setId(id);
/* 1315 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic251());
/* 1316 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1319 */     if (this.benefitOncePaySaveDTO.getEic008().doubleValue() != 0.0D) {
/* 1320 */       id = new Ac73Id();
/* 1321 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1322 */       if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1323 */         id.setAaa036("139805");
/*      */       } else {
/* 1325 */         id.setAaa036("109805");
/*      */       } 
/* 1327 */       ac73 = new Ac73();
/* 1328 */       ac73.setId(id);
/* 1329 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic008());
/* 1330 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1333 */     if (this.benefitOncePaySaveDTO.getEic015().doubleValue() != 0.0D) {
/* 1334 */       id = new Ac73Id();
/* 1335 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1336 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1337 */         id.setAaa036("111993");
/*      */       } else {
/* 1339 */         id.setAaa036("101993");
/*      */       } 
/* 1341 */       ac73 = new Ac73();
/* 1342 */       ac73.setId(id);
/* 1343 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic015());
/* 1344 */       sess.save(ac73);
/*      */     } 
/* 1346 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void load(Long aaz308) throws AppException {
/* 1351 */     HBSession sess = HBUtil.getHBSession();
/* 1352 */     Ic05 ic05 = (Ic05)sess.load(Ic05.class, aaz308);
/* 1353 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 1354 */     this.benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 1355 */     BeanUtil.propertyCopy(ic05, this.benefitOncePaySaveDTO);
/* 1356 */     BeanUtil.propertyCopy(ac72, this.benefitOncePaySaveDTO);
/*      */     
/* 1358 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1359 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1360 */       super.load(aaz308);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/* 1366 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1367 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1368 */       super.audit();
/*      */       
/* 1370 */       String hql_ac02 = null;
/* 1371 */       HBSession sess = HBUtil.getHBSession();
/* 1372 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1373 */         hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','13','16') and a.aac008<>'4' and a.aae140<>" + this.benefitOncePaySaveDTO.getAae140();
/*      */       } else {
/* 1375 */         hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('11') and a.aac008<>'4' and a.aae140<>" + this.benefitOncePaySaveDTO.getAae140();
/*      */       } 
/* 1377 */       Query query_ac02 = sess.createQuery(hql_ac02);
/* 1378 */       query_ac02.setLong("aac001", this.benefitOncePaySaveDTO.getAac001().longValue());
/* 1379 */       List<Ac02> list_ac02 = query_ac02.list();
/* 1380 */       if (!list_ac02.isEmpty())
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1391 */         BankAccountInfoBS.setInsureStateIsTerminate(this.benefitOncePaySaveDTO.getAaz159(), this.benefitOncePaySaveDTO.getAaz308());
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Boolean checkUnemploy(Long aac001) throws AppException {
/* 1404 */     HBSession sess = HBUtil.getHBSession();
/* 1405 */     Query query = sess.createQuery("select a from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eae003='50' and a.eaz047=b.eaz047 and b.aaa036 in ('500101','500102')").setLong("aac001", aac001.longValue());
/* 1406 */     if (query.list().size() > 0) {
/* 1407 */       return Boolean.valueOf(true);
/*      */     }
/* 1409 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkNewRetire(Long aac001) throws AppException {
/* 1414 */     HBSession sess = HBUtil.getHBSession();
/* 1415 */     Query query = sess.createQuery("from Ac82 a where a.aac001=:aac001 and a.eae003 in ('10','13','16','11') and a.eae014='0'");
/* 1416 */     query.setLong("aac001", aac001.longValue());
/* 1417 */     if (query.list().size() < 1) {
/* 1418 */       throw new AppException("璇ヤ汉鍛樹负褰撴湀鏂板浜哄憳涓嶈兘缁堟!");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitOncePayDTO takeBindingBankCard(String aae136) throws AppException {
/* 1430 */     BenefitOncePayDTO dto = new BenefitOncePayDTO();
/* 1431 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 a,ac01 b where a.aac001=b.aac001 and b.aae135='" + aae136 + "'" + 
/* 1432 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 1433 */     HBSession sess = HBUtil.getHBSession();
/* 1434 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 1435 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 1436 */     if (ite.hasNext()) {
/* 1437 */       Object[] obj = ite.next();
/* 1438 */       if (obj[0] != null && !obj[0].equals("")) {
/* 1439 */         dto.setAae008(obj[0].toString());
/* 1440 */         dto.setAae010(obj[1].toString());
/* 1441 */         if (obj[2] != null) {
/* 1442 */           dto.setEaz049(obj[2].toString());
/*      */         }
/* 1444 */         dto.setAae009(obj[3].toString());
/*      */       } 
/*      */     } 
/* 1447 */     return dto;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\TerminationPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
