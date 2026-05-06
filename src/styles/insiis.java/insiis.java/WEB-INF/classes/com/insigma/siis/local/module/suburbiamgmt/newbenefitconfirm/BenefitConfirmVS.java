/*      */ package WEB.com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.VSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.odin.framework.util.DateUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.SuburbiaAccountDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa02;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.ICN20;
/*      */ import com.insigma.siis.local.business.injury.bs.BenefitPayQueryDTO;
/*      */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*      */ import com.insigma.siis.local.business.injury.bs.InjuryRegEventBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmSaveDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.NewBenefitConfirmBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*      */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*      */ import com.insigma.siis.local.business.ygzwutil.entity.Yg90;
/*      */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*      */ import com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm.BenefitConfirmFormDTO;
/*      */ import com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm.BenefitConfirmPrintDTO;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.text.DecimalFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ public class BenefitConfirmVS
/*      */   extends VSSupport
/*      */ {
/*      */   public String lastAcount(Long aac001) {
/*   71 */     UnitsPublicBS bs = new UnitsPublicBS();
/*   72 */     return bs.lastAcount(aac001);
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
/*      */   public BenefitConfirmDTO basicVerify(Long aac001, Long aac006, String param1) throws AppException {
/*   87 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*   88 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*   90 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS())
/*   91 */       .getPersonInsureInfoByStatus(aac001, "12");
/*      */     
/*   93 */     PeopleInsuranceDTO personelDto1 = (new PersonnelCollectBS())
/*   94 */       .getPersonInsureInfoByStatus(aac001, "17");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  100 */     (new NewBenefitConfirmBS()).checkIsRetire(aac001);
/*      */ 
/*      */     
/*  103 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate())
/*  104 */           .replaceAll("-", "")) / 100L);
/*  105 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*  106 */     retire = Long.valueOf(retire.longValue() + 6000L);
/*  107 */     if (retire.intValue() > today.intValue()) {
/*  108 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + 
/*  109 */           "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  114 */     String field = "sbp_benefitpay.F_CalcSuburbiaRealMonths( " + aac001 + 
/*  115 */       "," + personelDto.getAaz159() + ")";
/*  116 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/*      */ 
/*      */ 
/*      */     
/*  120 */     Long Paymentyear = Long.valueOf(avgWage);
/*  121 */     if (Paymentyear.longValue() > 180L) {
/*  122 */       Paymentyear = new Long(180L);
/*      */     }
/*      */ 
/*      */     
/*  126 */     dto = (new NewBenefitConfirmBS()).calage(aac001);
/*  127 */     Long aac003_year = Long.valueOf(dto.getAac033().longValue() / 10000L);
/*  128 */     if (aac003_year.longValue() < 1900L) {
/*  129 */       throw new AppException("璇ヤ汉鍛橀娆″弬淇濇椂闂撮敊璇?");
/*      */     }
/*  131 */     Long aac006_year = Long.valueOf(aac006.longValue() / 10000L);
/*  132 */     if (aac006_year.longValue() < 1000L) {
/*  133 */       throw new AppException("璇ヤ汉鍛樺嚭韬勾鏈堥敊璇?");
/*      */     }
/*  135 */     if (Arith.sub(aac003_year.longValue(), Arith.add(aac006_year.longValue(), 60.0D)) > 15.0D && 
/*  136 */       Paymentyear.longValue() < 15L) {
/*  137 */       throw new AppException("璇ヤ汉鍛樼殑瀹為檯缂磋垂骞撮檺灏忎簬15骞?");
/*      */     }
/*      */ 
/*      */     
/*  141 */     dto.setAae201(Paymentyear);
/*      */ 
/*      */     
/*  144 */     SQLQuery sQLQuery = sess.createSQLQuery("select * from ac20 a where a.aac001=:aac001 and aaz159 =:aaz159 and aaz289 in (select eaa023 from aa02 where eaa022 in('1782','1783'))");
/*  145 */     sQLQuery.setLong("aac001", aac001.longValue());
/*  146 */     sQLQuery.setLong("aaz159", personelDto.getAaz159().longValue());
/*  147 */     List<Ac20> ac20Lst = sQLQuery.list();
/*  148 */     if (!ac20Lst.isEmpty()) {
/*  149 */       SQLQuery sQLQuery1 = sess.createSQLQuery("select eaa023 from Aa02 a where eaa022 in (case when (select count(1) from ac43 where aac001 =:aac001 and aae140 ='12' and aaa121 ='A20992' and aae017 ='0') >0 then (select (decode(b.bac150,'E','1799','C','1795','F','1796','G','1797','H','1798')) from ac01 a, bc15 b where a.aae135 = b.aac147 and a.aac001 = :aac001) else (select (decode(b.bac150,'E','1794','C','1793','F','1792','G','1791','H','1790')) from ac01 a, bc15 b where a.aae135 = b.aac147  and a.aac001 = :aac001) end) ");
/*  150 */       sQLQuery1.setLong("aac001", aac001.longValue());
/*  151 */       if (sQLQuery1.list().get(0) != null && !sQLQuery1.list().get(0).equals("")) {
/*  152 */         Double eac003 = Double.valueOf(sQLQuery1.list().get(0).toString());
/*  153 */         dto.setCxshbt(eac003);
/*      */       } else {
/*  155 */         throw new AppException("鏌ヨ涓嶅埌瀵瑰簲鐨勫煄涔＄敓娲昏ˉ璐村弬鏁帮紒");
/*      */       } 
/*      */       
/*  158 */       SQLQuery sQLQuery2 = sess.createSQLQuery("select aae145,aae008,aae010,nvl(aae009,b.aac003) from ac60 a,ac01 b where eae003 = '13' and a.aac001 = b.aac001 and a.aac001 = :aac001 ");
/*      */       
/*  160 */       sQLQuery2.setLong("aac001", aac001.longValue());
/*  161 */       Iterator<Object[]> ite2 = sQLQuery2.list().iterator();
/*  162 */       while (ite2.hasNext()) {
/*  163 */         Object[] obj = ite2.next();
/*  164 */         if (obj[1] != null && !"".equals(obj[1]))
/*  165 */           dto.setAae008(obj[1].toString()); 
/*  166 */         if (obj[2] != null && !"".equals(obj[2])) {
/*  167 */           dto.setAae010(obj[2].toString());
/*      */         }
/*      */       } 
/*      */     } else {
/*  171 */       dto.setCxshbt(Double.valueOf(0.0D));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  177 */     if (param1.equals("RTTRMT_CALC_CORP")) {
/*      */ 
/*      */       
/*  180 */       (new NewBenefitConfirmBS()).checkIsNotAudit(aac001);
/*  181 */       List<Icn2> icn2List = sess.createQuery("from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'").setLong("aac001", aac001.longValue()).list();
/*  182 */       if (!ac20Lst.isEmpty()) {
/*  183 */         sess.flush();
/*  184 */         Query queryac60 = sess.createQuery("from Ac60 where aac001= :aac001 and eae003 = '12' and aae116 = '0' ");
/*  185 */         queryac60.setLong("aac001", aac001.longValue());
/*  186 */         Ac60 ac60 = (Ac60)queryac60.uniqueResult();
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  191 */       else if (!icn2List.isEmpty()) {
/*  192 */         throw new AppException("璇ヤ汉宸茬粡閫€浼戯紒");
/*      */       } 
/*      */ 
/*      */       
/*  196 */       if (!personelDto.getEac070().equals("1")) {
/*  197 */         throw new AppException("璇ヤ汉鍛樹笉鏄緟閫€浼戠姸鎬?");
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  202 */       if (!personelDto1.getEac070().equals("1")) {
/*  203 */         throw new AppException("璇ヤ汉鍛樹笉鏄緟閫€浼戠姸鎬?");
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  211 */       dto.setAic162(DateUtil.formatDate(HBUtil.getSysdate()));
/*      */ 
/*      */       
/*  214 */       Long eae007 = new Long(DateUtil.addMonths(Integer.parseInt(DateUtil.formatDate(HBUtil.getSysdate()).replaceAll("-", "").substring(0, 6)), 1));
/*  215 */       dto.setEae007(eae007);
/*      */ 
/*      */       
/*  218 */       CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  219 */       companyInfoDTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*      */       
/*  221 */       InjuryRegEventBS injuryRegEventBS = new InjuryRegEventBS();
/*  222 */       companyInfoDTO = injuryRegEventBS.findCompanyCode(companyInfoDTO);
/*      */       
/*  224 */       dto.setAab001(companyInfoDTO.getAab001());
/*  225 */       dto.setAab004(companyInfoDTO.getAab004());
/*      */     
/*      */     }
/*  228 */     else if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*      */       
/*  230 */       List<Icn2> icn2List = sess.createQuery("from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'").setLong("aac001", aac001.longValue()).list();
/*  231 */       if (icn2List.isEmpty()) {
/*  232 */         if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*  233 */           throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗛€€浼戝緟閬囨牳瀹氾紒");
/*      */         }
/*      */       } else {
/*      */         
/*  237 */         BenefitConfirmDTO dto3 = new BenefitConfirmDTO();
/*  238 */         dto3 = (new NewBenefitConfirmBS()).checkReCalc(aac001);
/*  239 */         CopyIgnoreProperty.copy(dto3, dto);
/*  240 */         dto.setAae201(Paymentyear);
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  246 */     BenefitConfirmDTO dto2 = new BenefitConfirmDTO();
/*  247 */     dto2 = (new NewBenefitConfirmBS()).findStreet(aac001);
/*  248 */     dto.setEab009(dto2.getEab009());
/*  249 */     dto.setAab301(dto2.getAab301());
/*  250 */     dto.setEab030(dto2.getEab030());
/*  251 */     dto.setAac009(dto2.getAac009());
/*  252 */     dto.setAac013(dto2.getAac013());
/*  253 */     dto.setAaz159(personelDto.getAaz159());
/*  254 */     dto.setAaz159s(personelDto1.getAaz159());
/*  255 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitConfirmDTO calCommon(Long aac001, Long aaz159, Long aaz159s, String aic162, Long aae201, Long eae007, String param1) throws AppException {
/*  266 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*      */     
/*  268 */     if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*      */       
/*  270 */       Long now_time = (new SysCal()).getPyym();
/*  271 */       OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */       
/*  274 */       Long bbb = null;
/*  275 */       Ac01 ac01_1 = bs1.foundsfz(aac001);
/*  276 */       String aac013 = bs1.findaac013(aac001);
/*  277 */       bbb = ac01_1.getAac007();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  284 */       SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/*  285 */           aaz159, aaz159s);
/*      */       
/*  287 */       dto.setAic165(dto1.getAic165());
/*  288 */       dto.setEnc003(dto1.getEnc003());
/*  289 */       dto.setEnc005(dto1.getEnc005());
/*  290 */       dto.setAic167(dto1.getAic167());
/*      */ 
/*      */       
/*  293 */       double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/*  294 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/*  297 */       Double year_pay = Double.valueOf(0.0D);
/*      */       
/*  299 */       Double aae201_year = Double.valueOf(Long.valueOf(aae201.longValue() / 12L).longValue());
/*      */       
/*  301 */       if (aae201_year.doubleValue() < 6.0D) {
/*  302 */         year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */       }
/*  304 */       else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */         
/*  306 */         year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/*  308 */       else if (aae201_year.doubleValue() >= 11.0D) {
/*  309 */         year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */       
/*  312 */       Double eic009 = Double.valueOf(0.0D);
/*      */       
/*  314 */       if (bbb != null) {
/*  315 */         if (bbb.longValue() == 1L) {
/*  316 */           eic009 = Double.valueOf(Math.ceil(Arith.add(aae201_year.doubleValue() * 3.0D, 
/*  317 */                   Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))) * 10.0D) / 10.0D);
/*      */         } else {
/*  319 */           eic009 = Double.valueOf(Math.ceil(Arith.add(aae201_year.doubleValue() * 3.0D, 
/*  320 */                   Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))) * 10.0D) / 10.0D);
/*      */         } 
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  327 */       DecimalFormat df5 = new DecimalFormat("0.0");
/*  328 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/*      */       
/*  330 */       List<ListDTO> list = new ArrayList<ListDTO>();
/*      */       
/*  332 */       ListDTO listdto = new ListDTO();
/*      */       
/*  334 */       listdto.setAaa036("120001");
/*  335 */       listdto.setAae019(Double.valueOf(common_pay));
/*      */       
/*  337 */       if (ac01_1.getAac006().longValue() >= 19500101L) {
/*  338 */         listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  339 */         listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */       }
/*  341 */       else if (ac01_1.getAac006().longValue() < 19500101L) {
/*  342 */         listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/*  343 */         listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), common_pay)));
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  351 */       list.add(listdto);
/*      */       
/*  353 */       ListDTO listdto1 = new ListDTO();
/*  354 */       listdto1.setAaa036("120002");
/*  355 */       listdto1.setAae019(Double.valueOf(Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)));
/*  356 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  357 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2))));
/*      */       
/*  359 */       list.add(listdto1);
/*      */       
/*  361 */       ListDTO listdto2 = new ListDTO();
/*  362 */       listdto2.setAaa036("120003");
/*  363 */       listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/*  364 */       listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  365 */       listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */       
/*  367 */       list.add(listdto2);
/*      */       
/*  369 */       ListDTO listdto3 = new ListDTO();
/*  370 */       listdto3.setAaa036("120004");
/*  371 */       listdto3.setAae019(year_pay);
/*  372 */       if (ac01_1.getAac006().longValue() >= 19500101L) {
/*  373 */         listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  374 */         listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue())));
/*      */       }
/*  376 */       else if (ac01_1.getAac006().longValue() < 19500101L) {
/*  377 */         listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/*  378 */         listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), year_pay.doubleValue())));
/*      */       } 
/*  380 */       list.add(listdto3);
/*      */       
/*  382 */       ListDTO listdto4 = new ListDTO();
/*  383 */       listdto4.setAaa036("121004");
/*  384 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  385 */       if (bbb != null) {
/*  386 */         if (bbb.longValue() == 1L) {
/*  387 */           listdto4.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))))));
/*      */           
/*  389 */           listdto4.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))))));
/*      */         } else {
/*      */           
/*  392 */           listdto4.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))))));
/*      */           
/*  394 */           listdto4.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))))));
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/*  399 */       list.add(listdto4);
/*      */ 
/*      */ 
/*      */       
/*  403 */       ListDTO listdto8 = new ListDTO();
/*  404 */       listdto8.setAaa036("121922");
/*  405 */       listdto8.setAae019(Double.valueOf(10.0D));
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
/*  417 */       if (eae007.intValue() >= 201101) {
/*  418 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  419 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*  420 */       } else if (eae007.intValue() < 201101) {
/*  421 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  422 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */       } 
/*      */       
/*  425 */       list.add(listdto8);
/*      */ 
/*      */       
/*  428 */       ListDTO listdto9 = new ListDTO();
/*  429 */       listdto9.setAaa036("121923");
/*  430 */       listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  438 */       if (eae007.intValue() >= 201101) {
/*  439 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  440 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*  441 */       } else if (eae007.intValue() < 201101) {
/*  442 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  443 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       } 
/*      */ 
/*      */       
/*  447 */       list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  452 */       if (bbb != null && 
/*  453 */         bbb.longValue() == 1L) {
/*  454 */         ListDTO listdto19 = new ListDTO();
/*  455 */         listdto19.setAaa036("121924");
/*  456 */         listdto19.setAae019(Double.valueOf(30.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  465 */         if (eae007.intValue() >= 201101) {
/*  466 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  467 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*  468 */         } else if (eae007.intValue() < 201101) {
/*  469 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  470 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */         } 
/*      */         
/*  473 */         list.add(listdto19);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  478 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/*  479 */         ListDTO listdto19 = new ListDTO();
/*  480 */         listdto19.setAaa036("122805");
/*  481 */         listdto19.setAae019(Double.valueOf(25.0D));
/*  482 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/*  483 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/*  484 */         list.add(listdto19);
/*      */       } else {
/*  486 */         ListDTO listdto19 = new ListDTO();
/*  487 */         listdto19.setAaa036("122805");
/*  488 */         listdto19.setAae019(Double.valueOf(25.0D));
/*  489 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  490 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/*  491 */         list.add(listdto19);
/*      */       } 
/*      */       
/*  494 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201501L) {
/*  495 */         ListDTO listdto20 = new ListDTO();
/*  496 */         listdto20.setAaa036("121933");
/*  497 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  498 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  499 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), 20.0D)));
/*  500 */         list.add(listdto20);
/*      */       } else {
/*  502 */         ListDTO listdto20 = new ListDTO();
/*  503 */         listdto20.setAaa036("121933");
/*  504 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  505 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  506 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  507 */         list.add(listdto20);
/*      */       } 
/*      */       
/*  510 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201701L) {
/*  511 */         ListDTO listdto20 = new ListDTO();
/*  512 */         listdto20.setAaa036("121935");
/*  513 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  514 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/*  515 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), 20.0D)));
/*  516 */         list.add(listdto20);
/*      */       } else {
/*  518 */         ListDTO listdto20 = new ListDTO();
/*  519 */         listdto20.setAaa036("121935");
/*  520 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  521 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  522 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  523 */         list.add(listdto20);
/*      */       } 
/*      */ 
/*      */       
/*  527 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201801L) {
/*  528 */         ListDTO listdto20 = new ListDTO();
/*  529 */         if (aac013.equals("2")) {
/*  530 */           listdto20.setAaa036("121937");
/*      */         } else {
/*  532 */           listdto20.setAaa036("121938");
/*      */         } 
/*      */         
/*  535 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  536 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/*  537 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), 20.0D)));
/*  538 */         list.add(listdto20);
/*      */       } else {
/*  540 */         ListDTO listdto20 = new ListDTO();
/*  541 */         if (aac013.equals("2")) {
/*  542 */           listdto20.setAaa036("121937");
/*      */         } else {
/*  544 */           listdto20.setAaa036("121938");
/*      */         } 
/*  546 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  547 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  548 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  549 */         list.add(listdto20);
/*      */       } 
/*      */       
/*  552 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201901L) {
/*  553 */         ListDTO listdto20 = new ListDTO();
/*  554 */         if (aac013.equals("2")) {
/*  555 */           listdto20.setAaa036("121939");
/*      */         } else {
/*  557 */           listdto20.setAaa036("121940");
/*      */         } 
/*      */         
/*  560 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  561 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/*  562 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), 20.0D)));
/*  563 */         list.add(listdto20);
/*      */       } else {
/*  565 */         ListDTO listdto20 = new ListDTO();
/*  566 */         if (aac013.equals("2")) {
/*  567 */           listdto20.setAaa036("121939");
/*      */         } else {
/*  569 */           listdto20.setAaa036("121940");
/*      */         } 
/*  571 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  572 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  573 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  574 */         list.add(listdto20);
/*      */       } 
/*      */       
/*  577 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 202001L) {
/*  578 */         ListDTO listdto20 = new ListDTO();
/*  579 */         if (aac013.equals("2")) {
/*  580 */           listdto20.setAaa036("121941");
/*      */         } else {
/*  582 */           listdto20.setAaa036("121942");
/*      */         } 
/*      */         
/*  585 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  586 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(202001, now_time.intValue())));
/*  587 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(202001, now_time.intValue()), 20.0D)));
/*  588 */         list.add(listdto20);
/*      */       } else {
/*  590 */         ListDTO listdto20 = new ListDTO();
/*  591 */         if (aac013.equals("2")) {
/*  592 */           listdto20.setAaa036("121941");
/*      */         } else {
/*  594 */           listdto20.setAaa036("121942");
/*      */         } 
/*  596 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  597 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  598 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  599 */         list.add(listdto20);
/*      */       } 
/*      */ 
/*      */       
/*  603 */       eic009 = Double.valueOf(0.0D);
/*  604 */       for (int i = 0; i < list.size(); i++) {
/*      */         
/*  606 */         Query aa17Query = 
/*  607 */           HBUtil.getHBSession()
/*  608 */           .createQuery(
/*  609 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/*  610 */         aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/*  611 */         String aaa037 = (String)aa17Query.uniqueResult();
/*  612 */         ((ListDTO)list.get(i)).setAaa037(aaa037);
/*  613 */         eic009 = Double.valueOf(eic009.doubleValue() + ((ListDTO)list.get(i)).getAae019().doubleValue());
/*      */       } 
/*  615 */       dto.setEic009(eic009);
/*  616 */       dto.setList(list);
/*      */       
/*  618 */       dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  619 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*      */ 
/*      */       
/*  622 */       NewBenefitConfirmBS bs2 = new NewBenefitConfirmBS();
/*  623 */       Double aa = Double.valueOf(0.0D);
/*      */       
/*  625 */       aa = bs2.findac82(aac001);
/*      */ 
/*      */       
/*  628 */       dto.setEac063(aa);
/*      */ 
/*      */ 
/*      */     
/*      */     }
/*  633 */     else if (param1.equals("RTTRMT_CALC_CORP")) {
/*      */       
/*  635 */       Long now_time = (new SysCal()).getPyym();
/*  636 */       OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */       
/*  639 */       Long bbb = null;
/*  640 */       Ac01 ac01_1 = bs1.foundsfz(aac001);
/*  641 */       String aac013 = bs1.findaac013(aac001);
/*  642 */       bbb = ac01_1.getAac007();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  650 */       SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/*  651 */           aaz159, aaz159s);
/*      */       
/*  653 */       dto.setAic165(dto1.getAic165());
/*  654 */       dto.setEnc003(dto1.getEnc003());
/*  655 */       dto.setEnc005(dto1.getEnc005());
/*  656 */       dto.setAic167(dto1.getAic167());
/*      */ 
/*      */       
/*  659 */       double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/*  660 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/*  663 */       Double year_pay = Double.valueOf(0.0D);
/*      */       
/*  665 */       Double aae201_year = Double.valueOf(Long.valueOf(aae201.longValue() / 12L).longValue());
/*      */       
/*  667 */       if (aae201_year.doubleValue() < 6.0D) {
/*  668 */         year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */       }
/*  670 */       else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */         
/*  672 */         year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/*  674 */       else if (aae201_year.doubleValue() >= 11.0D) {
/*  675 */         year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */       
/*  678 */       Double eic009 = Double.valueOf(0.0D);
/*      */       
/*  680 */       if (bbb != null) {
/*  681 */         if (bbb.longValue() == 1L) {
/*  682 */           eic009 = Double.valueOf(Math.ceil(Arith.add(aae201_year.doubleValue() * 3.0D, 
/*  683 */                   Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))) * 10.0D) / 10.0D);
/*      */         } else {
/*  685 */           eic009 = Double.valueOf(Math.ceil(Arith.add(aae201_year.doubleValue() * 3.0D, 
/*  686 */                   Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))) * 10.0D) / 10.0D);
/*      */         } 
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  693 */       DecimalFormat df5 = new DecimalFormat("0.0");
/*  694 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/*      */       
/*  696 */       List<ListDTO> list = new ArrayList<ListDTO>();
/*      */       
/*  698 */       ListDTO listdto = new ListDTO();
/*      */       
/*  700 */       listdto.setAaa036("120001");
/*  701 */       listdto.setAae019(Double.valueOf(common_pay));
/*  702 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  703 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */       
/*  705 */       list.add(listdto);
/*      */       
/*  707 */       ListDTO listdto1 = new ListDTO();
/*  708 */       listdto1.setAaa036("120002");
/*  709 */       listdto1.setAae019(Double.valueOf(Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)));
/*  710 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  711 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2))));
/*      */       
/*  713 */       list.add(listdto1);
/*      */       
/*  715 */       ListDTO listdto2 = new ListDTO();
/*  716 */       listdto2.setAaa036("120003");
/*  717 */       listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/*  718 */       listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  719 */       listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */       
/*  721 */       list.add(listdto2);
/*      */       
/*  723 */       ListDTO listdto3 = new ListDTO();
/*  724 */       listdto3.setAaa036("120004");
/*  725 */       listdto3.setAae019(year_pay);
/*  726 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  727 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue())));
/*      */       
/*  729 */       list.add(listdto3);
/*      */       
/*  731 */       ListDTO listdto4 = new ListDTO();
/*  732 */       listdto4.setAaa036("121004");
/*  733 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  734 */       if (bbb != null) {
/*  735 */         if (bbb.longValue() == 1L) {
/*  736 */           listdto4.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))))));
/*      */           
/*  738 */           listdto4.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))))));
/*      */         } else {
/*      */           
/*  741 */           listdto4.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))))));
/*      */           
/*  743 */           listdto4.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))))));
/*      */         } 
/*      */       }
/*      */       
/*  747 */       list.add(listdto4);
/*      */ 
/*      */ 
/*      */       
/*  751 */       ListDTO listdto8 = new ListDTO();
/*  752 */       listdto8.setAaa036("121922");
/*  753 */       listdto8.setAae019(Double.valueOf(10.0D));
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
/*  767 */       if (eae007.intValue() >= 201101) {
/*  768 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  769 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*  770 */       } else if (eae007.intValue() < 201101) {
/*  771 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  772 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  780 */       list.add(listdto8);
/*      */ 
/*      */       
/*  783 */       ListDTO listdto9 = new ListDTO();
/*  784 */       listdto9.setAaa036("121923");
/*  785 */       listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  793 */       if (eae007.intValue() >= 201101) {
/*  794 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  795 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*  796 */       } else if (eae007.intValue() < 201101) {
/*  797 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  798 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       } 
/*      */ 
/*      */       
/*  802 */       list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  807 */       if (bbb != null) {
/*  808 */         if (bbb.longValue() == 1L) {
/*  809 */           ListDTO listdto19 = new ListDTO();
/*  810 */           listdto19.setAaa036("121924");
/*  811 */           listdto19.setAae019(Double.valueOf(30.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  820 */           if (eae007.intValue() >= 201101) {
/*  821 */             listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  822 */             listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*  823 */           } else if (eae007.intValue() < 201101) {
/*  824 */             listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  825 */             listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */           } 
/*      */           
/*  828 */           list.add(listdto19);
/*      */         } 
/*  830 */         if (bbb.longValue() == 2L) {
/*  831 */           ListDTO listdto19 = new ListDTO();
/*  832 */           listdto19.setAaa036("121924");
/*  833 */           listdto19.setAae019(Double.valueOf(30.0D));
/*      */           
/*  835 */           if (eae007.intValue() >= 201206) {
/*  836 */             listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  837 */             listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*  838 */           } else if (eae007.intValue() < 201206) {
/*  839 */             listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/*  840 */             listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), 30.0D)));
/*      */           } 
/*  842 */           eic009 = Double.valueOf(Arith.add(eic009.doubleValue(), 30.0D));
/*  843 */           dto.setEic009(eic009);
/*  844 */           list.add(listdto19);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  850 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/*  851 */         ListDTO listdto19 = new ListDTO();
/*  852 */         listdto19.setAaa036("122805");
/*  853 */         listdto19.setAae019(Double.valueOf(25.0D));
/*  854 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/*  855 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/*  856 */         list.add(listdto19);
/*      */       } else {
/*  858 */         ListDTO listdto19 = new ListDTO();
/*  859 */         listdto19.setAaa036("122805");
/*  860 */         listdto19.setAae019(Double.valueOf(25.0D));
/*  861 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  862 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/*  863 */         list.add(listdto19);
/*      */       } 
/*      */       
/*  866 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201501L) {
/*  867 */         ListDTO listdto20 = new ListDTO();
/*  868 */         listdto20.setAaa036("121933");
/*  869 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  870 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  871 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), 20.0D)));
/*  872 */         list.add(listdto20);
/*      */       } else {
/*  874 */         ListDTO listdto20 = new ListDTO();
/*  875 */         listdto20.setAaa036("121933");
/*  876 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  877 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  878 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  879 */         list.add(listdto20);
/*      */       } 
/*      */       
/*  882 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201701L) {
/*  883 */         ListDTO listdto20 = new ListDTO();
/*  884 */         listdto20.setAaa036("121935");
/*  885 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  886 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/*  887 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), 20.0D)));
/*  888 */         list.add(listdto20);
/*      */       } else {
/*  890 */         ListDTO listdto20 = new ListDTO();
/*  891 */         listdto20.setAaa036("121935");
/*  892 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  893 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  894 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  895 */         list.add(listdto20);
/*      */       } 
/*      */ 
/*      */       
/*  899 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201801L) {
/*  900 */         ListDTO listdto20 = new ListDTO();
/*  901 */         if (aac013.equals("2")) {
/*  902 */           listdto20.setAaa036("121937");
/*      */         } else {
/*  904 */           listdto20.setAaa036("121938");
/*      */         } 
/*      */         
/*  907 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  908 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/*  909 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), 20.0D)));
/*  910 */         list.add(listdto20);
/*      */       } else {
/*  912 */         ListDTO listdto20 = new ListDTO();
/*  913 */         if (aac013.equals("2")) {
/*  914 */           listdto20.setAaa036("121937");
/*      */         } else {
/*  916 */           listdto20.setAaa036("121938");
/*      */         } 
/*  918 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  919 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  920 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  921 */         list.add(listdto20);
/*      */       } 
/*  923 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201901L) {
/*  924 */         ListDTO listdto20 = new ListDTO();
/*  925 */         if (aac013.equals("2")) {
/*  926 */           listdto20.setAaa036("121939");
/*      */         } else {
/*  928 */           listdto20.setAaa036("121940");
/*      */         } 
/*      */         
/*  931 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  932 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/*  933 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), 20.0D)));
/*  934 */         list.add(listdto20);
/*      */       } else {
/*  936 */         ListDTO listdto20 = new ListDTO();
/*  937 */         if (aac013.equals("2")) {
/*  938 */           listdto20.setAaa036("121939");
/*      */         } else {
/*  940 */           listdto20.setAaa036("121940");
/*      */         } 
/*  942 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  943 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  944 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  945 */         list.add(listdto20);
/*      */       } 
/*      */ 
/*      */       
/*  949 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 202001L) {
/*  950 */         ListDTO listdto20 = new ListDTO();
/*  951 */         if (aac013.equals("2")) {
/*  952 */           listdto20.setAaa036("121941");
/*      */         } else {
/*  954 */           listdto20.setAaa036("121942");
/*      */         } 
/*      */         
/*  957 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  958 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(202001, now_time.intValue())));
/*  959 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(202001, now_time.intValue()), 20.0D)));
/*  960 */         list.add(listdto20);
/*      */       } else {
/*  962 */         ListDTO listdto20 = new ListDTO();
/*  963 */         if (aac013.equals("2")) {
/*  964 */           listdto20.setAaa036("121941");
/*      */         } else {
/*  966 */           listdto20.setAaa036("121942");
/*      */         } 
/*  968 */         listdto20.setAae019(Double.valueOf(20.0D));
/*  969 */         listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  970 */         listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  971 */         list.add(listdto20);
/*      */       } 
/*  973 */       eic009 = Double.valueOf(0.0D);
/*  974 */       for (int i = 0; i < list.size(); i++) {
/*      */         
/*  976 */         Query aa17Query = 
/*  977 */           HBUtil.getHBSession()
/*  978 */           .createQuery(
/*  979 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/*  980 */         aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/*  981 */         String aaa037 = (String)aa17Query.uniqueResult();
/*  982 */         ((ListDTO)list.get(i)).setAaa037(aaa037);
/*  983 */         eic009 = Double.valueOf(eic009.doubleValue() + ((ListDTO)list.get(i)).getAae019().doubleValue());
/*      */       } 
/*  985 */       dto.setEic009(eic009);
/*  986 */       dto.setList(list);
/*      */       
/*  988 */       dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  989 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  999 */     if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/* 1000 */       HBSession hBSession = HBUtil.getHBSession();
/* 1001 */       List<ListDTO> listnew = new ArrayList<ListDTO>();
/*      */ 
/*      */ 
/*      */       
/* 1005 */       Double aae019old = Double.valueOf(0.0D);
/* 1006 */       String hql3 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12') ";
/*      */       
/* 1008 */       Query query3 = hBSession.createQuery(hql3);
/* 1009 */       query3.setLong("aac001", aac001.longValue());
/* 1010 */       List<Ac61> list_ac61 = query3.list();
/*      */       
/* 1012 */       List<BenefitPayQueryDTO> grid2 = new ArrayList<BenefitPayQueryDTO>();
/* 1013 */       BenefitItemDTO benefitItemDTO = null;
/* 1014 */       Double aa = Double.valueOf(0.0D);
/* 1015 */       Double eic009 = Double.valueOf(0.0D);
/* 1016 */       for (ListDTO dto12 : dto.getList()) {
/* 1017 */         int i = 0;
/* 1018 */         for (Ac61 ac61 : list_ac61) {
/* 1019 */           if (dto12.getAaa036().equals(ac61.getAaa036()) && dto12.getAae019().equals(ac61.getAae019())) {
/* 1020 */             i = 1;
/*      */             break;
/*      */           } 
/* 1023 */           if (dto12.getAaa036().equals("121935") && 
/* 1024 */             ac61.getAaa036().equals("121936") && dto12.getAae019().equals(ac61.getAae019())) {
/* 1025 */             i = 1;
/*      */             
/*      */             break;
/*      */           } 
/* 1029 */           if (dto12.getAaa036().equals("121936") && 
/* 1030 */             ac61.getAaa036().equals("121935") && dto12.getAae019().equals(ac61.getAae019())) {
/* 1031 */             i = 1;
/*      */             
/*      */             break;
/*      */           } 
/* 1035 */           if (dto12.getAaa036().equals("121937") && 
/* 1036 */             ac61.getAaa036().equals("121938") && dto12.getAae019().equals(ac61.getAae019())) {
/* 1037 */             i = 1;
/*      */             
/*      */             break;
/*      */           } 
/* 1041 */           if (dto12.getAaa036().equals("121938") && 
/* 1042 */             ac61.getAaa036().equals("121937") && dto12.getAae019().equals(ac61.getAae019())) {
/* 1043 */             i = 1;
/*      */             
/*      */             break;
/*      */           } 
/*      */         } 
/* 1048 */         if (i == 0) {
/* 1049 */           String zf_xm = hBSession.createSQLQuery("SELECT nvl(SUM(B.AAE019),0) FROM AC82 A,AC83 B WHERE A.EAZ047=B.EAZ047 AND B.AAA036='" + dto12.getAaa036() + "' AND aac001=" + aac001).list().get(0).toString();
/* 1050 */           Double eac063new = Double.valueOf(dto12.getEac063().doubleValue() - Double.parseDouble(zf_xm));
/* 1051 */           dto12.setEac063(eac063new);
/* 1052 */           listnew.add(dto12);
/* 1053 */           aa = Double.valueOf(aa.doubleValue() + eac063new.doubleValue());
/* 1054 */           eic009 = Double.valueOf(eic009.doubleValue() + dto12.getAae019().doubleValue());
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1060 */       dto.setList(listnew);
/* 1061 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 1062 */       aa = Double.valueOf(df5.format(aa));
/* 1063 */       dto.setEac063(aa);
/* 1064 */       dto.setEic009(eic009);
/*      */     } 
/*      */ 
/*      */     
/* 1068 */     HBSession sess = HBUtil.getHBSession();
/* 1069 */     SQLQuery sQLQuery1 = sess.createSQLQuery("select * from ac20 a where a.aac001=:aac001 and aaz159 =:aaz159 and aaz289 in (select eaa023 from aa02 where eaa022 in( '1782') )");
/* 1070 */     sQLQuery1.setLong("aac001", aac001.longValue());
/* 1071 */     sQLQuery1.setLong("aaz159", aaz159.longValue());
/* 1072 */     List<Ac20> ac20Lst = sQLQuery1.list();
/* 1073 */     if (!ac20Lst.isEmpty()) {
/* 1074 */       Query query_aa02 = sess.createQuery("from Aa02 a where eaa022 = '1799' ");
/* 1075 */       List<Aa02> aa02Lst = query_aa02.list();
/* 1076 */       Aa02 aa02 = new Aa02();
/* 1077 */       if (aa02Lst.size() > 0) {
/* 1078 */         aa02 = aa02Lst.get(0);
/* 1079 */         if (dto.getEic009().doubleValue() < aa02.getEaa023().doubleValue()) {
/* 1080 */           Query aa17Query = 
/* 1081 */             HBUtil.getHBSession()
/* 1082 */             .createQuery(
/* 1083 */               "select t.aaa037 from Aa17 t where aae140='12' and aaa036='129997' ");
/* 1084 */           String aaa037 = (String)aa17Query.uniqueResult();
/* 1085 */           Long now_time = (new SysCal()).getPyym();
/* 1086 */           ListDTO listdto20 = new ListDTO();
/* 1087 */           listdto20.setAaa036("129997");
/* 1088 */           listdto20.setAae019(Double.valueOf(Arith.round(aa02.getEaa023().doubleValue() - dto.getEic009().doubleValue(), 2)));
/* 1089 */           listdto20.setAaa037(aaa037);
/* 1090 */           listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1091 */           listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), aa02.getEaa023().doubleValue() - dto.getEic009().doubleValue())));
/* 1092 */           dto.getList().add(listdto20);
/* 1093 */           dto.setEic009(aa02.getEaa023());
/*      */         } 
/*      */       } else {
/* 1096 */         throw new AppException("鏌ヨ涓嶅埌瀵瑰簲鐨勫煄涔＄敓娲昏ˉ璐村弬鏁帮紒");
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1101 */     SQLQuery sQLQuery2 = sess.createSQLQuery("select * from ac20 a where a.aac001=:aac001 and aaz159 =:aaz159 and aaz289 in (select eaa023 from aa02 where eaa022 in( '1783') )");
/* 1102 */     sQLQuery2.setLong("aac001", aac001.longValue());
/* 1103 */     sQLQuery2.setLong("aaz159", aaz159.longValue());
/* 1104 */     List<Ac20> ac20Lst_xn = sQLQuery2.list();
/* 1105 */     if (!ac20Lst_xn.isEmpty()) {
/* 1106 */       Double sje = Double.valueOf(0.0D);
/* 1107 */       SQLQuery sQLQuery = sess.createSQLQuery("select eaa023 from Aa02 a where eaa022 in (case when (select count(1)  from ac43 where aac001 =:aac001 and aae140 ='12' and aaa121 ='A20992' and aae017 ='0') >0 then (select  (decode(b.bac150,'E','1799','C','1795','F','1796','G','1797','H','1798')) from ac01 a, bc15 b where  a.aae135 = b.aac147 and a.aac001 = :aac001) else (select (decode(b.bac150,'E','1794','C','1793','F', '1792','G','1791','H','1790')) from ac01 a, bc15 b where a.aae135 = b.aac147  and a.aac001 = :aac001) end) ");
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1112 */       sQLQuery.setLong("aac001", aac001.longValue());
/* 1113 */       if (sQLQuery.list().get(0) != null && !sQLQuery.list().get(0).equals("")) {
/* 1114 */         Double eac003 = Double.valueOf(sQLQuery.list().get(0).toString());
/* 1115 */         dto.getList().clear();
/* 1116 */         Long now_time = (new SysCal()).getPyym();
/* 1117 */         Query aa17Query1 = 
/* 1118 */           HBUtil.getHBSession()
/* 1119 */           .createQuery(
/* 1120 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036='129991' ");
/* 1121 */         ListDTO listdto21 = new ListDTO();
/* 1122 */         listdto21.setAaa036("129991");
/* 1123 */         listdto21.setAae019(Double.valueOf(225.0D));
/* 1124 */         listdto21.setAaa037((String)aa17Query1.uniqueResult());
/* 1125 */         listdto21.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1126 */         listdto21.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 225.0D)));
/* 1127 */         dto.getList().add(listdto21);
/* 1128 */         sje = Double.valueOf(sje.doubleValue() + 225.0D);
/* 1129 */         Query aa17Query2 = 
/* 1130 */           HBUtil.getHBSession()
/* 1131 */           .createQuery(
/* 1132 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036='129994' ");
/* 1133 */         ListDTO listdto22 = new ListDTO();
/* 1134 */         listdto22.setAaa036("129994");
/* 1135 */         listdto22.setAae019(Double.valueOf(75.0D));
/* 1136 */         listdto22.setAaa037((String)aa17Query2.uniqueResult());
/* 1137 */         listdto22.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1138 */         listdto22.setEac063(Double.valueOf(Arith.round(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 75.0D), 2)));
/* 1139 */         dto.getList().add(listdto22);
/* 1140 */         sje = Double.valueOf(sje.doubleValue() + 75.0D);
/*      */         
/* 1142 */         Double jfys = Double.valueOf(139.0D);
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
/* 1155 */         Double grje = Double.valueOf(0.0D);
/* 1156 */         Double dwje = Double.valueOf(0.0D);
/* 1157 */         SQLQuery sQLQuery3 = sess.createSQLQuery("select sum(eac028 + eac030),sum(eac027 + eac029) from Ic02 i   where i.aaz159=:aaz159 and i.aae001=(select max (a.aae001)  from Ic02 a where a.aaz159=:aaz159 and a.aac001 =:aac001 )");
/*      */ 
/*      */         
/* 1160 */         sQLQuery3.setLong("aac001", aac001.longValue());
/* 1161 */         sQLQuery3.setLong("aaz159", aaz159.longValue());
/* 1162 */         if (sQLQuery3.list().get(0) != null && !sQLQuery3.list().get(0).equals("")) {
/* 1163 */           Object[] obj = sQLQuery3.list().get(0);
/* 1164 */           grje = Double.valueOf(obj[0].toString());
/* 1165 */           dwje = Double.valueOf(obj[1].toString());
/* 1166 */           dto.setAic165(grje);
/* 1167 */           dto.setEnc003(dwje);
/*      */         } 
/*      */         
/* 1170 */         Query aa17Query3 = 
/* 1171 */           HBUtil.getHBSession()
/* 1172 */           .createQuery(
/* 1173 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036='129992' ");
/* 1174 */         ListDTO listdto23 = new ListDTO();
/* 1175 */         Double aae019_992 = Double.valueOf(Arith.div(grje.doubleValue(), jfys.doubleValue(), 2));
/* 1176 */         listdto23.setAaa036("129992");
/* 1177 */         if (aae019_992.doubleValue() > eac003.doubleValue() - 300.0D) {
/* 1178 */           aae019_992 = Double.valueOf(eac003.doubleValue() - 300.0D);
/*      */         }
/* 1180 */         listdto23.setAae019(Double.valueOf(Arith.round(aae019_992.doubleValue(), 2)));
/* 1181 */         listdto23.setAaa037((String)aa17Query3.uniqueResult());
/* 1182 */         listdto23.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1183 */         listdto23.setEac063(Double.valueOf(Arith.round(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), aae019_992.doubleValue()), 2)));
/* 1184 */         dto.getList().add(listdto23);
/* 1185 */         sje = Double.valueOf(sje.doubleValue() + aae019_992.doubleValue());
/*      */         
/* 1187 */         if (sje.doubleValue() < eac003.doubleValue()) {
/*      */           
/* 1189 */           Query aa17Query4 = 
/* 1190 */             HBUtil.getHBSession()
/* 1191 */             .createQuery(
/* 1192 */               "select t.aaa037 from Aa17 t where aae140='12' and aaa036='129993' ");
/* 1193 */           ListDTO listdto24 = new ListDTO();
/* 1194 */           Double aae019_993 = Double.valueOf(Arith.div(dwje.doubleValue(), jfys.doubleValue(), 2));
/* 1195 */           listdto24.setAaa036("129993");
/* 1196 */           if (aae019_993.doubleValue() + sje.doubleValue() > eac003.doubleValue()) {
/* 1197 */             aae019_993 = Double.valueOf(eac003.doubleValue() - sje.doubleValue());
/*      */           }
/* 1199 */           listdto24.setAae019(Double.valueOf(Arith.round(aae019_993.doubleValue(), 2)));
/* 1200 */           listdto24.setAaa037((String)aa17Query4.uniqueResult());
/* 1201 */           listdto24.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1202 */           listdto24.setEac063(Double.valueOf(Arith.round(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), aae019_993.doubleValue()), 2)));
/* 1203 */           dto.getList().add(listdto24);
/* 1204 */           sje = Double.valueOf(sje.doubleValue() + aae019_993.doubleValue());
/*      */           
/* 1206 */           if (sje.doubleValue() < eac003.doubleValue()) {
/* 1207 */             Query aa17Query5 = 
/* 1208 */               HBUtil.getHBSession()
/* 1209 */               .createQuery(
/* 1210 */                 "select t.aaa037 from Aa17 t where aae140='12' and aaa036='129995' ");
/* 1211 */             ListDTO listdto25 = new ListDTO();
/* 1212 */             listdto25.setAaa036("129995");
/* 1213 */             listdto25.setAae019(Double.valueOf(Arith.round(eac003.doubleValue() - sje.doubleValue(), 2)));
/* 1214 */             listdto25.setAaa037((String)aa17Query5.uniqueResult());
/* 1215 */             listdto25.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1216 */             listdto25.setEac063(Double.valueOf(Arith.round(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eac003.doubleValue() - sje.doubleValue()), 2)));
/* 1217 */             dto.getList().add(listdto25);
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1224 */         dto.setEic009(eac003);
/*      */       } else {
/*      */         
/* 1227 */         throw new AppException("鏌ヨ涓嶅埌瀵瑰簲鐨勫煄涔＄敓娲昏ˉ璐村弬鏁帮紒");
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1234 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitConfirmDTO calSoldier(Long aac001, Long aaz159, Long aaz159s, String aic162, Long aae201, Long aac022, Long eae007, String param1) throws AppException {
/* 1245 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/* 1246 */     Long now_time = (new SysCal()).getPyym();
/*      */     
/* 1248 */     if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*      */       
/* 1250 */       OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */ 
/*      */       
/* 1254 */       OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/* 1255 */       bs.OldAccountCalculate(aaz159, 
/* 1256 */           Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)), "4");
/* 1257 */       bs.OldAccountCalculate(aaz159s, 
/* 1258 */           Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)), "4");
/*      */       
/* 1260 */       SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/* 1261 */           aaz159, aaz159s);
/* 1262 */       dto.setAic165(dto1.getAic165());
/* 1263 */       dto.setEnc003(dto1.getEnc003());
/*      */       
/* 1265 */       dto.setEnc005(dto1.getEnc005());
/*      */       
/* 1267 */       dto.setAic167(dto1.getAic167());
/*      */ 
/*      */       
/* 1270 */       SuburbiaAccountDTO dto2 = 
/* 1271 */         BenefitPublicBS.getArmyIncumbencySuburbiaAccount(aaz159, aac022);
/*      */       
/* 1273 */       Long aac006 = null;
/* 1274 */       aac006 = bs1.findaac006(aac001);
/* 1275 */       if (aac006.longValue() < 19510101L) {
/* 1276 */         dto.setEnc002(Double.valueOf(Arith.mul(1145.0D, (aac022.longValue() / 12L))));
/* 1277 */         dto.setEnc004(Double.valueOf(Arith.mul(260.7D, (aac022.longValue() / 12L))));
/* 1278 */       } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 1279 */         dto.setEnc002(Double.valueOf(Arith.mul(1235.0D, (aac022.longValue() / 12L))));
/* 1280 */         dto.setEnc004(Double.valueOf(Arith.mul(285.25D, (aac022.longValue() / 12L))));
/* 1281 */       } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 1282 */         dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, (aac022.longValue() / 12L))));
/* 1283 */         dto.setEnc004(Double.valueOf(Arith.mul(317.0D, (aac022.longValue() / 12L))));
/* 1284 */       } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 1285 */         dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, (aac022.longValue() / 12L))));
/* 1286 */         dto.setEnc004(Double.valueOf(Arith.mul(358.75D, (aac022.longValue() / 12L))));
/* 1287 */       } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/* 1288 */         dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, (aac022.longValue() / 12L))));
/* 1289 */         dto.setEnc004(Double.valueOf(Arith.mul(401.25D, (aac022.longValue() / 12L))));
/*      */       }
/*      */       else {
/*      */         
/* 1293 */         dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, (aac022.longValue() / 12L))));
/* 1294 */         dto.setEnc004(Double.valueOf(Arith.mul(391.0D, (aac022.longValue() / 12L))));
/*      */       } 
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
/* 1309 */       dto.setEnc006(dto2.getEnc006());
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1314 */       NewBenefitConfirmBS bs2 = new NewBenefitConfirmBS();
/* 1315 */       Double cc = Double.valueOf(0.0D);
/*      */       
/* 1317 */       cc = bs2.findac61(aac001);
/* 1318 */       Long bbb = null;
/* 1319 */       Ac01 ac01_1 = bs1.foundsfz(aac001);
/* 1320 */       bbb = ac01_1.getAac007();
/*      */ 
/*      */       
/* 1323 */       double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/* 1324 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/* 1327 */       Double year_pay = Double.valueOf(0.0D);
/*      */       
/* 1329 */       Double aae201_year = Double.valueOf(
/* 1330 */           Long.valueOf((aae201.longValue() + aac022.longValue()) / 12L).longValue());
/*      */       
/* 1332 */       if (aae201_year.doubleValue() < 6.0D) {
/* 1333 */         year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */       }
/* 1335 */       else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */         
/* 1337 */         year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/* 1339 */       else if (aae201_year.doubleValue() >= 11.0D) {
/* 1340 */         year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1345 */       Double year_pay1 = Double.valueOf(0.0D);
/* 1346 */       Double aae201_year1 = Double.valueOf(
/* 1347 */           Long.valueOf(aae201.longValue() / 12L).longValue());
/* 1348 */       if (aae201_year1.doubleValue() < 6.0D) {
/* 1349 */         year_pay1 = Double.valueOf(aae201_year1.doubleValue() * 1.0D);
/*      */       }
/* 1351 */       else if (6.0D <= aae201_year1.doubleValue() && aae201_year1.doubleValue() < 11.0D) {
/*      */         
/* 1353 */         year_pay1 = Double.valueOf(5.0D + (aae201_year1.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/* 1355 */       else if (aae201_year1.doubleValue() >= 11.0D) {
/* 1356 */         year_pay1 = Double.valueOf(15.0D + (aae201_year1.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1361 */       double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (
/* 1362 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/* 1365 */       Double eic009 = Double.valueOf(Math.ceil(Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(common_pay, cc.doubleValue()), year_pay1.doubleValue()), common_pay1), Arith.div(dto.getEnc002().doubleValue(), 56.0D, 2)), year_pay.doubleValue() - year_pay1.doubleValue()), 0.0D), 0.0D) * 10.0D) / 10.0D);
/*      */       
/* 1367 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 1368 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/* 1369 */       List<ListDTO> list = new ArrayList<ListDTO>();
/*      */       
/* 1371 */       ListDTO listdto = new ListDTO();
/* 1372 */       listdto.setAaa036("120001");
/* 1373 */       listdto.setAae019(Double.valueOf(common_pay));
/* 1374 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/* 1375 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), common_pay)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1381 */       list.add(listdto);
/*      */       
/* 1383 */       ListDTO listdto1 = new ListDTO();
/* 1384 */       listdto1.setAaa036("120002");
/* 1385 */       listdto1.setAae019(cc);
/* 1386 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1387 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), cc.doubleValue())));
/* 1388 */       list.add(listdto1);
/*      */       
/* 1390 */       ListDTO listdto2 = new ListDTO();
/* 1391 */       listdto2.setAaa036("120003");
/* 1392 */       listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/* 1393 */       listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1394 */       listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */ 
/*      */ 
/*      */       
/* 1398 */       list.add(listdto2);
/*      */       
/* 1400 */       ListDTO listdto3 = new ListDTO();
/* 1401 */       listdto3.setAaa036("120004");
/* 1402 */       listdto3.setAae019(year_pay1);
/* 1403 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1404 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay1.doubleValue())));
/* 1405 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/* 1406 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), year_pay1.doubleValue())));
/*      */       
/* 1408 */       list.add(listdto3);
/*      */       
/* 1410 */       ListDTO listdto4 = new ListDTO();
/* 1411 */       listdto4.setAaa036("120005");
/* 1412 */       listdto4.setAae019(Double.valueOf(common_pay1));
/* 1413 */       listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/* 1414 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1415 */       list.add(listdto4);
/*      */       
/* 1417 */       ListDTO listdto6 = new ListDTO();
/* 1418 */       listdto6.setAaa036("121004");
/* 1419 */       listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(common_pay, cc.doubleValue()), year_pay1.doubleValue()), common_pay1), Arith.div(dto.getEnc002().doubleValue(), 56.0D, 2)), year_pay.doubleValue() - year_pay1.doubleValue()))));
/* 1420 */       listdto6.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1421 */       listdto6.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.sub(eic009.doubleValue(), Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(common_pay, cc.doubleValue()), year_pay1.doubleValue()), common_pay1), Arith.div(dto.getEnc002().doubleValue(), 56.0D, 2)), year_pay.doubleValue() - year_pay1.doubleValue())))));
/* 1422 */       list.add(listdto6);
/*      */       
/* 1424 */       ListDTO listdto7 = new ListDTO();
/* 1425 */       listdto7.setAaa036("121009");
/* 1426 */       OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/* 1427 */       Integer month = Integer.valueOf(139);
/* 1428 */       month = bs22.findperson_age(aac001, eae007);
/*      */ 
/*      */       
/* 1431 */       listdto7.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2)));
/* 1432 */       listdto7.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1433 */       listdto7.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2))));
/* 1434 */       list.add(listdto7);
/*      */       
/* 1436 */       ListDTO listdto8 = new ListDTO();
/* 1437 */       listdto8.setAaa036("121011");
/* 1438 */       listdto8.setAae019(Double.valueOf(year_pay.doubleValue() - year_pay1.doubleValue()));
/* 1439 */       listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1440 */       listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue() - year_pay1.doubleValue())));
/* 1441 */       list.add(listdto8);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1446 */       ListDTO listdto18 = new ListDTO();
/* 1447 */       listdto18.setAaa036("121922");
/* 1448 */       listdto18.setAae019(Double.valueOf(10.0D));
/*      */ 
/*      */ 
/*      */       
/* 1452 */       aac006 = bs1.findaac006(aac001);
/*      */       
/* 1454 */       if (eae007.intValue() >= 201101) {
/* 1455 */         listdto18.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1456 */         listdto18.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/* 1457 */       } else if (eae007.intValue() < 201101) {
/* 1458 */         listdto18.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1459 */         listdto18.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */       } 
/*      */       
/* 1462 */       list.add(listdto18);
/*      */ 
/*      */       
/* 1465 */       ListDTO listdto9 = new ListDTO();
/* 1466 */       listdto9.setAaa036("121923");
/* 1467 */       listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/* 1468 */       if (eae007.intValue() >= 201101) {
/* 1469 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1470 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/* 1471 */       } else if (eae007.intValue() < 201101) {
/* 1472 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1473 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       } 
/*      */ 
/*      */       
/* 1477 */       list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1482 */       if (bbb != null && 
/* 1483 */         bbb.longValue() == 1L) {
/* 1484 */         ListDTO listdto19 = new ListDTO();
/* 1485 */         listdto19.setAaa036("121924");
/* 1486 */         listdto19.setAae019(Double.valueOf(30.0D));
/*      */         
/* 1488 */         if (eae007.intValue() >= 201101) {
/* 1489 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1490 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 1491 */         } else if (eae007.intValue() < 201101) {
/* 1492 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1493 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */         } 
/*      */         
/* 1496 */         list.add(listdto19);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1501 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/* 1502 */         ListDTO listdto19 = new ListDTO();
/* 1503 */         listdto19.setAaa036("122805");
/* 1504 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1505 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1506 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/* 1507 */         list.add(listdto19);
/*      */       } else {
/* 1509 */         ListDTO listdto19 = new ListDTO();
/* 1510 */         listdto19.setAaa036("122805");
/* 1511 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1512 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1513 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 1514 */         list.add(listdto19);
/*      */       } 
/*      */       
/* 1517 */       for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */         
/* 1520 */         Query aa17Query = 
/* 1521 */           HBUtil.getHBSession()
/* 1522 */           .createQuery(
/* 1523 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 1524 */         aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 1525 */         String aaa037 = (String)aa17Query.uniqueResult();
/* 1526 */         ((ListDTO)list.get(i)).setAaa037(aaa037);
/*      */       } 
/*      */ 
/*      */       
/* 1530 */       dto.setList(list);
/*      */       
/* 1532 */       dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*      */ 
/*      */       
/* 1535 */       Double aa = Double.valueOf(0.0D);
/*      */       
/* 1537 */       aa = bs2.findac82(aac001);
/* 1538 */       dto.setEac063(aa);
/*      */     
/*      */     }
/* 1541 */     else if (param1.equals("RTTRMT_CALC_CORP")) {
/* 1542 */       OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */       
/* 1545 */       Long bbb = null;
/* 1546 */       Ac01 ac01_1 = bs1.foundsfz(aac001);
/* 1547 */       bbb = ac01_1.getAac007();
/* 1548 */       OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/* 1549 */       Integer month = Integer.valueOf(139);
/* 1550 */       month = bs22.findperson_age(aac001, eae007);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1557 */       SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/* 1558 */           aaz159, aaz159s);
/* 1559 */       dto.setAic165(dto1.getAic165());
/* 1560 */       dto.setEnc003(dto1.getEnc003());
/*      */       
/* 1562 */       dto.setEnc005(dto1.getEnc005());
/*      */       
/* 1564 */       dto.setAic167(dto1.getAic167());
/*      */ 
/*      */       
/* 1567 */       SuburbiaAccountDTO dto2 = 
/* 1568 */         BenefitPublicBS.getArmyIncumbencySuburbiaAccount(aaz159, aac022);
/*      */       
/* 1570 */       Long aac006 = null;
/* 1571 */       aac006 = bs1.findaac006(aac001);
/* 1572 */       if (aac006.longValue() < 19510101L) {
/* 1573 */         dto.setEnc002(Double.valueOf(Arith.round(1405.7D * (aac022.longValue() / 12L), 3)));
/* 1574 */       } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 1575 */         dto.setEnc002(Double.valueOf(Arith.round(1518.1D * (aac022.longValue() / 12L), 3)));
/*      */       }
/* 1577 */       else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 1578 */         dto.setEnc002(Double.valueOf(Arith.round((1672L * aac022.longValue() / 12L), 3)));
/*      */       }
/* 1580 */       else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 1581 */         dto.setEnc002(Double.valueOf(Arith.round(1871.25D * (aac022.longValue() / 12L), 3)));
/*      */       } else {
/*      */         
/* 1584 */         dto.setEnc002(Double.valueOf(Arith.round((2191L * aac022.longValue() / 12L), 3)));
/*      */       } 
/*      */       
/* 1587 */       dto.setEnc004(dto2.getEnc004());
/*      */       
/* 1589 */       dto.setEnc006(dto2.getEnc006());
/*      */ 
/*      */       
/* 1592 */       double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/* 1593 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/* 1596 */       Double year_pay = Double.valueOf(0.0D);
/* 1597 */       Double aae201_year = Double.valueOf(
/* 1598 */           Long.valueOf((aae201.longValue() + aac022.longValue()) / 12L).longValue());
/*      */       
/* 1600 */       if (aae201_year.doubleValue() < 6.0D) {
/* 1601 */         year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */       }
/* 1603 */       else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */         
/* 1605 */         year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/* 1607 */       else if (aae201_year.doubleValue() >= 11.0D) {
/* 1608 */         year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */       
/* 1612 */       Double year_pay1 = Double.valueOf(0.0D);
/* 1613 */       Double aae201_year1 = Double.valueOf(
/* 1614 */           Long.valueOf(aae201.longValue() / 12L).longValue());
/* 1615 */       if (aae201_year1.doubleValue() < 6.0D) {
/* 1616 */         year_pay1 = Double.valueOf(aae201_year1.doubleValue() * 1.0D);
/*      */       }
/* 1618 */       else if (6.0D <= aae201_year1.doubleValue() && aae201_year1.doubleValue() < 11.0D) {
/*      */         
/* 1620 */         year_pay1 = Double.valueOf(5.0D + (aae201_year1.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/* 1622 */       else if (aae201_year1.doubleValue() >= 11.0D) {
/* 1623 */         year_pay1 = Double.valueOf(15.0D + (aae201_year1.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1633 */       double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (
/* 1634 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/* 1637 */       Double eic009 = Double.valueOf(0.0D);
/*      */       
/* 1639 */       if (bbb.longValue() == 1L) {
/* 1640 */         eic009 = Double.valueOf(Math.ceil(Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, 30.0D)))))))));
/*      */       } else {
/*      */         
/* 1643 */         eic009 = Double.valueOf(Math.ceil(Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, 10.0D))))))));
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1649 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 1650 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/*      */       
/* 1652 */       List<ListDTO> list = new ArrayList<ListDTO>();
/*      */       
/* 1654 */       ListDTO listdto = new ListDTO();
/*      */       
/* 1656 */       listdto.setAaa036("120001");
/* 1657 */       listdto.setAae019(Double.valueOf(common_pay));
/* 1658 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1659 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */ 
/*      */ 
/*      */       
/* 1663 */       list.add(listdto);
/*      */       
/* 1665 */       ListDTO listdto1 = new ListDTO();
/* 1666 */       listdto1.setAaa036("120002");
/* 1667 */       listdto1.setAae019(Double.valueOf(Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)));
/* 1668 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1669 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2))));
/*      */       
/* 1671 */       list.add(listdto1);
/*      */       
/* 1673 */       ListDTO listdto2 = new ListDTO();
/* 1674 */       listdto2.setAaa036("120003");
/* 1675 */       listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/* 1676 */       listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1677 */       listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */       
/* 1679 */       list.add(listdto2);
/*      */       
/* 1681 */       ListDTO listdto3 = new ListDTO();
/* 1682 */       listdto3.setAaa036("120004");
/* 1683 */       listdto3.setAae019(year_pay1);
/* 1684 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1685 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay1.doubleValue())));
/*      */       
/* 1687 */       list.add(listdto3);
/*      */       
/* 1689 */       ListDTO listdto4 = new ListDTO();
/* 1690 */       listdto4.setAaa036("120005");
/* 1691 */       listdto4.setAae019(Double.valueOf(common_pay1));
/* 1692 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1693 */       listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/*      */       
/* 1695 */       list.add(listdto4);
/*      */       
/* 1697 */       ListDTO listdto6 = new ListDTO();
/* 1698 */       listdto6.setAaa036("121004");
/*      */       
/* 1700 */       listdto6.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1701 */       if (bbb != null) {
/* 1702 */         if (bbb.longValue() == 1L) {
/* 1703 */           listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, 30.0D))))))))));
/* 1704 */           listdto6.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, 30.0D))))))))));
/*      */         } else {
/*      */           
/* 1707 */           listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, 10.0D)))))))));
/* 1708 */           listdto6.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, 10.0D)))))))));
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 1713 */       list.add(listdto6);
/*      */ 
/*      */       
/* 1716 */       aac006 = bs1.findaac006(aac001);
/*      */ 
/*      */       
/* 1719 */       ListDTO listdto8 = new ListDTO();
/* 1720 */       listdto8.setAaa036("121922");
/* 1721 */       listdto8.setAae019(Double.valueOf(10.0D));
/*      */       
/* 1723 */       if (eae007.intValue() >= 201101) {
/* 1724 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1725 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/* 1726 */       } else if (eae007.intValue() < 201101) {
/* 1727 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1728 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */       } 
/*      */ 
/*      */       
/* 1732 */       list.add(listdto8);
/*      */ 
/*      */       
/* 1735 */       ListDTO listdto9 = new ListDTO();
/* 1736 */       listdto9.setAaa036("121923");
/* 1737 */       listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/*      */       
/* 1739 */       if (eae007.intValue() >= 201101) {
/* 1740 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1741 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       }
/* 1743 */       else if (eae007.intValue() < 201101) {
/* 1744 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1745 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       } 
/*      */       
/* 1748 */       list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1753 */       if (bbb.longValue() == 1L) {
/* 1754 */         ListDTO listdto19 = new ListDTO();
/* 1755 */         listdto19.setAaa036("121924");
/* 1756 */         listdto19.setAae019(Double.valueOf(30.0D));
/*      */         
/* 1758 */         if (eae007.intValue() >= 201101) {
/* 1759 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1760 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 1761 */         } else if (eae007.intValue() < 201101) {
/* 1762 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1763 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */         } 
/*      */         
/* 1766 */         list.add(listdto19);
/*      */       } 
/*      */       
/* 1769 */       ListDTO listdto10 = new ListDTO();
/* 1770 */       listdto10.setAaa036("121009");
/* 1771 */       listdto10.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2)));
/* 1772 */       listdto10.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1773 */       listdto10.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2))));
/*      */       
/* 1775 */       list.add(listdto10);
/*      */       
/* 1777 */       ListDTO listdto11 = new ListDTO();
/* 1778 */       listdto11.setAaa036("121011");
/* 1779 */       listdto11.setAae019(Double.valueOf(year_pay.doubleValue() - year_pay1.doubleValue()));
/* 1780 */       listdto11.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1781 */       listdto11.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue() - year_pay1.doubleValue())));
/*      */       
/* 1783 */       list.add(listdto11);
/*      */       
/* 1785 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/* 1786 */         ListDTO listdto19 = new ListDTO();
/* 1787 */         listdto19.setAaa036("122805");
/* 1788 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1789 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1790 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/* 1791 */         list.add(listdto19);
/*      */       } else {
/* 1793 */         ListDTO listdto19 = new ListDTO();
/* 1794 */         listdto19.setAaa036("122805");
/* 1795 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1796 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1797 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 1798 */         list.add(listdto19);
/*      */       } 
/*      */       
/* 1801 */       for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */         
/* 1804 */         Query aa17Query = 
/* 1805 */           HBUtil.getHBSession()
/* 1806 */           .createQuery(
/* 1807 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 1808 */         aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 1809 */         String aaa037 = (String)aa17Query.uniqueResult();
/* 1810 */         ((ListDTO)list.get(i)).setAaa037(aaa037);
/*      */       } 
/*      */ 
/*      */       
/* 1814 */       dto.setList(list);
/*      */       
/* 1816 */       dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1817 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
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
/* 1830 */     return dto;
/*      */   }
/*      */   
/*      */   public BenefitConfirmPrintDTO save(BenefitConfirmFormDTO benefitConfirmFormDTO) throws Exception {
/* 1834 */     BenefitConfirmPrintDTO bcpdto = new BenefitConfirmPrintDTO();
/*      */     
/* 1836 */     Long now_time = (new SysCal()).getPyym();
/* 1837 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1842 */     Long aaz002 = null;
/* 1843 */     if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 1844 */       aaz002 = BusinessLogBS.initializeBusLog("T20001", "2");
/* 1845 */       saveDTO.setEie002("0");
/* 1846 */     } else if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 1847 */       aaz002 = BusinessLogBS.initializeBusLog("T20007", "2");
/* 1848 */       saveDTO.setEie002("1");
/*      */     } 
/*      */ 
/*      */     
/* 1852 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 1853 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/* 1854 */     for (int i = 0; i < jList.size(); i++) {
/* 1855 */       JSONObject jo = jList.getJSONObject(i);
/* 1856 */       ListDTO dto = new ListDTO();
/* 1857 */       dto.setAaa036(jo.getString("aaa036"));
/* 1858 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/* 1859 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */     
/* 1863 */     HBSession sess10 = HBUtil.getHBSession();
/* 1864 */     SQLQuery sQLQuery1 = sess10.createSQLQuery(" select  c.aac001  from ac01 a, bc15 b,ac60 c   where a.aac001 = :aac001  and a.aae135 = b.aac147 and a.aac001 = c.aac001 and c.eae003 = '12' ");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1870 */     sQLQuery1.setLong("aac001", benefitConfirmFormDTO.getAac001().longValue());
/* 1871 */     if (sQLQuery1.list().size() > 0) {
/*      */       
/* 1873 */       sess10.flush();
/* 1874 */       Query queryac60 = sess10.createQuery("from Ac60 where aac001= :aac001 and eae003 = '12' ");
/* 1875 */       queryac60.setLong("aac001", benefitConfirmFormDTO.getAac001().longValue());
/* 1876 */       Ac60 ac60 = (Ac60)queryac60.uniqueResult();
/* 1877 */       if (ac60 != null) {
/* 1878 */         sess10.delete(ac60);
/*      */       }
/* 1880 */       sess10.flush();
/*      */       
/* 1882 */       Query queryac61 = sess10.createQuery("from Ac61 a where aac001=:aac001  ");
/* 1883 */       queryac61.setLong("aac001", benefitConfirmFormDTO.getAac001().longValue());
/* 1884 */       List<Ac61> listac61 = queryac61.list();
/* 1885 */       if (listac61 != null && !listac61.isEmpty()) {
/* 1886 */         for (Ac61 a : listac61) {
/*      */           
/* 1888 */           Query queryaa17 = sess10.createQuery("from Aa17 a where aaa036=:aaa036 and eae003 = '12'  ");
/* 1889 */           queryaa17.setString("aaa036", a.getAaa036());
/* 1890 */           Aa17 aa17 = (Aa17)queryaa17.uniqueResult();
/* 1891 */           if (aa17 != null) {
/* 1892 */             sess10.delete(a);
/*      */           }
/*      */         } 
/*      */       }
/* 1896 */       sess10.flush();
/*      */ 
/*      */       
/* 1899 */       Query queryicn2 = sess10.createQuery("from Icn2 a where aac001= ? and aae140 = '12' ");
/* 1900 */       queryicn2.setLong(0, benefitConfirmFormDTO.getAac001().longValue());
/* 1901 */       Icn2 icn2 = (Icn2)queryicn2.uniqueResult();
/* 1902 */       if (icn2 != null) {
/* 1903 */         sess10.delete(icn2);
/*      */       }
/* 1905 */       sess10.flush();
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
/* 1918 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*      */     
/* 1920 */     SysCal syscal = new SysCal();
/*      */     
/* 1922 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/* 1923 */     saveDTO.setAaz002(aaz002);
/* 1924 */     saveDTO.setAaz308(aaz308);
/* 1925 */     saveDTO.setAae002(syscal.getPyym());
/* 1926 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/* 1927 */     saveDTO.setAae140("12");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1932 */     saveDTO.setAic165(Double.valueOf(Arith.add(benefitConfirmFormDTO.getAic165().doubleValue(), 0.0D)));
/* 1933 */     saveDTO.setEnc003(Double.valueOf(Arith.add(benefitConfirmFormDTO.getEnc003().doubleValue(), 0.0D)));
/* 1934 */     saveDTO.setEnc005(Double.valueOf(Arith.add(benefitConfirmFormDTO.getEnc005().doubleValue(), 0.0D)));
/*      */ 
/*      */     
/* 1937 */     NewBenefitConfirmBS benefitConfirmBS = new NewBenefitConfirmBS();
/* 1938 */     benefitConfirmBS.setBenefitConfirmSaveDTO(saveDTO);
/*      */ 
/*      */     
/* 1941 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1946 */     for (int k = 0; k < list.size(); k++) {
/* 1947 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 1948 */       dto1.setAaz308(aaz308);
/* 1949 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 1950 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 1951 */       items.add(dto1);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1957 */     benefitConfirmBS.setItems(items);
/*      */     
/* 1959 */     benefitConfirmBS.save();
/*      */     
/* 1961 */     Long aac006 = null;
/* 1962 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/* 1963 */     aac006 = bs1.findaac006(benefitConfirmFormDTO.getAac001());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1968 */     if (saveDTO.getEac063() != null && saveDTO.getEac063().doubleValue() > 0.0D) {
/*      */       
/* 1970 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 1971 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*      */       
/* 1973 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 1974 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 1975 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 1976 */       onceBenefitDTO.setEae003("12");
/* 1977 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 1978 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 1979 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*      */ 
/*      */       
/* 1982 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 1983 */       for (int j = 0; j < list.size(); j++) {
/* 1984 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 1985 */         if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 1986 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 1987 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 1988 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 1989 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1990 */           onceBenefitItemDTO.setAae042(null);
/* 1991 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/*      */           
/* 1993 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1999 */           if (((ListDTO)list.get(j)).getAaa036().equals("121922"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 2004 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 2005 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2006 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2007 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2008 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 2009 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 2010 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 2011 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2015 */           if (((ListDTO)list.get(j)).getAaa036().equals("121933"))
/*      */           {
/* 2017 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201501L) {
/* 2018 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2019 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2020 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2021 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201501L) {
/* 2022 */               onceBenefitItemDTO.setAae041(new Long(201501L));
/* 2023 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/* 2024 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2028 */           if (((ListDTO)list.get(j)).getAaa036().equals("121935"))
/*      */           {
/* 2030 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201701L) {
/* 2031 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2032 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2033 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2034 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201701L) {
/* 2035 */               onceBenefitItemDTO.setAae041(new Long(201701L));
/* 2036 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/* 2037 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2041 */           if (((ListDTO)list.get(j)).getAaa036().equals("121937") || ((ListDTO)list.get(j)).getAaa036().equals("121938"))
/*      */           {
/* 2043 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201801L) {
/* 2044 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2045 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2046 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2047 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201801L) {
/* 2048 */               onceBenefitItemDTO.setAae041(new Long(201801L));
/* 2049 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/* 2050 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2054 */           if (((ListDTO)list.get(j)).getAaa036().equals("121939") || ((ListDTO)list.get(j)).getAaa036().equals("121940"))
/*      */           {
/* 2056 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201901L) {
/* 2057 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2058 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2059 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2060 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201901L) {
/* 2061 */               onceBenefitItemDTO.setAae041(new Long(201901L));
/* 2062 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/* 2063 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2067 */           if (((ListDTO)list.get(j)).getAaa036().equals("121923"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 2072 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 2073 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2074 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2075 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2076 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 2077 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 2078 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 2079 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2083 */           if (((ListDTO)list.get(j)).getAaa036().equals("121923"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 2088 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 2089 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2090 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2091 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2092 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 2093 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 2094 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 2095 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2099 */           if (((ListDTO)list.get(j)).getAaa036().equals("121924"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 2104 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 2105 */               Long bbb = null;
/* 2106 */               Ac01 ac01_1 = bs1.foundsfz(benefitConfirmFormDTO.getAac001());
/* 2107 */               bbb = ac01_1.getAac007();
/* 2108 */               if (bbb != null && bbb.longValue() == 1L) {
/* 2109 */                 onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2110 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2111 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               
/*      */               }
/* 2114 */               else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201206L) {
/* 2115 */                 onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2116 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2117 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               } else {
/*      */                 
/* 2120 */                 onceBenefitItemDTO.setAae041(new Long(201206L));
/* 2121 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/* 2122 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               
/*      */               }
/*      */             
/*      */             }
/* 2127 */             else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 2128 */               Long bbb = null;
/* 2129 */               Ac01 ac01_1 = bs1.foundsfz(benefitConfirmFormDTO.getAac001());
/* 2130 */               bbb = ac01_1.getAac007();
/* 2131 */               if (bbb != null && bbb.longValue() == 1L) {
/* 2132 */                 onceBenefitItemDTO.setAae041(new Long(201101L));
/* 2133 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 2134 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               } else {
/* 2136 */                 onceBenefitItemDTO.setAae041(new Long(201206L));
/* 2137 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/* 2138 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               } 
/*      */             } 
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 2146 */           if (((ListDTO)list.get(j)).getAaa036().equals("122805")) {
/* 2147 */             if (Long.valueOf(String.valueOf(benefitConfirmFormDTO.getAic162().substring(0, 4)) + benefitConfirmFormDTO.getAic162().substring(5, 7)).longValue() < 201401L) {
/* 2148 */               onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 2149 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 2150 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201401, now_time.intValue()))).longValue()));
/*      */             } else {
/* 2152 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2153 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2154 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */             }
/*      */           
/*      */           }
/*      */         }
/* 2159 */         else if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 2160 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 2161 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 2162 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 2163 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2164 */           onceBenefitItemDTO.setAae042(null);
/* 2165 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/*      */           
/* 2167 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/* 2168 */           if (((ListDTO)list.get(j)).getAaa036().equals("121922") || ((ListDTO)list.get(j)).getAaa036().equals("121923") || ((ListDTO)list.get(j)).getAaa036().equals("121924"))
/*      */           {
/* 2170 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 2171 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 2172 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 2173 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2174 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 2175 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2176 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2177 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2181 */           if (((ListDTO)list.get(j)).getAaa036().equals("121933"))
/*      */           {
/* 2183 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201501L) {
/* 2184 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2185 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2186 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2187 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201501L) {
/* 2188 */               onceBenefitItemDTO.setAae041(new Long(201501L));
/* 2189 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/* 2190 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2194 */           if (((ListDTO)list.get(j)).getAaa036().equals("121935"))
/*      */           {
/* 2196 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201701L) {
/* 2197 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2198 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2199 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2200 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201701L) {
/* 2201 */               onceBenefitItemDTO.setAae041(new Long(201701L));
/* 2202 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/* 2203 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2207 */           if (((ListDTO)list.get(j)).getAaa036().equals("121937") || ((ListDTO)list.get(j)).getAaa036().equals("121938"))
/*      */           {
/* 2209 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201801L) {
/* 2210 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2211 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2212 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2213 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201801L) {
/* 2214 */               onceBenefitItemDTO.setAae041(new Long(201801L));
/* 2215 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/* 2216 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2220 */           if (((ListDTO)list.get(j)).getAaa036().equals("121939") || ((ListDTO)list.get(j)).getAaa036().equals("121940"))
/*      */           {
/* 2222 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201901L) {
/* 2223 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2224 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2225 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2226 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201901L) {
/* 2227 */               onceBenefitItemDTO.setAae041(new Long(201901L));
/* 2228 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/* 2229 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 2233 */           if (((ListDTO)list.get(j)).getAaa036().equals("121923"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 2238 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 2239 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2240 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2241 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2242 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 2243 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 2244 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 2245 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/* 2250 */           if (((ListDTO)list.get(j)).getAaa036().equals("120001") || ((ListDTO)list.get(j)).getAaa036().equals("120004")) {
/* 2251 */             if (aac006.longValue() >= 19500101L) {
/* 2252 */               onceBenefitItemDTO.setAae041(new Long(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue()));
/* 2253 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2254 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 2255 */             } else if (aac006.longValue() < 19500101L) {
/* 2256 */               onceBenefitItemDTO.setAae041(new Long(201001L));
/* 2257 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/* 2258 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/* 2263 */           if (((ListDTO)list.get(j)).getAaa036().equals("122805")) {
/* 2264 */             if (Long.valueOf(String.valueOf(benefitConfirmFormDTO.getAic162().substring(0, 4)) + benefitConfirmFormDTO.getAic162().substring(5, 7)).longValue() < 201401L) {
/* 2265 */               onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 2266 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 2267 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201401, now_time.intValue()))).longValue()));
/*      */             } else {
/* 2269 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2270 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 2271 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */             } 
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 2277 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */ 
/*      */       
/* 2281 */       if (!benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 2282 */         List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems1(benefitConfirmFormDTO.getAac001(), "12");
/* 2283 */         int flag = 0;
/* 2284 */         List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int m;
/* 2285 */         for (m = 0; m < oldLst.size(); m++) {
/* 2286 */           String aaa036 = ((FixBenefitItemDTO)oldLst.get(m)).getAaa036();
/* 2287 */           flag = 0;
/* 2288 */           for (int n = 0; n < list.size(); n++) {
/* 2289 */             if (aaa036.equals(((ListDTO)list.get(n)).getAaa036())) {
/* 2290 */               flag = 1;
/*      */             }
/*      */           } 
/* 2293 */           if (flag == 0) {
/* 2294 */             aae019Lst.add(oldLst.get(m));
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 2299 */         for (m = 0; m < aae019Lst.size(); m++) {
/* 2300 */           OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 2301 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 2302 */           onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(m)).getAaa036());
/* 2303 */           onceBenefitItemDTO.setAae019(new Double(0.0D));
/*      */           
/* 2305 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 2306 */           onceBenefitItemDTO.setEac062(new Long(0L));
/* 2307 */           onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 2308 */           onceBenefitList.add(onceBenefitItemDTO);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2316 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 2317 */       onceBenefitEventBS.save();
/*      */     } 
/* 2319 */     if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/*      */       
/* 2321 */       YgDTO ygdto = new YgDTO();
/*      */       
/* 2323 */       ygdto.setAac001((String)benefitConfirmFormDTO.getAac001());
/*      */       
/* 2325 */       ygdto.setSyncStatus("I");
/* 2326 */       ygdto.setSystemid("003");
/* 2327 */       ygdto.setFromdata("0");
/* 2328 */       ygdto.setEae024("0");
/* 2329 */       YgBS ygbs = new YgBS();
/* 2330 */       ygdto.setFunctionid("F1503");
/* 2331 */       Yg90 yg90 = new Yg90(aaz002, (String)benefitConfirmFormDTO.getAac001(), (String)benefitConfirmFormDTO.getEic009(), "F1502", "F1503", DateFactory.nowDate("yyyy-MM-dd HH:mm:ss"));
/* 2332 */       HBSession sess = HBUtil.getHBSession();
/* 2333 */       sess.save(yg90);
/* 2334 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + benefitConfirmFormDTO.getAac001()).list();
/* 2335 */       ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 2336 */       ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/* 2337 */       ygdto.setTotle(benefitConfirmFormDTO.getEic009());
/* 2338 */       ygbs.jfjlbanjie(ygdto);
/*      */     } 
/*      */     
/* 2341 */     AuditManager.addAudit(aaz002);
/*      */     
/* 2343 */     HBSession sess11 = HBUtil.getHBSession();
/* 2344 */     SQLQuery sQLQuery2 = sess11.createSQLQuery(" select a.aac003, (select aaa103  from v_aa10 where aaa100 = 'AAC004' and aaa102 = a.aac004) aac004,  a.aae135, substr(b.bab110, 1, 4) || ' 骞?' || substr(b.bab110, 5, 2) || '鏈?|| substr(b.bab110, 7, 2) || '鏃? bab110,  (select aaa103 from v_aa10  where aaa100 = 'AAB301'  and aaa102 = b.aab301) aab301,  (select aaa103 from (select aaa105||lpad(a.aaa102,3,'0') aaa102,aaa103 from v_aa10 a where aaa100='EAB009') where aaa102=c.aaf013) aaf013,  (select aaa103 from (select b.aaa105||lpad(a.aaa102,6,'0') aaa102,a.aaa103  from v_aa10 a,v_aa10 b where a.aaa100='EAB030' and b.aaa100='EAB009' and a.aaa105=b.aaa102) where aaa102=c.aaf030) aaf030,  (select substr(aae041, 1, 4) || ' 骞?' || substr(aae041, 5, 2) || '鏈? from ac61 where aac001 = a.aac001 and aaa036 = '129996') eae007a,a.aab301||b.bac150||'VII'||b.aac001,  (select aaa103 from v_aa10  where aaa100 = 'AAE008'  and aaa102 = :aae008) aae008  from ac01 a, bc15 b, bb10 c  where a.aac001 = :aac001  and a.aae135 = b.aac147  and c.baz216 = b.baz216");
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
/* 2355 */     sQLQuery2.setLong("aac001", benefitConfirmFormDTO.getAac001().longValue());
/* 2356 */     sQLQuery2.setString("aae008", benefitConfirmFormDTO.getAae008());
/* 2357 */     if (sQLQuery2.list().size() > 0) {
/* 2358 */       Object[] obj = sQLQuery2.list().get(0);
/* 2359 */       if (obj[0] != null)
/* 2360 */         bcpdto.setAac003(obj[0].toString()); 
/* 2361 */       if (obj[1] != null)
/* 2362 */         bcpdto.setAac004(obj[1].toString()); 
/* 2363 */       if (obj[2] != null)
/* 2364 */         bcpdto.setAac147(obj[2].toString()); 
/* 2365 */       if (obj[3] != null)
/* 2366 */         bcpdto.setBab110(obj[3].toString()); 
/* 2367 */       if (obj[4] != null)
/* 2368 */         bcpdto.setBac032(obj[4].toString()); 
/* 2369 */       if (obj[5] != null)
/* 2370 */         bcpdto.setAaf013(obj[5].toString()); 
/* 2371 */       if (obj[6] != null)
/* 2372 */         bcpdto.setAaf030(obj[6].toString()); 
/* 2373 */       if (obj[7] != null)
/* 2374 */         bcpdto.setEae007a(obj[7].toString()); 
/* 2375 */       if (obj[8] != null)
/* 2376 */         bcpdto.setDjnum(obj[8].toString()); 
/* 2377 */       if (obj[9] != null)
/* 2378 */         bcpdto.setAae008(obj[9].toString()); 
/* 2379 */       bcpdto.setAae006(benefitConfirmFormDTO.getAae006());
/* 2380 */       bcpdto.setAac067(benefitConfirmFormDTO.getAae005());
/* 2381 */       bcpdto.setEae007b(String.valueOf(benefitConfirmFormDTO.getEae007().substring(0, 4)) + " 骞?" + benefitConfirmFormDTO.getEae007().substring(5, 6) + " 鏈?);
/* 2382 */       bcpdto.setAae010(benefitConfirmFormDTO.getAae010());
/* 2383 */       bcpdto.setAae013(benefitConfirmFormDTO.getAae013());
/* 2384 */       bcpdto.setSfdy("1");
/*      */ 
/*      */       
/* 2387 */       sess11.flush();
/* 2388 */       ICN20 icn20 = new ICN20();
/* 2389 */       icn20.setIcn200(Long.valueOf(HBUtil.getSequence("SQ_ICN200")));
/* 2390 */       icn20.setAac001(benefitConfirmFormDTO.getAac001());
/* 2391 */       icn20.setIcn210("report7");
/* 2392 */       icn20.setIcn211(JSONObject.fromObject(bcpdto).toString());
/* 2393 */       icn20.setAae036(new Date());
/* 2394 */       icn20.setAaa121("T20001");
/* 2395 */       sess11.save(icn20);
/*      */     } else {
/*      */       
/* 2398 */       bcpdto.setSfdy("0");
/*      */     } 
/* 2400 */     return bcpdto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit(Long aaz002) throws AppException {
/* 2411 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 2423 */     HBSession sess = HBUtil.getHBSession();
/* 2424 */     List<Yg90> li_yg90 = sess.createQuery("from Yg90 where aaz002=" + aaz002).list();
/* 2425 */     if (li_yg90.size() > 0) {
/*      */       
/* 2427 */       YgDTO ygdto = new YgDTO();
/*      */       
/* 2429 */       ygdto.setAac001(((Yg90)li_yg90.get(0)).getFunctionidsb());
/* 2430 */       ygdto.setTotle(Double.valueOf(Double.parseDouble(((Yg90)li_yg90.get(0)).getFunctionidsl())));
/*      */       
/* 2432 */       ygdto.setSyncStatus("I");
/* 2433 */       ygdto.setSystemid("003");
/* 2434 */       ygdto.setFromdata("0");
/* 2435 */       ygdto.setEae024("0");
/* 2436 */       YgBS ygbs = new YgBS();
/* 2437 */       ygdto.setFunctionid("F1504");
/* 2438 */       List<Ac01> li_ac01 = sess.createQuery("from Ac01 where aac001=" + ((Yg90)li_yg90.get(0)).getFunctionidsb()).list();
/* 2439 */       ygdto.setZfaae135(((Ac01)li_ac01.get(0)).getAae135());
/* 2440 */       ygdto.setZfperson(((Ac01)li_ac01.get(0)).getAac003());
/*      */       try {
/* 2442 */         ygbs.jfjlzhixing(ygdto);
/* 2443 */       } catch (Exception e) {
/*      */         
/* 2445 */         e.printStackTrace();
/*      */       } 
/*      */     } 
/* 2448 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*      */     
/* 2450 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ArchiveQueryDTO getOldAgeAccountInfo(Long aac001, String aae140) throws AppException {
/* 2461 */     NewBenefitConfirmBS bs = new NewBenefitConfirmBS();
/* 2462 */     return bs.getOldAgeAccountInfo(aac001, aae140);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BenefitOncePayFormDTO takeBindingBankCard(Long aac001) throws AppException {
/* 2473 */     NewBenefitConfirmBS bs = new NewBenefitConfirmBS();
/* 2474 */     return bs.takeBindingBankCard(aac001);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\newbenefitconfirm\BenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
