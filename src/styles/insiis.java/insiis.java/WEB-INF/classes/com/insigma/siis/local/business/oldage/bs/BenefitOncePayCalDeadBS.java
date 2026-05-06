/*      */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.odin.framework.util.DateUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.RetirePersonnelAccountDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa10;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*      */ import com.insigma.siis.local.business.oldage.bs.ArchiveInsureDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*      */ import com.insigma.siis.local.business.oldage.entity.Iaa3;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic16;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ica6;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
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
/*      */ public class BenefitOncePayCalDeadBS
/*      */   extends BenefitChangeEventBS
/*      */ {
/*      */   private BenefitOncePaySaveDTO benefitOncePaySaveDTO;
/*      */   
/*      */   public BenefitOncePaySaveDTO getBenefitOncePaySaveDTO() {
/*   59 */     return this.benefitOncePaySaveDTO;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBenefitOncePaySaveDTO(BenefitOncePaySaveDTO benefitOncePaySaveDTO) {
/*   64 */     this.benefitOncePaySaveDTO = benefitOncePaySaveDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<String, String>> getEac044() throws AppException {
/*   70 */     HBSession sess = HBUtil.getHBSession();
/*   71 */     String hql = "from Aa10 where aaa100='EAC044' and aaa105='0'";
/*   72 */     Query query = sess.createQuery(hql);
/*   73 */     List<Aa10> list = query.list();
/*   74 */     List<KeyAndValueDTO<String, String>> eac044list = new ArrayList<KeyAndValueDTO<String, String>>();
/*   75 */     for (int i = 0; i < list.size(); i++) {
/*   76 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*   77 */       dto.setKey(((Aa10)list.get(i)).getAaa102());
/*   78 */       dto.setValue(((Aa10)list.get(i)).getAaa103());
/*   79 */       eac044list.add(dto);
/*      */     } 
/*   81 */     return eac044list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getEad184(Long aac001) throws AppException {
/*   88 */     Date today = HBUtil.getSysdate();
/*   89 */     Calendar c = new GregorianCalendar(2009, 3, 1);
/*   90 */     if (today.before(c.getTime())) {
/*   91 */       return "";
/*      */     }
/*      */     
/*   94 */     HBSession session = HBUtil.getHBSession();
/*   95 */     CommonQueryBS query = new CommonQueryBS();
/*   96 */     query.setConnection(session.connection());
/*   97 */     query.setQuerySQL("select a.opseno opseno from sbds_userlog a where a.functionid='5a14680b7d4a10815182618a415b841f' and a.aac001='" + 
/*   98 */         aac001 + "' and a.eae024='1' and to_char(a.eae125,'yyyyMM')=" + DateUtil.getYM(today));
/*      */     
/*  100 */     Vector<?> vector = query.query();
/*  101 */     Iterator<?> iterator = vector.iterator();
/*  102 */     String opseno = null;
/*  103 */     if (iterator.hasNext()) {
/*  104 */       HashMap obj = (HashMap)iterator.next();
/*  105 */       opseno = (String)obj.get("opseno");
/*      */     } 
/*      */     
/*  108 */     String hql = "select max(a.ead184) from Ic05 a where a.ead184 like 'L" + DateUtil.getYM(today) + "%'";
/*  109 */     Query query_ead184 = session.createQuery(hql);
/*  110 */     Iterator<?> iterator_ead184 = query_ead184.iterate();
/*  111 */     String ead184 = null;
/*  112 */     if (iterator_ead184.hasNext()) {
/*  113 */       ead184 = (String)iterator_ead184.next();
/*      */     }
/*      */     
/*  116 */     if (opseno == null) {
/*  117 */       if (ead184 == null || ead184.trim().equals("")) {
/*  118 */         return "L" + DateUtil.getYM(today) + "0001";
/*      */       }
/*  120 */       long l = Long.parseLong(ead184.substring(1, 11));
/*  121 */       l++;
/*  122 */       return "L" + l;
/*      */     } 
/*      */     
/*  125 */     if (ead184 == null || ead184.trim().equals("")) {
/*  126 */       return "L" + DateUtil.getYM(today) + "0001(H)";
/*      */     }
/*  128 */     long next = Long.parseLong(ead184.substring(1, 11));
/*  129 */     next++;
/*  130 */     return "L" + next + "(H)";
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getAaz159(Long aac001) throws AppException {
/*  137 */     HBSession sess = HBUtil.getHBSession();
/*  138 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13','16') and a.aae116 in ('0','1')";
/*  139 */     Query query = sess.createQuery(hql);
/*  140 */     query.setLong("aac001", aac001.longValue());
/*  141 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  142 */     if (ac60 == null) {
/*  143 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  146 */     if (ac60.getId().getAac001().longValue() != 1304126L && ac60.getId().getEae003().equals("10")) {
/*  147 */       String hql1 = " from Ac02 a where  a.aae140 in ('10','13')  and a.aac001=:aac001";
/*  148 */       Query query1 = sess.createQuery(hql1);
/*  149 */       query1.setLong("aac001", aac001.longValue());
/*      */       
/*  151 */       if (query1.list().size() >= 2) {
/*  152 */         String hql2 = " from Ic10 b where to_char(b.aic162,'yyyyMM')<200601 and b.id.aae140 in ('10','13')  and b.id.aac001=:aac001";
/*  153 */         Query query2 = sess.createQuery(hql2);
/*  154 */         query2.setLong("aac001", aac001.longValue());
/*  155 */         if (!query2.list().isEmpty()) {
/*  156 */           throw new AppException("璇ヨ寰佹敹鍦版帴缁汉鍛橀€€浼戞椂闂村湪06骞翠箣鍓嶏紒");
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  161 */     return ac60.getAaz159();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveInsureDTO getAic161(ArchiveInsureDTO dto) throws AppException {
/*  168 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  171 */     Long aae002 = (new SysCal()).getPyym();
/*  172 */     String hql_acd7 = "from Acd7 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eac059='1001' and a.aae002=" + aae002;
/*  173 */     Query query_acd7 = sess.createQuery(hql_acd7);
/*  174 */     query_acd7.setLong("aac001", dto.getAac001().longValue());
/*  175 */     query_acd7.setString("eae003", dto.getAae140());
/*  176 */     List<Acd7> Acd7List = query_acd7.list();
/*      */     
/*  178 */     if (!Acd7List.isEmpty()) {
/*  179 */       throw new AppException("璇ヤ汉鍛樻湰鏈堝仛杩囨殏鍋滀笟鍔?璇峰厛鍥為€€鍚庡啀缁堟锛?);
/*      */     }
/*      */     
/*  182 */     String hql = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003=:eae003 and a.aae116 in ('0','1')";
/*  183 */     Query query = sess.createQuery(hql);
/*  184 */     query.setLong("aac001", dto.getAac001().longValue());
/*  185 */     query.setString("eae003", dto.getAae140());
/*  186 */     Ac60 ac60 = (Ac60)query.uniqueResult();
/*  187 */     if (ac60 == null) {
/*  188 */       throw new AppException("绂婚€€浼戜汉鍛樺緟閬囨。妗堜腑娌℃湁璇ヤ汉鍛樹俊鎭紒");
/*      */     }
/*      */     
/*  191 */     if (ac60.getAae116().equals("1")) {
/*  192 */       dto.setFlag("1");
/*      */     }
/*      */ 
/*      */     
/*  196 */     String hql_ac82 = "from Ac82 a where a.aac001=:aac001 and a.eae003=:eae003 and a.eae014='1' and a.aae145='11' and a.aae002=" + (new SysCal()).getPyym();
/*  197 */     Query query_ac82 = sess.createQuery(hql_ac82);
/*  198 */     query_ac82.setLong("aac001", dto.getAac001().longValue());
/*  199 */     query_ac82.setString("eae003", dto.getAae140());
/*      */     
/*  201 */     List<Ac82> ac82List = query_ac82.list();
/*  202 */     if (!ac82List.isEmpty()) {
/*  203 */       dto.setFlagPay("1");
/*      */     } else {
/*  205 */       dto.setFlagPay("0");
/*      */     } 
/*      */     
/*  208 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/*  209 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/*  210 */     dto.setAab001(orgInfoPublicDTO.getAab001());
/*  211 */     dto.setAab004(orgInfoPublicDTO.getAab004());
/*      */ 
/*      */ 
/*      */     
/*  215 */     hql = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=:aae140";
/*  216 */     query = sess.createQuery(hql);
/*  217 */     query.setLong("aac001", dto.getAac001().longValue());
/*  218 */     query.setString("aae140", dto.getAae140());
/*  219 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*      */     
/*  221 */     if (ic10 == null) {
/*  222 */       throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*      */     }
/*      */     
/*  225 */     dto.setAic161(ic10.getAic161());
/*  226 */     dto.setAic162(DateUtil.formatDate(ic10.getAic162()));
/*  227 */     dto.setEae007(ac60.getEae007());
/*  228 */     dto.setEic019(ic10.getEic019());
/*  229 */     dto.setEic020(ic10.getEic020());
/*  230 */     dto.setAae030(ic10.getAae030());
/*  231 */     dto.setAae031(ic10.getAae031());
/*      */     
/*  233 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkAlreadyConfirm(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  238 */     HBSession sess = HBUtil.getHBSession();
/*  239 */     String hql = "from Ic05 ic where ic.aac001=:aac001 and ic.aaz159=:aaz159";
/*  240 */     Query query = sess.createQuery(hql);
/*  241 */     query.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  242 */     query.setLong("aaz159", benefitCalculateDTO.getAaz159().longValue());
/*  243 */     Ic16 ic16 = (Ic16)query.uniqueResult();
/*      */     
/*  245 */     if (ic16 != null) {
/*  246 */       throw new AppException("宸茬粡鍔炵悊杩囧吇鑰佺粓姝竴娆℃€ф敮浠橈紒");
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO benifitInitialization(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  252 */     benefitCalculateDTO.setAae200(new Long(0L));
/*  253 */     benefitCalculateDTO.setAae201(new Long(0L));
/*  254 */     benefitCalculateDTO.setEic014(Double.valueOf(0.0D));
/*  255 */     benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  256 */     benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  257 */     benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*  258 */     benefitCalculateDTO.setEic008(Double.valueOf(0.0D));
/*  259 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/*  260 */       benefitCalculateDTO.setAic249(Double.valueOf(0.0D));
/*  261 */       benefitCalculateDTO.setAic250(Double.valueOf(0.0D));
/*      */     } 
/*  263 */     benefitCalculateDTO.setEic015(Double.valueOf(0.0D));
/*  264 */     benefitCalculateDTO.setEac046(Double.valueOf(0.0D));
/*  265 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calcPersonalAccountBenefit(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  271 */     HBSession sess = HBUtil.getHBSession();
/*  272 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  273 */     if (benefitCalculateDTO.getEac070().equals("0")) {
/*  274 */       List<StatAccountMaintainDTO> list = new ArrayList<StatAccountMaintainDTO>();
/*  275 */       if (!benefitCalculateDTO.getAae140().equals("13")) {
/*  276 */         list = PersonnelCollectBS.getIncumbencyPersonnelAccount(benefitCalculateDTO.getAaz159());
/*  277 */         if (list == null || list.isEmpty()) {
/*  278 */           throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍏昏€佸湪鑱岃处鎴蜂俊鎭紒");
/*      */         }
/*      */       } else {
/*  281 */         list = null;
/*      */       } 
/*  283 */       if (list != null && !list.isEmpty()) {
/*  284 */         StatAccountMaintainDTO statAccountMaintainDTO = list.get(0);
/*  285 */         benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue()), 2)));
/*      */         
/*  287 */         double eic005 = Arith.add(statAccountMaintainDTO.getEac028().doubleValue(), statAccountMaintainDTO.getEac030().doubleValue());
/*  288 */         eic005 = Arith.add(eic005, statAccountMaintainDTO.getEac027().doubleValue());
/*  289 */         eic005 = Arith.add(eic005, statAccountMaintainDTO.getEac029().doubleValue());
/*  290 */         benefitCalculateDTO.setEic005(Double.valueOf(Arith.round(eic005, 2)));
/*  291 */         benefitCalculateDTO.setEic007(benefitCalculateDTO.getEic005());
/*      */       } else {
/*  293 */         benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  294 */         benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  295 */         benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*      */       } 
/*      */       
/*  298 */       benefitCalculateDTO.setEic008(bs.getEic008all(benefitCalculateDTO.getAac001(), "13"));
/*      */     }
/*      */     else {
/*      */       
/*  302 */       String hql_ic10 = "from Ic10 ic where ic.id.aac001=:aac001 and ic.id.aae140=:aae140";
/*  303 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  304 */       query_ic10.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  305 */       query_ic10.setString("aae140", benefitCalculateDTO.getAae140());
/*  306 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */       
/*  308 */       if (ic10 == null) {
/*  309 */         throw new AppException("绂婚€€浼戜汉鍛樺熀纭€妗ｆ涓病鏈夎浜哄憳淇℃伅锛?);
/*      */       }
/*      */       
/*  312 */       String eac045 = null;
/*  313 */       if (ic10.getId().getAae140().equals("10")) {
/*  314 */         if (ic10.getAic161().equals("10") || ic10.getAic161().equals("11") || ic10.getAic161().equals("12") || ic10.getAic161().equals("13")) {
/*  315 */           if (ic10.getEae035() != null && ic10.getEae035().trim().equals("1")) {
/*  316 */             eac045 = "1004";
/*      */           } else {
/*  318 */             eac045 = "1005";
/*      */           
/*      */           }
/*      */         
/*      */         }
/*      */         else {
/*      */           
/*  325 */           List<PeopleInsuranceDTO> temp = (new PersonnelCollectBS()).getPersonInsureInfoByStatus2(benefitCalculateDTO.getAac001());
/*  326 */           if (temp.size() == 2) {
/*  327 */             eac045 = "1002";
/*      */           }
/*  329 */           else if (ic10.getAae199().intValue() == 1169) {
/*  330 */             eac045 = "1003";
/*      */           } else {
/*  332 */             eac045 = "1001";
/*      */           }
/*      */         
/*      */         }
/*      */       
/*  337 */       } else if (ic10.getId().getAae140().equals("13")) {
/*      */         
/*  339 */         if (ic10.getEae028() == null) {
/*  340 */           eac045 = "1008";
/*  341 */         } else if (ic10.getEae028().equals("0")) {
/*  342 */           eac045 = "1006";
/*  343 */         } else if (ic10.getEae028().equals("1")) {
/*  344 */           eac045 = "1007";
/*      */         } else {
/*  346 */           eac045 = "1008";
/*      */         } 
/*  348 */       } else if (ic10.getId().getAae140().equals("16")) {
/*  349 */         eac045 = "1009";
/*      */       }
/*  351 */       else if (ic10.getAic161().equals("10") || ic10.getAic161().equals("11") || ic10.getAic161().equals("12") || ic10.getAic161().equals("13")) {
/*  352 */         eac045 = "1102";
/*      */       } else {
/*  354 */         eac045 = "1101";
/*      */       } 
/*      */       
/*  357 */       benefitCalculateDTO.setEac045(eac045);
/*      */ 
/*      */ 
/*      */       
/*  361 */       if (eac045.equals("1001") || eac045.equals("1002") || eac045.equals("1003")) {
/*  362 */         List<RetirePersonnelAccountDTO> list = PersonnelCollectBS.getRetirePersonnelAccount(benefitCalculateDTO.getAaz159());
/*  363 */         if (list == null || list.isEmpty()) {
/*      */           
/*  365 */           benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*  366 */           benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*  367 */           benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*      */         } else {
/*  369 */           RetirePersonnelAccountDTO retirePersonnelAccountDTO = list.get(0);
/*  370 */           Double aic202 = Double.valueOf(Arith.round(Arith.sub(Arith.add(retirePersonnelAccountDTO.getAic200().doubleValue(), retirePersonnelAccountDTO.getAic201().doubleValue()), 
/*  371 */                   Arith.add(retirePersonnelAccountDTO.getAic340().doubleValue(), retirePersonnelAccountDTO.getAic202().doubleValue())), 2));
/*      */           
/*  373 */           if (benefitCalculateDTO.getAae042().intValue() == (new SysCal()).getPyym().intValue()) {
/*  374 */             String hql_ac61 = "from Ac61 a where a.aac001=:aac001 and a.aaa036='101020'";
/*  375 */             Query query_ac61 = sess.createQuery(hql_ac61);
/*  376 */             query_ac61.setLong("aac001", benefitCalculateDTO.getAac001().longValue());
/*  377 */             Ac61 ac61 = (Ac61)query_ac61.uniqueResult();
/*  378 */             if (ac61 != null && 
/*  379 */               aic202.doubleValue() >= ac61.getAae019().doubleValue()) {
/*  380 */               aic202 = Double.valueOf(Arith.sub(aic202.doubleValue(), ac61.getAae019().doubleValue()));
/*      */             }
/*      */           } 
/*      */ 
/*      */           
/*  385 */           benefitCalculateDTO.setEic006(Double.valueOf(Arith.round(Arith.mul(aic202.doubleValue(), ic10.getAic167().doubleValue()), 2)));
/*  386 */           benefitCalculateDTO.setEic005(Double.valueOf(Arith.round(aic202.doubleValue(), 2)));
/*  387 */           benefitCalculateDTO.setEic007(benefitCalculateDTO.getEic006());
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/*  392 */       if (eac045.equals("1006") || eac045.equals("1007")) {
/*  393 */         double eic008, salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*      */         
/*  395 */         if (eac045.equals("1007")) {
/*  396 */           eic008 = Arith.round(Arith.sub(2000.0D, salary), 2);
/*      */         } else {
/*  398 */           eic008 = Arith.round(Arith.sub(8000.0D, salary), 2);
/*      */         } 
/*      */         
/*  401 */         if (eic008 < 0.0D) {
/*  402 */           benefitCalculateDTO.setEic008(new Double(0.0D));
/*      */         } else {
/*  404 */           benefitCalculateDTO.setEic008(Double.valueOf(eic008));
/*      */         } 
/*      */       } 
/*      */       
/*  408 */       if (eac045.equals("1008") || eac045.equals("1002")) {
/*      */ 
/*      */         
/*  411 */         LandlessInfoDTO landlessInfoDTO = calPersonaccounts(benefitCalculateDTO.getAac001(), ic10.getEac115());
/*      */         
/*  413 */         long num = (DateUtil.monthsBetween(benefitCalculateDTO.getEae007().intValue(), benefitCalculateDTO.getAae042().intValue()) + 1);
/*      */         
/*  415 */         double eic008 = Arith.round(Arith.sub(landlessInfoDTO.getAae022().doubleValue(), Arith.mul(landlessInfoDTO.getAae026().doubleValue(), num)), 2);
/*      */         
/*  417 */         System.out.println(landlessInfoDTO.getAae022() + " ; " + landlessInfoDTO.getAae026() + " ; " + num + " ; " + eic008);
/*      */         
/*  419 */         if (eic008 < 0.0D) {
/*  420 */           benefitCalculateDTO.setEic008(new Double(0.0D));
/*      */         } else {
/*  422 */           benefitCalculateDTO.setEic008(Double.valueOf(eic008));
/*      */         } 
/*      */       } 
/*      */       
/*  426 */       if (eac045.equals("1009")) {
/*  427 */         double salary = calculateAlreadySalary(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()).doubleValue();
/*  428 */         double eic007 = Arith.round(Arith.sub(4000.0D, Arith.mul(salary, 0.2D)), 2);
/*  429 */         if (eic007 < 0.0D) {
/*  430 */           benefitCalculateDTO.setEic007(new Double(0.0D));
/*      */         } else {
/*  432 */           benefitCalculateDTO.setEic007(Double.valueOf(eic007));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  437 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateRetireSalary(Long aac001, String eae003, String flag) throws AppException {
/*  443 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  446 */     SysCal sysCal = new SysCal();
/*  447 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*      */     
/*  449 */     String hql = "";
/*  450 */     if (flag.equals("0") || flag.equals("1")) {
/*  451 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  452 */         ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')";
/*  453 */     } else if (flag.equals("2")) {
/*  454 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  455 */         ym + "<=a.aae042 or a.aae042 is null) and (a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')" + 
/*  456 */         " or a.aaa036 in ('111126','111010'))";
/*  457 */     } else if (flag.equals("3")) {
/*  458 */       hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  459 */         ym + "<=a.aae042 or a.aae042 is null) and (a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003 and t.eae004='0' and t.eae050='1')" + 
/*  460 */         " or a.aaa036 in ('111120','111121','111122'))";
/*      */     } else {
/*  462 */       return Double.valueOf(0.0D);
/*      */     } 
/*      */     
/*  465 */     Query query = sess.createQuery(hql);
/*  466 */     query.setLong("aac001", aac001.longValue());
/*  467 */     query.setString("eae003", eae003);
/*      */     
/*  469 */     Iterator<?> iterator = query.iterate();
/*  470 */     Double salary = null;
/*  471 */     while (iterator.hasNext()) {
/*  472 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  475 */     if (flag.equals("1") || flag.equals("0")) {
/*  476 */       salary = Double.valueOf(Arith.round(Arith.sub(salary.doubleValue(), 119.0D), 2));
/*      */       
/*  478 */       if (aac001.longValue() == 1239777L || aac001.longValue() == 1239776L) {
/*  479 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 210.0D), 2));
/*  480 */       } else if (aac001.longValue() == 1240572L) {
/*  481 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 230.0D), 2));
/*  482 */       } else if (aac001.longValue() == 1239775L || aac001.longValue() == 1263882L || aac001.longValue() == 1271149L || aac001.longValue() == 1271550L || aac001.longValue() == 1271147L || 
/*  483 */         aac001.longValue() == 1271148L || aac001.longValue() == 1239774L || aac001.longValue() == 1239590L || aac001.longValue() == 1239649L || aac001.longValue() == 1239075L || 
/*  484 */         aac001.longValue() == 1239587L || aac001.longValue() == 1239650L || aac001.longValue() == 1239653L || aac001.longValue() == 1239773L || aac001.longValue() == 1239651L || aac001.longValue() == 1239652L) {
/*  485 */         salary = Double.valueOf(Arith.round(Arith.add(salary.doubleValue(), 270.0D), 2));
/*      */       } 
/*      */     } else {
/*  488 */       String hql_ic10 = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='11'";
/*  489 */       Query query_ic10 = sess.createQuery(hql_ic10);
/*  490 */       query_ic10.setLong("aac001", aac001.longValue());
/*  491 */       Ic10 ic10 = (Ic10)query_ic10.uniqueResult();
/*      */       
/*  493 */       Calendar c = new GregorianCalendar(1993, 9, 1);
/*  494 */       if (ic10.getAic162().after(c.getTime())) {
/*      */ 
/*      */ 
/*      */         
/*  498 */         String hql_s = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  499 */           ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='11' and t.eae004='0')" + 
/*  500 */           " and a.aaa036 not in ('119061','119062')";
/*      */         
/*  502 */         Query query_s = sess.createQuery(hql_s);
/*  503 */         query_s.setLong("aac001", aac001.longValue());
/*      */         
/*  505 */         Iterator<?> iterator_s = query_s.iterate();
/*  506 */         Double salarys = null;
/*  507 */         if (iterator_s.hasNext()) {
/*  508 */           salarys = (Double)iterator_s.next();
/*  509 */           return Double.valueOf(Arith.round(Arith.sub(salarys.doubleValue(), 119.0D), 2));
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  514 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateLandRetireSalary(Long aac001) throws AppException {
/*  520 */     HBSession sess = HBUtil.getHBSession();
/*  521 */     SysCal sysCal = new SysCal();
/*  522 */     int ym = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*      */     
/*  524 */     String hql = "select nvl(sum(a.aae019),0) from Ac61 a where a.aac001=:aac001 and " + ym + ">=a.aae041 and (" + 
/*  525 */       ym + "<=a.aae042 or a.aae042 is null) and a.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13' and t.eae004='0')";
/*      */     
/*  527 */     Query query = sess.createQuery(hql);
/*  528 */     query.setLong("aac001", aac001.longValue());
/*      */     
/*  530 */     Iterator<?> iterator = query.iterate();
/*  531 */     Double salary = null;
/*  532 */     while (iterator.hasNext()) {
/*  533 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  536 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateAlreadySalary(Long aac001, String eae003, Long aae042) throws AppException {
/*  542 */     HBSession sess = HBUtil.getHBSession();
/*  543 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064<=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003=:eae003)";
/*      */ 
/*      */     
/*  546 */     Query query = sess.createQuery(hql);
/*  547 */     query.setLong("aac001", aac001.longValue());
/*  548 */     query.setString("eae003", eae003);
/*  549 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  551 */     Iterator<?> iterator = query.iterate();
/*  552 */     Double salary = null;
/*  553 */     while (iterator.hasNext()) {
/*  554 */       salary = (Double)iterator.next();
/*      */     }
/*      */     
/*  557 */     return salary;
/*      */   }
/*      */ 
/*      */   
/*      */   public LandlessInfoDTO calPersonaccounts(Long aac001, String eac115) throws AppException {
/*  562 */     LandlessInfoDTO landlessInfoDTO = new LandlessInfoDTO();
/*      */     
/*  564 */     if (eac115 != null && !eac115.equals("0") && !eac115.equals("2")) {
/*      */       
/*  566 */       if (eac115.equals("1")) {
/*  567 */         HBSession hBSession1 = HBUtil.getHBSession();
/*  568 */         String str1 = "from Ac43 a where a.aac001=:aac001 and a.aae140='13' and a.aae078<>'0' and a.aae017='0'";
/*  569 */         Query query2 = hBSession1.createQuery(str1);
/*  570 */         query2.setLong("aac001", aac001.longValue());
/*  571 */         List<Ac43> list = query2.list();
/*      */         
/*  573 */         if (list.isEmpty()) {
/*  574 */           throw new AppException("娌℃湁璇ュ埌榫勪汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */         }
/*      */         
/*  577 */         double aae022 = 0.0D;
/*  578 */         long eic020 = 0L;
/*  579 */         for (Ac43 a : list) {
/*      */           
/*  581 */           aae022 = Arith.add(a.getAae022().doubleValue(), aae022);
/*  582 */           eic020 = a.getEac003().longValue() + eic020;
/*      */         } 
/*      */         
/*  585 */         aae022 = Arith.mul(aae022, 0.3D);
/*  586 */         landlessInfoDTO.setAae022(Double.valueOf(aae022));
/*  587 */         landlessInfoDTO.setAae026(Double.valueOf(Arith.div(aae022, eic020, 2)));
/*      */         
/*  589 */         return landlessInfoDTO;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  596 */       HBSession hBSession = HBUtil.getHBSession();
/*  597 */       String str = "from Ica6 a where a.aac001=:aac001";
/*  598 */       Query query1 = hBSession.createQuery(str);
/*  599 */       query1.setLong("aac001", aac001.longValue());
/*  600 */       Ica6 ica61 = (Ica6)query1.uniqueResult();
/*  601 */       if (ica61 == null) {
/*  602 */         landlessInfoDTO.setAae022(ica61.getEae026());
/*  603 */         landlessInfoDTO.setAae026(ica61.getAae026());
/*  604 */         return landlessInfoDTO;
/*      */       } 
/*  606 */       throw new AppException("娌℃湁璇ユ柊澧炰汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */     } 
/*      */ 
/*      */     
/*  610 */     HBSession sess = HBUtil.getHBSession();
/*  611 */     String hql = "from Ica6 a where a.aac001=:aac001";
/*  612 */     Query query = sess.createQuery(hql);
/*  613 */     query.setLong("aac001", aac001.longValue());
/*  614 */     Ica6 ica6 = (Ica6)query.uniqueResult();
/*  615 */     if (ica6 == null) {
/*  616 */       CommonQueryBS query_c = new CommonQueryBS();
/*  617 */       query_c.setConnection(sess.connection());
/*  618 */       String sql = "select nvl(sum(a.aae022),0) aae022,nvl(sum(a.eac003),0) eac003 from Ac43 a where a.aac001=" + aac001 + " and a.aae140='13' and a.aae078<>'0' and a.aae017='0'";
/*  619 */       query_c.setQuerySQL(sql);
/*  620 */       Vector<?> vector = query_c.query();
/*  621 */       Iterator<?> iterator = vector.iterator();
/*  622 */       Double eic006 = null;
/*  623 */       Long eic020 = null;
/*  624 */       while (iterator.hasNext()) {
/*  625 */         HashMap tmp = (HashMap)iterator.next();
/*  626 */         eic006 = Double.valueOf(tmp.get("aae022").toString());
/*  627 */         eic006 = Double.valueOf(Arith.mul(eic006.doubleValue(), 0.3D));
/*  628 */         eic020 = Long.valueOf(tmp.get("eac003").toString());
/*      */       } 
/*      */       
/*  631 */       landlessInfoDTO.setAae022(eic006);
/*  632 */       if (eic020 != null && eic020.longValue() != 0L) {
/*  633 */         landlessInfoDTO.setAae026(Double.valueOf(Arith.div(eic006.doubleValue(), eic020.longValue(), 2)));
/*      */       } else {
/*  635 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑琚緛鍦扮即璐逛俊鎭紒");
/*      */       } 
/*  637 */       return landlessInfoDTO;
/*      */     } 
/*  639 */     landlessInfoDTO.setAae022(ica6.getEae026());
/*  640 */     landlessInfoDTO.setAae026(ica6.getAae026());
/*  641 */     return landlessInfoDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Long calculateAlreadySalaryMonth(Long aac001, Long aae042) throws AppException {
/*  648 */     HBSession sess = HBUtil.getHBSession();
/*  649 */     String hql = "select nvl(count(distinct b.eac064),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and b.eac064<=:eac064 and b.aaa036 in (select t.aaa036 from Aa17 t where t.eae003='13')";
/*      */ 
/*      */     
/*  652 */     Query query = sess.createQuery(hql);
/*  653 */     query.setLong("aac001", aac001.longValue());
/*  654 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  656 */     Iterator<?> iterator = query.iterate();
/*  657 */     Long num = null;
/*  658 */     while (iterator.hasNext()) {
/*  659 */       num = (Long)iterator.next();
/*      */     }
/*      */     
/*  662 */     return num;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculatePay(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  668 */     HBSession sess = HBUtil.getHBSession();
/*  669 */     if (!benefitCalculateDTO.getEac044().equals("05")) {
/*  670 */       return benefitCalculateDTO;
/*      */     }
/*      */     
/*  673 */     String hql = "from Iaa3 a where a.eac045=:eac045";
/*  674 */     Query query = sess.createQuery(hql);
/*  675 */     query.setString("eac045", benefitCalculateDTO.getEac045());
/*  676 */     Iaa3 iaa3 = (Iaa3)query.uniqueResult();
/*      */     
/*  678 */     benefitCalculateDTO.setAic249(iaa3.getAic249());
/*  679 */     if (benefitCalculateDTO.getEac045().equals("1004")) {
/*  680 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "10", "1");
/*  681 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  682 */     } else if (benefitCalculateDTO.getEac045().equals("1005")) {
/*  683 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "10", "0");
/*  684 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  685 */     } else if (benefitCalculateDTO.getEac045().equals("1101")) {
/*  686 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "11", "2");
/*  687 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*  688 */     } else if (benefitCalculateDTO.getEac045().equals("1102")) {
/*  689 */       Double salary = calculateRetireSalary(benefitCalculateDTO.getAac001(), "11", "3");
/*  690 */       benefitCalculateDTO.setAic250(Double.valueOf(Arith.round(Arith.mul(iaa3.getAic250().doubleValue(), salary.doubleValue()), 2)));
/*      */     } else {
/*  692 */       benefitCalculateDTO.setAic250(iaa3.getAic250());
/*      */     } 
/*      */     
/*  695 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Double calculateAnnuities(Long aac001, String aae140, Long aae042) throws AppException {
/*  701 */     HBSession sess = HBUtil.getHBSession();
/*  702 */     String hql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and (b.eac064>:eac064 or b.aaa036='105040') and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140 and t.aaa036 <> '102075' )";
/*      */ 
/*      */ 
/*      */     
/*  706 */     Query query = sess.createQuery(hql);
/*  707 */     query.setLong("aac001", aac001.longValue());
/*  708 */     query.setString("aae140", aae140);
/*  709 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  711 */     Iterator<?> iterator = query.iterate();
/*  712 */     Double eic015 = null;
/*  713 */     while (iterator.hasNext()) {
/*  714 */       eic015 = (Double)iterator.next();
/*      */     }
/*      */     
/*  717 */     return Double.valueOf(eic015.doubleValue() * -1.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO calculateMonth(Long aac001, String aae140, Long aae042) throws AppException {
/*  723 */     HBSession sess = HBUtil.getHBSession();
/*  724 */     CommonQueryBS query = new CommonQueryBS();
/*  725 */     query.setConnection(sess.connection());
/*  726 */     StringBuffer sql = new StringBuffer();
/*  727 */     sql.append("select count(t.eac064) eac064,nvl(SUM(aae019),0) cnt from (select b.eac064,sum(b.aae019) aae019  from Ac82 a,Ac83 b where a.eaz047=b.eaz047 and aaa036 in (select t.aaa036 from Aa17 t where t.aae140='" + 
/*      */         
/*  729 */         aae140 + "') and a.aac001=" + aac001 + 
/*  730 */         " and b.eac064>" + aae042 + " group by eac064 having sum(b.aae019)>0) t");
/*  731 */     BenefitCalculateDTO dto = new BenefitCalculateDTO();
/*      */     
/*  733 */     query.setQuerySQL(sql.toString());
/*  734 */     Vector<?> vector = query.query();
/*  735 */     Iterator<?> iterator = vector.iterator();
/*  736 */     while (iterator.hasNext()) {
/*  737 */       HashMap tmp = (HashMap)iterator.next();
/*  738 */       dto.setAic281(Long.valueOf(tmp.get("eac064").toString()));
/*  739 */       dto.setAic282(Double.valueOf(tmp.get("cnt").toString()));
/*      */     } 
/*  741 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<BenefitItemDTO> queryAnnuitiesItems(Long aac001, String aae140, Long aae042) throws AppException {
/*  747 */     HBSession sess = HBUtil.getHBSession();
/*  748 */     String hql = "select b.aaa036,max(b.eac064) from Ac82 a,Ac83 b where a.aac001=:aac001 and a.eaz047=b.eaz047 and (b.eac064>:eac064 or b.aaa036='105040') and b.aaa036 in (select t.aaa036 from Aa17 t where t.aae140=:aae140) group by b.aaa036";
/*      */ 
/*      */ 
/*      */     
/*  752 */     Query query = sess.createQuery(hql);
/*  753 */     query.setLong("aac001", aac001.longValue());
/*  754 */     query.setString("aae140", aae140);
/*  755 */     query.setLong("eac064", aae042.longValue());
/*      */     
/*  757 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/*      */     
/*  759 */     BenefitItemDTO dto = null;
/*  760 */     Iterator<?> iterator = query.iterate();
/*  761 */     while (iterator.hasNext()) {
/*  762 */       dto = new BenefitItemDTO();
/*  763 */       Object[] tmp = (Object[])iterator.next();
/*  764 */       dto.setAaa036((String)tmp[0]);
/*  765 */       dto.setAaa037(((Long)tmp[1]).toString());
/*  766 */       items.add(dto);
/*      */     } 
/*      */     
/*  769 */     return items;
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
/*      */   public BenefitCalculateDTO calculateBenefit(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*  785 */     benefitCalculateDTO = benifitInitialization(benefitCalculateDTO);
/*  786 */     benefitCalculateDTO = calcPersonalAccountBenefit(benefitCalculateDTO);
/*      */     
/*  788 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/*  789 */       benefitCalculateDTO = calculatePay(benefitCalculateDTO);
/*      */     }
/*      */     
/*  792 */     if (benefitCalculateDTO.getEac070().equals("2") || benefitCalculateDTO.getEac070().equals("4")) {
/*  793 */       benefitCalculateDTO.setEic015(
/*  794 */           calculateAnnuities(benefitCalculateDTO.getAac001(), benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042()));
/*      */       
/*  796 */       BenefitCalculateDTO dto = calculateMonth(benefitCalculateDTO.getAac001(), 
/*  797 */           benefitCalculateDTO.getAae140(), benefitCalculateDTO.getAae042());
/*      */       
/*  799 */       benefitCalculateDTO.setAic281(dto.getAic281());
/*  800 */       benefitCalculateDTO.setAic282(dto.getAic282());
/*      */     } 
/*      */ 
/*      */     
/*  804 */     Double eac046 = Double.valueOf(Arith.add(benefitCalculateDTO.getAic249().doubleValue(), benefitCalculateDTO.getAic250().doubleValue()));
/*  805 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic007().doubleValue()));
/*  806 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic008().doubleValue()));
/*  807 */     eac046 = Double.valueOf(Arith.add(eac046.doubleValue(), benefitCalculateDTO.getEic015().doubleValue()));
/*  808 */     benefitCalculateDTO.setEac046(eac046);
/*      */     
/*  810 */     return benefitCalculateDTO;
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
/*  824 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/*  825 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/*  826 */       super.save();
/*      */       
/*  828 */       String hql_ac02 = null;
/*  829 */       HBSession hBSession = HBUtil.getHBSession();
/*  830 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  831 */         hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('10','13','16') and a.aac008<>'4' and a.aae140<>" + this.benefitOncePaySaveDTO.getAae140();
/*      */       } else {
/*  833 */         hql_ac02 = "from Ac02 a where a.aac001=:aac001 and a.aae140 in ('11') and a.aac008<>'4' and a.aae140<>" + this.benefitOncePaySaveDTO.getAae140();
/*      */       } 
/*  835 */       Query query_ac02 = hBSession.createQuery(hql_ac02);
/*  836 */       query_ac02.setLong("aac001", this.benefitOncePaySaveDTO.getAac001().longValue());
/*  837 */       List<Ac02> list_ac02 = query_ac02.list();
/*  838 */       if (list_ac02.isEmpty()) {
/*  839 */         BankAccountInfoBS.setInsureStateIsTerminate1(this.benefitOncePaySaveDTO.getAac001(), this.benefitOncePaySaveDTO.getAaz308(), this.benefitOncePaySaveDTO.getAaz002());
/*      */         try {
/*  841 */           MedicalCommonBS.getChangeQualification(String.valueOf(this.benefitOncePaySaveDTO.getAac001()), "4", "0", "0", "0", "0", HBUtil.getSysdate(), SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*  842 */         } catch (Exception e) {
/*  843 */           if (e instanceof AppException) {
/*  844 */             throw (AppException)e;
/*      */           }
/*  846 */           throw new AppException("鍖讳繚寰呴亣缁堟澶辫触!", e);
/*      */         } 
/*      */       } else {
/*  849 */         BankAccountInfoBS.setInsureStateIsTerminate(this.benefitOncePaySaveDTO.getAaz159(), this.benefitOncePaySaveDTO.getAaz308());
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  854 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/*  857 */     Ic16 ic16 = new Ic16();
/*  858 */     BeanUtil.propertyCopy(this.benefitOncePaySaveDTO, ic16);
/*  859 */     sess.save(ic16);
/*      */ 
/*      */ 
/*      */     
/*  863 */     Ac72 ac72 = new Ac72();
/*  864 */     BeanUtil.propertyCopy(this.benefitOncePaySaveDTO, ac72);
/*  865 */     sess.save(ac72);
/*      */     
/*  867 */     Ac73Id id = null;
/*  868 */     Ac73 ac73 = null;
/*      */ 
/*      */     
/*  871 */     if (this.benefitOncePaySaveDTO.getAic249().doubleValue() != 0.0D) {
/*  872 */       id = new Ac73Id();
/*  873 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/*  874 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/*  875 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  876 */           id.setAaa036("111330");
/*  877 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  878 */           id.setAaa036("131930");
/*  879 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  880 */           id.setAaa036("161930");
/*      */         } else {
/*  882 */           id.setAaa036("101930");
/*      */         }
/*      */       
/*  885 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  886 */         id.setAaa036("111330");
/*  887 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  888 */         id.setAaa036("131930");
/*  889 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  890 */         id.setAaa036("161930");
/*      */       } else {
/*  892 */         id.setAaa036("109010");
/*      */       } 
/*      */       
/*  895 */       ac73 = new Ac73();
/*  896 */       ac73.setId(id);
/*  897 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic249());
/*  898 */       sess.save(ac73);
/*      */     } 
/*      */     
/*  901 */     if (this.benefitOncePaySaveDTO.getAic250().doubleValue() != 0.0D) {
/*  902 */       id = new Ac73Id();
/*  903 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/*  904 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/*  905 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  906 */           id.setAaa036("111340");
/*  907 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  908 */           id.setAaa036("131930");
/*  909 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  910 */           id.setAaa036("161930");
/*      */         } else {
/*  912 */           id.setAaa036("101940");
/*      */         }
/*      */       
/*  915 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  916 */         id.setAaa036("111340");
/*  917 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  918 */         id.setAaa036("131930");
/*  919 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  920 */         id.setAaa036("161930");
/*      */       } else {
/*  922 */         id.setAaa036("109020");
/*      */       } 
/*      */       
/*  925 */       ac73 = new Ac73();
/*  926 */       ac73.setId(id);
/*  927 */       ac73.setAae019(this.benefitOncePaySaveDTO.getAic250());
/*  928 */       sess.save(ac73);
/*      */     } 
/*      */     
/*  931 */     if (this.benefitOncePaySaveDTO.getEic007().doubleValue() != 0.0D) {
/*  932 */       id = new Ac73Id();
/*  933 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/*  934 */       if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06")) {
/*  935 */         if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  936 */           id.setAaa036("111320");
/*  937 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  938 */           id.setAaa036("139030");
/*  939 */         } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  940 */           id.setAaa036("169030");
/*      */         } else {
/*  942 */           id.setAaa036("109030");
/*      */         }
/*      */       
/*  945 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  946 */         id.setAaa036("111320");
/*  947 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  948 */         id.setAaa036("139030");
/*  949 */       } else if (this.benefitOncePaySaveDTO.getAae140().equals("16")) {
/*  950 */         id.setAaa036("169030");
/*      */       } else {
/*  952 */         id.setAaa036("109031");
/*      */       } 
/*      */       
/*  955 */       ac73 = new Ac73();
/*  956 */       ac73.setId(id);
/*  957 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic007());
/*  958 */       sess.save(ac73);
/*      */     } 
/*      */     
/*  961 */     if (this.benefitOncePaySaveDTO.getEic014().doubleValue() != 0.0D) {
/*  962 */       id = new Ac73Id();
/*  963 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/*  964 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  965 */         id.setAaa036("119060");
/*      */       } else {
/*  967 */         id.setAaa036("109060");
/*      */       } 
/*  969 */       ac73 = new Ac73();
/*  970 */       ac73.setId(id);
/*  971 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic007());
/*  972 */       sess.save(ac73);
/*      */     } 
/*      */     
/*  975 */     if (this.benefitOncePaySaveDTO.getEic008().doubleValue() != 0.0D) {
/*  976 */       id = new Ac73Id();
/*  977 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/*  978 */       if (this.benefitOncePaySaveDTO.getAae140().equals("13")) {
/*  979 */         id.setAaa036("139805");
/*      */       } else {
/*  981 */         id.setAaa036("109805");
/*      */       } 
/*  983 */       ac73 = new Ac73();
/*  984 */       ac73.setId(id);
/*  985 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic008());
/*  986 */       sess.save(ac73);
/*      */     } 
/*      */     
/*  989 */     if (this.benefitOncePaySaveDTO.getEic015().doubleValue() != 0.0D) {
/*  990 */       id = new Ac73Id();
/*  991 */       id.setAaz308(this.benefitOncePaySaveDTO.getAaz308());
/*  992 */       if (this.benefitOncePaySaveDTO.getAae140().equals("11")) {
/*  993 */         id.setAaa036("111993");
/*      */       } else {
/*  995 */         id.setAaa036("101993");
/*      */       } 
/*  997 */       ac73 = new Ac73();
/*  998 */       ac73.setId(id);
/*  999 */       ac73.setAae019(this.benefitOncePaySaveDTO.getEic015());
/* 1000 */       sess.save(ac73);
/* 1001 */       sess.flush();
/*      */     } 
/* 1003 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void load(Long aaz308) throws AppException {
/* 1008 */     HBSession sess = HBUtil.getHBSession();
/* 1009 */     Ic16 ic16 = (Ic16)sess.load(Ic16.class, aaz308);
/* 1010 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 1011 */     this.benefitOncePaySaveDTO = new BenefitOncePaySaveDTO();
/* 1012 */     BeanUtil.propertyCopy(ic16, this.benefitOncePaySaveDTO);
/* 1013 */     BeanUtil.propertyCopy(ac72, this.benefitOncePaySaveDTO);
/*      */     
/* 1015 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1016 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1017 */       super.load(aaz308);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/* 1023 */     if (this.benefitOncePaySaveDTO.getEac044().equals("05") || this.benefitOncePaySaveDTO.getEac044().equals("06") || 
/* 1024 */       this.benefitOncePaySaveDTO.getEac044().equals("11") || this.benefitOncePaySaveDTO.getEac044().equals("12")) {
/* 1025 */       super.audit();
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
/* 1053 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 1056 */     Ic05 ic05 = new Ic05();
/*      */     
/* 1058 */     String hql = "from Ic16 a where a.aac001=:aac001 ";
/* 1059 */     Query query = sess.createQuery(hql);
/* 1060 */     query.setLong("aac001", this.benefitOncePaySaveDTO.getAac001().longValue());
/* 1061 */     Ic16 ic16 = (Ic16)query.uniqueResult();
/*      */     
/* 1063 */     BeanUtil.propertyCopy(ic16, ic05);
/*      */     
/* 1065 */     SysCal syscal = new SysCal();
/* 1066 */     ic05.setAae002(syscal.getPyym());
/* 1067 */     sess.save(ic05);
/*      */ 
/*      */ 
/*      */     
/* 1071 */     String acd7_hql = "from Acd7 a where a.aac001=:aac001 and a.eac059='1003' and a.eae003 in ('10','13','16') ";
/* 1072 */     Query query1 = sess.createQuery(acd7_hql);
/* 1073 */     query1.setLong("aac001", this.benefitOncePaySaveDTO.getAac001().longValue());
/*      */     
/* 1075 */     Acd7 acd7 = (Acd7)query1.uniqueResult();
/* 1076 */     acd7.setAae002(syscal.getPyym());
/* 1077 */     sess.update(acd7);
/*      */     
/* 1079 */     sess.flush();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void findaac001(Long aac001) throws AppException {
/* 1086 */     HBSession sess = HBUtil.getHBSession();
/* 1087 */     String hql = "from Ic16 a where a.aac001=:aac001 ";
/* 1088 */     Query query = sess.createQuery(hql);
/* 1089 */     query.setLong("aac001", aac001.longValue());
/* 1090 */     Ic16 ic16 = (Ic16)query.uniqueResult();
/* 1091 */     if (ic16 != null)
/* 1092 */       throw new AppException("璇ヤ汉鍛樺凡缁忓湪缁撶畻鏈熺粓姝㈠仛杩囦笟鍔★紒"); 
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitOncePayCalDeadBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
