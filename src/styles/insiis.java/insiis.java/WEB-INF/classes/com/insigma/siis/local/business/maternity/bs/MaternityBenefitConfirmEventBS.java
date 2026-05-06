/*      */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*      */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae10;
/*      */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*      */ import com.insigma.siis.local.business.maternity.bs.BeneficSelectItrmDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.CalcMaternityBenefitDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.CheckAreadyConfirmOutDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.CompanyInfoDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.MaternityBenefitConfirmDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.MaternityBenefitDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.SelectDTO;
/*      */ import com.insigma.siis.local.business.maternity.bs.dwysDTO;
/*      */ import com.insigma.siis.local.business.maternity.entity.Ma01;
/*      */ import com.insigma.siis.local.business.maternity.entity.Mc02;
/*      */ import com.insigma.siis.local.business.maternity.entity.Mc03;
/*      */ import com.insigma.siis.local.business.maternity.entity.Mc06;
/*      */ import com.insigma.siis.local.business.maternity.entity.Mc07;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ka05;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedicineDetailsDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc22;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*      */ import com.insigma.siis.local.common.IEvent;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.SQLException;
/*      */ import java.text.ParseException;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ public class MaternityBenefitConfirmEventBS implements IEvent {
/*      */   private MaternityBenefitConfirmDTO maternityBenefitConfirmDTO;
/*      */   
/*      */   public List<BeneficSelectItrmDTO> getItems1() {
/*   68 */     return this.items1;
/*      */   }
/*      */   private List<BenefitConfirmItemDTO> items; private List<BeneficSelectItrmDTO> items1;
/*      */   public void setItems1(List<BeneficSelectItrmDTO> items1) {
/*   72 */     this.items1 = items1;
/*      */   }
/*      */   
/*      */   public MaternityBenefitConfirmDTO getMaternityBenefitConfirmDTO() {
/*   76 */     return this.maternityBenefitConfirmDTO;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMaternityBenefitConfirmDTO(MaternityBenefitConfirmDTO maternityBenefitConfirmDTO) {
/*   81 */     this.maternityBenefitConfirmDTO = maternityBenefitConfirmDTO;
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
/*      */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/*   97 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*   99 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/*  100 */     Query query = session.createQuery(hql);
/*  101 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  102 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/*  103 */     if (ab01 == null) {
/*  104 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*      */     }
/*  106 */     dto.setAab001(ab01.getAab001());
/*  107 */     dto.setAab019(ab01.getAab019());
/*  108 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/*  109 */     query = session.createQuery(hql);
/*  110 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  111 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/*  112 */     if (ae10 == null) {
/*  113 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*      */     }
/*  115 */     dto.setAab004(ae10.getAab004());
/*  116 */     hql = "from Ab03 where aaz001=:aaz001 and aaz312='tcq001'";
/*  117 */     query = session.createQuery(hql);
/*  118 */     query.setLong("aaz001", dto.getAaz001().longValue());
/*  119 */     Ab03 ab03 = (Ab03)query.uniqueResult();
/*  120 */     if (ab03 != null)
/*      */     {
/*  122 */       dto.setAaz313(ab03.getAaz313());
/*      */     }
/*  124 */     return dto;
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
/*      */   public List<CheckAreadyConfirmOutDTO> checkAreadyConfirm(Long aac001) throws AppException {
/*  136 */     List<CheckAreadyConfirmOutDTO> checkAreadyConfirmOutList = new ArrayList<CheckAreadyConfirmOutDTO>();
/*  137 */     HBSession sess = HBUtil.getHBSession();
/*  138 */     String queryString = "from Mc02 where aac001 =:aac001 order by amc020 desc";
/*  139 */     Query query = sess.createQuery(queryString);
/*  140 */     query.setLong("aac001", aac001.longValue());
/*  141 */     List<Mc02> mc02List = query.list();
/*  142 */     for (int i = 0; i < mc02List.size(); i++) {
/*  143 */       CheckAreadyConfirmOutDTO checkAreadyConfirmOutDTO = new CheckAreadyConfirmOutDTO();
/*  144 */       Mc02 mc02 = mc02List.get(i);
/*  145 */       checkAreadyConfirmOutDTO.setAac001(aac001);
/*  146 */       checkAreadyConfirmOutDTO.setAmc020String(DateUtil.formatDate(
/*  147 */             mc02.getAmc020()));
/*  148 */       checkAreadyConfirmOutDTO.setAmc026Name(CodeManager.getValueByCode(
/*  149 */             "AMC026", mc02.getAmc026()));
/*      */       
/*  151 */       checkAreadyConfirmOutList.add(checkAreadyConfirmOutDTO);
/*      */     } 
/*  153 */     return checkAreadyConfirmOutList;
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
/*      */   public CalcMaternityBenefitDTO selectBenefit(Long aac001, String amc020) throws AppException {
/*  168 */     CalcMaternityBenefitDTO calcMaternityBenefitDTO = new CalcMaternityBenefitDTO();
/*  169 */     Long maternityTime = Long.valueOf(DateUtil.getYM(amc020).intValue());
/*  170 */     List<SelectDTO> selectList = new ArrayList<SelectDTO>();
/*  171 */     HBSession sess = HBUtil.getHBSession();
/*  172 */     String amc024 = "400003";
/*  173 */     String query1 = "from Ma01 where aaa036=:amc024 and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)";
/*  174 */     Query query2 = sess.createQuery(query1);
/*  175 */     query2.setString("amc024", amc024);
/*  176 */     query2.setLong("maternityTime", maternityTime.longValue());
/*  177 */     List<Ma01> list1 = query2.list();
/*  178 */     if (list1.size() <= 0) {
/*  179 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*      */     }
/*  181 */     for (int j = 0; j < list1.size(); j++) {
/*  182 */       Ma01 ma = list1.get(j);
/*  183 */       SelectDTO selectDTO = new SelectDTO();
/*  184 */       selectDTO.setAmc029(ma.getAmc026());
/*  185 */       selectDTO.setBenefit(ma.getEae010());
/*  186 */       selectList.add(selectDTO);
/*      */     } 
/*  188 */     calcMaternityBenefitDTO.setSelectList(selectList);
/*  189 */     return calcMaternityBenefitDTO;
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
/*      */   
/*      */   public CalcMaternityBenefitDTO calcMaternityBenefit(Long aac001, String amc026, String amc024, Long amc028, Double emc001, String sum, String amc020, String amc030, String aaz313, String ekb020) throws AppException {
/*      */     try {
/*  212 */       Double.valueOf(ekb020);
/*  213 */     } catch (Exception e) {
/*  214 */       throw new AppException("璇疯緭鍏ユ纭殑閲戦," + e);
/*      */     } 
/*      */     
/*  217 */     CalcMaternityBenefitDTO calcMaternityBenefitDTO = new CalcMaternityBenefitDTO();
/*  218 */     List<MaternityBenefitDTO> benefitList = new ArrayList<MaternityBenefitDTO>();
/*  219 */     HBSession sess = HBUtil.getHBSession();
/*  220 */     if (amc030.equals("1")) {
/*  221 */       Long long_ = Long.valueOf(DateUtil.getYM(amc020).intValue());
/*  222 */       String eae012 = DateUtil.dateToCompactString(DateUtil.addMonths(DateUtil.parseDate(amc020), -1));
/*  223 */       String eae012Num = eae012.substring(4, 6);
/*  224 */       String queryString = "from Ma01 where amc026=:amc026 and (amc028=:amc028 or amc028 is null) and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)and eae012 like '%" + eae012Num + "%'";
/*  225 */       Query query = sess.createQuery(queryString);
/*  226 */       query.setString("amc026", amc026);
/*  227 */       query.setLong("amc028", amc028.longValue());
/*  228 */       query.setLong("maternityTime", long_.longValue());
/*  229 */       List<Ma01> list = query.list();
/*  230 */       if (list.size() <= 0) {
/*  231 */         throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*      */       }
/*  233 */       for (int j = 0; j < list.size(); j++) {
/*  234 */         Ma01 ma01 = list.get(j);
/*  235 */         if (ma01.getAae041().longValue() > 10L) {
/*  236 */           if (ma01.getEae011().equals("0")) {
/*  237 */             Double localavg = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("01", long_));
/*  238 */             MaternityBenefitDTO maternityBenefitDTO = new MaternityBenefitDTO();
/*  239 */             maternityBenefitDTO.setAaa036(ma01.getAaa036());
/*      */             
/*  241 */             maternityBenefitDTO.setAaa036Name(getAaa036Name(ma01.getAaa036()));
/*      */ 
/*      */             
/*  244 */             maternityBenefitDTO.setBenefit(Double.valueOf(Math.ceil(Arith.mul(ma01.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D))) * 10.0D / 10.0D));
/*  245 */           } else if (ma01.getEae011().equals("1")) {
/*  246 */             MaternityBenefitDTO maternityBenefitDTO = new MaternityBenefitDTO();
/*  247 */             maternityBenefitDTO.setAaa036(ma01.getAaa036());
/*      */             
/*  249 */             maternityBenefitDTO.setAaa036Name(getAaa036Name(ma01.getAaa036()));
/*      */ 
/*      */             
/*  252 */             maternityBenefitDTO.setBenefit(Double.valueOf(Math.ceil(Arith.mul(ma01.getEae010().doubleValue(), emc001.doubleValue()) * 10.0D) / 10.0D));
/*  253 */             benefitList.add(maternityBenefitDTO);
/*  254 */           } else if (ma01.getEae011().equals("2")) {
/*  255 */             MaternityBenefitDTO maternityBenefitDTO = new MaternityBenefitDTO();
/*  256 */             maternityBenefitDTO.setAaa036(ma01.getAaa036());
/*      */             
/*  258 */             maternityBenefitDTO.setAaa036Name(getAaa036Name(ma01.getAaa036()));
/*  259 */             maternityBenefitDTO.setBenefit(ma01.getEae010());
/*  260 */             benefitList.add(maternityBenefitDTO);
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  267 */     Long maternityTime = Long.valueOf(DateUtil.getYM(amc020).intValue());
/*  268 */     String query1 = "from Ma01 where amc026=:amc024 and aae041<=:maternityTime and (:maternityTime<=aae042 or aae042 is null)";
/*  269 */     Query query2 = sess.createQuery(query1);
/*  270 */     query2.setString("amc024", amc024);
/*  271 */     query2.setLong("maternityTime", maternityTime.longValue());
/*  272 */     List<Ma01> list1 = query2.list();
/*  273 */     if (list1.size() <= 0) {
/*  274 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勫緟閬囦俊鎭紒");
/*      */     }
/*  276 */     for (int i = 0; i < list1.size(); i++) {
/*  277 */       Ma01 ma = list1.get(i);
/*  278 */       MaternityBenefitDTO maternityBenefitDTO1 = new MaternityBenefitDTO();
/*  279 */       maternityBenefitDTO1.setAaa036(ma.getAaa036());
/*      */       
/*  281 */       maternityBenefitDTO1.setAaa036Name(getAaa036Name(ma.getAaa036()));
/*  282 */       maternityBenefitDTO1.setBenefit(ma.getEae010());
/*  283 */       maternityBenefitDTO1.setBenefit2(ma.getEae010());
/*  284 */       benefitList.add(maternityBenefitDTO1);
/*      */     } 
/*      */     
/*  287 */     Double sumBenefit = new Double(0.0D);
/*  288 */     Double sum1 = new Double(sum);
/*  289 */     if (sum1.doubleValue() > 0.0D) {
/*  290 */       MaternityBenefitDTO maternityBenefitDTO2 = new MaternityBenefitDTO();
/*  291 */       maternityBenefitDTO2.setAaa036("400003");
/*      */       
/*  293 */       maternityBenefitDTO2.setAaa036Name(getAaa036Name("400003"));
/*  294 */       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/*  295 */       Date date = null;
/*      */       try {
/*  297 */         date = sdf.parse(amc020);
/*  298 */       } catch (ParseException e) {
/*      */         
/*  300 */         e.printStackTrace();
/*      */       } 
/*  302 */       sdf = new SimpleDateFormat("yyyyMMdd");
/*  303 */       int sj = Integer.parseInt(sdf.format(date));
/*  304 */       if (sj < 20151101) {
/*  305 */         maternityBenefitDTO2.setBenefit(sum1);
/*      */       } else {
/*      */         
/*  308 */         maternityBenefitDTO2.setBenefit(Double.valueOf(sum1.doubleValue() / 2.0D));
/*      */       } 
/*  310 */       benefitList.add(maternityBenefitDTO2);
/*      */     } 
/*  312 */     if (Double.valueOf(ekb020).doubleValue() > 0.0D) {
/*  313 */       MaternityBenefitDTO maternityBenefitDTO2 = new MaternityBenefitDTO();
/*  314 */       maternityBenefitDTO2.setAaa036("400005");
/*  315 */       maternityBenefitDTO2.setAaa036Name(getAaa036Name("400005"));
/*  316 */       maternityBenefitDTO2.setBenefit(Double.valueOf(Double.valueOf(ekb020).doubleValue() * -1.0D));
/*  317 */       benefitList.add(maternityBenefitDTO2);
/*      */     } 
/*  319 */     calcMaternityBenefitDTO.setBenefitList(benefitList);
/*      */ 
/*      */     
/*  322 */     if (aaz313.equals("1")) {
/*  323 */       for (int j = 0; j < benefitList.size(); j++) {
/*  324 */         if (!((MaternityBenefitDTO)benefitList.get(j)).getAaa036().equals("400001")) {
/*  325 */           sumBenefit = Double.valueOf(Arith.add(sumBenefit.doubleValue(), ((MaternityBenefitDTO)benefitList.get(j)).getBenefit().doubleValue()));
/*      */         }
/*      */       }
/*      */     
/*      */     } else {
/*      */       
/*  331 */       for (int j = 0; j < benefitList.size(); j++) {
/*  332 */         sumBenefit = Double.valueOf(Arith.add(sumBenefit.doubleValue(), ((MaternityBenefitDTO)benefitList.get(j)).getBenefit().doubleValue()));
/*      */       }
/*      */     } 
/*      */     
/*  336 */     calcMaternityBenefitDTO.setSumBenefit(sumBenefit);
/*      */     
/*  338 */     return calcMaternityBenefitDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getAaa036Name(String aaa036) {
/*  349 */     HBSession sess = HBUtil.getHBSession();
/*  350 */     String aaa036Name = "";
/*  351 */     Query query = sess.createQuery("from Aa17  where aaa036 =:aaa036");
/*  352 */     query.setString("aaa036", aaa036);
/*  353 */     if (!query.list().isEmpty()) {
/*  354 */       Aa17 aa17 = query.list().get(0);
/*  355 */       aaa036Name = aa17.getAaa037();
/*      */     } 
/*  357 */     return aaa036Name;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object save() throws AppException {
/*  367 */     Connection conn = HBUtil.getHBSession().connection();
/*      */     
/*      */     try {
/*  370 */       CallableStatement proc = conn.prepareCall("{ call Sim_Medpublic_2020.p_Checkorgstatus(?,?,?,?) }");
/*      */       
/*  372 */       proc.setLong(1, this.maternityBenefitConfirmDTO.getAac001().longValue());
/*  373 */       SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");
/*  374 */       proc.setLong(2, Long.valueOf(sdf1.format(this.maternityBenefitConfirmDTO.getAmc020())).longValue());
/*  375 */       proc.registerOutParameter(3, 4);
/*  376 */       proc.registerOutParameter(4, 12);
/*  377 */       proc.execute();
/*  378 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/*  379 */       if (retcode.intValue() < 0) {
/*  380 */         throw new AppException(proc.getString(4));
/*      */       }
/*  382 */     } catch (SQLException e) {
/*  383 */       e.printStackTrace();
/*      */     } 
/*      */     
/*  386 */     Double sum1 = new Double(0.0D);
/*  387 */     Double sum2 = new Double(0.0D);
/*  388 */     Mc02 mc02 = new Mc02();
/*  389 */     BeanUtil.propertyCopy(this.maternityBenefitConfirmDTO, mc02);
/*  390 */     mc02.setAka107("2");
/*  391 */     HBSession sess = HBUtil.getHBSession();
/*  392 */     sess.save(mc02);
/*  393 */     sess.flush();
/*      */     
/*  395 */     for (int i = 0; i < this.items1.size(); i++) {
/*  396 */       BeneficSelectItrmDTO dto1 = this.items1.get(i);
/*  397 */       Mc03 mc03 = new Mc03();
/*  398 */       mc03.setAae019(dto1.getAae019());
/*  399 */       mc03.setAaz308(dto1.getAaz308());
/*  400 */       mc03.setAaz317(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ317"))));
/*  401 */       mc03.setAmc029(dto1.getAmc029());
/*  402 */       sess.save(mc03);
/*      */     } 
/*      */     
/*  405 */     Ac72 ac72 = new Ac72();
/*  406 */     BeanUtil.propertyCopy(this.maternityBenefitConfirmDTO, ac72);
/*  407 */     sess.save(ac72);
/*      */     
/*  409 */     for (int j = 0; j < this.items.size(); j++) {
/*  410 */       BenefitConfirmItemDTO dto = this.items.get(j);
/*  411 */       Ac73Id id = new Ac73Id();
/*  412 */       id.setAaz308(dto.getAaz308());
/*  413 */       id.setAaa036(dto.getAaa036());
/*  414 */       Ac73 ac73 = new Ac73();
/*  415 */       ac73.setId(id);
/*  416 */       ac73.setAae019(dto.getAae019());
/*  417 */       sess.save(ac73);
/*      */     } 
/*      */ 
/*      */     
/*  421 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  422 */     Long ymd = Long.valueOf(sdf.format(HBUtil.getSysdate()));
/*      */     
/*  424 */     String hql = "from Mc07 a where a.maz062<=" + ymd + " and a.maz063>=" + 
/*  425 */       ymd;
/*  426 */     Query query = sess.createQuery(hql);
/*  427 */     List<Mc07> list = query.list();
/*  428 */     Long aae002 = ((Mc07)list.get(0)).getAae002();
/*      */ 
/*      */ 
/*      */     
/*  432 */     Query query2 = sess.createQuery("from Mc06 a where a.aaz308=:aaz308")
/*  433 */       .setLong("aaz308", this.maternityBenefitConfirmDTO.getAaz308().longValue());
/*  434 */     List<Mc06> list2 = query2.list();
/*  435 */     if (list2.size() > 0) {
/*  436 */       throw new AppException("宸插瓨鍦ㄦ嫧浠樺崟鍙凤紒");
/*      */     }
/*  438 */     Mc06 mc06 = new Mc06();
/*  439 */     mc06.setEmc004(Long.valueOf(HBUtil.getSequence("SQ_EMC004")));
/*  440 */     mc06.setAaz308(this.maternityBenefitConfirmDTO.getAaz308());
/*  441 */     mc06.setAae002(aae002);
/*  442 */     Query query3 = sess.createQuery(
/*  443 */         "from Mc06 a where a.aae002=:aae002 order by a.emc005")
/*  444 */       .setLong("aae002", aae002.longValue());
/*  445 */     List<Mc06> list3 = query3.list();
/*  446 */     if (list3.size() == 0) {
/*  447 */       mc06.setEmc005(Long.valueOf(10001L));
/*      */     } else {
/*  449 */       mc06.setEmc005(Long.valueOf(((Mc06)list3.get(list3.size() - 1)).getEmc005().longValue() + 1L));
/*      */     } 
/*  451 */     sess.save(mc06);
/*      */ 
/*      */ 
/*      */     
/*  455 */     SysCal syscal = new SysCal();
/*  456 */     this.maternityBenefitConfirmDTO.setAaz217(Long.valueOf(Long.parseLong(
/*  457 */             HBUtil.getSequence("SQ_AAZ217"))));
/*  458 */     this.maternityBenefitConfirmDTO.setAaz218(Long.valueOf(Long.parseLong(
/*  459 */             HBUtil.getSequence("SQ_AAZ218"))));
/*  460 */     this.maternityBenefitConfirmDTO.setAaz216(Long.valueOf(Long.parseLong(
/*  461 */             HBUtil.getSequence("SQ_AAZ216"))));
/*  462 */     JSONArray jList = JSONArray.fromObject(this.maternityBenefitConfirmDTO
/*  463 */         .getBenefitList2Data());
/*  464 */     for (int k = 0; k < jList.size(); k++) {
/*  465 */       JSONObject jObj = jList.getJSONObject(k);
/*  466 */       if (!jObj.getString("aka020").equals("")) {
/*  467 */         Kc22 kc22 = new Kc22();
/*  468 */         kc22.setAaz216(new Long(0L));
/*  469 */         kc22.setEke054(Long.valueOf(syscal.getPyym().longValue() / 100L));
/*  470 */         kc22.setAke005(jObj.getString("ake001"));
/*  471 */         kc22.setAke006(jObj.getString("aka020"));
/*  472 */         kc22.setAka063(jObj.getString("aka063"));
/*  473 */         kc22.setAka065(jObj.getString("aka065"));
/*  474 */         kc22.setAke003(jObj.getString("ake003"));
/*  475 */         kc22.setAka070(jObj.getString("aka070"));
/*  476 */         kc22.setAka067(jObj.getString("aka052"));
/*  477 */         kc22.setAka074(jObj.getString("aka074"));
/*  478 */         kc22.setAka068(Double.valueOf(jObj.getDouble("aka068")));
/*  479 */         kc22.setAkc226(Double.valueOf(jObj.getDouble("akc226")));
/*  480 */         kc22.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/*  481 */         sum1 = Double.valueOf(sum1.doubleValue() + jObj.getDouble("aae019"));
/*  482 */         kc22.setAka069(Double.valueOf(jObj.getDouble("aka069")));
/*  483 */         kc22.setAkc228(Double.valueOf(jObj.getDouble("akc228")));
/*  484 */         sum2 = Double.valueOf(sum2.doubleValue() + jObj.getDouble("akc228"));
/*  485 */         kc22.setEke022(new Double(0.0D));
/*  486 */         kc22.setAkc268(new Double(0.0D));
/*  487 */         kc22.setEke010(new Long(0L));
/*  488 */         kc22.setEke044(new Double(0.0D));
/*  489 */         kc22.setAaz210(new Long(0L));
/*  490 */         kc22.setAaz217(this.maternityBenefitConfirmDTO.getAaz217());
/*  491 */         kc22.setAac001(this.maternityBenefitConfirmDTO.getAac001());
/*  492 */         kc22.setAaz107(new Long(0L));
/*  493 */         kc22.setAaz218(this.maternityBenefitConfirmDTO.getAaz218());
/*  494 */         kc22.setAke007(DateUtil.sysDateToNum());
/*  495 */         kc22.setAae283(new Long(1L));
/*  496 */         kc22.setEkz007("1");
/*  497 */         kc22.setAaz213(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ213"))));
/*  498 */         kc22.setEke057(new Long(k));
/*  499 */         kc22.setAkb020("0");
/*  500 */         kc22.setEke063("1");
/*  501 */         kc22.setAke001(jObj.getString("ake001"));
/*  502 */         kc22.setEke056(new Double(1.0D));
/*  503 */         kc22.setAae013(jObj.getString("aae013"));
/*  504 */         sess.save(kc22);
/*      */       } 
/*      */     } 
/*      */     
/*  508 */     OrgInfoPublicBS opBS = new OrgInfoPublicBS();
/*      */     
/*  510 */     Kc25 kc25 = new Kc25();
/*  511 */     BeanUtil.propertyCopy(this.maternityBenefitConfirmDTO, kc25);
/*  512 */     kc25.setAab019(
/*  513 */         opBS.getInfoByAaz001(this.maternityBenefitConfirmDTO.getAaz001()).getAab019());
/*  514 */     kc25.setAaa027("0");
/*  515 */     kc25.setAka130("52");
/*  516 */     kc25.setAaz159(new Long(0L));
/*  517 */     kc25.setAaz107(new Long(0L));
/*  518 */     kc25.setAae283(new Long(1L));
/*  519 */     kc25.setAka030("1");
/*  520 */     kc25.setAae140("40");
/*  521 */     kc25.setEae020("40");
/*  522 */     kc25.setAkc021("70");
/*  523 */     kc25.setAae030(DateUtil.sysDateToNum());
/*  524 */     kc25.setAae031(DateUtil.sysDateToNum());
/*  525 */     kc25.setAkc194(syscal.getSysdate());
/*  526 */     kc25.setEke054(Long.valueOf(syscal.getPyym().longValue() / 100L));
/*  527 */     kc25.setAke010(DateUtil.sysDateToNum());
/*  528 */     kc25.setAkc264(sum1);
/*  529 */     kc25.setEke060(new Double(0.0D));
/*  530 */     kc25.setAkc253(sum2);
/*  531 */     kc25.setElc006(new Double(0.0D));
/*  532 */     kc25.setAkb081(new Double(0.0D));
/*  533 */     kc25.setAka151(new Double(0.0D));
/*  534 */     kc25.setEke018(new Double(0.0D));
/*  535 */     kc25.setEke019(new Double(0.0D));
/*  536 */     kc25.setEke020(new Double(0.0D));
/*  537 */     kc25.setAke034(new Double(0.0D));
/*  538 */     kc25.setAke038(new Double(0.0D));
/*  539 */     kc25.setAke036(new Double(0.0D));
/*  540 */     kc25.setAke039(new Double(0.0D));
/*  541 */     kc25.setAke029(new Double(0.0D));
/*  542 */     kc25.setAke035(new Double(0.0D));
/*  543 */     kc25.setAke026(new Double(0.0D));
/*  544 */     kc25.setEke024(new Double(0.0D));
/*  545 */     kc25.setAke043(new Double(0.0D));
/*  546 */     kc25.setAke032(new Double(0.0D));
/*  547 */     kc25.setAle001(Double.valueOf(sum1.doubleValue() - sum2.doubleValue()));
/*  548 */     kc25.setElc007(Double.valueOf(sum1.doubleValue() - sum2.doubleValue()));
/*  549 */     kc25.setAje001(new Double(0.0D));
/*  550 */     kc25.setAme001(new Double(0.0D));
/*  551 */     kc25.setEke045(new Double(0.0D));
/*  552 */     kc25.setEke046(new Double(0.0D));
/*  553 */     kc25.setEke048(new Double(0.0D));
/*  554 */     kc25.setEke049(new Double(0.0D));
/*  555 */     kc25.setEkb065(new Double(0.0D));
/*  556 */     kc25.setEkb066(sum2);
/*  557 */     kc25.setAkb067(sum2);
/*  558 */     kc25.setAka077("0");
/*  559 */     sess.save(kc25);
/*      */     
/*  561 */     Kc29 kc29 = new Kc29();
/*  562 */     BeanUtil.propertyCopy(this.maternityBenefitConfirmDTO, kc29);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  573 */     kc29.setEke131(syscal.getSysdate());
/*  574 */     kc29.setAaz107(new Long(0L));
/*  575 */     kc29.setAkc196(this.maternityBenefitConfirmDTO.getAmc024());
/*      */     
/*  577 */     kc29.setEaz002("0");
/*  578 */     sess.save(kc29);
/*  579 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void load(Long aaz308) throws AppException {
/*  588 */     this.maternityBenefitConfirmDTO = new MaternityBenefitConfirmDTO();
/*  589 */     this.maternityBenefitConfirmDTO.setAaz308(aaz308);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/*  597 */     HBSession sess = HBUtil.getHBSession();
/*  598 */     String sql1 = " From Kc25 where aaz308=" + 
/*  599 */       this.maternityBenefitConfirmDTO.getAaz308();
/*  600 */     Query query1 = sess.createQuery(sql1);
/*  601 */     Kc25 kc25 = (Kc25)query1.uniqueResult();
/*  602 */     String sql = "From Kc29 b where b.aaz217=" + kc25.getAaz217();
/*  603 */     Query query = sess.createQuery(sql);
/*  604 */     Kc29 kc29 = (Kc29)query.uniqueResult();
/*  605 */     kc29.setEaz002("1");
/*  606 */     kc29.setAae016("1");
/*  607 */     kc29.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  608 */     kc29.setEaz004(HBUtil.getSysdate());
/*  609 */     kc29.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  610 */     kc29.setAae015(HBUtil.getSysdate());
/*  611 */     sess.update(kc29);
/*      */   }
/*      */   
/*      */   public List<BenefitConfirmItemDTO> getItems() {
/*  615 */     return this.items;
/*      */   }
/*      */   
/*      */   public void setItems(List<BenefitConfirmItemDTO> items) {
/*  619 */     this.items = items;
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
/*      */   public boolean checkInsureSixMonth(Long aac001, String amc020) throws AppException {
/*  633 */     HBSession sess = HBUtil.getHBSession();
/*  634 */     PropertyAlterDTO propertydto = null;
/*  635 */     Long Date = Long.valueOf(Long.parseLong(amc020.replace("-", "").substring(0, 4)));
/*  636 */     if (Date.longValue() > 2019L) {
/*  637 */       propertydto = getZM(aac001);
/*      */     } else {
/*      */       
/*  640 */       propertydto = getZM_2019(aac001);
/*      */     } 
/*  642 */     Query query = null;
/*  643 */     if (propertydto.getEab014().equals("8")) {
/*  644 */       query = sess
/*  645 */         .createQuery("Select Min(a.aac033) From Ac02 a Where a.aac001=:aac001 And a.aae140='20' And a.aac008='1'");
/*  646 */       query.setLong("aac001", aac001.longValue());
/*      */     } else {
/*  648 */       query = sess
/*  649 */         .createQuery("Select Min(a.aac033) From Ac02 a Where a.aac001=:aac001 And a.aae140='40' And a.aac008='1'");
/*  650 */       query.setLong("aac001", aac001.longValue());
/*      */     } 
/*  652 */     List<Long> list = query.list();
/*      */ 
/*      */     
/*  655 */     if (list.isEmpty()) {
/*  656 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濈敓鑲蹭繚闄?);
/*      */     }
/*  658 */     Long aac033 = list.get(0);
/*      */     
/*  660 */     if (aac033 == null) {
/*  661 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濈敓鑲蹭繚闄?);
/*      */     }
/*      */     
/*  664 */     if (aac033.toString().length() == 6) {
/*  665 */       int lastMonth = DateUtil.getYM(amc020).intValue();
/*  666 */       if (DateUtil.addMonths(aac033.intValue(), 12) > lastMonth)
/*      */       {
/*  668 */         return false;
/*      */       }
/*  670 */       return true;
/*      */     } 
/*  672 */     Long lastDate = 
/*  673 */       DateUtil.strDateToNum1(amc020);
/*  674 */     int insMonth = Integer.valueOf(aac033.toString().substring(0, 6)).intValue();
/*      */     
/*  676 */     int insMonth_12 = DateUtil.addMonths(insMonth, 12) * 100 + 
/*  677 */       Integer.valueOf(aac033.toString().substring(6, 8)).intValue();
/*  678 */     if (insMonth_12 > lastDate.intValue())
/*      */     {
/*  680 */       return false;
/*      */     }
/*  682 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public Long DateStringLong(String date) {
/*  687 */     String[] str = date.split("-");
/*  688 */     String ymd = "";
/*  689 */     for (int i = 0; i < str.length; i++) {
/*  690 */       ymd = String.valueOf(ymd) + str[i];
/*      */     }
/*  692 */     return Long.valueOf(Long.parseLong(ymd));
/*      */   }
/*      */   public boolean checkOneYear(Long aac001, String amc020) {
/*  695 */     HBSession sess = HBUtil.getHBSession();
/*  696 */     Query query = sess.createQuery("Select count(*) From Ac43 a Where a.aac001=:aac001 And a.eac002='0' and a.aae140='10' and a.aae078='1' and a.aae003>:min and a.aae003<=:max ");
/*  697 */     query.setLong("aac001", aac001.longValue());
/*  698 */     Long max = Long.valueOf(DateStringLong(amc020).longValue() / 100L);
/*  699 */     Long min = Long.valueOf(max.longValue() - 100L);
/*  700 */     query.setLong("min", min.longValue());
/*  701 */     query.setLong("max", max.longValue());
/*  702 */     List<Long> list = query.list();
/*  703 */     if (list != null && ((Long)list.get(0)).longValue() >= 12L) {
/*  704 */       return true;
/*      */     }
/*  706 */     return false;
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
/*      */   public MedicineDetailsDTO getMedicineById(ExpenseItemDTO eiDTO) throws AppException {
/*  719 */     MedicineDetailsDTO detailsDTO = new MedicineDetailsDTO();
/*  720 */     eiDTO.setAaz217(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ217"))));
/*      */     
/*  722 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  724 */     Query query = sess.createQuery("from Ka03 a where a.ake001='" + 
/*  725 */         eiDTO.getAke001() + "'");
/*  726 */     List<Ka03> Ka03Lst = query.list();
/*  727 */     eiDTO.getAke001();
/*      */     
/*  729 */     if (Ka03Lst.size() != 0) {
/*  730 */       Ka03 ka03 = Ka03Lst.get(0);
/*  731 */       BeanUtil.propertyCopy(ka03, detailsDTO);
/*  732 */       detailsDTO.setAka068(ka03.getAka068());
/*  733 */       detailsDTO.setAka052(ka03.getAka052());
/*  734 */       detailsDTO.setAke004(ka03.getAke004());
/*  735 */       detailsDTO.setAaz231(ka03.getAaz231());
/*  736 */       detailsDTO.setAka063(ka03.getAka063());
/*  737 */       detailsDTO.setAke003(ka03.getAke003());
/*  738 */       detailsDTO.setAke003(ka03.getAke001());
/*      */     } else {
/*  740 */       Query query2 = sess.createQuery("from Ka02 a where a.ake001='" + 
/*  741 */           eiDTO.getAke001() + "'");
/*  742 */       List<Ka02> Ka02Lst = query2.list();
/*  743 */       if (Ka02Lst.size() != 0) {
/*  744 */         Ka02 ka02 = Ka02Lst.get(0);
/*  745 */         BeanUtil.propertyCopy(ka02, detailsDTO);
/*  746 */         detailsDTO.setAka068(ka02.getAka068());
/*  747 */         detailsDTO.setAka074(ka02.getAka074());
/*  748 */         detailsDTO.setAka052(ka02.getAka052());
/*  749 */         detailsDTO.setAke004(ka02.getAke004());
/*  750 */         detailsDTO.setAka070(ka02.getAka070());
/*  751 */         detailsDTO.setAaz231(ka02.getAaz231());
/*  752 */         detailsDTO.setAka063(ka02.getAka063());
/*  753 */         detailsDTO.setAke003(ka02.getAke003());
/*      */         
/*  755 */         detailsDTO.setAke001(ka02.getAke001());
/*      */       }
/*  757 */       else if (eiDTO.getAke001().length() < 3) {
/*  758 */         String c = eiDTO.getAke001().trim();
/*  759 */         Query query5 = sess
/*  760 */           .createQuery("from Ka05 a where a.eka007='" + c + 
/*  761 */             "'");
/*  762 */         List<Ka05> Ka05Lst = query5.list();
/*  763 */         Ka05 ka05 = Ka05Lst.get(0);
/*      */         
/*  765 */         BeanUtil.propertyCopy(ka05, detailsDTO);
/*  766 */         detailsDTO.setAaz231(ka05.getEka034());
/*  767 */         detailsDTO.setAka063(ka05.getAka063());
/*  768 */         detailsDTO.setAke003(ka05.getAke003());
/*      */         
/*  770 */         detailsDTO.setAke001(ka05.getEka007());
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/*  776 */       CallableStatement proc = sess.connection().prepareCall(
/*  777 */           "{? = call ORAFGETDJXE(?,?,?,?)}");
/*  778 */       proc.setString(2, eiDTO.getAke001());
/*  779 */       proc.setString(3, "70");
/*      */ 
/*      */       
/*  782 */       Date date = new Date();
/*  783 */       Date sqlDate = new Date(date.getTime());
/*      */ 
/*      */       
/*  786 */       proc.setDate(4, sqlDate);
/*  787 */       proc.setString(5, "1");
/*  788 */       proc.registerOutParameter(1, 8);
/*  789 */       proc.execute();
/*  790 */       Double xe = Double.valueOf(proc.getDouble(1));
/*  791 */       detailsDTO.setDjxe(xe);
/*  792 */     } catch (SQLException e) {
/*  793 */       e.printStackTrace();
/*      */     } 
/*      */     
/*      */     try {
/*  797 */       CallableStatement cs = sess.connection().prepareCall(
/*  798 */           "{? = call ORAFGETZFBLCENTER(?,?,?,?,?,?,?,?,? )}");
/*      */       
/*  800 */       cs.setString(2, "40");
/*      */       
/*  802 */       cs.setString(3, "70");
/*  803 */       cs.setString(4, eiDTO.getAka130());
/*  804 */       cs.setString(5, eiDTO.getJbbm());
/*  805 */       cs.setString(6, detailsDTO.getAke003());
/*  806 */       cs.setString(7, detailsDTO.getAke001());
/*  807 */       cs.registerOutParameter(1, 8);
/*  808 */       cs.registerOutParameter(8, 8);
/*  809 */       cs.registerOutParameter(9, 12);
/*  810 */       cs.registerOutParameter(10, 12);
/*  811 */       cs.execute();
/*      */       
/*  813 */       Double zfbl = Double.valueOf(cs.getDouble(8));
/*  814 */       detailsDTO.setAka065(cs.getString(9));
/*      */       
/*  816 */       detailsDTO.setAka069(zfbl);
/*  817 */     } catch (SQLException e) {
/*  818 */       e.printStackTrace();
/*      */     } 
/*  820 */     return detailsDTO;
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
/*      */   public Double get12AveragePay(Long aac001, String amc020, Long aaz001, Long aae003) throws AppException {
/*  833 */     HBSession session = HBUtil.getHBSession();
/*  834 */     Double salary = Double.valueOf(0.0D);
/*  835 */     if (DateUtil.getYM(amc020).intValue() < 201107) {
/*      */       
/*  837 */       PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  838 */       salary = Double.valueOf(personnelCollectBS.getSomePayFee(aac001, aae003));
/*  839 */     } else if (DateUtil.getYM(amc020).intValue() < 202001) {
/*  840 */       CommonQueryBS query = new CommonQueryBS();
/*  841 */       query.setConnection(session.connection());
/*  842 */       String sql = "select a.eaa023 from Ma02 a where a.aaz001=" + 
/*  843 */         aaz001 + 
/*  844 */         " and a.eaa021 = (select max(b.eaa021) from Ma02 b where b.aaz001=" + 
/*  845 */         aaz001 + " and b.eaa021 <=" + 
/*  846 */         DateUtil.getYM(amc020).intValue() + ")";
/*  847 */       query.setQuerySQL(sql);
/*  848 */       Vector<?> vector = query.query();
/*  849 */       Iterator<?> iterator = vector.iterator();
/*  850 */       if (iterator.hasNext()) {
/*  851 */         HashMap tmp = (HashMap)iterator.next();
/*  852 */         salary = Double.valueOf(tmp.get("eaa023").toString());
/*      */       } 
/*  854 */       if (salary == null || salary.doubleValue() == 0.0D) {
/*      */         
/*  856 */         salary = Double.valueOf(0.0D);
/*  857 */         int begin = DateUtil.getYM(amc020).intValue() / 100 * 100 + 1;
/*  858 */         query = new CommonQueryBS();
/*  859 */         query.setConnection(session.connection());
/*  860 */         sql = "select round(nvl(sum(aic020),0)/nvl(sum(eac003),1),2) salary from Ac43 a where a.aaz001=" + 
/*  861 */           aaz001 + 
/*  862 */           "  and a.aae140 in ('10','11') and a.aae003>=" + 
/*  863 */           begin + 
/*  864 */           " and a.aae003<=" + 
/*  865 */           DateUtil.getYM(amc020).intValue();
/*  866 */         query.setQuerySQL(sql);
/*  867 */         vector = query.query();
/*  868 */         iterator = vector.iterator();
/*  869 */         if (iterator.hasNext()) {
/*  870 */           HashMap tmp = (HashMap)iterator.next();
/*  871 */           salary = Double.valueOf(tmp.get("salary").toString());
/*      */         } 
/*  873 */         if (salary == null || salary.doubleValue() == 0.0D) {
/*  874 */           query = new CommonQueryBS();
/*  875 */           query.setConnection(session.connection());
/*  876 */           sql = "select round(nvl(sum(aic020),0)/nvl(sum(eac003),1),2) salary from Ac43 a where a.aaz001=" + 
/*  877 */             aaz001 + 
/*  878 */             "  and a.aae140 in ('20') and a.aae003>=" + 
/*  879 */             begin + 
/*  880 */             " and a.aae003<=" + 
/*  881 */             DateUtil.getYM(amc020).intValue();
/*  882 */           query.setQuerySQL(sql);
/*  883 */           vector = query.query();
/*  884 */           iterator = vector.iterator();
/*  885 */           if (iterator.hasNext()) {
/*  886 */             HashMap tmp = (HashMap)iterator.next();
/*  887 */             salary = Double.valueOf(tmp.get("salary").toString());
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } else {
/*  892 */       CommonQueryBS query = new CommonQueryBS();
/*  893 */       query.setConnection(session.connection());
/*  894 */       String sql = "SELECT aaz001,sum(EAC003) eac033 FROM ac43 WHERE aae140 ='20' and aac001=" + aac001 + " and aae003 between sbp_public.f_Add_Month(" + DateUtil.getYM(amc020).intValue() + ", -11) and sbp_public.f_Add_Month(" + DateUtil.getYM(amc020).intValue() + ", -1)  group by aaz001";
/*  895 */       query.setQuerySQL(sql);
/*  896 */       Vector<?> vector = query.query();
/*  897 */       Iterator<?> iterator = vector.iterator();
/*  898 */       List<dwysDTO> list = new ArrayList<dwysDTO>();
/*      */       
/*  900 */       if (iterator.hasNext()) {
/*  901 */         while (iterator.hasNext()) {
/*  902 */           HashMap tmp = (HashMap)iterator.next();
/*  903 */           dwysDTO dto = new dwysDTO();
/*  904 */           CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  905 */           list.add(dto);
/*      */         } 
/*      */       }
/*      */       
/*  909 */       Long aaz001_1 = Long.valueOf(0L);
/*  910 */       CommonQueryBS query2 = new CommonQueryBS();
/*  911 */       query2.setConnection(session.connection());
/*  912 */       String sql2 = "SELECT max(aaz001) aaz001 FROM ac43 WHERE aae140 ='20' and aac001=" + aac001 + " and aae003 ='" + DateUtil.getYM(amc020).intValue() + "' group by aaz001";
/*  913 */       query2.setQuerySQL(sql2);
/*  914 */       Vector<?> vector2 = query2.query();
/*  915 */       Iterator<?> iterator2 = vector2.iterator();
/*  916 */       if (iterator2.hasNext()) {
/*  917 */         while (iterator2.hasNext()) {
/*  918 */           HashMap tmp = (HashMap)iterator2.next();
/*  919 */           aaz001_1 = Long.valueOf(tmp.get("aaz001").toString());
/*      */         } 
/*      */       } else {
/*  922 */         aaz001_1 = aaz001;
/*      */       } 
/*      */       
/*  925 */       double month = 0.0D;
/*  926 */       if (list.size() > 0) {
/*  927 */         for (int i = 0; i < list.size(); i++) {
/*  928 */           PropertyAlterDTO propertydto = getPersonInfotoo(((dwysDTO)list.get(i)).getAaz001());
/*  929 */           if (!propertydto.getEab014().equals("8"))
/*      */           {
/*      */             
/*  932 */             month += ((dwysDTO)list.get(i)).getEac033().longValue();
/*      */           }
/*      */         } 
/*  935 */         PropertyAlterDTO propertydto1 = getPersonInfotoo(aaz001_1);
/*  936 */         if (!propertydto1.getEab014().equals("8"))
/*      */         {
/*      */           
/*  939 */           month++;
/*      */         }
/*      */       } 
/*  942 */       CommonQueryBS query1 = new CommonQueryBS();
/*  943 */       query1.setConnection(session.connection());
/*  944 */       String sql1 = "select a.eaa023 from Ma02 a where a.aaz001=" + 
/*  945 */         aaz001_1 + 
/*  946 */         " and a.eaa021 = (select max(b.eaa021) from Ma02 b where b.aaz001=" + 
/*  947 */         aaz001_1 + " and b.eaa021 <=" + 
/*  948 */         DateUtil.getYM(amc020).intValue() + ")";
/*  949 */       query1.setQuerySQL(sql1);
/*  950 */       Vector<?> vector1 = query1.query();
/*  951 */       Iterator<?> iterator1 = vector1.iterator();
/*  952 */       if (iterator1.hasNext()) {
/*  953 */         HashMap tmp = (HashMap)iterator1.next();
/*  954 */         double eaa023 = Double.valueOf(tmp.get("eaa023").toString()).doubleValue();
/*  955 */         salary = Double.valueOf(Math.round(eaa023 * month / 12.0D * 100.0D) * 0.01D);
/*      */       } 
/*      */       
/*  958 */       if (salary == null || salary.doubleValue() == 0.0D) {
/*      */         
/*  960 */         salary = Double.valueOf(0.0D);
/*  961 */         int begin = DateUtil.getYM(amc020).intValue() / 100 * 100 + 1;
/*  962 */         query = new CommonQueryBS();
/*  963 */         query.setConnection(session.connection());
/*  964 */         sql = "select round(nvl(sum(aic020),0)/nvl(sum(eac003),1),2) salary from Ac43 a where a.aaz001=" + 
/*  965 */           aaz001 + 
/*  966 */           "  and a.aae140 in ('10','11') and a.aae003>=" + 
/*  967 */           begin + 
/*  968 */           " and a.aae003<=" + 
/*  969 */           DateUtil.getYM(amc020).intValue() + 
/*  970 */           " and a.aaz001 not in (select aaz001 from ab01 where eab014='8') ";
/*  971 */         query.setQuerySQL(sql);
/*  972 */         vector = query.query();
/*  973 */         iterator = vector.iterator();
/*  974 */         if (iterator.hasNext()) {
/*  975 */           HashMap tmp = (HashMap)iterator.next();
/*  976 */           salary = Double.valueOf(tmp.get("salary").toString());
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  997 */         if (salary == null || salary.doubleValue() == 0.0D) {
/*      */           
/*  999 */           HBSession sess = HBUtil.getHBSession();
/*      */           try {
/* 1001 */             CallableStatement cs = sess.connection().prepareCall("{call p_getsalary(?,?,?,?,?,?,?)}");
/* 1002 */             cs.setLong(1, aac001.longValue());
/* 1003 */             cs.setString(2, amc020);
/* 1004 */             cs.setLong(3, aaz001.longValue());
/* 1005 */             cs.setLong(4, aae003.longValue());
/* 1006 */             cs.registerOutParameter(5, 8);
/* 1007 */             cs.registerOutParameter(6, 4);
/* 1008 */             cs.registerOutParameter(7, 12);
/* 1009 */             cs.execute();
/* 1010 */             Integer ret = Integer.valueOf(cs.getInt(6));
/* 1011 */             if (ret.intValue() == 0) {
/* 1012 */               salary = Double.valueOf(cs.getDouble(5));
/*      */             }
/* 1014 */           } catch (SQLException e) {
/*      */             
/* 1016 */             e.printStackTrace();
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1026 */     return salary;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PropertyAlterDTO getPersonInfotoo(Long aaz001) throws AppException {
/* 1032 */     StringBuffer sql = new StringBuffer();
/* 1033 */     sql
/* 1034 */       .append("select eab014 from ab01 where aaz001=" + aaz001);
/* 1035 */     HBSession sess = HBUtil.getHBSession();
/* 1036 */     CommonQueryBS query = new CommonQueryBS();
/* 1037 */     query.setConnection(sess.connection());
/* 1038 */     query.setQuerySQL(sql.toString());
/* 1039 */     Vector<?> vector = query.query();
/* 1040 */     Iterator<?> iterator = vector.iterator();
/* 1041 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/* 1042 */     while (iterator.hasNext()) {
/* 1043 */       HashMap tmp = (HashMap)iterator.next();
/* 1044 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */     } 
/* 1046 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public PropertyAlterDTO getZM(Long aac001) throws AppException {
/* 1051 */     StringBuffer sql = new StringBuffer();
/* 1052 */     sql.append("SELECT eab014 FROM ab01 WHERE aaz001 in (SELECT aaz001 FROM ac20 WHERE aae140=20 and aac001=" + aac001 + ")");
/* 1053 */     HBSession sess = HBUtil.getHBSession();
/* 1054 */     CommonQueryBS query = new CommonQueryBS();
/* 1055 */     query.setConnection(sess.connection());
/* 1056 */     query.setQuerySQL(sql.toString());
/* 1057 */     Vector<?> vector = query.query();
/* 1058 */     Iterator<?> iterator = vector.iterator();
/* 1059 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/* 1060 */     while (iterator.hasNext()) {
/* 1061 */       HashMap tmp = (HashMap)iterator.next();
/* 1062 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */     } 
/* 1064 */     return dto;
/*      */   }
/*      */ 
/*      */   
/*      */   public PropertyAlterDTO getZM_2019(Long aac001) throws AppException {
/* 1069 */     StringBuffer sql = new StringBuffer();
/* 1070 */     sql.append("SELECT eab014 FROM ab01 WHERE aaz001 in (SELECT aaz001 FROM ac20 WHERE aae140='40' and aac001=" + aac001 + ")");
/* 1071 */     HBSession sess = HBUtil.getHBSession();
/* 1072 */     CommonQueryBS query = new CommonQueryBS();
/* 1073 */     query.setConnection(sess.connection());
/* 1074 */     query.setQuerySQL(sql.toString());
/* 1075 */     Vector<?> vector = query.query();
/* 1076 */     Iterator<?> iterator = vector.iterator();
/* 1077 */     PropertyAlterDTO dto = new PropertyAlterDTO();
/* 1078 */     while (iterator.hasNext()) {
/* 1079 */       HashMap tmp = (HashMap)iterator.next();
/* 1080 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*      */     } 
/* 1082 */     return dto;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\MaternityBenefitConfirmEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
