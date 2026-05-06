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
/*      */ public class BenefitOncePayBS extends BenefitChangeEventBS {
/*      */   public BenefitOncePaySaveDTO getBenefitOncePaySaveDTO() {
/*   49 */     return this.benefitOncePaySaveDTO;
/*      */   }
/*      */   private BenefitOncePaySaveDTO benefitOncePaySaveDTO;
/*      */   
/*      */   public void setBenefitOncePaySaveDTO(BenefitOncePaySaveDTO benefitOncePaySaveDTO) {
/*   54 */     this.benefitOncePaySaveDTO = benefitOncePaySaveDTO;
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
/*   71 */     HBSession sess = HBUtil.getHBSession();
/*   72 */     String hql = "from Aa10 where aaa100='EAC044' and aaa105='0'";
/*   73 */     Query query = sess.createQuery(hql);
/*   74 */     List<Aa10> list = query.list();
/*   75 */     List<KeyAndValueDTO<String, String>> eac044list = new ArrayList<KeyAndValueDTO<String, String>>();
/*   76 */     for (int i = 0; i < list.size(); i++) {
/*   77 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*   78 */       dto.setKey(((Aa10)list.get(i)).getAaa102());
/*   79 */       dto.setValue(((Aa10)list.get(i)).getAaa103());
/*   80 */       eac044list.add(dto);
/*      */     } 
/*   82 */     return eac044list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getEad184(Long aac001) throws AppException {
/*   89 */     Date today = HBUtil.getSysdate();
/*   90 */     Calendar c = new GregorianCalendar(2009, 3, 1);
/*   91 */     if (today.before(c.getTime())) {
/*   92 */       return "";
/*      */     }
/*      */     
/*   95 */     HBSession session = HBUtil.getHBSession();
/*   96 */     CommonQueryBS query = new CommonQueryBS();
/*   97 */     query.setConnection(session.connection());
/*   98 */     query.setQuerySQL("select a.opseno opseno from sbds_userlog a where a.functionid='5a14680b7d4a10815182618a415b841f' and a.aac001='" + 
/*   99 */         aac001 + "' and a.eae024='1' and to_char(a.eae125,'yyyyMM')=" + DateUtil.getYM(today));
/*      */     
/*  101 */     Vector<?> vector = query.query();
/*  102 */     Iterator<?> iterator = vector.iterator();
/*  103 */     String opseno = null;
/*  104 */     if (iterator.hasNext()) {
/*  105 */       HashMap obj = (HashMap)iterator.next();
/*  106 */       opseno = (String)obj.get("opseno");
/*      */     } 
/*      */     
/*  109 */     String hql = "select max(a.ead184) from Ic05 a where a.ead184 like 'L" + DateUtil.getYM(today) + "%'";
/*  110 */     Query query_ead184 = session.createQuery(hql);
/*  111 */     Iterator<?> iterator_ead184 = query_ead184.iterate();
/*  112 */     String ead184 = null;
/*  113 */     if (iterator_ead184.hasNext()) {
/*  114 */       ead184 = (String)iterator_ead184.next();
/*      */     }
/*      */     
/*  117 */     if (opseno == null) {
/*  118 */       if (ead184 == null || ead184.trim().equals("")) {
/*  119 */         return "L" + DateUtil.getYM(today) + "0001";
/*      */       }
/*  121 */       long l = Long.parseLong(ead184.substring(1, 11));
/*  122 */       l++;
/*  123 */       return "L" + l;
/*      */     } 
/*      */     
/*  126 */     if (ead184 == null || ead184.trim().equals("")) {
/*  127 */       return "L" + DateUtil.getYM(today) + "0001(H)";
/*      */     }
/*  129 */     long next = Long.parseLong(ead184.substring(1, 11));
/*  130 */     next++;
/*  131 */     return "L" + next + "(H)";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getAaz159(Long aac001) throws AppException {
/*  139 */     HBSession sess = HBUtil.getHBSession();
/*  140 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13','16') and a.aae116<>'2' ";
/*  141 */     Query query = sess.createQuery(hql);
/*  142 */     query.setLong("aac001", aac001.longValue());
/*  143 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  144 */     if (ac60 == null) {
/*  145 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  148 */     if (ac60.getId().getEae003().equals("10")) {
/*  149 */       String hql1 = " from Ac02 a where  a.aae140 in ('10','13')  and a.aac001=:aac001";
/*  150 */       Query query1 = sess.createQuery(hql1);
/*  151 */       query1.setLong("aac001", aac001.longValue());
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
/*  163 */     if (ac60.getId().getEae003().equals("13")) {
/*      */       
/*  165 */       List<Ac60> list = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.aae116<>'2' and a.id.eae003='12'").setLong("aac001", aac001.longValue()).list();
/*  166 */       if (list.size() > 0)
/*      */       {
/*  168 */         throw new AppException("璇峰厛缁堟璇ヤ汉鍛樼殑鍩庝埂灞呮皯鍏昏€佷繚闄╁緟閬囷紒");
/*      */       }
/*      */     } 
/*  171 */     return ac60.getAaz159();
/*      */   }
/*      */ 
/*      */   
/*      */   public Long getAaz159s(Long aac001) throws AppException {
/*  176 */     Long aa = new Long(1L);
/*  177 */     HBSession sess = HBUtil.getHBSession();
/*  178 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13','16') and a.aae116<>'2'";
/*  179 */     Query query = sess.createQuery(hql);
/*  180 */     query.setLong("aac001", aac001.longValue());
/*  181 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  182 */     if (ac60 == null) {
/*  183 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  186 */     if (ac60.getId().getEae003().equals("10")) {
/*  187 */       String hql_ic10 = "from Ic10 a where a.id.aae140='10' and a.id.aac001=:aac001 and a.eic081 is not null";
/*  188 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  189 */       query_ic10.setLong("aac001", aac001.longValue());
/*  190 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  198 */       String hql1 = " from Ac02 a where  a.aae140 in ('10','13')  and a.aac001=:aac001";
/*  199 */       Query query1 = sess.createQuery(hql1);
/*  200 */       query1.setLong("aac001", aac001.longValue());
/*      */       
/*  202 */       if (ic10 == null && query1.list().size() >= 2) {
/*  203 */         String hql2 = " from Ic10 b where to_char(b.aic162,'yyyyMM')<200601 and b.id.aae140 in ('10','13') and b.id.aac001=:aac001 and b.id.aac001 not in (SELECT a.aac001 FROM YLZHCW a)";
/*      */         
/*  205 */         Query query2 = sess.createQuery(hql2);
/*  206 */         query2.setLong("aac001", aac001.longValue());
/*  207 */         if (!query2.list().isEmpty()) {
/*  208 */           aa = new Long(2L);
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  214 */     return aa;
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
/*  235 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  238 */     Long aae002 = (new SysCal()).getPyym();
/*  239 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1001' and a.aae002=" + aae002;
/*  240 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  241 */     query_acd7.setLong("aac001", dto.getAac001().longValue());
/*  242 */     query_acd7.setString("eae003", dto.getAae140());
/*  243 */     List<Acd7> Acd7List = query_acd7.list();
/*      */     
/*  245 */     if (!Acd7List.isEmpty()) {
/*  246 */       throw new AppException("璇ヤ汉鍛樻湰鏈堝仛杩囨殏鍋滀笟鍔?璇峰厛鍥為€€鍚庡啀缁堟锛?);
/*      */     }
/*      */     
/*  249 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003=:eae003 and a.aae116 in ('0','1')";
/*  250 */     Query query = sess.createQuery(hql);
/*  251 */     query.setLong("aac001", dto.getAac001().longValue());
/*  252 */     query.setString("eae003", dto.getAae140());
/*  253 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  254 */     if (ac60 == null) {
/*  255 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  258 */     if (ac60.getAae116().equals("2")) {
/*  259 */       dto.setFlag("2");
/*      */     }
/*      */ 
/*      */     
/*  263 */     String hql_ac82 = "from Ac82 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eae014='1' and a.aae145='11' and a.aae002=" + (new SysCal()).getPyym();
/*  264 */     Query query_ac82 = sess.createQuery(hql_ac82);
/*  265 */     query_ac82.setLong("aac001", dto.getAac001().longValue());
/*  266 */     query_ac82.setString("eae003", dto.getAae140());
/*      */     
/*  268 */     List<Ac82> ac82List = query_ac82.list();
/*  269 */     if (!ac82List.isEmpty()) {
/*  270 */       dto.setFlagPay("1");
/*      */     } else {
/*  272 */       dto.setFlagPay("0");
/*      */     } 
/*      */     
/*  275 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  276 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  277 */     dto.setAaz001(ac60.getAaz001());
/*  278 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/*  279 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*      */ 
/*      */ 
/*      */     
/*  283 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=:aae140";
/*  284 */     query = sess.createQuery(hql);
/*  285 */     query.setLong("aac001", dto.getAac001().longValue());
/*  286 */     query.setString("aae140", dto.getAae140());
/*  287 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*      */     
/*  289 */     if (ic10 == null) {
/*  290 */       throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*      */     }
/*      */     
/*  293 */     dto.setAic161(ic10.getAic161());
/*  294 */     dto.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  295 */     dto.setEae007(ac60.getEae007());
/*  296 */     dto.setEic019(ic10.getEic019());
/*  297 */     dto.setEic020(ic10.getEic020());
/*  298 */     dto.setAae030(ic10.getAae030());
/*  299 */     dto.setAae031(ic10.getAae031());
/*      */     
/*  301 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkAlreadyConfirm(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  306 */     HBSession sess = HBUtil.getHBSession();
/*  307 */     String hql = "from Ic05 ic where ic.aac001=:aac001 and ic.aaz159=:aaz159";
/*  308 */     Query query = sess.createQuery(hql);
/*  309 */     query.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  310 */     query.setLong("aaz159", benefitCalculateDTO.getAaz159().longValue());
/*  311 */     Ic05 ic05 = (Ic05)query.uniqueResult();
/*      */     
/*  313 */     if (ic05 != null) {
/*  314 */       throw new AppException("宸茬粡鍔炵悊杩囧吇鑰佺粓姝竴娆℃€ф敮浠橈紒");
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO benifitInitialization(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  320 */     benefitCalculateDTO.setAae200(new Long(0L));
/*  321 */     benefitCalculateDTO.setAae201(new Long(0L));
/*  322 */     benefitCalculateDTO.setEic014(Double.valueOf(0.0D));
/*  323 */     benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  324 */     benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  325 */     benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*  326 */     benefitCalculateDTO.setEic008(Double.valueOf(0.0D));
/*  327 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/*  328 */       benefitCalculateDTO.setAic249(Double.valueOf(0.0D));
/*  329 */       benefitCalculateDTO.setAic250(Double.valueOf(0.0D));
/*      */     } 
/*  331 */     benefitCalculateDTO.setEic015(Double.valueOf(0.0D));
/*  332 */     benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*  333 */     benefitCalculateDTO.setEac046(Double.valueOf(0.0D));
/*  334 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calcPersonalAccountBenefit(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  340 */     HBSession sess = HBUtil.getHBSession();
/*  341 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  342 */     if (benefitCalculateDTO.getEac070().equals("0")) {
/*  343 */       List<StatAccountMaintainDTO> list = new ArrayList<StatAccountMaintainDTO>();
/*  344 */       if (!benefitCalculateDTO.getAae140().equals("13")) {
/*  345 */         list = PersonnelCollectBS.getIncumbencyPersonnelAccount(benefitCalculateDTO.getAaz159());
/*  346 */         if (list == null || list.isEmpty()) {
/*  347 */           throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*      */         }
/*      */       } else {
/*  350 */         list = null;
/*      */       } 
/*  352 */       if (list != null && !list.isEmpty()) {
/*  353 */         StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*  354 */         benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2)));
/*      */         
/*  356 */         double eic005 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/*  357 */         eic005 = Arith.add(eic005, statAccountMaintainDTO.getEac027().doubleValue());
/*  358 */         eic005 = Arith.add(eic005, statAccountMaintainDTO.getEac029().doubleValue());
/*  359 */         benefitCalculateDTO.setEic005(Double.valueOf(Arith.round(eic005, 2)));
/*  360 */         benefitCalculateDTO.setEic007(benefitCalculateDTO.getEic005());
/*      */       } else {
/*  362 */         benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  363 */         benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  364 */         benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*      */       } 
/*      */       
/*  367 */       benefitCalculateDTO.setEic008(bs.getEic008all(benefitCalculateDTO.getAac001(), "13"));
/*      */     }
/*      */     else {
/*      */       
/*  371 */       String hql_ic10 = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=:aae140";
/*  372 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  373 */       query_ic10.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  374 */       query_ic10.setString("aae140", benefitCalculateDTO.getAae140());
/*  375 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */       
/*  377 */       if (ic10 == null) {
/*  378 */         throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*      */       }
/*      */       
/*  381 */       String eac045 = null;
/*  382 */       if (ic10.getId().getAae140().equals("10")) {
/*  383 */         if (ic10.getAic161().equals("10") || ic10.getAic161().equals("11") || ic10.getAic161().equals("12") || ic10.getAic161().equals("13")) {
/*  384 */           if (ic10.getEae035() != null && ic10.getEae035().trim().equals("1")) {
/*  385 */             eac045 = "1004";
/*      */           } else {
/*  387 */             eac045 = "1005";
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  394 */           List<PeopleInsuranceDTO> temp = (new PersonnelCollectBS()).getPersonInsureInfoByStatus2(benefitCalculateDTO.getAac001());
/*  395 */           if (temp.size() == 2) {
/*  396 */             eac045 = "1002";
/*      */           }
/*  398 */           else if (ic10.getAae199().intValue() == 1169) {
/*  399 */             eac045 = "1003";
/*      */           } else {
/*  401 */             eac045 = "1001";
/*      */           }
/*      */         
/*      */         }
/*      */       
/*  406 */       } else if (ic10.getId().getAae140().equals("13")) {
/*      */         
/*  408 */         if (ic10.getEae028() == null) {
/*  409 */           eac045 = "1008";
/*  410 */         } else if (ic10.getEae028().equals("0")) {
/*  411 */           eac045 = "1006";
/*  412 */         } else if (ic10.getEae028().equals("1")) {
/*  413 */           eac045 = "1007";
/*      */         } else {
/*  415 */           eac045 = "1008";
/*      */         } 
/*  417 */       } else if (ic10.getId().getAae140().equals("16")) {
/*  418 */         eac045 = "1009";
/*      */       }
/*  420 */       else if (ic10.getAic161().equals("10") || ic10.getAic161().equals("11") || ic10.getAic161().equals("12") || ic10.getAic161().equals("13")) {
/*  421 */         eac045 = "1102";
/*      */       }
/*  423 */       else if (ic10.getEac152().equals("1")) {
/*  424 */         eac045 = "1001";
/*      */       } else {
/*  426 */         eac045 = "1101";
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  431 */       benefitCalculateDTO.setEac045(eac045);
/*      */ 
/*      */ 
/*      */       
/*  435 */       if (eac045.equals("1001") || eac045.equals("1002") || eac045.equals("1003")) {
/*  436 */         List<RetirePersonnelAccountDTO> list = PersonnelCollectBS.getRetirePersonnelAccount(benefitCalculateDTO.getAaz159());
/*  437 */         if (list == null || list.isEmpty()) {
/*      */           
/*  439 */           benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  440 */           benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  441 */           benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*  442 */           if (ic10.getAic165().doubleValue() > 0.0D) {
/*  443 */             benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(ic10.getAic165().doubleValue() * ic10.getAic167().doubleValue(), 2)));
/*  444 */             benefitCalculateDTO.setEic005(ic10.getAic165());
/*  445 */             benefitCalculateDTO.setEic007(Double.valueOf(Arith.round(ic10.getAic165().doubleValue() * ic10.getAic167().doubleValue(), 2)));
/*      */           } 
/*      */         } else {
/*  448 */           RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/*  449 */           Double aic202 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/*  450 */                   Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*      */           
/*  452 */           if (benefitCalculateDTO.getAae042().intValue() == (new SysCal()).getPyym().intValue()) {
/*  453 */             String hql_ac61 = "from Ac61 a where a.aac001=:aac001 and a.aaa036='101020'";
/*  454 */             Query query_ac61 = sess.createQuery(hql_ac61);
/*  455 */             query_ac61.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  456 */             Ac61 ac61 = (Ac61)query_ac61.uniqueResult();
/*  457 */             if (ac61 != null && 
/*  458 */               aic202.doubleValue() >= ac61.getAae019().doubleValue()) {
/*  459 */               aic202 = Double.valueOf(Arith.sub(aic202.doubleValue(), ac61.getAae019().doubleValue()));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/*  464 */           benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(Arith.mul(aic202.doubleValue(), ic10.getAic167().doubleValue()), 2)));
/*  465 */           benefitCalculateDTO.setEic005(Double.valueOf(Arith.round(aic202.doubleValue(), 2)));
/*  466 */           benefitCalculateDTO.setEic007(benefitCalculateDTO.getEic006());
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  471 */       if (eac045.equals("1006") || eac045.equals("1007")) {
/*  472 */         double eic008, salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*      */         
/*  474 */         if (eac045.equals("1007")) {
/*  475 */           eic008 = Arith.round(Arith.sub(2000.0D, salary), 2);
/*      */         } else {
/*  477 */           eic008 = Arith.round(Arith.sub(8000.0D, salary), 2);
/*      */         } 
/*      */         
/*  480 */         if (eic008 < 0.0D) {
/*  481 */           benefitCalculateDTO.setEic008(new Double(0.0D));
/*      */         } else {
/*  483 */           benefitCalculateDTO.setEic008(Double.valueOf(eic008));
/*      */         } 
/*      */       } 
/*      */       
/*  487 */       if (eac045.equals("1008") || eac045.equals("1002")) {
/*      */ 
/*      */         
/*  490 */         LandlessInfoDTO landlessInfoDTO = calPersonaccounts(benefitCalculateDTO.getAac001(), ic10.getEac115());
/*      */         
/*  492 */         long num = 0L;
/*      */         
/*  494 */         if (ic10.getEic081() != null && ic10.getEic081().equals("06")) {
/*  495 */           String hql_tmp = "from Ac60 a where a.id.eae003='13' and a.id.aac001=:aac001";
/*  496 */           Query query_tmp = sess.createQuery(hql_tmp);
/*  497 */           query_tmp.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  498 */           Ac60 ac60_tmp = (Ac60)query_tmp.uniqueResult();
/*      */           
/*  500 */           if (benefitCalculateDTO.getAae042().intValue() >= ac60_tmp.getEae007().intValue()) {
/*  501 */             num = (DateUtil.monthsBetween(ac60_tmp.getEae007().intValue(), benefitCalculateDTO.getAae042().intValue()) + 1);
/*      */           
/*      */           }
/*      */         }
/*  505 */         else if (benefitCalculateDTO.getAae042().intValue() >= benefitCalculateDTO.getEae007().intValue()) {
/*  506 */           num = (DateUtil.monthsBetween(benefitCalculateDTO.getEae007().intValue(), benefitCalculateDTO.getAae042().intValue()) + 1);
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  511 */         double eic008 = 0.0D;
/*  512 */         if (ic10.getEic081() != null && ic10.getEic081().equals("08")) {
/*  513 */           String hql_ic10_tmp = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140='13'";
/*  514 */           Query query_ic10_tmp = sess.createQuery(hql_ic10_tmp);
/*  515 */           query_ic10_tmp.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  516 */           Ic10 ic10_tmp = (Ic10)query_ic10_tmp.uniqueResult();
/*  517 */           double salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), ic10_tmp.getId().getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*      */           
/*  519 */           if (ic10_tmp.getEae028().equals("0")) {
/*  520 */             eic008 = Arith.round(Arith.sub(8000.0D, salary), 2);
/*      */           } else {
/*  522 */             eic008 = Arith.round(Arith.sub(2000.0D, salary), 2);
/*      */           } 
/*      */         } else {
/*  525 */           eic008 = Arith.round(Arith.sub(landlessInfoDTO.getAae022().doubleValue(), Arith.mul(landlessInfoDTO.getAae026().doubleValue(), num)), 2);
/*      */         } 
/*      */         
/*  528 */         System.out.println(landlessInfoDTO.getAae022() + " ; " + landlessInfoDTO.getAae026() + " ; " + num + " ; " + eic008);
/*      */         
/*  530 */         if (eic008 < 0.0D) {
/*  531 */           benefitCalculateDTO.setEic008(new Double(0.0D));
/*      */         } else {
/*  533 */           benefitCalculateDTO.setEic008(Double.valueOf(eic008));
/*      */         } 
/*      */       } 
/*      */       
/*  537 */       if (eac045.equals("1009")) {
/*  538 */         double salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*  539 */         double eic007 = Arith.round(Arith.sub(4000.0D, Arith.mul(salary, 0.2D)), 2);
/*  540 */         if (eic007 < 0.0D) {
/*  541 */           benefitCalculateDTO.setEic007(new Double(0.0D));
/*      */         } else {
/*  543 */           benefitCalculateDTO.setEic007(Double.valueOf(eic007));
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  550 */       if (ic10.getId().getAae140().equals("10")) {
/*  551 */         Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='20' and a.aac008='1'");
/*  552 */         query_ac02.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  553 */         List<Ac02> list_ac02 = query_ac02.list();
/*  554 */         if (list_ac02.size() <= 0) {
/*  555 */           benefitCalculateDTO.setAic282(new Double(0.0D));
/*      */         } else {
/*  557 */           HashMap hp = MedicalAccountBS.computeMedAccount(benefitCalculateDTO.getAac001(), "20");
/*  558 */           Double principal_d = (Double)hp.get("principal_d");
/*  559 */           Double principal_l = (Double)hp.get("principal_l");
/*  560 */           Double principal = Double.valueOf(principal_d.doubleValue() + principal_l.doubleValue());
/*  561 */           Double interest = (Double)hp.get("interest");
/*  562 */           Double money = Double.valueOf(Arith.add(principal.doubleValue(), interest.doubleValue()));
/*      */           
/*  564 */           String sql_ac57 = "from Ac57 a where a.aac001=:aac001 and a.send='1' and a.flag='0' and (a.aae030>" + 
/*  565 */             benefitCalculateDTO.getAae042() + " or (a.aae030<=" + benefitCalculateDTO.getAae042() + " and a.aae031>" + benefitCalculateDTO.getAae042() + "))";
/*  566 */           Query query_ac57 = sess.createQuery(sql_ac57);
/*  567 */           query_ac57.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  568 */           List<Ac57> ac57List = query_ac57.list();
/*  569 */           double qtje = 0.0D;
/*  570 */           for (Ac57 ac57 : ac57List) {
/*  571 */             int month = 0;
/*  572 */             if (ac57.getAae030().intValue() <= benefitCalculateDTO.getAae042().intValue()) {
/*  573 */               month = DateUtil.monthsBetween(benefitCalculateDTO.getAae042().intValue(), ac57.getAae031().intValue());
/*      */             } else {
/*  575 */               month = ac57.getEac003().intValue();
/*      */             } 
/*  577 */             double aae019 = Arith.div(ac57.getCostNum().doubleValue(), ac57.getEac003().longValue(), 2);
/*  578 */             qtje = Arith.add(qtje, Arith.mul(aae019, month));
/*      */           } 
/*      */ 
/*      */           
/*  582 */           money = Double.valueOf(Arith.round(Arith.sub(money.doubleValue(), qtje), 2));
/*      */           
/*  584 */           if (money.doubleValue() > 0.0D) {
/*  585 */             benefitCalculateDTO.setFlag2("1");
/*      */           } else {
/*  587 */             benefitCalculateDTO.setFlag2("0");
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  593 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateRetireSalary(Long aac001, String eae003, String flag, Long aae042) throws AppException {
/*  599 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  602 */     SysCal sysCal = new SysCal();
/*  603 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*      */     
/*  605 */     String hql = "";
/*  606 */     if (flag.equals("0") || flag.equals("1")) {
/*  607 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  608 */         ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')";
/*      */       
/*  610 */       if (aae042.intValue() >= 201108) {
/*  611 */         hql = String.valueOf(hql) + " and a.aaa036 <> '101444' ";
/*      */       }
/*  613 */     } else if (flag.equals("2")) {
/*  614 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  615 */         ym + "<=a.aae042 or a.aae042 is null) and (a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')" + 
/*  616 */         " or a.aaa036 in ('111126','111010'))";
/*  617 */     } else if (flag.equals("3")) {
/*  618 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  619 */         ym + "<=a.aae042 or a.aae042 is null) and (a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')" + 
/*  620 */         " or a.aaa036 in ('111120','111121','111122'))";
/*  621 */       if (aae042.intValue() >= 201108) {
/*  622 */         hql = String.valueOf(hql) + " and a.aaa036 not in('111115','111117','111113')";
/*      */       }
/*      */     } else {
/*  625 */       return Double.valueOf(0.0D);
/*      */     } 
/*      */     
/*  628 */     Query query = sess.createQuery(hql);
/*  629 */     query.setLong("aac001", aac001.longValue());
/*  630 */     query.setString("eae003", eae003);
/*      */     
/*  632 */     Iterator<?> iterator = query.iterate();
/*  633 */     Double salary = null;
/*  634 */     while (iterator.hasNext()) {
/*  635 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  638 */     if (flag.equals("1") || flag.equals("0")) {
/*  639 */       salary = Double.valueOf(Arith.round(Arith.sub(salary.doubleValue(), 119.0D), 2));
/*      */       
/*  641 */       if (aac001.longValue() == 1239777L || aac001.longValue() == 1239776L) {
/*  642 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 210.0D), 2));
/*  643 */       } else if (aac001.longValue() == 1240572L) {
/*  644 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 230.0D), 2));
/*  645 */       } else if (aac001.longValue() == 1239775L || aac001.longValue() == 1263882L || aac001.longValue() == 1271149L || aac001.longValue() == 1271550L || aac001.longValue() == 1271147L || 
/*  646 */         aac001.longValue() == 1271148L || aac001.longValue() == 1239774L || aac001.longValue() == 1239590L || aac001.longValue() == 1239649L || aac001.longValue() == 1239075L || 
/*  647 */         aac001.longValue() == 1239587L || aac001.longValue() == 1239650L || aac001.longValue() == 1239653L || aac001.longValue() == 1239773L || aac001.longValue() == 1239651L || aac001.longValue() == 1239652L) {
/*  648 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 270.0D), 2));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  653 */       if (aae042.intValue() >= 201108) {
/*  654 */         String hql_ic10 = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'";
/*  655 */         Query query_ic10 = sess.createQuery(hql_ic10);
/*  656 */         query_ic10.setLong("aac001", aac001.longValue());
/*  657 */         Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*  658 */         if (ic10 == null) {
/*  659 */           throw new AppException("璇ョ浼戜汉鍛樺熀鏈。妗堜笉瀛樺湪锛?);
/*      */         }
/*  661 */         if (ic10.getAac020() == null || ic10.getAac020().equals("") || ic10.getAac020().equals("0"))
/*  662 */           throw new AppException("璇ヤ汉鍛樿鏀跨骇鍒笉瀛樺湪锛?); 
/*  663 */         if (ic10.getAac020().equals("060")) {
/*  664 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 170.0D));
/*  665 */         } else if (ic10.getAac020().equals("070")) {
/*  666 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 140.0D));
/*  667 */         } else if (ic10.getAac020().equals("080")) {
/*  668 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 130.0D));
/*  669 */         } else if (ic10.getAac020().equals("090")) {
/*  670 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 110.0D));
/*  671 */         } else if (ic10.getAac020().equals("100")) {
/*  672 */           salary = Double.valueOf(Arith.sub(salary.doubleValue(), 100.0D));
/*      */         }
/*      */       
/*      */       } 
/*      */     } else {
/*      */       
/*  678 */       String hql_ic10 = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='11'";
/*  679 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  680 */       query_ic10.setLong("aac001", aac001.longValue());
/*  681 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */       
/*  683 */       Calendar c = new GregorianCalendar(1993, 9, 1);
/*  684 */       if (ic10.getAic162().after(c.getTime())) {
/*  685 */         String hql_s = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  686 */           ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='11' and t.eae004='0')" + 
/*  687 */           " and a.aaa036 not in ('119061','119062','111801')";
/*      */         
/*  689 */         Query query_s = sess.createQuery(hql_s);
/*  690 */         query_s.setLong("aac001", aac001.longValue());
/*      */         
/*  692 */         Iterator<?> iterator_s = query_s.iterate();
/*  693 */         Double salarys = null;
/*  694 */         if (iterator_s.hasNext()) {
/*  695 */           salarys = (Double)iterator_s.next();
/*  696 */           return Double.valueOf(Arith.round(Arith.sub(salarys.doubleValue(), 119.0D), 2));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  701 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateLandRetireSalary(Long aac001) throws AppException {
/*  707 */     HBSession sess = HBUtil.getHBSession();
/*  708 */     SysCal sysCal = new SysCal();
/*  709 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*      */     
/*  711 */     String hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  712 */       ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13' and t.eae004='0')";
/*      */     
/*  714 */     Query query = sess.createQuery(hql);
/*  715 */     query.setLong("aac001", aac001.longValue());
/*      */     
/*  717 */     Iterator<?> iterator = query.iterate();
/*  718 */     Double salary = null;
/*  719 */     while (iterator.hasNext()) {
/*  720 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  723 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateAlreadySalary(Long aac001, String eae003, Long aae042) throws AppException {
/*  729 */     HBSession sess = HBUtil.getHBSession();
/*  730 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064<=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003)";
/*      */ 
/*      */     
/*  733 */     Query query = sess.createQuery(hql);
/*  734 */     query.setLong("aac001", aac001.longValue());
/*  735 */     query.setString("eae003", eae003);
/*  736 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  738 */     Iterator<?> iterator = query.iterate();
/*  739 */     Double salary = null;
/*  740 */     while (iterator.hasNext()) {
/*  741 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  744 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LandlessInfoDTO calPersonaccounts(Long aac001, String eac115) throws AppException {
/*  750 */     LandlessInfoDTO landlessInfoDTO = new LandlessInfoDTO();
/*      */     
/*  752 */     if (eac115 != null && !eac115.equals("0") && !eac115.equals("2")) {
/*      */       
/*  754 */       if (eac115.equals("1")) {
/*  755 */         HBSession hBSession1 = HBUtil.getHBSession();
/*  756 */         String str1 = "from Ac43 a where a.aac001=:aac001 and a.aae140='13' and a.aae078<>'0' and a.aae017='0'";
/*  757 */         Query query2 = hBSession1.createQuery(str1);
/*  758 */         query2.setLong("aac001", aac001.longValue());
/*  759 */         List<Ac43> list = query2.list();
/*      */         
/*  761 */         if (list.isEmpty()) {
/*  762 */           throw new AppException("娌℃湁璇ュ埌榫勪汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */         }
/*      */         
/*  765 */         double aae022 = 0.0D;
/*  766 */         long eic020 = 0L;
/*  767 */         for (Ac43 a : list) {
/*      */           
/*  769 */           aae022 = Arith.add(a.getAae022().doubleValue(), aae022);
/*  770 */           eic020 = a.getEac003().longValue() + eic020;
/*      */         } 
/*      */         
/*  773 */         aae022 = Arith.mul(aae022, 0.3D);
/*  774 */         landlessInfoDTO.setAae022(Double.valueOf(aae022));
/*  775 */         landlessInfoDTO.setAae026(Double.valueOf(Arith.div(aae022, eic020, 2)));
/*      */         
/*  777 */         return landlessInfoDTO;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  784 */       HBSession hBSession = HBUtil.getHBSession();
/*  785 */       String str = "from Ica6 a where a.aac001=:aac001";
/*  786 */       Query query1 = hBSession.createQuery(str);
/*  787 */       query1.setLong("aac001", aac001.longValue());
/*  788 */       Ica6 ica61 = (Ica6)query1.uniqueResult();
/*  789 */       if (ica61 == null) {
/*  790 */         landlessInfoDTO.setAae022(ica61.getEae026());
/*  791 */         landlessInfoDTO.setAae026(ica61.getAae026());
/*  792 */         return landlessInfoDTO;
/*      */       } 
/*  794 */       throw new AppException("娌℃湁璇ユ柊澧炰汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */     } 
/*      */ 
/*      */     
/*  798 */     HBSession sess = HBUtil.getHBSession();
/*  799 */     String hql = "from Ica6 a where a.aac001=:aac001";
/*  800 */     Query query = sess.createQuery(hql);
/*  801 */     query.setLong("aac001", aac001.longValue());
/*  802 */     Ica6 ica6 = (Ica6)query.uniqueResult();
/*  803 */     if (ica6 == null) {
/*  804 */       CommonQueryBS query_c = new CommonQueryBS();
/*  805 */       query_c.setConnection(sess.connection());
/*  806 */       String sql = "select nvl(sum(a.aae022),0) aae022,nvl(sum(a.eac003),0) eac003 from Ac43 a where a.aac001=" + aac001 + " and a.aae140='13' and a.aae078<>'0' and a.aae017='0'";
/*  807 */       query_c.setQuerySQL(sql);
/*  808 */       Vector<?> vector = query_c.query();
/*  809 */       Iterator<?> iterator = vector.iterator();
/*  810 */       Double eic006 = null;
/*  811 */       Long eic020 = null;
/*  812 */       while (iterator.hasNext()) {
/*  813 */         HashMap tmp = (HashMap)iterator.next();
/*  814 */         eic006 = Double.valueOf(tmp.get("aae022").toString());
/*  815 */         eic006 = Double.valueOf(Arith.mul(eic006.doubleValue(), 0.3D));
/*  816 */         eic020 = Long.valueOf(tmp.get("eac003").toString());
/*      */       } 
/*      */       
/*  819 */       landlessInfoDTO.setAae022(eic006);
/*  820 */       if (eic020 != null && eic020.longValue() != 0L) {
/*  821 */         landlessInfoDTO.setAae026(Double.valueOf(Arith.div(eic006.doubleValue(), eic020.longValue(), 2)));
/*      */       } else {
/*  823 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */       } 
/*  825 */       return landlessInfoDTO;
/*      */     } 
/*  827 */     landlessInfoDTO.setAae022(ica6.getEae026());
/*  828 */     landlessInfoDTO.setAae026(ica6.getAae026());
/*  829 */     return landlessInfoDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long calculateAlreadySalaryMonth(Long aac001, Long aae042) throws AppException {
/*  836 */     HBSession sess = HBUtil.getHBSession();
/*  837 */     String hql = "select nvl(count(distinct b.eac064),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064<=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13')";
/*      */ 
/*      */     
/*  840 */     Query query = sess.createQuery(hql);
/*  841 */     query.setLong("aac001", aac001.longValue());
/*  842 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  844 */     Iterator<?> iterator = query.iterate();
/*  845 */     Long num = null;
/*  846 */     while (iterator.hasNext()) {
/*  847 */       num = (Long)iterator.next();
/*      */     }
/*      */     
/*  850 */     return num;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculatePay(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  857 */     HBSession sess = HBUtil.getHBSession();
/*  858 */     if (!benefitCalculateDTO.getEac044().equals("05")) {
/*  859 */       return benefitCalculateDTO;
/*      */     }
/*      */     
/*  862 */     String hql = "from Iaa3 a where a.eac045=:eac045 and aae041<=" + benefitCalculateDTO.getAae042() + 
/*  863 */       " and (aae042 is null or aae042>=" + benefitCalculateDTO.getAae042() + ")";
/*  864 */     Query query = sess.createQuery(hql);
/*  865 */     query.setString("eac045", benefitCalculateDTO.getEac045());
/*  866 */     Iaa3 iaa3 = (Iaa3)query.uniqueResult();
/*      */ 
/*      */ 
/*      */     
/*  870 */     String sql = "select nvl(eaa023, 0) from aa02 where eaa022 = '03' and eaa021 =(select max(eaa021) from aa02  where eaa022 = '03'   and eaa021 <= " + benefitCalculateDTO.getAae042() + ")";
/*      */ 
/*      */     
/*  873 */     CommonQueryBS queryBYG = new CommonQueryBS();
/*  874 */     queryBYG.setConnection(sess.connection());
/*  875 */     queryBYG.setQuerySQL("Select a.szf szf From Adf6 a, Ac01 b Where De_Cardid = b.Aae135  And a.Clbz = '1'銆€and a.szf>0 and b.aac001=" + benefitCalculateDTO.getAac001());
/*  876 */     Vector<?> vector = queryBYG.query();
/*  877 */     Iterator<?> iterator = vector.iterator();
/*  878 */     if (iterator.hasNext()) {
/*  879 */       iaa3.setAic249(Double.valueOf(0.0D));
/*  880 */       HashMap tmp = (HashMap)iterator.next();
/*  881 */       if (tmp.get("szf") != null) {
/*  882 */         benefitCalculateDTO.setSzf_byg(Double.valueOf(tmp.get("szf").toString()));
/*      */       }
/*      */     } 
/*  885 */     benefitCalculateDTO.setAic249(iaa3.getAic249());
/*  886 */     if (benefitCalculateDTO.getEac045().equals("1004")) {
/*  887 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "10", "1", benefitCalculateDTO.getAae042());
/*  888 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  889 */       benefitCalculateDTO.setCzavg(new Double((String)sess.createSQLQuery(sql).uniqueResult()));
/*      */ 
/*      */       
/*  892 */       if (benefitCalculateDTO.getAae042().intValue() >= 201108)
/*      */       {
/*  894 */         benefitCalculateDTO.setAic250(Double.valueOf(Arith.add(benefitCalculateDTO.getAic250().doubleValue(), Arith.mul(benefitCalculateDTO.getCzavg().doubleValue(), 2.0D))));
/*      */       }
/*  896 */     } else if (benefitCalculateDTO.getEac045().equals("1005")) {
/*      */       
/*  898 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "10", "0", benefitCalculateDTO.getAae042());
/*  899 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*      */       
/*  901 */       benefitCalculateDTO.setCzavg(new Double((String)sess.createSQLQuery(sql).uniqueResult()));
/*      */ 
/*      */       
/*  904 */       if (benefitCalculateDTO.getAae042().intValue() >= 201108)
/*      */       {
/*  906 */         benefitCalculateDTO.setAic250(Double.valueOf(Arith.add(benefitCalculateDTO.getAic250().doubleValue(), Arith.mul(benefitCalculateDTO.getCzavg().doubleValue(), 2.0D))));
/*      */       }
/*  908 */     } else if (benefitCalculateDTO.getEac045().equals("1101")) {
/*  909 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "11", "2", benefitCalculateDTO.getAae042());
/*  910 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  911 */     } else if (benefitCalculateDTO.getEac045().equals("1102")) {
/*      */       
/*  913 */       benefitCalculateDTO.setCzavg(new Double((String)sess.createSQLQuery(sql).uniqueResult()));
/*      */       
/*  915 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "11", "3", benefitCalculateDTO.getAae042());
/*  916 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*      */ 
/*      */       
/*  919 */       if (benefitCalculateDTO.getAae042().intValue() >= 201108) {
/*  920 */         benefitCalculateDTO.setAic250(Double.valueOf(Arith.add(benefitCalculateDTO.getAic250().doubleValue(), Arith.mul(benefitCalculateDTO.getCzavg().doubleValue(), 2.0D))));
/*      */       }
/*      */     } else {
/*      */       
/*  924 */       benefitCalculateDTO.setAic250(iaa3.getAic250());
/*      */       
/*  926 */       if (!benefitCalculateDTO.getEac045().equals("1006") && 
/*  927 */         !benefitCalculateDTO.getEac045().equals("1007") && 
/*  928 */         !benefitCalculateDTO.getEac045().equals("1008") && 
/*  929 */         !benefitCalculateDTO.getEac045().equals("1009")) {
/*  930 */         Long eic022 = benefitCalculateDTO.getEic022();
/*  931 */         Long aae042 = benefitCalculateDTO.getAae042();
/*  932 */         if (aae042.longValue() >= 201401L) {
/*  933 */           Double aic250 = Double.valueOf(0.0D);
/*  934 */           if (eic022.longValue() < 12L && eic022.longValue() > 0L) {
/*  935 */             aic250 = Double.valueOf(2000.0D);
/*  936 */           } else if (eic022.longValue() <= 180L) {
/*  937 */             aic250 = Double.valueOf(10000.0D);
/*  938 */           } else if (eic022.longValue() > 180L) {
/*  939 */             Double temp = Double.valueOf(Math.ceil((eic022.longValue() - 180L) / 12.0D) * 1000.0D);
/*  940 */             if (temp.doubleValue() > 15000.0D) {
/*  941 */               aic250 = Double.valueOf(25000.0D);
/*      */             } else {
/*  943 */               aic250 = Double.valueOf(temp.doubleValue() + 10000.0D);
/*      */             } 
/*      */           } 
/*  946 */           benefitCalculateDTO.setAic250(aic250);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  953 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateAnnuities(Long aac001, String aae140, Long aae042) throws AppException {
/*  959 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  961 */     String hql = "";
/*  962 */     if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201101L && aae042.longValue() <= 201103L) {
/*  963 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and (b.eac064>:eac064  or a.aaz308 in (27796371,27795805,27796089,27835562,27835917,27836059))  and a.aaz308<>24994728and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 <> '102075' )";
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  968 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() == 201104L) {
/*  969 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036<>'105040' and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 <> '102075' )";
/*      */     
/*      */     }
/*  972 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201111L && aae042.longValue() <= 201112L) {
/*  973 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('101962','111962') )";
/*      */     }
/*      */     else {
/*      */       
/*  977 */       hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('102075','101888','119067') )";
/*      */     } 
/*      */ 
/*      */     
/*  981 */     Query query = sess.createQuery(hql);
/*  982 */     query.setLong("aac001", aac001.longValue());
/*  983 */     query.setString("aae140", aae140);
/*  984 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  986 */     Iterator<?> iterator = query.iterate();
/*  987 */     Double eic015 = null;
/*  988 */     while (iterator.hasNext()) {
/*  989 */       eic015 = (Double)iterator.next();
/*      */     }
/*      */     
/*  992 */     return Double.valueOf(eic015.doubleValue() * -1.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculateMonth(Long aac001, String aae140, Long aae042) throws AppException {
/*  998 */     HBSession sess = HBUtil.getHBSession();
/*  999 */     CommonQueryBS query = new CommonQueryBS();
/* 1000 */     query.setConnection(sess.connection());
/* 1001 */     StringBuffer sql = new StringBuffer();
/* 1002 */     sql.append("select count(t.eac064) eac064,nvl(SUM(aae019),0) cnt from (select b.eac064,sum(b.aae019) aae019  from Ac82 a,Ac83 b where a.eaz047=b.eaz047 and aaa036 in (select t.aaa036 from Aa17 t where t.aae140='" + 
/*      */         
/* 1004 */         aae140 + "') and a.aac001=" + aac001 + 
/* 1005 */         " and b.eac064>" + aae042 + " group by eac064 having sum(b.aae019)>0) t");
/* 1006 */     BenefitCalculateDTO dto = new BenefitCalculateDTO();
/*      */     
/* 1008 */     query.setQuerySQL(sql.toString());
/* 1009 */     Vector<?> vector = query.query();
/* 1010 */     Iterator<?> iterator = vector.iterator();
/* 1011 */     while (iterator.hasNext()) {
/* 1012 */       HashMap tmp = (HashMap)iterator.next();
/* 1013 */       dto.setAic281(Long.valueOf(tmp.get("eac064").toString()));
/* 1014 */       dto.setAic282(Double.valueOf(tmp.get("cnt").toString()));
/*      */     } 
/* 1016 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<BenefitItemDTO> queryAnnuitiesItems(Long aac001, String aae140, Long aae042) throws AppException {
/* 1022 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1024 */     String hql = "";
/* 1025 */     if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201101L && aae042.longValue() <= 201103L) {
/*      */       
/* 1027 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064   or a.aaz308 in (27796371,27795805,27796089,27835562,27835917,27836059))  and a.aaz308<>24994728and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140) group by b.aaa036";
/*      */ 
/*      */ 
/*      */     
/*      */     }
/* 1032 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() == 201104L) {
/* 1033 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036<>'105040' and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140) group by b.aaa036";
/*      */     
/*      */     }
/* 1036 */     else if ((aae140.equals("10") || aae140.equals("11")) && aae042.longValue() >= 201111L && aae042.longValue() <= 201112L) {
/* 1037 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('101962','111962')) group by b.aaa036";
/*      */     }
/*      */     else {
/*      */       
/* 1041 */       hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064>:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 not in ('102075','101888','119067')) group by b.aaa036";
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1046 */     Query query = sess.createQuery(hql);
/* 1047 */     query.setLong("aac001", aac001.longValue());
/* 1048 */     query.setString("aae140", aae140);
/* 1049 */     query.setLong("eac064", aae042.longValue());
/*      */     
/* 1051 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*      */     
/* 1053 */     BenefitItemDTO dto = null;
/* 1054 */     Iterator<?> iterator = query.iterate();
/* 1055 */     while (iterator.hasNext()) {
/* 1056 */       dto = new BenefitItemDTO();
/* 1057 */       Object[] tmp = (Object[])iterator.next();
/* 1058 */       dto.setAaa036((String)tmp[0]);
/* 1059 */       dto.setAaa037(((Long)tmp[1]).toString());
/* 1060 */       items.add(dto);
/*      */     } 
/*      */     
/* 1063 */     return items;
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
/* 1080 */     benefitCalculateDTO = benifitInitialization(benefitCalculateDTO);
/* 1081 */     benefitCalculateDTO = calcPersonalAccountBenefit(benefitCalculateDTO);
/*      */     
/* 1083 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/* 1084 */       benefitCalculateDTO = calculatePay(benefitCalculateDTO);
/*      */     }
/*      */     
/* 1087 */     if (benefitCalculateDTO.getEac070().equals("2") || benefitCalculateDTO.getEac070().equals("4")) {
/* 1088 */       benefitCalculateDTO.setEic015(
/* 1089 */           calculateAnnuities(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()));
/*      */       
/* 1091 */       BenefitCalculateDTO dto = calculateMonth(benefitCalculateDTO.getAac001(), 
/* 1092 */           benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042());
/* 1093 */       benefitCalculateDTO.setAic281(dto.getAic281());
/* 1094 */       benefitCalculateDTO.setAic282(dto.getAic282());
/*      */       
/* 1096 */       HBSession sess = HBUtil.getHBSession();
/* 1097 */       Query query_ac61 = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036='111801' and a.aae042 is null");
/* 1098 */       query_ac61.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/* 1099 */       List<Ac61> list = query_ac61.list();
/* 1100 */       if (list.isEmpty()) {
/* 1101 */         benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */       }
/* 1103 */       else if (benefitCalculateDTO.getAae042().longValue() >= 201201L) {
/* 1104 */         long month = benefitCalculateDTO.getAae042().longValue() % 100L;
/* 1105 */         if (month != 12L) {
/* 1106 */           double aic251 = getIaa6Para(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae042());
/* 1107 */           benefitCalculateDTO.setAic251(Double.valueOf(Math.ceil(Arith.mul(Arith.div(aic251, 12.0D, 2), month))));
/*      */         } else {
/* 1109 */           benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */         } 
/*      */       } else {
/*      */         
/* 1113 */         benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1119 */     Double eac046 = Double.valueOf(Arith.add(benefitCalculateDTO.getAic249().doubleValue(), benefitCalculateDTO.getAic250().doubleValue()));
/* 1120 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic007().doubleValue()));
/* 1121 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic008().doubleValue()));
/* 1122 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic015().doubleValue()));
/* 1123 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getAic251().doubleValue()));
/* 1124 */     benefitCalculateDTO.setEac046(eac046);
/*      */     
/* 1126 */     return benefitCalculateDTO;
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
/*      */   public BenefitCalculateDTO calculateBenefitbzd(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/* 1141 */     benefitCalculateDTO = benifitInitialization(benefitCalculateDTO);
/* 1142 */     benefitCalculateDTO = calcPersonalAccountBenefit(benefitCalculateDTO);
/*      */     
/* 1144 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/* 1145 */       benefitCalculateDTO = calculatePay(benefitCalculateDTO);
/*      */     }
/*      */     
/* 1148 */     if (benefitCalculateDTO.getEac070().equals("2") || benefitCalculateDTO.getEac070().equals("4")) {
/* 1149 */       benefitCalculateDTO.setEic015(
/* 1150 */           calculateAnnuities(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()));
/*      */       
/* 1152 */       BenefitCalculateDTO dto = calculateMonth(benefitCalculateDTO.getAac001(), 
/* 1153 */           benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042());
/* 1154 */       benefitCalculateDTO.setAic281(dto.getAic281());
/* 1155 */       benefitCalculateDTO.setAic282(dto.getAic282());
/*      */       
/* 1157 */       HBSession sess = HBUtil.getHBSession();
/* 1158 */       Query query_ac61 = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036='111801' and a.aae042 is null");
/* 1159 */       query_ac61.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/* 1160 */       List<Ac61> list = query_ac61.list();
/* 1161 */       if (list.isEmpty()) {
/* 1162 */         benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */       }
/* 1164 */       else if (benefitCalculateDTO.getAae042().longValue() >= 201201L) {
/* 1165 */         long month = benefitCalculateDTO.getAae042().longValue() % 100L;
/* 1166 */         if (month != 12L) {
/* 1167 */           double aic251 = getIaa6Para(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae042());
/* 1168 */           benefitCalculateDTO.setAic251(Double.valueOf(Math.ceil(Arith.mul(Arith.div(aic251, 12.0D, 2), month))));
/*      */         } else {
/* 1170 */           benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */         } 
/*      */       } else {
/*      */         
/* 1174 */         benefitCalculateDTO.setAic251(Double.valueOf(0.0D));
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1180 */     Double eac046 = Double.valueOf(0.0D);
/*      */     
/* 1182 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic008().doubleValue()));
/*      */ 
/*      */     
/* 1185 */     benefitCalculateDTO.setEac046(eac046);
/*      */     
/* 1187 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double getIaa6Para(Long aac001, Long eaa021) throws AppException {
/* 1197 */     HBSession session = HBUtil.getHBSession();
/* 1198 */     List<Ic10> ic10List = session.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='11'").setLong("aac001", aac001.longValue()).list();
/* 1199 */     Ic10 ic10 = ic10List.get(0);
/* 1200 */     String sql = null;
/*      */     
/* 1202 */     if (ic10.getEic090() != null && !ic10.getEic090().equals("")) {
/* 1203 */       sql = "select a.eie005 from Iaa6 a where a.aaa100 ='EIC090' and a.aaa102='" + ic10.getEic090() + "' and a.eaa021 = (select max(b.eaa021) from Iaa6 b where b.aaa100 ='EIC090' and b.aaa102='" + ic10.getEic090() + "' and b.eaa021 <=" + eaa021 + ")";
/* 1204 */     } else if (ic10.getEic091() != null && !ic10.getEic091().equals("")) {
/* 1205 */       sql = "select a.eie005 from Iaa6 a where a.aaa100 ='EIC091' and a.aaa102='" + ic10.getEic091() + "' and a.eaa021 = (select max(b.eaa021) from Iaa6 b where b.aaa100 ='EIC091' and b.aaa102='" + ic10.getEic091() + "' and b.eaa021 <=" + eaa021 + ")";
/*      */     } else {
/* 1207 */       sql = "select a.eie005 from Iaa6 a where a.aaa100 ='EIC092' and a.aaa102='" + ic10.getEic092() + "' and a.eaa021 = (select max(b.eaa021) from Iaa6 b where b.aaa100 ='EIC092' and b.aaa102='" + ic10.getEic092() + "' and b.eaa021 <=" + eaa021 + ")";
/*      */     } 
/*      */     
/* 1210 */     CommonQueryBS query = new CommonQueryBS();
/* 1211 */     query.setConnection(session.connection());
/* 1212 */     query.setQuerySQL(sql);
/* 1213 */     Vector<?> vector = query.query();
/* 1214 */     Iterator<?> iterator = vector.iterator();
/* 1215 */     if (iterator.hasNext()) {
/* 1216 */       HashMap tmp = (HashMap)iterator.next();
/* 1217 */       Double eie005 = Double.valueOf(tmp.get("eie005").toString());
/* 1218 */       return eie005.doubleValue();
/*      */     } 
/* 1220 */     return 0.0D;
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
/* 1234 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1235 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1236 */       super.save();
/*      */     }
/*      */     
/* 1239 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 1242 */     Ic05 ic05 = new Ic05();
/* 1243 */     BeanUtil.propertyCopy(this.benefitOncePaySaveDTO, ic05);
/* 1244 */     sess.save(ic05);
/* 1245 */     sess.flush();
/*      */ 
/*      */     
/* 1248 */     Ac72 ac72 = new Ac72();
/* 1249 */     BeanUtil.propertyCopy(this.benefitOncePaySaveDTO, ac72);
/* 1250 */     sess.save(ac72);
/*      */     
/* 1252 */     Ac73Id id = null;
/* 1253 */     Ac73 ac73 = null;
/*      */ 
/*      */     
/* 1256 */     if (this.benefitOncePaySaveDTO.getAic249().doubleValue() != 0.0D) {
/* 1257 */       id = new Ac73Id();
/* 1258 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1259 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/* 1260 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1261 */           id.setAaa036("111330");
/* 1262 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1263 */           id.setAaa036("131930");
/* 1264 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1265 */           id.setAaa036("161930");
/*      */         } else {
/* 1267 */           id.setAaa036("101930");
/*      */         }
/*      */       
/* 1270 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1271 */         id.setAaa036("111330");
/* 1272 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1273 */         id.setAaa036("131930");
/* 1274 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1275 */         id.setAaa036("161930");
/*      */       } else {
/* 1277 */         id.setAaa036("109010");
/*      */       } 
/*      */       
/* 1280 */       ac73 = new Ac73();
/* 1281 */       ac73.setId(id);
/* 1282 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic249());
/* 1283 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1286 */     if (this.benefitOncePaySaveDTO.getAic250().doubleValue() != 0.0D) {
/* 1287 */       id = new Ac73Id();
/* 1288 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1289 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/* 1290 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1291 */           id.setAaa036("111340");
/* 1292 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1293 */           id.setAaa036("131930");
/* 1294 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1295 */           id.setAaa036("161930");
/*      */         } else {
/* 1297 */           id.setAaa036("101940");
/*      */         }
/*      */       
/* 1300 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1301 */         id.setAaa036("111340");
/* 1302 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1303 */         id.setAaa036("131930");
/* 1304 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1305 */         id.setAaa036("161930");
/*      */       } else {
/* 1307 */         id.setAaa036("109020");
/*      */       } 
/*      */       
/* 1310 */       ac73 = new Ac73();
/* 1311 */       ac73.setId(id);
/* 1312 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic250());
/* 1313 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1316 */     if (this.benefitOncePaySaveDTO.getEic007().doubleValue() != 0.0D) {
/* 1317 */       id = new Ac73Id();
/* 1318 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1319 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/* 1320 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1321 */           id.setAaa036("111320");
/* 1322 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1323 */           id.setAaa036("139030");
/* 1324 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1325 */           id.setAaa036("169030");
/*      */         } else {
/* 1327 */           id.setAaa036("109030");
/*      */         }
/*      */       
/* 1330 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1331 */         id.setAaa036("111320");
/* 1332 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1333 */         id.setAaa036("139030");
/* 1334 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/* 1335 */         id.setAaa036("169030");
/*      */       } else {
/* 1337 */         id.setAaa036("109031");
/*      */       } 
/*      */       
/* 1340 */       ac73 = new Ac73();
/* 1341 */       ac73.setId(id);
/* 1342 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic007());
/* 1343 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1346 */     if (this.benefitOncePaySaveDTO.getEic014().doubleValue() != 0.0D) {
/* 1347 */       id = new Ac73Id();
/* 1348 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1349 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1350 */         id.setAaa036("119060");
/*      */       } else {
/* 1352 */         id.setAaa036("109060");
/*      */       } 
/* 1354 */       ac73 = new Ac73();
/* 1355 */       ac73.setId(id);
/* 1356 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic007());
/* 1357 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1360 */     if (this.benefitOncePaySaveDTO.getAic251().doubleValue() != 0.0D) {
/* 1361 */       id = new Ac73Id();
/* 1362 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1363 */       id.setAaa036("111803");
/* 1364 */       ac73 = new Ac73();
/* 1365 */       ac73.setId(id);
/* 1366 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic251());
/* 1367 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1370 */     if (this.benefitOncePaySaveDTO.getEic008().doubleValue() != 0.0D) {
/* 1371 */       id = new Ac73Id();
/* 1372 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1373 */       if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/* 1374 */         id.setAaa036("139805");
/*      */       } else {
/* 1376 */         id.setAaa036("109805");
/*      */       } 
/* 1378 */       ac73 = new Ac73();
/* 1379 */       ac73.setId(id);
/* 1380 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic008());
/* 1381 */       sess.save(ac73);
/*      */     } 
/*      */     
/* 1384 */     if (this.benefitOncePaySaveDTO.getEic015().doubleValue() != 0.0D) {
/* 1385 */       id = new Ac73Id();
/* 1386 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/* 1387 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1388 */         id.setAaa036("111993");
/*      */       } else {
/* 1390 */         id.setAaa036("101993");
/*      */       } 
/* 1392 */       ac73 = new Ac73();
/* 1393 */       ac73.setId(id);
/* 1394 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic015());
/* 1395 */       sess.save(ac73);
/*      */     } 
/* 1397 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void load(Long aaz308) throws AppException {
/* 1402 */     HBSession sess = HBUtil.getHBSession();
/* 1403 */     Ic05 ic05 = (Ic05)sess.load(Ic05.class, aaz308);
/* 1404 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 1405 */     this.benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 1406 */     BeanUtil.propertyCopy(ic05, this.benefitOncePaySaveDTO);
/* 1407 */     BeanUtil.propertyCopy(ac72, this.benefitOncePaySaveDTO);
/*      */     
/* 1409 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1410 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1411 */       super.load(aaz308);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/* 1417 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1418 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1419 */       super.audit();
/*      */       
/* 1421 */       String hql_ac02 = null;
/* 1422 */       HBSession sess = HBUtil.getHBSession();
/* 1423 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/* 1424 */         hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','13','16') and a.aac008<>'4' and a.aae140<>" + this.benefitOncePaySaveDTO.getAae140();
/*      */       } else {
/* 1426 */         hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('11') and a.aac008<>'4' and a.aae140<>" + this.benefitOncePaySaveDTO.getAae140();
/*      */       } 
/* 1428 */       Query query_ac02 = sess.createQuery(hql_ac02);
/* 1429 */       query_ac02.setLong("aac001", this.benefitOncePaySaveDTO.getAac001().longValue());
/* 1430 */       List<Ac02> list_ac02 = query_ac02.list();
/* 1431 */       if (!list_ac02.isEmpty())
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
/* 1442 */         BankAccountInfoBS.setInsureStateIsTerminate(this.benefitOncePaySaveDTO.getAaz159(), this.benefitOncePaySaveDTO.getAaz308());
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
/* 1455 */     HBSession sess = HBUtil.getHBSession();
/* 1456 */     Query query = sess.createQuery("select a from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eae003='50' and a.eaz047=b.eaz047 and b.aaa036 in ('500101','500102')").setLong("aac001", aac001.longValue());
/* 1457 */     if (query.list().size() > 0) {
/* 1458 */       return Boolean.valueOf(true);
/*      */     }
/* 1460 */     return Boolean.valueOf(false);
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkNewRetire(Long aac001) throws AppException {
/* 1465 */     HBSession sess = HBUtil.getHBSession();
/* 1466 */     Query query = sess.createQuery("from Ac82 a where a.aac001=:aac001 and a.eae003 in ('10','13','16','11') and a.eae014='0'");
/* 1467 */     query.setLong("aac001", aac001.longValue());
/* 1468 */     if (query.list().size() < 1) {
/* 1469 */       throw new AppException("璇ヤ汉鍛樹负褰撴湀鏂板浜哄憳涓嶈兘缁堟!");
/*      */     }
/*      */   }
/*      */   
/*      */   public String geteis011(Long aac001, String eae003) throws AppException {
/* 1474 */     HBSession sess = HBUtil.getHBSession();
/* 1475 */     List<Ac60> ac60List = sess.createQuery("from Ac60 a where a.id.aac001='" + aac001 + "' and a.id.eae003='" + eae003 + "'").list();
/* 1476 */     if (ac60List.size() > 0) {
/* 1477 */       Ac60 ac60 = ac60List.get(0);
/* 1478 */       if (ac60.getAae116().equals("1")) {
/* 1479 */         return "0";
/*      */       }
/* 1481 */       return "1";
/*      */     } 
/*      */     
/* 1484 */     return null;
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
/*      */   public BenefitOncePayDTO takeBindingBankCard(String aae136) throws AppException {
/* 1496 */     BenefitOncePayDTO dto = new BenefitOncePayDTO();
/* 1497 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 a,ac01 b where a.aac001=b.aac001 and b.aae135='" + aae136 + "'" + 
/* 1498 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 1499 */     HBSession sess = HBUtil.getHBSession();
/* 1500 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 1501 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 1502 */     if (ite.hasNext()) {
/* 1503 */       Object[] obj = ite.next();
/* 1504 */       if (obj[0] != null && !obj[0].equals("")) {
/* 1505 */         dto.setAae008(obj[0].toString());
/* 1506 */         dto.setAae010(obj[1].toString());
/* 1507 */         if (obj[2] != null) {
/* 1508 */           dto.setEaz049(obj[2].toString());
/*      */         }
/* 1510 */         dto.setAae009(obj[3].toString());
/*      */       } 
/*      */     } 
/* 1513 */     return dto;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitOncePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
