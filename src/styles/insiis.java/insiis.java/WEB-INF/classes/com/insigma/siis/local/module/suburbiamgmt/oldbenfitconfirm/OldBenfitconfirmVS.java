/*      */ package WEB.com.insigma.siis.local.module.suburbiamgmt.oldbenfitconfirm;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.VSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*      */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.ListDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*      */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmSaveDTO;
/*      */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*      */ import com.insigma.siis.local.module.suburbiamgmt.oldbenfitconfirm.OldBenfitconfirmFormDTO;
/*      */ import com.insigma.siis.local.util.DateUtil;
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
/*      */ 
/*      */ 
/*      */ public class OldBenfitconfirmVS
/*      */   extends VSSupport
/*      */ {
/*      */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*   52 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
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
/*      */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*   64 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*   65 */     return bs.basicVerify(aac001);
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
/*      */   public OldBenfitconfirmDTO calculateBenefit(Long aac001, Double eic009, Long eae007) throws AppException {
/*   78 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*   79 */     dto.setAac001(aac001);
/*   80 */     dto.setEae007(eae007);
/*   81 */     dto.setEic009(eic009);
/*   82 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*   83 */     return bs.calculateBenefit(dto);
/*      */   }
/*      */   public OldBenfitconfirmDTO searchperson(Long aac001) throws AppException {
/*   86 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*   87 */     return bs.searchperson(aac001);
/*      */   }
/*      */   
/*      */   public OldBenfitconfirmDTO calSoldier(Long aac001, Long eae007, Long aac022, Long aic162t) throws AppException {
/*   91 */     Long now_time = (new SysCal()).getPyym();
/*   92 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*      */     
/*   94 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (new SysCal()).getPyym());
/*      */ 
/*      */ 
/*      */     
/*   98 */     Long year_pay = null;
/*      */     
/*  100 */     if (aac022.longValue() < 6L) {
/*  101 */       year_pay = Long.valueOf(aac022.longValue() * 1L);
/*      */     }
/*  103 */     else if (6L <= aac022.longValue() && aac022.longValue() < 11L) {
/*      */       
/*  105 */       year_pay = Long.valueOf(5L + (aac022.longValue() - 5L) * 2L);
/*      */     }
/*  107 */     else if (aac022.longValue() >= 11L) {
/*  108 */       year_pay = Long.valueOf(15L + (aac022.longValue() - 11L) * 3L);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  113 */     double common_pay1 = (new YearPolicyParaBS()).getYearPolicyPara("15", (new SysCal()).getPyym());
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  118 */     double paycount = 0.0D;
/*      */ 
/*      */ 
/*      */     
/*  122 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*      */     
/*  124 */     Integer aa = Integer.valueOf(139);
/*      */     
/*  126 */     aa = bs.findperson_age(aac001, eae007);
/*      */     
/*  128 */     paycount = 1405.7D * aac022.longValue() / aa.intValue();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  133 */     Double eic009 = Double.valueOf(Math.ceil(Arith.add((aac022.longValue() * 3L), Arith.add(10.0D, Arith.add(30.0D, Arith.add(paycount, Arith.add(common_pay1, Arith.add(common_pay, year_pay.longValue())))))) * 10.0D) / 10.0D);
/*  134 */     DecimalFormat df5 = new DecimalFormat("0.0");
/*  135 */     dto.setEic009(Double.valueOf(df5.format(eic009)));
/*      */ 
/*      */     
/*  138 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  139 */     ListDTO listdto = new ListDTO();
/*      */ 
/*      */     
/*  142 */     listdto.setAaa036("120001");
/*  143 */     listdto.setAae019(Double.valueOf(common_pay));
/*      */ 
/*      */     
/*  146 */     Integer month_record = null;
/*  147 */     month_record = bs.findoldperson_record(aac001, eae007);
/*      */ 
/*      */     
/*  150 */     if (month_record.intValue() == 0) {
/*  151 */       listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  152 */       listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */     }
/*  154 */     else if (month_record.intValue() == 1) {
/*      */       
/*  156 */       listdto.setEac062(Integer.valueOf(0));
/*  157 */       listdto.setEac063(Double.valueOf(Arith.mul(0.0D, common_pay)));
/*      */     } 
/*  159 */     list.add(listdto);
/*      */ 
/*      */     
/*  162 */     ListDTO listdto1 = new ListDTO();
/*  163 */     listdto1.setAaa036("121009");
/*  164 */     listdto1.setAae019(Double.valueOf(paycount));
/*  165 */     listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  166 */     listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), paycount)));
/*  167 */     list.add(listdto1);
/*      */ 
/*      */ 
/*      */     
/*  171 */     ListDTO listdto2 = new ListDTO();
/*  172 */     listdto2.setAaa036("121011");
/*  173 */     listdto2.setAae019(Double.valueOf(year_pay.longValue()));
/*      */     
/*  175 */     listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  176 */     listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), year_pay.longValue())));
/*  177 */     list.add(listdto2);
/*      */ 
/*      */     
/*  180 */     ListDTO listdto3 = new ListDTO();
/*  181 */     listdto3.setAaa036("120005");
/*  182 */     listdto3.setAae019(Double.valueOf(common_pay1));
/*  183 */     listdto3.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  184 */     listdto3.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay1)));
/*  185 */     list.add(listdto3);
/*      */ 
/*      */     
/*  188 */     ListDTO listdto6 = new ListDTO();
/*  189 */     listdto6.setAaa036("121004");
/*  190 */     listdto6.setAae019(Double.valueOf(Arith.sub(eic009.doubleValue(), Arith.add((aac022.longValue() * 3L), Arith.add(10.0D, Arith.add(30.0D, Arith.add(paycount, Arith.add(common_pay1, Arith.add(common_pay, year_pay.longValue())))))))));
/*  191 */     listdto6.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  192 */     listdto6.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.sub(eic009.doubleValue(), Arith.add((aac022.longValue() * 3L), Arith.add(10.0D, Arith.add(30.0D, Arith.add(paycount, Arith.add(common_pay1, Arith.add(common_pay, year_pay.longValue()))))))))));
/*  193 */     list.add(listdto6);
/*      */ 
/*      */     
/*  196 */     ListDTO listdto8 = new ListDTO();
/*  197 */     listdto8.setAaa036("121922");
/*  198 */     listdto8.setAae019(Double.valueOf(10.0D));
/*  199 */     if (eae007.longValue() < 201101L) {
/*  200 */       listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  201 */       listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */     } else {
/*  203 */       listdto8.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  204 */       listdto8.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*      */     } 
/*      */     
/*  207 */     list.add(listdto8);
/*      */ 
/*      */     
/*  210 */     ListDTO listdto9 = new ListDTO();
/*  211 */     listdto9.setAaa036("121923");
/*  212 */     listdto9.setAae019(Double.valueOf((aac022.longValue() * 3L)));
/*  213 */     if (eae007.longValue() < 201101L) {
/*  214 */       listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  215 */       listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), Double.valueOf((aac022.longValue() * 3L)).doubleValue())));
/*      */     } else {
/*  217 */       listdto9.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  218 */       listdto9.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Double.valueOf((aac022.longValue() * 3L)).doubleValue())));
/*      */     } 
/*  220 */     list.add(listdto9);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  226 */     Ac01 ac01_1 = bs.foundsfz(aac001);
/*  227 */     if (ac01_1.getAac007().longValue() == 1L) {
/*  228 */       ListDTO listdto19 = new ListDTO();
/*  229 */       listdto19.setAaa036("121924");
/*  230 */       listdto19.setAae019(Double.valueOf(30.0D));
/*  231 */       if (eae007.longValue() < 201101L) {
/*  232 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  233 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */       } else {
/*  235 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  236 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*      */       } 
/*  238 */       list.add(listdto19);
/*      */     } else {
/*  240 */       ListDTO listdto19 = new ListDTO();
/*  241 */       listdto19.setAaa036("121924");
/*  242 */       listdto19.setAae019(Double.valueOf(30.0D));
/*  243 */       if (eae007.longValue() < 201206L) {
/*  244 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/*  245 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), 30.0D)));
/*      */       } else {
/*  247 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  248 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*      */       } 
/*  250 */       list.add(listdto19);
/*      */     } 
/*      */ 
/*      */     
/*  254 */     if (aic162t.longValue() < 201401L) {
/*  255 */       ListDTO listdto19 = new ListDTO();
/*  256 */       listdto19.setAaa036("122805");
/*  257 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  258 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/*  259 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/*  260 */       list.add(listdto19);
/*      */     } else {
/*  262 */       ListDTO listdto19 = new ListDTO();
/*  263 */       listdto19.setAaa036("122805");
/*  264 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  265 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  266 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/*  267 */       list.add(listdto19);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  272 */     for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */       
/*  275 */       Query aa17Query = 
/*  276 */         HBUtil.getHBSession()
/*  277 */         .createQuery(
/*  278 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/*  279 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/*  280 */       String aaa037 = (String)aa17Query.uniqueResult();
/*  281 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*      */     } 
/*      */ 
/*      */     
/*  285 */     dto.setList(list);
/*  286 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*      */ 
/*      */     
/*  289 */     if (month_record.intValue() == 0) {
/*      */       
/*  291 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*  292 */     } else if (month_record.intValue() == 1) {
/*      */       
/*  294 */       dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), Arith.sub(eic009.doubleValue(), common_pay))));
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  300 */     return dto;
/*      */   }
/*      */   
/*      */   public OldBenfitconfirmDTO calCommon(Long aac001, Long eae007, Long aic162t) throws AppException {
/*  304 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*  305 */     Long now_time = (new SysCal()).getPyym();
/*      */     
/*  307 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/*  308 */         new SysCal()).getPyym());
/*  309 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*      */     
/*  311 */     Double eic009 = Double.valueOf(common_pay + 10.0D + 30.0D);
/*  312 */     ListDTO listdto = new ListDTO();
/*  313 */     listdto.setAaa036("120001");
/*  314 */     listdto.setAae019(Double.valueOf(common_pay));
/*  315 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  316 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */     
/*  318 */     list.add(listdto);
/*      */     
/*  320 */     ListDTO listdto1 = new ListDTO();
/*  321 */     listdto1.setAaa036("121922");
/*  322 */     listdto1.setAae019(Double.valueOf(10.0D));
/*  323 */     if (eae007.longValue() < 201101L) {
/*  324 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  325 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */     } else {
/*  327 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  328 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*      */     } 
/*      */     
/*  331 */     list.add(listdto1);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  336 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*      */     
/*  338 */     Ac01 ac01_1 = bs.foundsfz(aac001);
/*  339 */     String aac013 = bs.findaac013(aac001);
/*      */ 
/*      */ 
/*      */     
/*  343 */     if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < (new SysCal()).getPyym().longValue()) {
/*  344 */       ListDTO listdto2 = new ListDTO();
/*  345 */       listdto2.setAaa036("122801");
/*  346 */       listdto2.setAae019(Double.valueOf(50.0D));
/*  347 */       listdto2.setEac062(Integer.valueOf(0));
/*  348 */       listdto2.setEac063(Double.valueOf(0.0D));
/*  349 */       if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < 201204L) {
/*  350 */         int begin = (80 + Integer.valueOf(ac01_1.getAac006().toString().substring(0, 4)).intValue()) * 100 + Integer.valueOf(ac01_1.getAac006().toString().substring(4, 6)).intValue();
/*  351 */         if (begin < 201104) {
/*  352 */           begin = 201104;
/*      */         }
/*  354 */         listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(begin, 201204)));
/*  355 */         listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(begin, 201204), 30.0D)));
/*      */       } 
/*  357 */       if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < (new SysCal()).getPyym().longValue()) {
/*  358 */         int begin = (80 + Integer.valueOf(ac01_1.getAac006().toString().substring(0, 4)).intValue()) * 100 + Integer.valueOf(ac01_1.getAac006().toString().substring(4, 6)).intValue();
/*  359 */         if (begin < 201204) {
/*  360 */           begin = 201204;
/*      */         }
/*  362 */         listdto2.setEac062(Integer.valueOf(listdto2.getEac062().intValue() + DateUtil.monthsBetween(begin, Integer.valueOf((new SysCal()).getPyym().toString()).intValue())));
/*  363 */         listdto2.setEac063(Double.valueOf(listdto2.getEac063().doubleValue() + Arith.mul(DateUtil.monthsBetween(begin, Integer.valueOf((new SysCal()).getPyym().toString()).intValue()), 50.0D)));
/*      */       } 
/*      */       
/*  366 */       list.add(listdto2);
/*      */     } 
/*      */ 
/*      */     
/*  370 */     if (ac01_1.getAac007().longValue() == 1L) {
/*  371 */       ListDTO listdto19 = new ListDTO();
/*  372 */       listdto19.setAaa036("121924");
/*  373 */       listdto19.setAae019(Double.valueOf(30.0D));
/*  374 */       if (eae007.longValue() < 201101L) {
/*  375 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  376 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */       } else {
/*  378 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  379 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*      */       } 
/*      */ 
/*      */       
/*  383 */       list.add(listdto19);
/*      */     } else {
/*  385 */       ListDTO listdto19 = new ListDTO();
/*  386 */       listdto19.setAaa036("121924");
/*  387 */       listdto19.setAae019(Double.valueOf(30.0D));
/*  388 */       if (eae007.longValue() < 201206L) {
/*  389 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/*  390 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), 30.0D)));
/*      */       } else {
/*  392 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  393 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*      */       } 
/*  395 */       list.add(listdto19);
/*      */     } 
/*      */     
/*  398 */     if (aic162t.longValue() < 201401L) {
/*  399 */       ListDTO listdto19 = new ListDTO();
/*  400 */       listdto19.setAaa036("122805");
/*  401 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  402 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/*  403 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/*  404 */       list.add(listdto19);
/*      */     } else {
/*  406 */       ListDTO listdto19 = new ListDTO();
/*  407 */       listdto19.setAaa036("122805");
/*  408 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  409 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  410 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/*  411 */       list.add(listdto19);
/*      */     } 
/*  413 */     if (aic162t.longValue() < 201501L) {
/*  414 */       ListDTO listdto20 = new ListDTO();
/*  415 */       listdto20.setAaa036("121933");
/*  416 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  417 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  418 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), 20.0D)));
/*  419 */       list.add(listdto20);
/*      */     } else {
/*  421 */       ListDTO listdto20 = new ListDTO();
/*  422 */       listdto20.setAaa036("121933");
/*  423 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  424 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  425 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  426 */       list.add(listdto20);
/*      */     } 
/*  428 */     if (aic162t.longValue() < 201701L) {
/*  429 */       ListDTO listdto20 = new ListDTO();
/*  430 */       listdto20.setAaa036("121935");
/*  431 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  432 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/*  433 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), 20.0D)));
/*  434 */       list.add(listdto20);
/*      */     } else {
/*  436 */       ListDTO listdto20 = new ListDTO();
/*  437 */       listdto20.setAaa036("121935");
/*  438 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  439 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  440 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  441 */       list.add(listdto20);
/*      */     } 
/*  443 */     if (aic162t.longValue() < 201801L) {
/*  444 */       ListDTO listdto20 = new ListDTO();
/*  445 */       if (aac013.equals("2")) {
/*  446 */         listdto20.setAaa036("121937");
/*      */       } else {
/*  448 */         listdto20.setAaa036("121938");
/*      */       } 
/*      */       
/*  451 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  452 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/*  453 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), 20.0D)));
/*  454 */       list.add(listdto20);
/*      */     } else {
/*  456 */       ListDTO listdto20 = new ListDTO();
/*  457 */       if (aac013.equals("2")) {
/*  458 */         listdto20.setAaa036("121937");
/*      */       } else {
/*  460 */         listdto20.setAaa036("121938");
/*      */       } 
/*  462 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  463 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  464 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  465 */       list.add(listdto20);
/*      */     } 
/*  467 */     if (aic162t.longValue() < 201901L) {
/*  468 */       ListDTO listdto20 = new ListDTO();
/*  469 */       if (aac013.equals("2")) {
/*  470 */         listdto20.setAaa036("121939");
/*      */       } else {
/*  472 */         listdto20.setAaa036("121940");
/*      */       } 
/*      */       
/*  475 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  476 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/*  477 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), 20.0D)));
/*  478 */       list.add(listdto20);
/*      */     } else {
/*  480 */       ListDTO listdto20 = new ListDTO();
/*  481 */       if (aac013.equals("2")) {
/*  482 */         listdto20.setAaa036("121939");
/*      */       } else {
/*  484 */         listdto20.setAaa036("121940");
/*      */       } 
/*  486 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  487 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  488 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  489 */       list.add(listdto20);
/*      */     } 
/*      */     
/*  492 */     if (aic162t.longValue() < 202001L) {
/*  493 */       ListDTO listdto20 = new ListDTO();
/*  494 */       if (aac013.equals("2")) {
/*  495 */         listdto20.setAaa036("121941");
/*      */       } else {
/*  497 */         listdto20.setAaa036("121942");
/*      */       } 
/*      */       
/*  500 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  501 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(202001, now_time.intValue())));
/*  502 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(202001, now_time.intValue()), 20.0D)));
/*  503 */       list.add(listdto20);
/*      */     } else {
/*  505 */       ListDTO listdto20 = new ListDTO();
/*  506 */       if (aac013.equals("2")) {
/*  507 */         listdto20.setAaa036("121941");
/*      */       } else {
/*  509 */         listdto20.setAaa036("121942");
/*      */       } 
/*  511 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  512 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  513 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  514 */       list.add(listdto20);
/*      */     } 
/*      */     
/*  517 */     eic009 = Double.valueOf(0.0D);
/*  518 */     for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */       
/*  521 */       Query aa17Query = 
/*  522 */         HBUtil.getHBSession()
/*  523 */         .createQuery(
/*  524 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/*  525 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/*  526 */       String aaa037 = (String)aa17Query.uniqueResult();
/*  527 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*  528 */       eic009 = Double.valueOf(eic009.doubleValue() + ((ListDTO)list.get(i)).getAae019().doubleValue());
/*      */     } 
/*  530 */     dto.setEic009(eic009);
/*  531 */     dto.setList(list);
/*  532 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  533 */     dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*      */     
/*  535 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OldBenfitconfirmDTO calCommon_1(Long aac001, Long eae007, Long aic162t, String aac013) throws AppException {
/*  546 */     OldBenfitconfirmDTO dto = new OldBenfitconfirmDTO();
/*  547 */     Long now_time = (new SysCal()).getPyym();
/*      */     
/*  549 */     double common_pay = (new YearPolicyParaBS()).getYearPolicyPara("14", (
/*  550 */         new SysCal()).getPyym());
/*  551 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*      */     
/*  553 */     Double eic009 = Double.valueOf(common_pay + 10.0D + 30.0D);
/*  554 */     ListDTO listdto = new ListDTO();
/*  555 */     listdto.setAaa036("120001");
/*  556 */     listdto.setAae019(Double.valueOf(common_pay));
/*  557 */     listdto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  558 */     listdto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), common_pay)));
/*      */     
/*  560 */     list.add(listdto);
/*      */     
/*  562 */     ListDTO listdto1 = new ListDTO();
/*  563 */     listdto1.setAaa036("121922");
/*  564 */     listdto1.setAae019(Double.valueOf(10.0D));
/*  565 */     if (eae007.longValue() < 201101L) {
/*  566 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  567 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 10.0D)));
/*      */     } else {
/*  569 */       listdto1.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  570 */       listdto1.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 10.0D)));
/*      */     } 
/*      */     
/*  573 */     list.add(listdto1);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  578 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*      */     
/*  580 */     Ac01 ac01_1 = bs.foundsfz(aac001);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  585 */     if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < (new SysCal()).getPyym().longValue()) {
/*  586 */       ListDTO listdto2 = new ListDTO();
/*  587 */       listdto2.setAaa036("122801");
/*  588 */       listdto2.setAae019(Double.valueOf(50.0D));
/*  589 */       listdto2.setEac062(Integer.valueOf(0));
/*  590 */       listdto2.setEac063(Double.valueOf(0.0D));
/*  591 */       if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < 201204L) {
/*  592 */         int begin = (80 + Integer.valueOf(ac01_1.getAac006().toString().substring(0, 4)).intValue()) * 100 + Integer.valueOf(ac01_1.getAac006().toString().substring(4, 6)).intValue();
/*  593 */         if (begin < 201104) {
/*  594 */           begin = 201104;
/*      */         }
/*  596 */         listdto2.setEac062(Integer.valueOf(DateUtil.monthsBetween(begin, 201204)));
/*  597 */         listdto2.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(begin, 201204), 30.0D)));
/*      */       } 
/*  599 */       if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < (new SysCal()).getPyym().longValue()) {
/*  600 */         int begin = (80 + Integer.valueOf(ac01_1.getAac006().toString().substring(0, 4)).intValue()) * 100 + Integer.valueOf(ac01_1.getAac006().toString().substring(4, 6)).intValue();
/*  601 */         if (begin < 201204) {
/*  602 */           begin = 201204;
/*      */         }
/*  604 */         listdto2.setEac062(Integer.valueOf(listdto2.getEac062().intValue() + DateUtil.monthsBetween(begin, Integer.valueOf((new SysCal()).getPyym().toString()).intValue())));
/*  605 */         listdto2.setEac063(Double.valueOf(listdto2.getEac063().doubleValue() + Arith.mul(DateUtil.monthsBetween(begin, Integer.valueOf((new SysCal()).getPyym().toString()).intValue()), 50.0D)));
/*      */       } 
/*      */       
/*  608 */       list.add(listdto2);
/*      */     } 
/*      */ 
/*      */     
/*  612 */     if (ac01_1.getAac007().longValue() == 1L) {
/*  613 */       ListDTO listdto19 = new ListDTO();
/*  614 */       listdto19.setAaa036("121924");
/*  615 */       listdto19.setAae019(Double.valueOf(30.0D));
/*  616 */       if (eae007.longValue() < 201101L) {
/*  617 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  618 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201101, now_time.intValue()), 30.0D)));
/*      */       } else {
/*  620 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  621 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*      */       } 
/*      */ 
/*      */       
/*  625 */       list.add(listdto19);
/*      */     } else {
/*  627 */       ListDTO listdto19 = new ListDTO();
/*  628 */       listdto19.setAaa036("121924");
/*  629 */       listdto19.setAae019(Double.valueOf(30.0D));
/*  630 */       if (eae007.longValue() < 201206L) {
/*  631 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201206, now_time.intValue())));
/*  632 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201206, now_time.intValue()), 30.0D)));
/*      */       } else {
/*  634 */         listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  635 */         listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 30.0D)));
/*      */       } 
/*  637 */       list.add(listdto19);
/*      */     } 
/*      */     
/*  640 */     if (aic162t.longValue() < 201401L) {
/*  641 */       ListDTO listdto19 = new ListDTO();
/*  642 */       listdto19.setAaa036("122805");
/*  643 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  644 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(201401, now_time.intValue())));
/*  645 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201401, now_time.intValue()), 25.0D)));
/*  646 */       list.add(listdto19);
/*      */     } else {
/*  648 */       ListDTO listdto19 = new ListDTO();
/*  649 */       listdto19.setAaa036("122805");
/*  650 */       listdto19.setAae019(Double.valueOf(25.0D));
/*  651 */       listdto19.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  652 */       listdto19.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 25.0D)));
/*  653 */       list.add(listdto19);
/*      */     } 
/*  655 */     if (aic162t.longValue() < 201501L) {
/*  656 */       ListDTO listdto20 = new ListDTO();
/*  657 */       listdto20.setAaa036("121933");
/*  658 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  659 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  660 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), 20.0D)));
/*  661 */       list.add(listdto20);
/*      */     } else {
/*  663 */       ListDTO listdto20 = new ListDTO();
/*  664 */       listdto20.setAaa036("121933");
/*  665 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  666 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  667 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  668 */       list.add(listdto20);
/*      */     } 
/*  670 */     if (aic162t.longValue() < 201701L) {
/*  671 */       ListDTO listdto20 = new ListDTO();
/*  672 */       listdto20.setAaa036("121935");
/*  673 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  674 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/*  675 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), 20.0D)));
/*  676 */       list.add(listdto20);
/*      */     } else {
/*  678 */       ListDTO listdto20 = new ListDTO();
/*  679 */       listdto20.setAaa036("121935");
/*  680 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  681 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  682 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  683 */       list.add(listdto20);
/*      */     } 
/*  685 */     if (aic162t.longValue() < 201801L) {
/*  686 */       ListDTO listdto20 = new ListDTO();
/*  687 */       if (aac013.equals("2")) {
/*  688 */         listdto20.setAaa036("121937");
/*      */       } else {
/*  690 */         listdto20.setAaa036("121938");
/*      */       } 
/*      */       
/*  693 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  694 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/*  695 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), 20.0D)));
/*  696 */       list.add(listdto20);
/*      */     } else {
/*  698 */       ListDTO listdto20 = new ListDTO();
/*  699 */       if (aac013.equals("2")) {
/*  700 */         listdto20.setAaa036("121937");
/*      */       } else {
/*  702 */         listdto20.setAaa036("121938");
/*      */       } 
/*  704 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  705 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  706 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  707 */       list.add(listdto20);
/*      */     } 
/*  709 */     if (aic162t.longValue() < 201901L) {
/*  710 */       ListDTO listdto20 = new ListDTO();
/*  711 */       if (aac013.equals("2")) {
/*  712 */         listdto20.setAaa036("121939");
/*      */       } else {
/*  714 */         listdto20.setAaa036("121940");
/*      */       } 
/*      */       
/*  717 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  718 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/*  719 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), 20.0D)));
/*  720 */       list.add(listdto20);
/*      */     } else {
/*  722 */       ListDTO listdto20 = new ListDTO();
/*  723 */       if (aac013.equals("2")) {
/*  724 */         listdto20.setAaa036("121939");
/*      */       } else {
/*  726 */         listdto20.setAaa036("121940");
/*      */       } 
/*  728 */       listdto20.setAae019(Double.valueOf(20.0D));
/*  729 */       listdto20.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  730 */       listdto20.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), 20.0D)));
/*  731 */       list.add(listdto20);
/*      */     } 
/*  733 */     eic009 = Double.valueOf(0.0D);
/*  734 */     for (int i = 0; i < list.size(); i++) {
/*      */ 
/*      */       
/*  737 */       Query aa17Query = 
/*  738 */         HBUtil.getHBSession()
/*  739 */         .createQuery(
/*  740 */           "select t.aaa037 from Aa17 t where aae140='12' and aaa036=:aaa036");
/*  741 */       aa17Query.setString("aaa036", ((ListDTO)list.get(i)).getAaa036());
/*  742 */       String aaa037 = (String)aa17Query.uniqueResult();
/*  743 */       ((ListDTO)list.get(i)).setAaa037(aaa037);
/*  744 */       eic009 = Double.valueOf(eic009.doubleValue() + ((ListDTO)list.get(i)).getAae019().doubleValue());
/*      */     } 
/*  746 */     dto.setEic009(eic009);
/*  747 */     dto.setList(list);
/*  748 */     dto.setEac062(Integer.valueOf(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue())));
/*  749 */     dto.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(eae007.intValue(), now_time.intValue()), eic009.doubleValue())));
/*      */     
/*  751 */     return dto;
/*      */   }
/*      */   
/*      */   public void save(OldBenfitconfirmFormDTO benefitConfirmFormDTO) throws AppException {
/*  755 */     Long now_time = (new SysCal()).getPyym();
/*  756 */     List<ListDTO> list = new ArrayList<ListDTO>();
/*  757 */     JSONArray jList = JSONArray.fromObject(benefitConfirmFormDTO.getListData());
/*  758 */     for (int i = 0; i < jList.size(); i++) {
/*  759 */       JSONObject jo = jList.getJSONObject(i);
/*  760 */       ListDTO dto = new ListDTO();
/*  761 */       dto.setAaa036(jo.getString("aaa036"));
/*  762 */       dto.setAae019(Double.valueOf(jo.getDouble("aae019")));
/*  763 */       dto.setEac062(Integer.valueOf(jo.getString("eac062")));
/*  764 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  771 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20001", "2");
/*      */     
/*  773 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICN1");
/*      */     
/*  775 */     SysCal syscal = new SysCal();
/*  776 */     OldBenfitconfirmSaveDTO saveDTO = new OldBenfitconfirmSaveDTO();
/*  777 */     BeanUtil.propertyCopy(benefitConfirmFormDTO, saveDTO);
/*      */ 
/*      */     
/*  780 */     saveDTO.setAaz002(aaz002);
/*  781 */     saveDTO.setAaz308(aaz308);
/*  782 */     saveDTO.setAae002(syscal.getPyym());
/*  783 */     saveDTO.setAae199(benefitConfirmFormDTO.getAaz001());
/*  784 */     saveDTO.setAae140("12");
/*  785 */     saveDTO.setAaz159(Long.valueOf(0L));
/*      */ 
/*      */     
/*  788 */     saveDTO.setAae201(Long.valueOf(0L));
/*      */     
/*  790 */     if (saveDTO.getAac022() == null) {
/*  791 */       saveDTO.setAac022(Long.valueOf(0L));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  797 */     saveDTO.setAic165(Double.valueOf(0.0D));
/*  798 */     saveDTO.setEnc002(Double.valueOf(0.0D));
/*  799 */     saveDTO.setEnc003(Double.valueOf(0.0D));
/*  800 */     saveDTO.setEnc004(Double.valueOf(0.0D));
/*  801 */     saveDTO.setEnc005(Double.valueOf(0.0D));
/*  802 */     saveDTO.setEnc006(Double.valueOf(0.0D));
/*  803 */     saveDTO.setAic167(Double.valueOf(0.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  808 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  809 */     bs.setSavedto(saveDTO);
/*      */ 
/*      */     
/*  812 */     List<BenefitConfirmItemDTO> items = new ArrayList<BenefitConfirmItemDTO>();
/*      */ 
/*      */ 
/*      */     
/*  816 */     for (int k = 0; k < list.size(); k++) {
/*  817 */       BenefitConfirmItemDTO dto1 = new BenefitConfirmItemDTO();
/*  818 */       dto1.setAaz308(aaz308);
/*  819 */       dto1.setAaa036(((ListDTO)list.get(k)).getAaa036());
/*  820 */       dto1.setAae019(((ListDTO)list.get(k)).getAae019());
/*  821 */       items.add(dto1);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  826 */     bs.setItems(items);
/*      */     
/*  828 */     bs.save();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  834 */     if (saveDTO.getEac063() != null && saveDTO.getEac063().doubleValue() > 0.0D) {
/*      */       
/*  836 */       long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/*  837 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*      */       
/*  839 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  840 */       BeanUtil.propertyCopy(saveDTO, onceBenefitDTO);
/*  841 */       onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  842 */       onceBenefitDTO.setEae003("12");
/*  843 */       onceBenefitDTO.setAaz001(saveDTO.getAae199());
/*  844 */       onceBenefitDTO.setEac046(benefitConfirmFormDTO.getEac063());
/*  845 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*      */       
/*  847 */       Integer aa = null;
/*  848 */       aa = bs.findoldperson_record1(saveDTO.getAac001());
/*      */       
/*  850 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*  851 */       for (int j = 0; j < list.size(); j++) {
/*  852 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  853 */         onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  854 */         onceBenefitItemDTO.setAaa036(((ListDTO)list.get(j)).getAaa036());
/*  855 */         onceBenefitItemDTO.setAae019(((ListDTO)list.get(j)).getAae019());
/*  856 */         onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  857 */         onceBenefitItemDTO.setAae042(null);
/*  858 */         onceBenefitItemDTO.setEac062(benefitConfirmFormDTO.getEac062());
/*      */         
/*  860 */         onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(benefitConfirmFormDTO.getEac063().doubleValue(), benefitConfirmFormDTO.getEac062().longValue())));
/*  861 */         if (((ListDTO)list.get(j)).getAaa036().equals("120001") && 
/*  862 */           aa.intValue() == 1) {
/*  863 */           onceBenefitItemDTO.setAae041(syscal.getPyym());
/*  864 */           onceBenefitItemDTO.setEac062(new Long(0L));
/*  865 */           onceBenefitItemDTO.setEac063(Double.valueOf(0.0D));
/*      */         } 
/*      */ 
/*      */         
/*  869 */         if (((ListDTO)list.get(j)).getAaa036().equals("121933"))
/*      */         {
/*  871 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201501L) {
/*  872 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  873 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  874 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*  875 */           } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201501L) {
/*  876 */             onceBenefitItemDTO.setAae041(new Long(201501L));
/*  877 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201501, now_time.intValue())));
/*  878 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201501, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */           } 
/*      */         }
/*      */         
/*  882 */         if (((ListDTO)list.get(j)).getAaa036().equals("121935"))
/*      */         {
/*  884 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201701L) {
/*  885 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  886 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  887 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*  888 */           } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201701L) {
/*  889 */             onceBenefitItemDTO.setAae041(new Long(201701L));
/*  890 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201701, now_time.intValue())));
/*  891 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201701, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */           } 
/*      */         }
/*      */         
/*  895 */         if (((ListDTO)list.get(j)).getAaa036().equals("121937") || ((ListDTO)list.get(j)).getAaa036().equals("121938"))
/*      */         {
/*  897 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201801L) {
/*  898 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  899 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  900 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*  901 */           } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201801L) {
/*  902 */             onceBenefitItemDTO.setAae041(new Long(201801L));
/*  903 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201801, now_time.intValue())));
/*  904 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201801, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */           } 
/*      */         }
/*      */         
/*  908 */         if (((ListDTO)list.get(j)).getAaa036().equals("121939") || ((ListDTO)list.get(j)).getAaa036().equals("121940"))
/*      */         {
/*  910 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() >= 201901L) {
/*  911 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  912 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  913 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(Long.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*  914 */           } else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201901L) {
/*  915 */             onceBenefitItemDTO.setAae041(new Long(201901L));
/*  916 */             onceBenefitItemDTO.setEac062(Long.valueOf(DateUtil.monthsBetween(201901, now_time.intValue())));
/*  917 */             onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(DateUtil.monthsBetween(201901, now_time.intValue()), ((ListDTO)list.get(j)).getAae019().doubleValue())));
/*      */           } 
/*      */         }
/*      */         
/*  921 */         if (((ListDTO)list.get(j)).getAaa036().equals("121922")) {
/*  922 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/*  923 */             onceBenefitItemDTO.setAae041(new Long(201101L));
/*  924 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  925 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201101, now_time.intValue()))).longValue()));
/*      */           } else {
/*  927 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  928 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  929 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */           } 
/*      */         }
/*      */ 
/*      */         
/*  934 */         if (((ListDTO)list.get(j)).getAaa036().equals("121923")) {
/*  935 */           if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/*  936 */             onceBenefitItemDTO.setAae041(new Long(201101L));
/*  937 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  938 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201101, now_time.intValue()))).longValue()));
/*      */           } else {
/*  940 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  941 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  942 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  949 */         if (((ListDTO)list.get(j)).getAaa036().equals("122801")) {
/*  950 */           Ac01 ac01_1 = bs.foundsfz(benefitConfirmFormDTO.getAac001());
/*      */           
/*  952 */           if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < 201204L) {
/*  953 */             int begin = (80 + Integer.valueOf(ac01_1.getAac006().toString().substring(0, 4)).intValue()) * 100 + Integer.valueOf(ac01_1.getAac006().toString().substring(4, 6)).intValue();
/*  954 */             if (begin < 201104) {
/*  955 */               begin = 201104;
/*      */             }
/*  957 */             OnceBenefitItemDTO onceBenefitItemDTO_2011 = new OnceBenefitItemDTO();
/*  958 */             onceBenefitItemDTO_2011.setAaz308(Long.valueOf(one_benefit_aaz308));
/*  959 */             onceBenefitItemDTO_2011.setAaa036("122803");
/*  960 */             onceBenefitItemDTO_2011.setAae019(Double.valueOf(30.0D));
/*  961 */             onceBenefitItemDTO_2011.setAae041(new Long(begin));
/*  962 */             onceBenefitItemDTO_2011.setAae042(Long.valueOf(201203L));
/*  963 */             onceBenefitItemDTO_2011.setEac062(new Long(DateUtil.monthsBetween(begin, 201204)));
/*  964 */             onceBenefitItemDTO_2011.setEac063(Double.valueOf(30.0D * (new Long(DateUtil.monthsBetween(begin, 201204))).longValue()));
/*  965 */             onceBenefitList.add(onceBenefitItemDTO_2011);
/*      */           } 
/*  967 */           if ((80L + Long.valueOf(ac01_1.getAac006().toString().substring(0, 4)).longValue()) * 100L + Long.valueOf(ac01_1.getAac006().toString().substring(4, 6)).longValue() < (new SysCal()).getPyym().longValue()) {
/*  968 */             int begin = (80 + Integer.valueOf(ac01_1.getAac006().toString().substring(0, 4)).intValue()) * 100 + Integer.valueOf(ac01_1.getAac006().toString().substring(4, 6)).intValue();
/*  969 */             if (begin < 201204) {
/*  970 */               begin = 201204;
/*      */             }
/*  972 */             onceBenefitItemDTO.setAae041(Long.valueOf(begin));
/*  973 */             onceBenefitItemDTO.setEac062(Long.valueOf(onceBenefitItemDTO.getEac062().longValue() + (new Long(DateUtil.monthsBetween(begin, now_time.intValue()))).longValue()));
/*  974 */             onceBenefitItemDTO.setEac063(Double.valueOf(onceBenefitItemDTO.getEac063().doubleValue() + ((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(begin, now_time.intValue()))).longValue()));
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  982 */         if (((ListDTO)list.get(j)).getAaa036().equals("121924")) {
/*  983 */           Ac01 ac01_1 = bs.foundsfz(benefitConfirmFormDTO.getAac001());
/*  984 */           if (ac01_1.getAac007().longValue() == 1L) {
/*  985 */             if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201101L) {
/*  986 */               onceBenefitItemDTO.setAae041(new Long(201101L));
/*  987 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201101, now_time.intValue())));
/*  988 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201101, now_time.intValue()))).longValue()));
/*      */             } else {
/*  990 */               onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/*  991 */               onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/*  992 */               onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */             }
/*      */           
/*      */           }
/*  996 */           else if (Long.valueOf(benefitConfirmFormDTO.getEae007()).longValue() < 201206L) {
/*  997 */             onceBenefitItemDTO.setAae041(new Long(201206L));
/*  998 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201206, now_time.intValue())));
/*  999 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201206, now_time.intValue()))).longValue()));
/*      */           } else {
/* 1001 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1002 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1003 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1010 */         if (((ListDTO)list.get(j)).getAaa036().equals("122805")) {
/* 1011 */           if (Long.valueOf(String.valueOf(benefitConfirmFormDTO.getAic162().substring(0, 4)) + benefitConfirmFormDTO.getAic162().substring(5, 7)).longValue() < 201401L) {
/* 1012 */             onceBenefitItemDTO.setAae041(Long.valueOf(201401L));
/* 1013 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(201401, now_time.intValue())));
/* 1014 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(201401, now_time.intValue()))).longValue()));
/*      */           } else {
/* 1016 */             onceBenefitItemDTO.setAae041(Long.valueOf(benefitConfirmFormDTO.getEae007()));
/* 1017 */             onceBenefitItemDTO.setEac062(new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue())));
/* 1018 */             onceBenefitItemDTO.setEac063(Double.valueOf(((ListDTO)list.get(j)).getAae019().doubleValue() * (new Long(DateUtil.monthsBetween(Integer.valueOf(benefitConfirmFormDTO.getEae007()).intValue(), now_time.intValue()))).longValue()));
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1026 */         onceBenefitList.add(onceBenefitItemDTO);
/*      */       } 
/*      */ 
/*      */       
/* 1030 */       onceBenefitEventBS.setItems(onceBenefitList);
/* 1031 */       onceBenefitEventBS.save();
/*      */     } 
/*      */ 
/*      */     
/* 1035 */     AuditManager.addAudit(aaz002);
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
/* 1046 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1058 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*      */     
/* 1060 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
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
/* 1071 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/* 1072 */     return bs.takeBindingBankCard(aac001);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\oldbenfitconfirm\OldBenfitconfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
