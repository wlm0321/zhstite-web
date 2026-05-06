/*      */ package WEB.com.insigma.siis.local.module.suburbiamgmt.nbhjbjifa;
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
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.SuburbiaAccountDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitConfirmSaveDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.NewBenefitConfirmBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*      */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*      */ import com.insigma.siis.local.module.suburbiamgmt.newbenefitconfirm.BenefitConfirmFormDTO;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import java.text.DecimalFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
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
/*      */ public class NbhjbjifaVS
/*      */   extends VSSupport
/*      */ {
/*      */   public String lastAcount(Long aac001) {
/*   62 */     UnitsPublicBS bs = new UnitsPublicBS();
/*   63 */     return bs.lastAcount(aac001);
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
/*   78 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*   79 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*   81 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS())
/*   82 */       .getPersonInsureInfoByStatus(aac001, "12");
/*      */     
/*   84 */     PeopleInsuranceDTO personelDto1 = (new PersonnelCollectBS())
/*   85 */       .getPersonInsureInfoByStatus(aac001, "17");
/*      */     
/*   87 */     List<Ac20> ac20 = sess.createQuery("from Ac20 where aae140='14' and aac031='1' and aac001=" + aac001).list();
/*   88 */     if (ac20.size() == 0 || ac20.isEmpty());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   94 */     (new NewBenefitConfirmBS()).checkIsRetire(aac001);
/*      */ 
/*      */     
/*   97 */     Long today = Long.valueOf(Long.parseLong(DateUtil.formatDate(HBUtil.getSysdate())
/*   98 */           .replaceAll("-", "")) / 100L);
/*   99 */     Long retire = Long.valueOf(aac006.longValue() / 100L);
/*  100 */     retire = Long.valueOf(retire.longValue() + 6000L);
/*  101 */     if (retire.intValue() > today.intValue()) {
/*  102 */       throw new AppException("璇ヤ汉鍛樿" + retire.toString().substring(0, 4) + 
/*  103 */           "骞? + retire.toString().substring(4, 6) + "鏈堟墠鍒伴€€浼戝勾榫?");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  108 */     String field = "sbp_benefitpay.F_CalcSuburbiaRealMonths( " + aac001 + 
/*  109 */       "," + personelDto.getAaz159() + ")";
/*  110 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/*      */ 
/*      */ 
/*      */     
/*  114 */     Long Paymentyear = Long.valueOf(avgWage);
/*  115 */     if (Paymentyear.longValue() > 180L) {
/*  116 */       Paymentyear = new Long(180L);
/*      */     }
/*      */ 
/*      */     
/*  120 */     dto = (new NewBenefitConfirmBS()).calage(aac001);
/*  121 */     Long aac003_year = Long.valueOf(dto.getAac033().longValue() / 10000L);
/*  122 */     if (aac003_year.longValue() < 1900L) {
/*  123 */       throw new AppException("璇ヤ汉鍛橀娆″弬淇濇椂闂撮敊璇?");
/*      */     }
/*  125 */     Long aac006_year = Long.valueOf(aac006.longValue() / 10000L);
/*  126 */     if (aac006_year.longValue() < 1000L) {
/*  127 */       throw new AppException("璇ヤ汉鍛樺嚭韬勾鏈堥敊璇?");
/*      */     }
/*  129 */     if (Arith.sub(aac003_year.longValue(), Arith.add(aac006_year.longValue(), 60.0D)) > 15.0D && 
/*  130 */       Paymentyear.longValue() < 15L) {
/*  131 */       throw new AppException("璇ヤ汉鍛樼殑瀹為檯缂磋垂骞撮檺灏忎簬15骞?");
/*      */     }
/*      */ 
/*      */     
/*  135 */     dto.setAae201(Paymentyear);
/*      */ 
/*      */ 
/*      */     
/*  139 */     List<Icn2> icn2List = sess.createQuery("from Icn2 a where a.id.aac001=:aac001 and a.id.aae140='12'").setLong("aac001", aac001.longValue()).list();
/*  140 */     if (icn2List.isEmpty()) {
/*  141 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗛€€浼戝緟閬囨牳瀹氾紒");
/*      */     }
/*      */     
/*  144 */     BenefitConfirmDTO dto3 = new BenefitConfirmDTO();
/*  145 */     dto3 = (new NewBenefitConfirmBS()).checkReCalc(aac001);
/*  146 */     CopyIgnoreProperty.copy(dto3, dto);
/*  147 */     dto.setAae201(Paymentyear);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  152 */     BenefitConfirmDTO dto2 = new BenefitConfirmDTO();
/*  153 */     dto2 = (new NewBenefitConfirmBS()).findStreet(aac001);
/*  154 */     dto.setEab009(dto2.getEab009());
/*  155 */     dto.setAab301(dto2.getAab301());
/*  156 */     dto.setEab030(dto2.getEab030());
/*  157 */     dto.setAac009(dto2.getAac009());
/*  158 */     dto.setAac013(dto2.getAac013());
/*  159 */     dto.setAaz159(personelDto.getAaz159());
/*  160 */     dto.setAaz159s(personelDto1.getAaz159());
/*  161 */     return dto;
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
/*  172 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*      */ 
/*      */ 
/*      */     
/*  176 */     Long now_time = (new SysCal()).getPyym();
/*  177 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */     
/*  180 */     Long bbb = null;
/*  181 */     Ac01 ac01_1 = bs1.foundsfz(aac001);
/*  182 */     bbb = ac01_1.getAac007();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  189 */     SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/*  190 */         aaz159, aaz159s);
/*      */     
/*  192 */     dto.setAic165(dto1.getAic165());
/*  193 */     dto.setEnc003(dto1.getEnc003());
/*  194 */     dto.setEnc005(dto1.getEnc005());
/*  195 */     dto.setAic167(dto1.getAic167());
/*      */ 
/*      */     
/*  198 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/*  199 */         new SysCal()).getPyym());
/*      */ 
/*      */     
/*  202 */     Double year_pay = Double.valueOf(0.0D);
/*      */     
/*  204 */     Double aae201_year = Double.valueOf(Long.valueOf(aae201.longValue() / 12L).longValue());
/*      */     
/*  206 */     if (aae201_year.doubleValue() < 6.0D) {
/*  207 */       year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */     }
/*  209 */     else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */       
/*  211 */       year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */     }
/*  213 */     else if (aae201_year.doubleValue() >= 11.0D) {
/*  214 */       year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */     } 
/*      */     
/*  217 */     Double eic009 = Double.valueOf(0.0D);
/*      */     
/*  219 */     if (bbb != null) {
/*  220 */       if (bbb.longValue() == 1L) {
/*  221 */         eic009 = Double.valueOf(Math.ceil(Arith.add(aae201_year.doubleValue() * 3.0D, 
/*  222 */                 Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))) * 10.0D) / 10.0D);
/*      */       } else {
/*  224 */         eic009 = Double.valueOf(Math.ceil(Arith.add(aae201_year.doubleValue() * 3.0D, 
/*  225 */                 Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))) * 10.0D) / 10.0D);
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  232 */     DecimalFormat df5 = new DecimalFormat("0.0");
/*  233 */     dto.setEic009(Double.valueOf(df5.format(eic009)));
/*      */     
/*  235 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*      */     
/*  237 */     ListDTO listdto = new ListDTO();
/*      */     
/*  239 */     listdto.setAaa036("120001");
/*  240 */     listdto.setAae019(Double.valueOf(common_pay));
/*      */     
/*  242 */     if (ac01_1.getAac006().longValue() >= 19500101L) {
/*  243 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  244 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */     }
/*  246 */     else if (ac01_1.getAac006().longValue() < 19500101L) {
/*  247 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/*  248 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), common_pay)));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  256 */     list.add(listdto);
/*      */     
/*  258 */     ListDTO listdto1 = new ListDTO();
/*  259 */     listdto1.setAaa036("120002");
/*  260 */     listdto1.setAae019(Double.valueOf(Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)));
/*  261 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  262 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2))));
/*      */     
/*  264 */     list.add(listdto1);
/*      */     
/*  266 */     ListDTO listdto2 = new ListDTO();
/*  267 */     listdto2.setAaa036("120003");
/*  268 */     listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/*  269 */     listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  270 */     listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */     
/*  272 */     list.add(listdto2);
/*      */     
/*  274 */     ListDTO listdto3 = new ListDTO();
/*  275 */     listdto3.setAaa036("120004");
/*  276 */     listdto3.setAae019(year_pay);
/*  277 */     if (ac01_1.getAac006().longValue() >= 19500101L) {
/*  278 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  279 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue())));
/*      */     }
/*  281 */     else if (ac01_1.getAac006().longValue() < 19500101L) {
/*  282 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/*  283 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), year_pay.doubleValue())));
/*      */     } 
/*  285 */     list.add(listdto3);
/*      */     
/*  287 */     ListDTO listdto4 = new ListDTO();
/*  288 */     listdto4.setAaa036("121004");
/*  289 */     listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  290 */     if (bbb != null) {
/*  291 */       if (bbb.longValue() == 1L) {
/*  292 */         listdto4.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))))));
/*      */         
/*  294 */         listdto4.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(30.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))))))));
/*      */       } else {
/*      */         
/*  297 */         listdto4.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))))));
/*      */         
/*  299 */         listdto4.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, Arith.add(Arith.add(Arith.add(common_pay, year_pay.doubleValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)))))));
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  304 */     list.add(listdto4);
/*      */ 
/*      */ 
/*      */     
/*  308 */     ListDTO listdto8 = new ListDTO();
/*  309 */     listdto8.setAaa036("121922");
/*  310 */     listdto8.setAae019(Double.valueOf(10.0D));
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
/*  322 */     if (eae007.intValue() >= 201101) {
/*  323 */       listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  324 */       listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*  325 */     } else if (eae007.intValue() < 201101) {
/*  326 */       listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  327 */       listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */     } 
/*      */     
/*  330 */     list.add(listdto8);
/*      */ 
/*      */     
/*  333 */     ListDTO listdto9 = new ListDTO();
/*  334 */     listdto9.setAaa036("121923");
/*  335 */     listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  343 */     if (eae007.intValue() >= 201101) {
/*  344 */       listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  345 */       listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*  346 */     } else if (eae007.intValue() < 201101) {
/*  347 */       listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  348 */       listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */     } 
/*      */ 
/*      */     
/*  352 */     list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  357 */     if (bbb != null && 
/*  358 */       bbb.longValue() == 1L) {
/*  359 */       ListDTO listdto19 = new ListDTO();
/*  360 */       listdto19.setAaa036("121924");
/*  361 */       listdto19.setAae019(Double.valueOf(30.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  370 */       if (eae007.intValue() >= 201101) {
/*  371 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  372 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*  373 */       } else if (eae007.intValue() < 201101) {
/*  374 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  375 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */       } 
/*      */       
/*  378 */       list.add(listdto19);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  383 */     if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/*  384 */       ListDTO listdto19 = new ListDTO();
/*  385 */       listdto19.setAaa036("122805");
/*  386 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  387 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/*  388 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/*  389 */       list.add(listdto19);
/*      */     } else {
/*  391 */       ListDTO listdto19 = new ListDTO();
/*  392 */       listdto19.setAaa036("122805");
/*  393 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  394 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  395 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/*  396 */       list.add(listdto19);
/*      */     } 
/*      */     
/*  399 */     if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201501L) {
/*  400 */       ListDTO listdto20 = new ListDTO();
/*  401 */       listdto20.setAaa036("121933");
/*  402 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  403 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  404 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), 20.0D)));
/*  405 */       list.add(listdto20);
/*      */     } else {
/*  407 */       ListDTO listdto20 = new ListDTO();
/*  408 */       listdto20.setAaa036("121933");
/*  409 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  410 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  411 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  412 */       list.add(listdto20);
/*      */     } 
/*      */     
/*  415 */     if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201701L) {
/*  416 */       ListDTO listdto20 = new ListDTO();
/*  417 */       listdto20.setAaa036("121935");
/*  418 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  419 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  420 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), 20.0D)));
/*  421 */       list.add(listdto20);
/*      */     } else {
/*  423 */       ListDTO listdto20 = new ListDTO();
/*  424 */       listdto20.setAaa036("121935");
/*  425 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  426 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  427 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  428 */       list.add(listdto20);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  433 */     for (int i = 0; i < list.size(); i++) {
/*      */       
/*  435 */       Query aa17Query = 
/*  436 */         HBUtil.getHBSession()
/*  437 */         .createQuery(
/*  438 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/*  439 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/*  440 */       String aaa037 = (String)aa17Query.uniqueResult();
/*  441 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*      */     } 
/*      */ 
/*      */     
/*  445 */     dto.setList(list);
/*      */     
/*  447 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  448 */     dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*      */ 
/*      */     
/*  451 */     NewBenefitConfirmBS bs2 = new NewBenefitConfirmBS();
/*  452 */     Double aa = Double.valueOf(0.0D);
/*      */     
/*  454 */     aa = bs2.findac82(aac001);
/*      */ 
/*      */     
/*  457 */     dto.setEac063(aa);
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
/*  764 */     return dto;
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
/*  775 */     BenefitConfirmDTO dto = new BenefitConfirmDTO();
/*  776 */     Long now_time = (new SysCal()).getPyym();
/*      */     
/*  778 */     if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*      */       
/*  780 */       OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */ 
/*      */       
/*  784 */       OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/*  785 */       bs.OldAccountCalculate(aaz159, 
/*  786 */           Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)), "4");
/*  787 */       bs.OldAccountCalculate(aaz159s, 
/*  788 */           Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)), "4");
/*      */       
/*  790 */       SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/*  791 */           aaz159, aaz159s);
/*  792 */       dto.setAic165(dto1.getAic165());
/*  793 */       dto.setEnc003(dto1.getEnc003());
/*      */       
/*  795 */       dto.setEnc005(dto1.getEnc005());
/*      */       
/*  797 */       dto.setAic167(dto1.getAic167());
/*      */ 
/*      */       
/*  800 */       SuburbiaAccountDTO dto2 = 
/*  801 */         BenefitPublicBS.getArmyIncumbencySuburbiaAccount(aaz159, aac022);
/*      */       
/*  803 */       Long aac006 = null;
/*  804 */       aac006 = bs1.findaac006(aac001);
/*  805 */       if (aac006.longValue() < 19510101L) {
/*  806 */         dto.setEnc002(Double.valueOf(Arith.mul(1145.0D, (aac022.longValue() / 12L))));
/*  807 */         dto.setEnc004(Double.valueOf(Arith.mul(260.7D, (aac022.longValue() / 12L))));
/*  808 */       } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/*  809 */         dto.setEnc002(Double.valueOf(Arith.mul(1235.0D, (aac022.longValue() / 12L))));
/*  810 */         dto.setEnc004(Double.valueOf(Arith.mul(285.25D, (aac022.longValue() / 12L))));
/*  811 */       } else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/*  812 */         dto.setEnc002(Double.valueOf(Arith.mul(1355.0D, (aac022.longValue() / 12L))));
/*  813 */         dto.setEnc004(Double.valueOf(Arith.mul(317.0D, (aac022.longValue() / 12L))));
/*  814 */       } else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/*  815 */         dto.setEnc002(Double.valueOf(Arith.mul(1512.5D, (aac022.longValue() / 12L))));
/*  816 */         dto.setEnc004(Double.valueOf(Arith.mul(358.75D, (aac022.longValue() / 12L))));
/*  817 */       } else if (aac006.longValue() >= 19540101L && aac006.longValue() <= 19551231L) {
/*  818 */         dto.setEnc002(Double.valueOf(Arith.mul(1700.0D, (aac022.longValue() / 12L))));
/*  819 */         dto.setEnc004(Double.valueOf(Arith.mul(401.25D, (aac022.longValue() / 12L))));
/*      */       }
/*      */       else {
/*      */         
/*  823 */         dto.setEnc002(Double.valueOf(Arith.mul(1800.0D, (aac022.longValue() / 12L))));
/*  824 */         dto.setEnc004(Double.valueOf(Arith.mul(391.0D, (aac022.longValue() / 12L))));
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
/*  839 */       dto.setEnc006(dto2.getEnc006());
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  844 */       NewBenefitConfirmBS bs2 = new NewBenefitConfirmBS();
/*  845 */       Double cc = Double.valueOf(0.0D);
/*      */       
/*  847 */       cc = bs2.findac61(aac001);
/*  848 */       Long bbb = null;
/*  849 */       Ac01 ac01_1 = bs1.foundsfz(aac001);
/*  850 */       bbb = ac01_1.getAac007();
/*      */ 
/*      */       
/*  853 */       double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/*  854 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/*  857 */       Double year_pay = Double.valueOf(0.0D);
/*      */       
/*  859 */       Double aae201_year = Double.valueOf(
/*  860 */           Long.valueOf((aae201.longValue() + aac022.longValue()) / 12L).longValue());
/*      */       
/*  862 */       if (aae201_year.doubleValue() < 6.0D) {
/*  863 */         year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */       }
/*  865 */       else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */         
/*  867 */         year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/*  869 */       else if (aae201_year.doubleValue() >= 11.0D) {
/*  870 */         year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  875 */       Double year_pay1 = Double.valueOf(0.0D);
/*  876 */       Double aae201_year1 = Double.valueOf(
/*  877 */           Long.valueOf(aae201.longValue() / 12L).longValue());
/*  878 */       if (aae201_year1.doubleValue() < 6.0D) {
/*  879 */         year_pay1 = Double.valueOf(aae201_year1.doubleValue() * 1.0D);
/*      */       }
/*  881 */       else if (6.0D <= aae201_year1.doubleValue() && aae201_year1.doubleValue() < 11.0D) {
/*      */         
/*  883 */         year_pay1 = Double.valueOf(5.0D + (aae201_year1.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/*  885 */       else if (aae201_year1.doubleValue() >= 11.0D) {
/*  886 */         year_pay1 = Double.valueOf(15.0D + (aae201_year1.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  891 */       double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (
/*  892 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/*  895 */       Double eic009 = Double.valueOf(Math.ceil(Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(common_pay, cc.doubleValue()), year_pay1.doubleValue()), common_pay1), Arith.div(dto.getEnc002().doubleValue(), 56.0D, 2)), year_pay.doubleValue() - year_pay1.doubleValue()), 0.0D), 0.0D) * 10.0D) / 10.0D);
/*      */       
/*  897 */       DecimalFormat df5 = new DecimalFormat("0.0");
/*  898 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/*  899 */       List<ListDTO> list = new ArrayList<ListDTO>();
/*      */       
/*  901 */       ListDTO listdto = new ListDTO();
/*  902 */       listdto.setAaa036("120001");
/*  903 */       listdto.setAae019(Double.valueOf(common_pay));
/*  904 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/*  905 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), common_pay)));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  911 */       list.add(listdto);
/*      */       
/*  913 */       ListDTO listdto1 = new ListDTO();
/*  914 */       listdto1.setAaa036("120002");
/*  915 */       listdto1.setAae019(cc);
/*  916 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  917 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), cc.doubleValue())));
/*  918 */       list.add(listdto1);
/*      */       
/*  920 */       ListDTO listdto2 = new ListDTO();
/*  921 */       listdto2.setAaa036("120003");
/*  922 */       listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/*  923 */       listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  924 */       listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */ 
/*      */ 
/*      */       
/*  928 */       list.add(listdto2);
/*      */       
/*  930 */       ListDTO listdto3 = new ListDTO();
/*  931 */       listdto3.setAaa036("120004");
/*  932 */       listdto3.setAae019(year_pay1);
/*  933 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  934 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay1.doubleValue())));
/*  935 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/*  936 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), year_pay1.doubleValue())));
/*      */       
/*  938 */       list.add(listdto3);
/*      */       
/*  940 */       ListDTO listdto4 = new ListDTO();
/*  941 */       listdto4.setAaa036("120005");
/*  942 */       listdto4.setAae019(Double.valueOf(common_pay1));
/*  943 */       listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/*  944 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  945 */       list.add(listdto4);
/*      */       
/*  947 */       ListDTO listdto6 = new ListDTO();
/*  948 */       listdto6.setAaa036("121004");
/*  949 */       listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(common_pay, cc.doubleValue()), year_pay1.doubleValue()), common_pay1), Arith.div(dto.getEnc002().doubleValue(), 56.0D, 2)), year_pay.doubleValue() - year_pay1.doubleValue()))));
/*  950 */       listdto6.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  951 */       listdto6.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.sub(eic009.doubleValue(), Arith.add(Arith.add(Arith.add(Arith.add(Arith.add(common_pay, cc.doubleValue()), year_pay1.doubleValue()), common_pay1), Arith.div(dto.getEnc002().doubleValue(), 56.0D, 2)), year_pay.doubleValue() - year_pay1.doubleValue())))));
/*  952 */       list.add(listdto6);
/*      */       
/*  954 */       ListDTO listdto7 = new ListDTO();
/*  955 */       listdto7.setAaa036("121009");
/*  956 */       OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/*  957 */       Integer month = Integer.valueOf(139);
/*  958 */       month = bs22.findperson_age(aac001, eae007);
/*      */ 
/*      */       
/*  961 */       listdto7.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2)));
/*  962 */       listdto7.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  963 */       listdto7.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2))));
/*  964 */       list.add(listdto7);
/*      */       
/*  966 */       ListDTO listdto8 = new ListDTO();
/*  967 */       listdto8.setAaa036("121011");
/*  968 */       listdto8.setAae019(Double.valueOf(year_pay.doubleValue() - year_pay1.doubleValue()));
/*  969 */       listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  970 */       listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue() - year_pay1.doubleValue())));
/*  971 */       list.add(listdto8);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  976 */       ListDTO listdto18 = new ListDTO();
/*  977 */       listdto18.setAaa036("121922");
/*  978 */       listdto18.setAae019(Double.valueOf(10.0D));
/*      */ 
/*      */ 
/*      */       
/*  982 */       aac006 = bs1.findaac006(aac001);
/*      */       
/*  984 */       if (eae007.intValue() >= 201101) {
/*  985 */         listdto18.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  986 */         listdto18.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*  987 */       } else if (eae007.intValue() < 201101) {
/*  988 */         listdto18.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  989 */         listdto18.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */       } 
/*      */       
/*  992 */       list.add(listdto18);
/*      */ 
/*      */       
/*  995 */       ListDTO listdto9 = new ListDTO();
/*  996 */       listdto9.setAaa036("121923");
/*  997 */       listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/*  998 */       if (eae007.intValue() >= 201101) {
/*  999 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1000 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/* 1001 */       } else if (eae007.intValue() < 201101) {
/* 1002 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1003 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       } 
/*      */ 
/*      */       
/* 1007 */       list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1012 */       if (bbb != null && 
/* 1013 */         bbb.longValue() == 1L) {
/* 1014 */         ListDTO listdto19 = new ListDTO();
/* 1015 */         listdto19.setAaa036("121924");
/* 1016 */         listdto19.setAae019(Double.valueOf(30.0D));
/*      */         
/* 1018 */         if (eae007.intValue() >= 201101) {
/* 1019 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1020 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 1021 */         } else if (eae007.intValue() < 201101) {
/* 1022 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1023 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */         } 
/*      */         
/* 1026 */         list.add(listdto19);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1031 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/* 1032 */         ListDTO listdto19 = new ListDTO();
/* 1033 */         listdto19.setAaa036("122805");
/* 1034 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1035 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1036 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/* 1037 */         list.add(listdto19);
/*      */       } else {
/* 1039 */         ListDTO listdto19 = new ListDTO();
/* 1040 */         listdto19.setAaa036("122805");
/* 1041 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1042 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1043 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 1044 */         list.add(listdto19);
/*      */       } 
/*      */       
/* 1047 */       for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */         
/* 1050 */         Query aa17Query = 
/* 1051 */           HBUtil.getHBSession()
/* 1052 */           .createQuery(
/* 1053 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 1054 */         aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 1055 */         String aaa037 = (String)aa17Query.uniqueResult();
/* 1056 */         ((ListDTO)list.get(i)).setAaa037(aaa037);
/*      */       } 
/*      */ 
/*      */       
/* 1060 */       dto.setList(list);
/*      */       
/* 1062 */       dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*      */ 
/*      */       
/* 1065 */       Double aa = Double.valueOf(0.0D);
/*      */       
/* 1067 */       aa = bs2.findac82(aac001);
/* 1068 */       dto.setEac063(aa);
/*      */     
/*      */     }
/* 1071 */     else if (param1.equals("RTTRMT_CALC_CORP")) {
/* 1072 */       OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/*      */ 
/*      */       
/* 1075 */       Long bbb = null;
/* 1076 */       Ac01 ac01_1 = bs1.foundsfz(aac001);
/* 1077 */       bbb = ac01_1.getAac007();
/* 1078 */       OldBenfitconfirmBS bs22 = new OldBenfitconfirmBS();
/* 1079 */       Integer month = Integer.valueOf(139);
/* 1080 */       month = bs22.findperson_age(aac001, eae007);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1087 */       SuburbiaAccountDTO dto1 = BenefitPublicBS.getIncumbencySuburbiaAccount(
/* 1088 */           aaz159, aaz159s);
/* 1089 */       dto.setAic165(dto1.getAic165());
/* 1090 */       dto.setEnc003(dto1.getEnc003());
/*      */       
/* 1092 */       dto.setEnc005(dto1.getEnc005());
/*      */       
/* 1094 */       dto.setAic167(dto1.getAic167());
/*      */ 
/*      */       
/* 1097 */       SuburbiaAccountDTO dto2 = 
/* 1098 */         BenefitPublicBS.getArmyIncumbencySuburbiaAccount(aaz159, aac022);
/*      */       
/* 1100 */       Long aac006 = null;
/* 1101 */       aac006 = bs1.findaac006(aac001);
/* 1102 */       if (aac006.longValue() < 19510101L) {
/* 1103 */         dto.setEnc002(Double.valueOf(Arith.round(1405.7D * (aac022.longValue() / 12L), 3)));
/* 1104 */       } else if (aac006.longValue() >= 19510101L && aac006.longValue() <= 19511231L) {
/* 1105 */         dto.setEnc002(Double.valueOf(Arith.round(1518.1D * (aac022.longValue() / 12L), 3)));
/*      */       }
/* 1107 */       else if (aac006.longValue() >= 19520101L && aac006.longValue() <= 19521231L) {
/* 1108 */         dto.setEnc002(Double.valueOf(Arith.round((1672L * aac022.longValue() / 12L), 3)));
/*      */       }
/* 1110 */       else if (aac006.longValue() >= 19530101L && aac006.longValue() <= 19531231L) {
/* 1111 */         dto.setEnc002(Double.valueOf(Arith.round(1871.25D * (aac022.longValue() / 12L), 3)));
/*      */       } else {
/*      */         
/* 1114 */         dto.setEnc002(Double.valueOf(Arith.round((2191L * aac022.longValue() / 12L), 3)));
/*      */       } 
/*      */       
/* 1117 */       dto.setEnc004(dto2.getEnc004());
/*      */       
/* 1119 */       dto.setEnc006(dto2.getEnc006());
/*      */ 
/*      */       
/* 1122 */       double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/* 1123 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/* 1126 */       Double year_pay = Double.valueOf(0.0D);
/* 1127 */       Double aae201_year = Double.valueOf(
/* 1128 */           Long.valueOf((aae201.longValue() + aac022.longValue()) / 12L).longValue());
/*      */       
/* 1130 */       if (aae201_year.doubleValue() < 6.0D) {
/* 1131 */         year_pay = Double.valueOf(aae201_year.doubleValue() * 1.0D);
/*      */       }
/* 1133 */       else if (6.0D <= aae201_year.doubleValue() && aae201_year.doubleValue() < 11.0D) {
/*      */         
/* 1135 */         year_pay = Double.valueOf(5.0D + (aae201_year.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/* 1137 */       else if (aae201_year.doubleValue() >= 11.0D) {
/* 1138 */         year_pay = Double.valueOf(15.0D + (aae201_year.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */       
/* 1142 */       Double year_pay1 = Double.valueOf(0.0D);
/* 1143 */       Double aae201_year1 = Double.valueOf(
/* 1144 */           Long.valueOf(aae201.longValue() / 12L).longValue());
/* 1145 */       if (aae201_year1.doubleValue() < 6.0D) {
/* 1146 */         year_pay1 = Double.valueOf(aae201_year1.doubleValue() * 1.0D);
/*      */       }
/* 1148 */       else if (6.0D <= aae201_year1.doubleValue() && aae201_year1.doubleValue() < 11.0D) {
/*      */         
/* 1150 */         year_pay1 = Double.valueOf(5.0D + (aae201_year1.doubleValue() - 5.0D) * 2.0D);
/*      */       }
/* 1152 */       else if (aae201_year1.doubleValue() >= 11.0D) {
/* 1153 */         year_pay1 = Double.valueOf(15.0D + (aae201_year1.doubleValue() - 10.0D) * 3.0D);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1163 */       double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (
/* 1164 */           new SysCal()).getPyym());
/*      */ 
/*      */       
/* 1167 */       Double eic009 = Double.valueOf(0.0D);
/*      */       
/* 1169 */       if (bbb.longValue() == 1L) {
/* 1170 */         eic009 = Double.valueOf(Math.ceil(Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, 30.0D)))))))));
/*      */       } else {
/*      */         
/* 1173 */         eic009 = Double.valueOf(Math.ceil(Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, 10.0D))))))));
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1179 */       DecimalFormat df5 = new DecimalFormat("0.0");
/* 1180 */       dto.setEic009(Double.valueOf(df5.format(eic009)));
/*      */       
/* 1182 */       List<ListDTO> list = new ArrayList<ListDTO>();
/*      */       
/* 1184 */       ListDTO listdto = new ListDTO();
/*      */       
/* 1186 */       listdto.setAaa036("120001");
/* 1187 */       listdto.setAae019(Double.valueOf(common_pay));
/* 1188 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1189 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */ 
/*      */ 
/*      */       
/* 1193 */       list.add(listdto);
/*      */       
/* 1195 */       ListDTO listdto1 = new ListDTO();
/* 1196 */       listdto1.setAaa036("120002");
/* 1197 */       listdto1.setAae019(Double.valueOf(Arith.div(dto.getAic165().doubleValue(), 139.0D, 2)));
/* 1198 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1199 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getAic165().doubleValue(), 139.0D, 2))));
/*      */       
/* 1201 */       list.add(listdto1);
/*      */       
/* 1203 */       ListDTO listdto2 = new ListDTO();
/* 1204 */       listdto2.setAaa036("120003");
/* 1205 */       listdto2.setAae019(Double.valueOf(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2)));
/* 1206 */       listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1207 */       listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2))));
/*      */       
/* 1209 */       list.add(listdto2);
/*      */       
/* 1211 */       ListDTO listdto3 = new ListDTO();
/* 1212 */       listdto3.setAaa036("120004");
/* 1213 */       listdto3.setAae019(year_pay1);
/* 1214 */       listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1215 */       listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay1.doubleValue())));
/*      */       
/* 1217 */       list.add(listdto3);
/*      */       
/* 1219 */       ListDTO listdto4 = new ListDTO();
/* 1220 */       listdto4.setAaa036("120005");
/* 1221 */       listdto4.setAae019(Double.valueOf(common_pay1));
/* 1222 */       listdto4.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1223 */       listdto4.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/*      */       
/* 1225 */       list.add(listdto4);
/*      */       
/* 1227 */       ListDTO listdto6 = new ListDTO();
/* 1228 */       listdto6.setAaa036("121004");
/*      */       
/* 1230 */       listdto6.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1231 */       if (bbb != null) {
/* 1232 */         if (bbb.longValue() == 1L) {
/* 1233 */           listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, 30.0D))))))))));
/* 1234 */           listdto6.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, Arith.add(10.0D, 30.0D))))))))));
/*      */         } else {
/*      */           
/* 1237 */           listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, 10.0D)))))))));
/* 1238 */           listdto6.setEac063(Double.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()) * Arith.sub(eic009.doubleValue(), Arith.add(common_pay, Arith.add(Arith.div(dto.getAic165().doubleValue() + dto.getEnc002().doubleValue(), month.intValue(), 2), Arith.add(Arith.div(dto.getEnc003().doubleValue(), 139.0D, 2), Arith.add(year_pay.doubleValue(), Arith.add(common_pay1, Arith.add(aae201_year.doubleValue() * 3.0D, 10.0D)))))))));
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 1243 */       list.add(listdto6);
/*      */ 
/*      */       
/* 1246 */       aac006 = bs1.findaac006(aac001);
/*      */ 
/*      */       
/* 1249 */       ListDTO listdto8 = new ListDTO();
/* 1250 */       listdto8.setAaa036("121922");
/* 1251 */       listdto8.setAae019(Double.valueOf(10.0D));
/*      */       
/* 1253 */       if (eae007.intValue() >= 201101) {
/* 1254 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1255 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/* 1256 */       } else if (eae007.intValue() < 201101) {
/* 1257 */         listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1258 */         listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */       } 
/*      */ 
/*      */       
/* 1262 */       list.add(listdto8);
/*      */ 
/*      */       
/* 1265 */       ListDTO listdto9 = new ListDTO();
/* 1266 */       listdto9.setAaa036("121923");
/* 1267 */       listdto9.setAae019(Double.valueOf(aae201_year.doubleValue() * 3.0D));
/*      */       
/* 1269 */       if (eae007.intValue() >= 201101) {
/* 1270 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1271 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       }
/* 1273 */       else if (eae007.intValue() < 201101) {
/* 1274 */         listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1275 */         listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf(aae201_year.doubleValue() * 3.0D).doubleValue())));
/*      */       } 
/*      */       
/* 1278 */       list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1283 */       if (bbb.longValue() == 1L) {
/* 1284 */         ListDTO listdto19 = new ListDTO();
/* 1285 */         listdto19.setAaa036("121924");
/* 1286 */         listdto19.setAae019(Double.valueOf(30.0D));
/*      */         
/* 1288 */         if (eae007.intValue() >= 201101) {
/* 1289 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1290 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/* 1291 */         } else if (eae007.intValue() < 201101) {
/* 1292 */           listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1293 */           listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */         } 
/*      */         
/* 1296 */         list.add(listdto19);
/*      */       } 
/*      */       
/* 1299 */       ListDTO listdto10 = new ListDTO();
/* 1300 */       listdto10.setAaa036("121009");
/* 1301 */       listdto10.setAae019(Double.valueOf(Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2)));
/* 1302 */       listdto10.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1303 */       listdto10.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.div(dto.getEnc002().doubleValue(), month.intValue(), 2))));
/*      */       
/* 1305 */       list.add(listdto10);
/*      */       
/* 1307 */       ListDTO listdto11 = new ListDTO();
/* 1308 */       listdto11.setAaa036("121011");
/* 1309 */       listdto11.setAae019(Double.valueOf(year_pay.doubleValue() - year_pay1.doubleValue()));
/* 1310 */       listdto11.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1311 */       listdto11.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.doubleValue() - year_pay1.doubleValue())));
/*      */       
/* 1313 */       list.add(listdto11);
/*      */       
/* 1315 */       if (Long.valueOf(String.valueOf(aic162.substring(0, 4)) + aic162.substring(5, 7)).longValue() < 201401L) {
/* 1316 */         ListDTO listdto19 = new ListDTO();
/* 1317 */         listdto19.setAaa036("122805");
/* 1318 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1319 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1320 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/* 1321 */         list.add(listdto19);
/*      */       } else {
/* 1323 */         ListDTO listdto19 = new ListDTO();
/* 1324 */         listdto19.setAaa036("122805");
/* 1325 */         listdto19.setAae019(Double.valueOf(25.0D));
/* 1326 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1327 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/* 1328 */         list.add(listdto19);
/*      */       } 
/*      */       
/* 1331 */       for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */         
/* 1334 */         Query aa17Query = 
/* 1335 */           HBUtil.getHBSession()
/* 1336 */           .createQuery(
/* 1337 */             "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/* 1338 */         aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/* 1339 */         String aaa037 = (String)aa17Query.uniqueResult();
/* 1340 */         ((ListDTO)list.get(i)).setAaa037(aaa037);
/*      */       } 
/*      */ 
/*      */       
/* 1344 */       dto.setList(list);
/*      */       
/* 1346 */       dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/* 1347 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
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
/* 1360 */     return dto;
/*      */   }
/*      */   
/*      */   public void save(BenefitConfirmFormDTO benefitConfirmFormDTO) throws Exception {
/* 1364 */     Long now_time = (new SysCal()).getPyym();
/* 1365 */     BenefitConfirmSaveDTO saveDTO = new BenefitConfirmSaveDTO();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1370 */     Long aaz002 = null;
/* 1371 */     if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 1372 */       aaz002 = BusinessLogBS.initializeBusLog("T20001", "2");
/* 1373 */       saveDTO.setEie002("0");
/* 1374 */     } else if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 1375 */       aaz002 = BusinessLogBS.initializeBusLog("T20007", "2");
/* 1376 */       saveDTO.setEie002("1");
/*      */     } 
/*      */ 
/*      */     
/* 1380 */     List<ListDTO> list = new ArrayList<ListDTO>();
/* 1381 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/* 1382 */     for (int i = 0; i < jList.size(); i++) {
/* 1383 */       JSONObject jo = jList.getJSONObject(i);
/* 1384 */       ListDTO dto = new ListDTO();
/* 1385 */       dto.setAaa036(jo.getString("aaa036"));
/* 1386 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/* 1387 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1394 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*      */     
/* 1396 */     SysCal syscal = new SysCal();
/*      */     
/* 1398 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/* 1399 */     saveDTO.setAaz002(aaz002);
/* 1400 */     saveDTO.setAaz308(aaz308);
/* 1401 */     saveDTO.setAae002(syscal.getPyym());
/* 1402 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/* 1403 */     saveDTO.setAae140("12");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1408 */     saveDTO.setAic165(Double.valueOf(Arith.add(benefitConfirmFormDTO.getAic165().doubleValue(), 0.0D)));
/* 1409 */     saveDTO.setEnc003(Double.valueOf(Arith.add(benefitConfirmFormDTO.getEnc003().doubleValue(), 0.0D)));
/* 1410 */     saveDTO.setEnc005(Double.valueOf(Arith.add(benefitConfirmFormDTO.getEnc005().doubleValue(), 0.0D)));
/*      */ 
/*      */     
/* 1413 */     NewBenefitConfirmBS benefitConfirmBS = new NewBenefitConfirmBS();
/* 1414 */     benefitConfirmBS.setBenefitConfirmSaveDTO(saveDTO);
/*      */ 
/*      */     
/* 1417 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1422 */     for (int k = 0; k < list.size(); k++) {
/* 1423 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/* 1424 */       dto1.setAaz308(aaz308);
/* 1425 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/* 1426 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/* 1427 */       items.add(dto1);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1433 */     benefitConfirmBS.setItems(items);
/*      */     
/* 1435 */     benefitConfirmBS.save();
/*      */     
/* 1437 */     Long aac006 = null;
/* 1438 */     OldBenfitconfirmBS bs1 = new OldBenfitconfirmBS();
/* 1439 */     aac006 = bs1.findaac006(benefitConfirmFormDTO.getAac001());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1444 */     if (saveDTO.getEac063() != null && saveDTO.getEac063().doubleValue() > 0.0D) {
/*      */       
/* 1446 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 1447 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*      */       
/* 1449 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 1450 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/* 1451 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 1452 */       onceBenefitDTO.setEae003("12");
/* 1453 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/* 1454 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/* 1455 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*      */ 
/*      */       
/* 1458 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 1459 */       for (int j = 0; j < list.size(); j++) {
/* 1460 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 1461 */         if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP")) {
/* 1462 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 1463 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 1464 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 1465 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1466 */           onceBenefitItemDTO.setAae042(null);
/* 1467 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/*      */           
/* 1469 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1475 */           if (((ListDTO)list.get(j)).getAaa036().equals("121922"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 1480 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 1481 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1482 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1483 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 1484 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 1485 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 1486 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1487 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 1491 */           if (((ListDTO)list.get(j)).getAaa036().equals("121923"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 1496 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 1497 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1498 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1499 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 1500 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 1501 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 1502 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1503 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */           
/* 1507 */           if (((ListDTO)list.get(j)).getAaa036().equals("121924"))
/*      */           {
/*      */ 
/*      */ 
/*      */             
/* 1512 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 1513 */               Long bbb = null;
/* 1514 */               Ac01 ac01_1 = bs1.foundsfz(benefitConfirmFormDTO.getAac001());
/* 1515 */               bbb = ac01_1.getAac007();
/* 1516 */               if (bbb != null && bbb.longValue() == 1L) {
/* 1517 */                 onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1518 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1519 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               
/*      */               }
/* 1522 */               else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201206L) {
/* 1523 */                 onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1524 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1525 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               } else {
/*      */                 
/* 1528 */                 onceBenefitItemDTO.setAae041(new Long(201206L));
/* 1529 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/* 1530 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               
/*      */               }
/*      */             
/*      */             }
/* 1535 */             else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 1536 */               Long bbb = null;
/* 1537 */               Ac01 ac01_1 = bs1.foundsfz(benefitConfirmFormDTO.getAac001());
/* 1538 */               bbb = ac01_1.getAac007();
/* 1539 */               if (bbb != null && bbb.longValue() == 1L) {
/* 1540 */                 onceBenefitItemDTO.setAae041(new Long(201101L));
/* 1541 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1542 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               } else {
/* 1544 */                 onceBenefitItemDTO.setAae041(new Long(201206L));
/* 1545 */                 onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/* 1546 */                 onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */               } 
/*      */             } 
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1554 */           if (((ListDTO)list.get(j)).getAaa036().equals("122805")) {
/* 1555 */             if (Long.valueOf(String.valueOf(benefitConfirmFormDTO.getAic162().substring(0, 4)) + benefitConfirmFormDTO.getAic162().substring(5, 7)).longValue() < 201401L) {
/* 1556 */               onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 1557 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1558 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201401, now_time.intValue()))).longValue()));
/*      */             } else {
/* 1560 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1561 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1562 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */             }
/*      */           
/*      */           }
/*      */         }
/* 1567 */         else if (benefitConfirmFormDTO.getParams().equals("RTTRMT_CALC_CORP_PATCH")) {
/* 1568 */           onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 1569 */           onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/* 1570 */           onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/* 1571 */           onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1572 */           onceBenefitItemDTO.setAae042(null);
/* 1573 */           onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/*      */           
/* 1575 */           onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(((ListDTO)list.get(j)).getAae019().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/* 1576 */           if (((ListDTO)list.get(j)).getAaa036().equals("121922") || ((ListDTO)list.get(j)).getAaa036().equals("121923") || ((ListDTO)list.get(j)).getAaa036().equals("121924"))
/*      */           {
/* 1578 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/* 1579 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/* 1580 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/* 1581 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 1582 */             } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201101L) {
/* 1583 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1584 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1585 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1592 */           if (((ListDTO)list.get(j)).getAaa036().equals("120001") || ((ListDTO)list.get(j)).getAaa036().equals("120004")) {
/* 1593 */             if (aac006.longValue() >= 19500101L) {
/* 1594 */               onceBenefitItemDTO.setAae041(new Long(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue()));
/* 1595 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1596 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/* 1597 */             } else if (aac006.longValue() < 19500101L) {
/* 1598 */               onceBenefitItemDTO.setAae041(new Long(201001L));
/* 1599 */               onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201001, now_time.intValue())));
/* 1600 */               onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201001, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/* 1605 */           if (((ListDTO)list.get(j)).getAaa036().equals("122805")) {
/* 1606 */             if (Long.valueOf(String.valueOf(benefitConfirmFormDTO.getAic162().substring(0, 4)) + benefitConfirmFormDTO.getAic162().substring(5, 7)).longValue() < 201401L) {
/* 1607 */               onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 1608 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1609 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201401, now_time.intValue()))).longValue()));
/*      */             } else {
/* 1611 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1612 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1613 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */             } 
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 1619 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */       
/* 1622 */       List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems1(benefitConfirmFormDTO.getAac001(), "12");
/* 1623 */       int flag = 0;
/* 1624 */       List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int m;
/* 1625 */       for (m = 0; m < oldLst.size(); m++) {
/* 1626 */         String aaa036 = ((FixBenefitItemDTO)oldLst.get(m)).getAaa036();
/* 1627 */         flag = 0;
/* 1628 */         for (int n = 0; n < list.size(); n++) {
/* 1629 */           if (aaa036.equals(((ListDTO)list.get(n)).getAaa036())) {
/* 1630 */             flag = 1;
/*      */           }
/*      */         } 
/* 1633 */         if (flag == 0) {
/* 1634 */           aae019Lst.add(oldLst.get(m));
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1639 */       for (m = 0; m < aae019Lst.size(); m++) {
/* 1640 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 1641 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 1642 */         onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(m)).getAaa036());
/* 1643 */         onceBenefitItemDTO.setAae019(new Double(0.0D));
/*      */         
/* 1645 */         onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1646 */         onceBenefitItemDTO.setEac062(new Long(0L));
/* 1647 */         onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 1648 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1654 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 1655 */       onceBenefitEventBS.save();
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
/* 1679 */     AuditManager.addAudit(aaz002);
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
/* 1690 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 1702 */     HBSession sess = HBUtil.getHBSession();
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
/* 1727 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*      */     
/* 1729 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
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
/* 1740 */     NewBenefitConfirmBS bs = new NewBenefitConfirmBS();
/* 1741 */     return bs.getOldAgeAccountInfo(aac001, aae140);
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
/* 1752 */     NewBenefitConfirmBS bs = new NewBenefitConfirmBS();
/* 1753 */     return bs.takeBindingBankCard(aac001);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\nbhjbjifa\NbhjbjifaVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
