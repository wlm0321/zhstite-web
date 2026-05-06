/*      */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Dybz;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.entity.Kcz6;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf06;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.AllocateDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseItemDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedFundPaySectionDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseInfoDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.RetCodeDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc01;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci1;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci2;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci3;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci4;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci5;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci6;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci7;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kci8;
/*      */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcia;
/*      */ import com.insigma.siis.local.business.medicalmgmt.task.tasktable.TaskTableBS;
/*      */ import com.insigma.siis.local.module.medicalmgmt.expenseentry.ExpenseEntryDTO;
/*      */ import com.insigma.siis.local.module.medicalmgmt.reimburseexpense.ywslInfoReturnDto;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.sql.Connection;
/*      */ import java.sql.Date;
/*      */ import java.sql.SQLException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Vector;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ReiExpEventBS
/*      */   extends BSSupport
/*      */ {
/*      */   private ExpenseItemDTO eiDTO;
/*      */   private MedReiRegInfDTO mrriDTO;
/*      */   private AllocateDTO aeDTO;
/*      */   
/*      */   public ExpenseItemDTO getEiDTO() {
/*   68 */     return this.eiDTO;
/*      */   }
/*      */   public void setEiDTO(ExpenseItemDTO eiDTO) {
/*   71 */     this.eiDTO = eiDTO;
/*      */   }
/*      */   
/*      */   public MedReiRegInfDTO getMrriDTO() {
/*   75 */     return this.mrriDTO;
/*      */   }
/*      */   
/*      */   public void setMrriDTO(MedReiRegInfDTO mrriDTO) {
/*   79 */     this.mrriDTO = mrriDTO;
/*      */   }
/*      */   
/*      */   public AllocateDTO getAeDTO() {
/*   83 */     return this.aeDTO;
/*      */   }
/*      */   
/*      */   public void setAeDTO(AllocateDTO aeDTO) {
/*   87 */     this.aeDTO = aeDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/*   97 */     HBSession sess = HBUtil.getHBSession();
/*   98 */     Iterator<?> iterator = sess
/*   99 */       .createQuery("select distinct a.akf001,a.akf002 from Kf06 a ").iterate();
/*  100 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  101 */     while (iterator.hasNext()) {
/*      */       
/*  103 */       Object[] tmp = (Object[])iterator.next();
/*  104 */       String aka035 = (String)tmp[0];
/*  105 */       String eke070 = (String)tmp[1];
/*  106 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/*  107 */       dto.setKey(aka035);
/*  108 */       dto.setValue(eke070.toString());
/*  109 */       keyLst.add(dto);
/*      */     } 
/*  111 */     return keyLst;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO> getAaz267KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/*  116 */     HBSession sess = HBUtil.getHBSession();
/*  117 */     if (oiDTO.getAka130().equals("23")) {
/*  118 */       Iterator<?> iterator1 = sess
/*  119 */         .createQuery("select distinct a.aaz267,a.aaz267 from Kc41 a where a.aka083='32' and (a.aka084!='1' or a.aka084 is null) and (a.aae031 is null or a.aae031 >=:aae031) and a.aac001=" + oiDTO.getAac001()).setLong("aae031", DateUtil.sysDateToNum().longValue()).iterate();
/*  120 */       List<KeyAndValueDTO> list = new ArrayList<KeyAndValueDTO>();
/*  121 */       while (iterator1.hasNext()) {
/*      */         
/*  123 */         Object[] tmp = (Object[])iterator1.next();
/*  124 */         Long aka035 = (Long)tmp[0];
/*  125 */         Long eke070 = (Long)tmp[1];
/*  126 */         KeyAndValueDTO dto = new KeyAndValueDTO();
/*  127 */         dto.setKey(aka035);
/*  128 */         dto.setValue(eke070.toString());
/*  129 */         list.add(dto);
/*      */       } 
/*  131 */       return list;
/*      */     } 
/*  133 */     Iterator<?> iterator = sess
/*  134 */       .createQuery("select distinct a.aaz267,a.aaz267 from Kc41 a where a.aka083='46' and (a.aka084!='1' or a.aka084 is null)  and a.aac001=" + oiDTO.getAac001()).iterate();
/*  135 */     List<KeyAndValueDTO> keyLst = new ArrayList<KeyAndValueDTO>();
/*  136 */     while (iterator.hasNext()) {
/*      */       
/*  138 */       Object[] tmp = (Object[])iterator.next();
/*  139 */       Long aka035 = (Long)tmp[0];
/*  140 */       Long eke070 = (Long)tmp[1];
/*  141 */       KeyAndValueDTO dto = new KeyAndValueDTO();
/*  142 */       dto.setKey(aka035);
/*  143 */       dto.setValue(eke070.toString());
/*  144 */       keyLst.add(dto);
/*      */     } 
/*  146 */     return keyLst;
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
/*      */   public MedReiRegInfDTO queryQualification(MedReiRegInfDTO mrriDTO) throws AppException {
/*  158 */     String flag = "";
/*  159 */     if (mrriDTO.getFlag().equals("53")) {
/*  160 */       mrriDTO.setFlag("25");
/*  161 */       flag = "53";
/*      */     } 
/*  163 */     Long aac001 = mrriDTO.getAac001();
/*  164 */     HBSession sess = HBUtil.getHBSession();
/*  165 */     mrriDTO.setTxbz("0");
/*  166 */     Long aae030dto = DateUtil.strDateToNum(mrriDTO.getAae030());
/*  167 */     Long aae031dto = DateUtil.strDateToNum(mrriDTO.getAae031());
/*  168 */     String s = " Select akc021,substr(aae030,0,6) aae030,nvl(substr(aae031,0,6),999999) aae0311, nvl(sbp_public.f_Add_Month(substr(aae031,0,6),1),99999999) aae031 From Kc51  Where aae100='1' and Aac001 =" + 
/*      */       
/*  170 */       mrriDTO.getAac001() + 
/*  171 */       "\tAnd (( Aae030 <=" + aae030dto + " And " + aae030dto + " <=nvl(Aae031,'99999999'))" + 
/*  172 */       "\t  or ( Aae030 <=" + aae031dto + " And " + aae031dto + " <=nvl(Aae031,'99999999'))" + 
/*  173 */       "\t  or ( aae030>=" + aae030dto + " And aae031 <= " + aae031dto + " ))";
/*  174 */     if (mrriDTO.getFlag().equals("0")) {
/*  175 */       if (DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4)).longValue() < 2011L) {
/*  176 */         s = String.valueOf(s) + " and eae020 in ('20','24')";
/*      */       } else {
/*  178 */         s = String.valueOf(s) + " and eae020 in ('20','24','29')";
/*      */       }
/*      */     
/*  181 */     } else if (mrriDTO.getFlag().equals("1")) {
/*  182 */       s = String.valueOf(s) + " and eae020 = '29' ";
/*      */     }
/*  184 */     else if (mrriDTO.getFlag().equals("25")) {
/*  185 */       s = String.valueOf(s) + " and eae020 = '25' ";
/*      */     } else {
/*      */       
/*  188 */       s = String.valueOf(s) + " and eae020 = '27' ";
/*      */     } 
/*  190 */     s = String.valueOf(s) + " order by eae020,aae030 ";
/*  191 */     CommonQueryBS query = new CommonQueryBS();
/*  192 */     query.setConnection(sess.connection());
/*  193 */     query.setQuerySQL(s);
/*  194 */     Vector<?> vector = query.query();
/*  195 */     Iterator<?> iterator = vector.iterator();
/*  196 */     String akc021 = "";
/*  197 */     Long aae030 = Long.valueOf(0L);
/*  198 */     Long aae031 = Long.valueOf(0L);
/*  199 */     Long aae0311 = Long.valueOf(0L);
/*  200 */     mrriDTO.setYldyflag("1");
/*  201 */     if (iterator.hasNext()) {
/*  202 */       while (iterator.hasNext()) {
/*  203 */         HashMap hashMap = (HashMap)iterator.next();
/*  204 */         if (akc021.equals("")) {
/*  205 */           akc021 = hashMap.get("akc021").toString();
/*  206 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  207 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  208 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*  209 */           if (aae030.longValue() > Long.valueOf(aae030dto.toString().substring(0, 6)).longValue()) {
/*  210 */             mrriDTO.setYldyflag("0");
/*      */           }
/*      */           continue;
/*      */         } 
/*  214 */         if (akc021.equals(hashMap.get("akc021").toString()) && aae031.longValue() - Long.valueOf(hashMap.get("aae030").toString()).longValue() == 0L) {
/*  215 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  216 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  217 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*      */           continue;
/*      */         } 
/*  220 */         mrriDTO.setYldyflag("0");
/*      */       } 
/*      */ 
/*      */       
/*  224 */       if (aae0311.longValue() < Long.valueOf(aae031dto.toString().substring(0, 6)).longValue()) {
/*  225 */         mrriDTO.setYldyflag("0");
/*      */       }
/*      */     } else {
/*      */       
/*  229 */       mrriDTO.setYldyflag("0");
/*      */     } 
/*      */     
/*  232 */     mrriDTO.setBlackflag("0");
/*  233 */     String sql = "select eaz025,sbp_public.f_Get_Codeview('EAZ025',eaz025) eaz025s from Kc53 where aac001=" + mrriDTO.getAac001() + " and eaz026='1' " + 
/*  234 */       " and to_char(eaa033,'yyyymmdd')<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  235 */       " and to_char(eaa034,'yyyymmdd')>" + DateUtil.strDateToNum(mrriDTO.getAae030());
/*  236 */     CommonQueryBS blackquery = new CommonQueryBS();
/*  237 */     blackquery.setConnection(sess.connection());
/*  238 */     blackquery.setQuerySQL(sql);
/*  239 */     Vector<?> blackvector = blackquery.query();
/*  240 */     Iterator<?> blackiterator = blackvector.iterator();
/*  241 */     if (blackiterator.hasNext()) {
/*  242 */       HashMap hashMap = (HashMap)blackiterator.next();
/*  243 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  244 */       dto.setKey(hashMap.get("eaz025").toString());
/*  245 */       dto.setValue(hashMap.get("eaz025s").toString());
/*  246 */       mrriDTO.setKydto(dto);
/*      */     } 
/*      */     
/*  249 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*      */     try {
/*  251 */       tmp = MedicalCommonBS.getQualification(aac001, DateUtil.parseDate(mrriDTO.getAae031()));
/*  252 */     } catch (Exception e) {
/*  253 */       throw new AppException("璇ヤ汉鍛樺湪褰撳墠灏辫瘖鏃堕棿娈典笉浜彈鐩稿簲鍖荤枟寰呴亣");
/*      */     } 
/*  255 */     mrriDTO.setAaa103(CodeManager.getValueByCode("AKC021", (String)tmp.get(Integer.valueOf(2))));
/*  256 */     mrriDTO.setAkc021((String)tmp.get(Integer.valueOf(2)));
/*  257 */     mrriDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*  258 */     if (flag.equals("53")) {
/*  259 */       mrriDTO.setEae020("25");
/*  260 */       mrriDTO.setAkc021("99");
/*      */     } 
/*      */     
/*  263 */     Long aae030pd = DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4));
/*  264 */     String eae020pd = mrriDTO.getEae020();
/*  265 */     if (mrriDTO.getFlag().equals("0")) {
/*  266 */       if (aae030pd.longValue() < 2011L) {
/*  267 */         if (eae020pd.equals("20") || eae020pd.equals("24")) {
/*  268 */           mrriDTO.setFlagjbyl("1");
/*      */         }
/*      */       }
/*  271 */       else if (eae020pd.equals("20") || eae020pd.equals("24") || eae020pd.equals("29")) {
/*  272 */         mrriDTO.setFlagjbyl("1");
/*      */       } 
/*      */     }
/*  275 */     if (mrriDTO.getFlag().equals("1") && 
/*  276 */       mrriDTO.getEae020().equals("29")) {
/*  277 */       mrriDTO.setFlagdt("1");
/*      */     }
/*      */     
/*  280 */     if (mrriDTO.getFlag().equals("2") && eae020pd.equals("27")) {
/*  281 */       mrriDTO.setFlaglbf("1");
/*      */     }
/*  283 */     if (mrriDTO.getFlag().equals("25") && eae020pd.equals("25")) {
/*  284 */       mrriDTO.setFlagjbyl("1");
/*      */     }
/*      */     
/*  287 */     String fzch = "select * from kk05 k,ac20ac25 a where k.aaz001=a.aaz001 and a.aac001=" + aac001 + " and a.aae140='20' and a.aac031='1' " + 
/*  288 */       " and k.aae035<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  289 */       " and nvl(k.aae036,99999999)>" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  290 */       " And Exists(Select 1 From kc51 b Where b.Aac001 = a.Aac001 And b.Aae100 = '1' " + 
/*  291 */       " And (b.Akc021 like '1%' or b.akc021 in ('22', '27', '28', '36', '82', '87', '88', '92', '97', '98')) " + 
/*  292 */       " And " + DateUtil.strDateToNum(mrriDTO.getAae030()) + " between b.aae030 and nvl(b.aae031, 99999999))";
/*  293 */     CommonQueryBS fzchquery = new CommonQueryBS();
/*  294 */     fzchquery.setConnection(sess.connection());
/*  295 */     fzchquery.setQuerySQL(fzch);
/*  296 */     Vector<?> fzchvector = fzchquery.query();
/*  297 */     Iterator<?> fzchiterator = fzchvector.iterator();
/*  298 */     if (fzchiterator.hasNext()) {
/*  299 */       mrriDTO.setBlackflag("3");
/*      */     }
/*  301 */     return mrriDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MedReiRegInfDTO queryQualification1(MedReiRegInfDTO mrriDTO) throws AppException {
/*  311 */     Long aac001 = mrriDTO.getAac001();
/*  312 */     HBSession sess = HBUtil.getHBSession();
/*  313 */     mrriDTO.setTxbz("0");
/*  314 */     Long aae030dto = DateUtil.strDateToNum(mrriDTO.getAae030());
/*  315 */     Long aae031dto = DateUtil.strDateToNum(mrriDTO.getAae031());
/*  316 */     String s = " Select akc021,substr(aae030,0,6) aae030,nvl(substr(aae031,0,6),999999) aae0311, nvl(sbp_public.f_Add_Month(substr(aae031,0,6),1),99999999) aae031 From Kc51  Where aae100='1' and Aac001 =" + 
/*      */       
/*  318 */       mrriDTO.getAac001() + 
/*  319 */       "\tAnd (( Aae030 <=" + aae030dto + " And " + aae030dto + " <=nvl(Aae031,'99999999'))" + 
/*  320 */       "\t  or ( Aae030 <=" + aae031dto + " And " + aae031dto + " <=nvl(Aae031,'99999999'))" + 
/*  321 */       "\t  or ( aae030>=" + aae030dto + " And aae031 <= " + aae031dto + " ))";
/*  322 */     if (mrriDTO.getFlag().equals("0")) {
/*  323 */       if (DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4)).longValue() < 2011L) {
/*  324 */         s = String.valueOf(s) + " and eae020 in ('20','24','27')";
/*      */       } else {
/*  326 */         s = String.valueOf(s) + " and eae020 in ('20','24','27','29')";
/*      */       }
/*      */     
/*  329 */     } else if (mrriDTO.getFlag().equals("25")) {
/*  330 */       s = String.valueOf(s) + " and eae020 = '25' ";
/*      */     } else {
/*      */       
/*  333 */       s = String.valueOf(s) + " and eae020 = '29' ";
/*      */     } 
/*  335 */     s = String.valueOf(s) + " order by eae020,aae030 ";
/*  336 */     CommonQueryBS query = new CommonQueryBS();
/*  337 */     query.setConnection(sess.connection());
/*  338 */     query.setQuerySQL(s);
/*  339 */     Vector<?> vector = query.query();
/*  340 */     Iterator<?> iterator = vector.iterator();
/*  341 */     String akc021 = "";
/*  342 */     Long aae030 = Long.valueOf(0L);
/*  343 */     Long aae031 = Long.valueOf(0L);
/*  344 */     Long aae0311 = Long.valueOf(0L);
/*  345 */     mrriDTO.setYldyflag("1");
/*  346 */     if (iterator.hasNext()) {
/*  347 */       while (iterator.hasNext()) {
/*  348 */         HashMap hashMap = (HashMap)iterator.next();
/*  349 */         if (akc021.equals("")) {
/*  350 */           akc021 = hashMap.get("akc021").toString();
/*  351 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  352 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  353 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*  354 */           if (aae030.longValue() > Long.valueOf(aae030dto.toString().substring(0, 6)).longValue()) {
/*  355 */             mrriDTO.setYldyflag("0");
/*      */           }
/*      */           continue;
/*      */         } 
/*  359 */         if (akc021.equals(hashMap.get("akc021").toString()) && aae031.longValue() - Long.valueOf(hashMap.get("aae030").toString()).longValue() == 0L) {
/*  360 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  361 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  362 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*      */           continue;
/*      */         } 
/*  365 */         mrriDTO.setYldyflag("0");
/*      */       } 
/*      */ 
/*      */       
/*  369 */       if (aae0311.longValue() < Long.valueOf(aae031dto.toString().substring(0, 6)).longValue()) {
/*  370 */         mrriDTO.setYldyflag("0");
/*      */       }
/*      */     } else {
/*      */       
/*  374 */       mrriDTO.setYldyflag("0");
/*      */     } 
/*      */     
/*  377 */     mrriDTO.setBlackflag("0");
/*  378 */     String sql = "select eaz025,sbp_public.f_Get_Codeview('EAZ025',eaz025) eaz025s from Kc53 where aac001=" + mrriDTO.getAac001() + " and eaz026='1' " + 
/*  379 */       " and to_char(eaa033,'yyyymmdd')<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  380 */       " and to_char(eaa034,'yyyymmdd')>" + DateUtil.strDateToNum(mrriDTO.getAae030());
/*  381 */     CommonQueryBS blackquery = new CommonQueryBS();
/*  382 */     blackquery.setConnection(sess.connection());
/*  383 */     blackquery.setQuerySQL(sql);
/*  384 */     Vector<?> blackvector = blackquery.query();
/*  385 */     Iterator<?> blackiterator = blackvector.iterator();
/*  386 */     if (blackiterator.hasNext()) {
/*  387 */       HashMap hashMap = (HashMap)blackiterator.next();
/*  388 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  389 */       dto.setKey(hashMap.get("eaz025").toString());
/*  390 */       dto.setValue(hashMap.get("eaz025s").toString());
/*  391 */       mrriDTO.setKydto(dto);
/*      */     } 
/*      */     
/*  394 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*      */     try {
/*  396 */       tmp = MedicalCommonBS.getQualification(aac001, DateUtil.parseDate(mrriDTO.getAae031()));
/*  397 */     } catch (Exception e) {
/*  398 */       throw new AppException("璇ヤ汉鍛樺湪褰撳墠灏辫瘖鏃堕棿娈典笉浜彈鐩稿簲鍖荤枟寰呴亣");
/*      */     } 
/*  400 */     mrriDTO.setAaa103(CodeManager.getValueByCode("AKC021", (String)tmp.get(Integer.valueOf(2))));
/*  401 */     mrriDTO.setAkc021((String)tmp.get(Integer.valueOf(2)));
/*  402 */     mrriDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*      */     
/*  404 */     Long aae030pd = DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4));
/*  405 */     String eae020pd = mrriDTO.getEae020();
/*  406 */     if (mrriDTO.getFlag().equals("0")) {
/*  407 */       if (aae030pd.longValue() < 2011L) {
/*  408 */         if (eae020pd.equals("20") || eae020pd.equals("24") || eae020pd.equals("27")) {
/*  409 */           mrriDTO.setFlagjbyl("1");
/*      */         }
/*      */       }
/*  412 */       else if (eae020pd.equals("20") || eae020pd.equals("24") || eae020pd.equals("27") || eae020pd.equals("29")) {
/*  413 */         mrriDTO.setFlagjbyl("1");
/*      */       } 
/*      */     }
/*  416 */     if (mrriDTO.getFlag().equals("1") && 
/*  417 */       mrriDTO.getEae020().equals("29")) {
/*  418 */       mrriDTO.setFlagdt("1");
/*      */     }
/*      */     
/*  421 */     if (mrriDTO.getFlag().equals("2") && eae020pd.equals("27")) {
/*  422 */       mrriDTO.setFlaglbf("1");
/*      */     }
/*  424 */     if (mrriDTO.getFlag().equals("25") && eae020pd.equals("25")) {
/*  425 */       mrriDTO.setFlagjbyl("1");
/*      */     }
/*      */     
/*  428 */     String fzch = "select * from kk05 k,ac20ac25 a where k.aaz001=a.aaz001 and a.aac001=" + aac001 + " and a.aae140='20' and a.aac031='1' " + 
/*  429 */       " and k.aae035<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  430 */       " and nvl(k.aae036,99999999)>" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  431 */       " And Exists(Select 1 From kc51 b Where b.Aac001 = a.Aac001 And b.Aae100 = '1' " + 
/*  432 */       " And b.Akc021 like '1%' " + 
/*  433 */       " And " + DateUtil.strDateToNum(mrriDTO.getAae030()) + " between b.aae030 and nvl(b.aae031, 99999999))";
/*  434 */     CommonQueryBS fzchquery = new CommonQueryBS();
/*  435 */     fzchquery.setConnection(sess.connection());
/*  436 */     fzchquery.setQuerySQL(fzch);
/*  437 */     Vector<?> fzchvector = fzchquery.query();
/*  438 */     Iterator<?> fzchiterator = fzchvector.iterator();
/*  439 */     if (fzchiterator.hasNext()) {
/*  440 */       mrriDTO.setBlackflag("3");
/*      */     }
/*  442 */     return mrriDTO;
/*      */   }
/*      */ 
/*      */   
/*      */   public MedReiRegInfDTO queryQualification2(MedReiRegInfDTO mrriDTO) throws AppException {
/*      */     Long aae030pd;
/*      */     String eae020pd, fzch;
/*      */     CommonQueryBS fzchquery;
/*      */     Vector<?> fzchvector;
/*      */     Iterator<?> fzchiterator;
/*  452 */     Long aac001 = mrriDTO.getAac001();
/*  453 */     HBSession sess = HBUtil.getHBSession();
/*  454 */     mrriDTO.setTxbz("0");
/*  455 */     Long aae030dto = DateUtil.strDateToNum(mrriDTO.getAae030());
/*  456 */     Long aae031dto = DateUtil.strDateToNum(mrriDTO.getAae031());
/*  457 */     String s = " Select akc021,substr(aae030,0,6) aae030,nvl(substr(aae031,0,6),999999) aae0311, nvl(sbp_public.f_Add_Month(substr(aae031,0,6),1),99999999) aae031 From Kc51  Where aae100='1' and Aac001 =" + 
/*      */       
/*  459 */       mrriDTO.getAac001() + 
/*  460 */       "\tAnd (( Aae030 <=" + aae030dto + " And " + aae030dto + " <=nvl(Aae031,'99999999'))" + 
/*  461 */       "\t  or ( Aae030 <=" + aae031dto + " And " + aae031dto + " <=nvl(Aae031,'99999999'))" + 
/*  462 */       "\t  or ( aae030>=" + aae030dto + " And aae031 <= " + aae031dto + " ))";
/*  463 */     if (mrriDTO.getFlag().equals("0")) {
/*  464 */       if (DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4)).longValue() < 2011L) {
/*  465 */         s = String.valueOf(s) + " and eae020 in ('20','24')";
/*      */       } else {
/*  467 */         s = String.valueOf(s) + " and eae020 in ('20','24','29')";
/*      */       }
/*      */     
/*  470 */     } else if (mrriDTO.getFlag().equals("1")) {
/*  471 */       s = String.valueOf(s) + " and eae020 = '29' ";
/*      */     }
/*  473 */     else if (mrriDTO.getFlag().equals("25")) {
/*  474 */       s = String.valueOf(s) + " and eae020 = '25' ";
/*      */     } else {
/*      */       
/*  477 */       s = String.valueOf(s) + " and eae020 = '27' ";
/*      */     } 
/*  479 */     s = String.valueOf(s) + " order by eae020,aae030 ";
/*  480 */     CommonQueryBS query = new CommonQueryBS();
/*  481 */     query.setConnection(sess.connection());
/*  482 */     query.setQuerySQL(s);
/*  483 */     Vector<?> vector = query.query();
/*  484 */     Iterator<?> iterator = vector.iterator();
/*  485 */     String akc021 = "";
/*  486 */     Long aae030 = Long.valueOf(0L);
/*  487 */     Long aae031 = Long.valueOf(0L);
/*  488 */     Long aae0311 = Long.valueOf(0L);
/*  489 */     mrriDTO.setYldyflag("1");
/*  490 */     if (iterator.hasNext()) {
/*  491 */       while (iterator.hasNext()) {
/*  492 */         HashMap hashMap = (HashMap)iterator.next();
/*  493 */         if (akc021.equals("")) {
/*  494 */           akc021 = hashMap.get("akc021").toString();
/*  495 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  496 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  497 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*  498 */           if (aae030.longValue() > Long.valueOf(aae030dto.toString().substring(0, 6)).longValue()) {
/*  499 */             mrriDTO.setYldyflag("0");
/*      */           }
/*      */           continue;
/*      */         } 
/*  503 */         if (akc021.equals(hashMap.get("akc021").toString()) && aae031.longValue() - Long.valueOf(hashMap.get("aae030").toString()).longValue() == 0L) {
/*  504 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  505 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  506 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*      */           continue;
/*      */         } 
/*  509 */         mrriDTO.setYldyflag("0");
/*      */       } 
/*      */ 
/*      */       
/*  513 */       if (aae0311.longValue() < Long.valueOf(aae031dto.toString().substring(0, 6)).longValue()) {
/*  514 */         mrriDTO.setYldyflag("0");
/*      */       }
/*      */     } else {
/*      */       
/*  518 */       mrriDTO.setYldyflag("0");
/*      */     } 
/*      */     
/*  521 */     mrriDTO.setBlackflag("0");
/*  522 */     String sql = "select eaz025,sbp_public.f_Get_Codeview('EAZ025',eaz025) eaz025s from Kc53 where aac001=" + mrriDTO.getAac001() + " and eaz026='1' " + 
/*  523 */       " and to_char(eaa033,'yyyymmdd')<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  524 */       " and to_char(eaa034,'yyyymmdd')>" + DateUtil.strDateToNum(mrriDTO.getAae030());
/*  525 */     CommonQueryBS blackquery = new CommonQueryBS();
/*  526 */     blackquery.setConnection(sess.connection());
/*  527 */     blackquery.setQuerySQL(sql);
/*  528 */     Vector<?> blackvector = blackquery.query();
/*  529 */     Iterator<?> blackiterator = blackvector.iterator();
/*  530 */     if (blackiterator.hasNext()) {
/*  531 */       HashMap hashMap = (HashMap)blackiterator.next();
/*  532 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  533 */       dto.setKey(hashMap.get("eaz025").toString());
/*  534 */       dto.setValue(hashMap.get("eaz025s").toString());
/*  535 */       mrriDTO.setKydto(dto);
/*      */     } 
/*      */     
/*  538 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*      */     try {
/*  540 */       tmp = MedicalCommonBS.getQualification(aac001, DateUtil.parseDate(mrriDTO.getAae031()));
/*  541 */       mrriDTO.setDqdyzt("0");
/*  542 */     } catch (Exception e) {
/*  543 */       mrriDTO.setDqdyzt("1");
/*      */     } finally {
/*  545 */       mrriDTO.setAaa103(CodeManager.getValueByCode("AKC021", (String)tmp.get(Integer.valueOf(2))));
/*  546 */       mrriDTO.setAkc021((String)tmp.get(Integer.valueOf(2)));
/*  547 */       mrriDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*      */       
/*  549 */       Long long_ = DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4));
/*      */       
/*  551 */       String str1 = "25";
/*  552 */       if (mrriDTO.getFlag().equals("0")) {
/*  553 */         if (long_.longValue() < 2011L) {
/*  554 */           if (str1.equals("20") || str1.equals("24")) {
/*  555 */             mrriDTO.setFlagjbyl("1");
/*      */           }
/*      */         }
/*  558 */         else if (str1.equals("20") || str1.equals("24") || str1.equals("29")) {
/*  559 */           mrriDTO.setFlagjbyl("1");
/*      */         } 
/*      */       }
/*  562 */       if (mrriDTO.getFlag().equals("1") && 
/*  563 */         mrriDTO.getEae020().equals("29")) {
/*  564 */         mrriDTO.setFlagdt("1");
/*      */       }
/*      */       
/*  567 */       if (mrriDTO.getFlag().equals("2") && str1.equals("27")) {
/*  568 */         mrriDTO.setFlaglbf("1");
/*      */       }
/*  570 */       if (mrriDTO.getFlag().equals("25") && str1.equals("25")) {
/*  571 */         mrriDTO.setFlagjbyl("1");
/*      */       }
/*      */       
/*  574 */       String str2 = "select * from kk05 k,ac20ac25 a where k.aaz001=a.aaz001 and a.aac001=" + aac001 + " and a.aae140='20' and a.aac031='1' " + 
/*  575 */         " and k.aae035<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  576 */         " and nvl(k.aae036,99999999)>" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  577 */         " And Exists(Select 1 From kc51 b Where b.Aac001 = a.Aac001 And b.Aae100 = '1' " + 
/*  578 */         " And (b.Akc021 like '1%' or b.akc021 in ('22', '27', '28', '36', '82', '87', '88', '92', '97', '98')) " + 
/*  579 */         " And " + DateUtil.strDateToNum(mrriDTO.getAae030()) + " between b.aae030 and nvl(b.aae031, 99999999))";
/*  580 */       CommonQueryBS commonQueryBS = new CommonQueryBS();
/*  581 */       commonQueryBS.setConnection(sess.connection());
/*  582 */       commonQueryBS.setQuerySQL(str2);
/*  583 */       Vector<?> vector1 = commonQueryBS.query();
/*  584 */       Iterator<?> iterator1 = vector1.iterator();
/*  585 */       if (iterator1.hasNext()) {
/*  586 */         mrriDTO.setBlackflag("3");
/*      */       }
/*      */     } 
/*      */     
/*  590 */     return mrriDTO;
/*      */   }
/*      */ 
/*      */   
/*      */   public MedReiRegInfDTO queryQualification3(MedReiRegInfDTO mrriDTO) throws AppException {
/*      */     Long aae030pd;
/*      */     String eae020pd, fzch;
/*      */     CommonQueryBS fzchquery;
/*      */     Vector<?> fzchvector;
/*      */     Iterator<?> fzchiterator;
/*  600 */     Long aac001 = mrriDTO.getAac001();
/*  601 */     HBSession sess = HBUtil.getHBSession();
/*  602 */     mrriDTO.setTxbz("0");
/*  603 */     Long aae030dto = DateUtil.strDateToNum(mrriDTO.getAae030());
/*  604 */     Long aae031dto = DateUtil.strDateToNum(mrriDTO.getAae031());
/*  605 */     String s = " Select akc021,substr(aae030,0,6) aae030,nvl(substr(aae031,0,6),999999) aae0311, nvl(sbp_public.f_Add_Month(substr(aae031,0,6),1),99999999) aae031 From Kc51  Where aae100='1' and Aac001 =" + 
/*      */       
/*  607 */       mrriDTO.getAac001() + 
/*  608 */       "\tAnd (( Aae030 <=" + aae030dto + " And " + aae030dto + " <=nvl(Aae031,'99999999'))" + 
/*  609 */       "\t  or ( Aae030 <=" + aae031dto + " And " + aae031dto + " <=nvl(Aae031,'99999999'))" + 
/*  610 */       "\t  or ( aae030>=" + aae030dto + " And aae031 <= " + aae031dto + " ))";
/*  611 */     if (mrriDTO.getFlag().equals("0")) {
/*  612 */       if (DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4)).longValue() < 2011L) {
/*  613 */         s = String.valueOf(s) + " and eae020 in ('20','24','27')";
/*      */       } else {
/*  615 */         s = String.valueOf(s) + " and eae020 in ('20','24','27','29')";
/*      */       }
/*      */     
/*  618 */     } else if (mrriDTO.getFlag().equals("25")) {
/*  619 */       s = String.valueOf(s) + " and eae020 = '25' ";
/*      */     } else {
/*      */       
/*  622 */       s = String.valueOf(s) + " and eae020 = '29' ";
/*      */     } 
/*  624 */     s = String.valueOf(s) + " order by eae020,aae030 ";
/*  625 */     CommonQueryBS query = new CommonQueryBS();
/*  626 */     query.setConnection(sess.connection());
/*  627 */     query.setQuerySQL(s);
/*  628 */     Vector<?> vector = query.query();
/*  629 */     Iterator<?> iterator = vector.iterator();
/*  630 */     String akc021 = "";
/*  631 */     Long aae030 = Long.valueOf(0L);
/*  632 */     Long aae031 = Long.valueOf(0L);
/*  633 */     Long aae0311 = Long.valueOf(0L);
/*  634 */     mrriDTO.setYldyflag("1");
/*  635 */     if (iterator.hasNext()) {
/*  636 */       while (iterator.hasNext()) {
/*  637 */         HashMap hashMap = (HashMap)iterator.next();
/*  638 */         if (akc021.equals("")) {
/*  639 */           akc021 = hashMap.get("akc021").toString();
/*  640 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  641 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  642 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*  643 */           if (aae030.longValue() > Long.valueOf(aae030dto.toString().substring(0, 6)).longValue()) {
/*  644 */             mrriDTO.setYldyflag("0");
/*      */           }
/*      */           continue;
/*      */         } 
/*  648 */         if (akc021.equals(hashMap.get("akc021").toString()) && aae031.longValue() - Long.valueOf(hashMap.get("aae030").toString()).longValue() == 0L) {
/*  649 */           aae030 = Long.valueOf(hashMap.get("aae030").toString());
/*  650 */           aae031 = Long.valueOf(hashMap.get("aae031").toString());
/*  651 */           aae0311 = Long.valueOf(hashMap.get("aae0311").toString());
/*      */           continue;
/*      */         } 
/*  654 */         mrriDTO.setYldyflag("0");
/*      */       } 
/*      */ 
/*      */       
/*  658 */       if (aae0311.longValue() < Long.valueOf(aae031dto.toString().substring(0, 6)).longValue()) {
/*  659 */         mrriDTO.setYldyflag("0");
/*      */       }
/*      */     } else {
/*      */       
/*  663 */       mrriDTO.setYldyflag("0");
/*      */     } 
/*      */     
/*  666 */     mrriDTO.setBlackflag("0");
/*  667 */     String sql = "select eaz025,sbp_public.f_Get_Codeview('EAZ025',eaz025) eaz025s from Kc53 where aac001=" + mrriDTO.getAac001() + " and eaz026='1' " + 
/*  668 */       " and to_char(eaa033,'yyyymmdd')<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  669 */       " and to_char(eaa034,'yyyymmdd')>" + DateUtil.strDateToNum(mrriDTO.getAae030());
/*  670 */     CommonQueryBS blackquery = new CommonQueryBS();
/*  671 */     blackquery.setConnection(sess.connection());
/*  672 */     blackquery.setQuerySQL(sql);
/*  673 */     Vector<?> blackvector = blackquery.query();
/*  674 */     Iterator<?> blackiterator = blackvector.iterator();
/*  675 */     if (blackiterator.hasNext()) {
/*  676 */       HashMap hashMap = (HashMap)blackiterator.next();
/*  677 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  678 */       dto.setKey(hashMap.get("eaz025").toString());
/*  679 */       dto.setValue(hashMap.get("eaz025s").toString());
/*  680 */       mrriDTO.setKydto(dto);
/*      */     } 
/*      */     
/*  683 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*      */     try {
/*  685 */       tmp = MedicalCommonBS.getQualification(aac001, DateUtil.parseDate(mrriDTO.getAae031()));
/*  686 */       mrriDTO.setDqdyzt("0");
/*  687 */     } catch (Exception e) {
/*  688 */       mrriDTO.setDqdyzt("1");
/*      */     } finally {
/*  690 */       mrriDTO.setAaa103(CodeManager.getValueByCode("AKC021", (String)tmp.get(Integer.valueOf(2))));
/*  691 */       mrriDTO.setAkc021((String)tmp.get(Integer.valueOf(2)));
/*  692 */       mrriDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*      */       
/*  694 */       Long long_ = DateUtil.strDateToNum(mrriDTO.getAae030().substring(0, 4));
/*      */       
/*  696 */       String str1 = "25";
/*  697 */       if (mrriDTO.getFlag().equals("0")) {
/*  698 */         if (long_.longValue() < 2011L) {
/*  699 */           if (str1.equals("20") || str1.equals("24") || str1.equals("27")) {
/*  700 */             mrriDTO.setFlagjbyl("1");
/*      */           }
/*      */         }
/*  703 */         else if (str1.equals("20") || str1.equals("24") || str1.equals("27") || str1.equals("29")) {
/*  704 */           mrriDTO.setFlagjbyl("1");
/*      */         } 
/*      */       }
/*  707 */       if (mrriDTO.getFlag().equals("1") && 
/*  708 */         mrriDTO.getEae020().equals("29")) {
/*  709 */         mrriDTO.setFlagdt("1");
/*      */       }
/*      */       
/*  712 */       if (mrriDTO.getFlag().equals("2") && str1.equals("27")) {
/*  713 */         mrriDTO.setFlaglbf("1");
/*      */       }
/*  715 */       if (mrriDTO.getFlag().equals("25") && str1.equals("25")) {
/*  716 */         mrriDTO.setFlagjbyl("1");
/*      */       }
/*      */       
/*  719 */       String str2 = "select * from kk05 k,ac20ac25 a where k.aaz001=a.aaz001 and a.aac001=" + aac001 + " and a.aae140='20' and a.aac031='1' " + 
/*  720 */         " and k.aae035<=" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  721 */         " and nvl(k.aae036,99999999)>" + DateUtil.strDateToNum(mrriDTO.getAae030()) + 
/*  722 */         " And Exists(Select 1 From kc51 b Where b.Aac001 = a.Aac001 And b.Aae100 = '1' " + 
/*  723 */         " And b.Akc021 like '1%' " + 
/*  724 */         " And " + DateUtil.strDateToNum(mrriDTO.getAae030()) + " between b.aae030 and nvl(b.aae031, 99999999))";
/*  725 */       CommonQueryBS commonQueryBS = new CommonQueryBS();
/*  726 */       commonQueryBS.setConnection(sess.connection());
/*  727 */       commonQueryBS.setQuerySQL(str2);
/*  728 */       Vector<?> vector1 = commonQueryBS.query();
/*  729 */       Iterator<?> iterator1 = vector1.iterator();
/*  730 */       if (iterator1.hasNext()) {
/*  731 */         mrriDTO.setBlackflag("3");
/*      */       }
/*      */     } 
/*      */     
/*  735 */     return mrriDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MedReiRegInfDTO getHospital(MedReiRegInfDTO mrriDTO) throws AppException {
/*  745 */     HBSession sess = HBUtil.getHBSession();
/*  746 */     List<Kb01> kb01List = sess.createQuery("from Kb01 a where a.aaz107=:aaz107").setLong("aaz107", mrriDTO.getAaz107().longValue()).list();
/*  747 */     if (kb01List.size() <= 0) {
/*  748 */       throw new AppException("鎵句笉鍒扮浉鍏冲尰鐤楁満鏋勮褰?);
/*      */     }
/*  750 */     Kb01 kb01 = kb01List.get(0);
/*  751 */     mrriDTO.setAae044(kb01.getAae044());
/*  752 */     return mrriDTO;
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
/*      */   public AllocateDTO checkPeople(MedReiRegInfDTO mrriDTO) throws AppException {
/*  767 */     HBSession session = HBUtil.getHBSession();
/*  768 */     AllocateDTO aeDTO = new AllocateDTO();
/*      */     
/*  770 */     StringBuffer sql = new StringBuffer();
/*  771 */     sql.append("select b.aaz218,b.aka130,to_char(a.eke130,'yyyy-mm-dd'),to_char(a.eke131,'yyyy-mm-dd'),a.aae044,a.aaz217,b.akc264,b.eae020  from Kci2 a,Kci5 b ");
/*      */     
/*  773 */     sql.append(" where a.aaz218 = b.aaz218 and b.aka030='1' and b.aac001=" + mrriDTO.getAac001());
/*      */ 
/*      */     
/*  776 */     if (mrriDTO.getFlag().equals("0")) {
/*  777 */       sql.append(" and b.eae020 in('20','24','29') and b.akc021 not in(32,33,41,42,43,45,46,47)");
/*      */     }
/*  779 */     if (mrriDTO.getFlag().equals("2")) {
/*  780 */       sql.append(" and b.eae020='27'");
/*      */     }
/*  782 */     if (mrriDTO.getFlag().equals("25")) {
/*  783 */       sql.append(" and b.eae020='25'");
/*      */     }
/*  785 */     if (mrriDTO.getAaz107() != null && mrriDTO.getAaz107().longValue() > 0L) {
/*  786 */       sql.append(" and b.aaz107=" + mrriDTO.getAaz107());
/*      */     }
/*  788 */     if (mrriDTO.getEkc001() != null && mrriDTO.getEkc001().longValue() > 0L) {
/*  789 */       sql.append(" and a.ekc001=" + mrriDTO.getEkc001());
/*      */     }
/*      */     
/*  792 */     SQLQuery sQLQuery = session.createSQLQuery(sql.toString());
/*  793 */     List<?> return_List = sQLQuery.list();
/*      */     
/*  795 */     aeDTO.setQueryList(return_List);
/*      */     
/*  797 */     return aeDTO;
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
/*      */   public MedReiRegInfDTO findRegInfo(Long aaz217) throws AppException {
/*  809 */     HBSession sess = HBUtil.getHBSession();
/*  810 */     MedReiRegInfDTO mrriDTO = new MedReiRegInfDTO();
/*  811 */     Query query = sess.createQuery("from Kci2 a where a.aaz217=:aaz217");
/*  812 */     query.setLong("aaz217", aaz217.longValue());
/*  813 */     List<Kci2> kci2Lst = query.list();
/*  814 */     Kci2 kci2 = kci2Lst.get(0);
/*  815 */     mrriDTO.setAae030(DateUtil.formatDate(kci2.getEke130()));
/*  816 */     mrriDTO.setAae031(DateUtil.formatDate(kci2.getEke131()));
/*  817 */     mrriDTO.setAka078(kci2.getAka078());
/*  818 */     mrriDTO.setAkc196(kci2.getAkc196());
/*  819 */     mrriDTO.setEkc005(kci2.getEkc005());
/*  820 */     mrriDTO.setAaz107(kci2.getAaz107());
/*  821 */     mrriDTO.setAae044(kci2.getAae044());
/*  822 */     mrriDTO.setAkc190(kci2.getAkc190());
/*  823 */     mrriDTO.setAkf001(kci2.getAkf001());
/*  824 */     mrriDTO.setEke052(kci2.getEke052());
/*  825 */     mrriDTO.setAke020(kci2.getAke020());
/*  826 */     mrriDTO.setEkc001(kci2.getEkc001());
/*      */     
/*  828 */     if (kci2.getEke100() != null && kci2.getEke100().longValue() > 0L) {
/*  829 */       Kc54 kc54 = (Kc54)sess.get(Kc54.class, kci2.getEke100());
/*  830 */       if (kc54 != null) {
/*  831 */         mrriDTO.setEke100(kci2.getEke100());
/*  832 */         if (kc54.getEaz050().equals("1")) {
/*  833 */           mrriDTO.setAae006(CodeManager.getValueByCode("AAE008", kc54.getAae008()) + ";" + kc54.getAae009() + ";" + kc54.getAae010());
/*      */         } else {
/*      */           
/*  836 */           mrriDTO.setAae006(String.valueOf(kc54.getEaz049()) + ";" + kc54.getAae009() + ";" + kc54.getAae010());
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  841 */     mrriDTO.setEke009(kci2.getEke009());
/*  842 */     if (kci2.getAke008() == null) {
/*  843 */       mrriDTO.setAke008("");
/*      */     } else {
/*  845 */       mrriDTO.setAke008(kci2.getAke008().toString());
/*      */     } 
/*  847 */     mrriDTO.setAke013(kci2.getAke013());
/*  848 */     mrriDTO.setEkz013(kci2.getEkz013());
/*  849 */     mrriDTO.setEke067(kci2.getEke067());
/*  850 */     mrriDTO.setAae145(kci2.getAae145());
/*      */     
/*  852 */     if (kci2.getAaz267() == null) {
/*  853 */       mrriDTO.setAaz267("");
/*      */     } else {
/*  855 */       mrriDTO.setAaz267(kci2.getAaz267().toString());
/*      */     } 
/*      */     
/*  858 */     List<Kci5> kci5List = sess.createQuery("from Kci5 where aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/*  859 */     Kci5 kci5 = kci5List.get(0);
/*  860 */     mrriDTO.setJihao(new Long(1L));
/*  861 */     mrriDTO.setAaz217(kci5.getAaz217());
/*  862 */     mrriDTO.setAaz216(kci5.getAaz216());
/*  863 */     mrriDTO.setAkc021(kci5.getAkc021());
/*      */     
/*  865 */     mrriDTO.setAka130(kci5.getAka130());
/*  866 */     mrriDTO.setAaz308_7200(kci5.getAaz219());
/*  867 */     if (kci5.getAaz219() != null && !kci5.getAaz219().equals("") && !kci5.getAaz219().equals("null")) {
/*  868 */       SQLQuery sQLQuery = sess.createSQLQuery("select aae008,aae009,aae010 from Zf_7200 where aaz308=:aaz308 and rownum=1");
/*  869 */       sQLQuery.setLong("aaz308", Long.parseLong(kci5.getAaz219()));
/*  870 */       Iterator<?> iterator = sQLQuery.list().iterator();
/*  871 */       while (iterator.hasNext()) {
/*  872 */         Object[] obj = (Object[])iterator.next();
/*  873 */         mrriDTO.setAae006(String.valueOf(obj[0].toString()) + ";" + obj[1].toString() + ";" + obj[2].toString());
/*      */       } 
/*      */     } 
/*  876 */     return mrriDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ExpenseItemDTO> findRecListInfo(QueryExpMasterDTO qemDTO) throws AppException {
/*  882 */     Query query = HBUtil.getHBSession().createQuery(
/*  883 */         "from Kci4 where aaz217=:aaz217 order by eke057");
/*  884 */     query.setLong("aaz217", qemDTO.getAaz217().longValue());
/*  885 */     List<Kci4> kci4list = query.list();
/*      */     
/*  887 */     List<ExpenseItemDTO> dtolst = new ArrayList<ExpenseItemDTO>();
/*  888 */     for (int i = 0; i < kci4list.size(); i++) {
/*  889 */       HBSession sess = HBUtil.getHBSession();
/*  890 */       ExpenseItemDTO eiDTO = new ExpenseItemDTO();
/*  891 */       eiDTO.setAaz213(((Kci4)kci4list.get(i)).getAaz213());
/*  892 */       eiDTO.setAke006(((Kci4)kci4list.get(i)).getAke006());
/*  893 */       eiDTO.setGj("楂樼骇");
/*  894 */       eiDTO.setAka074(((Kci4)kci4list.get(i)).getAka074());
/*  895 */       eiDTO.setAka067(((Kci4)kci4list.get(i)).getAka067());
/*  896 */       eiDTO.setAka068(((Kci4)kci4list.get(i)).getAka068());
/*  897 */       eiDTO.setAkc226(((Kci4)kci4list.get(i)).getAkc226());
/*  898 */       eiDTO.setEke056(((Kci4)kci4list.get(i)).getEke056());
/*  899 */       eiDTO.setAae019(((Kci4)kci4list.get(i)).getAae019());
/*  900 */       eiDTO.setZfbl(((Kci4)kci4list.get(i)).getAka069());
/*  901 */       eiDTO.setZffy(((Kci4)kci4list.get(i)).getAkc228());
/*  902 */       eiDTO.setAka070(((Kci4)kci4list.get(i)).getAka070());
/*  903 */       eiDTO.setEke022(((Kci4)kci4list.get(i)).getEke022());
/*  904 */       eiDTO.setAkc268(((Kci4)kci4list.get(i)).getAkc268());
/*  905 */       eiDTO.setAka063(((Kci4)kci4list.get(i)).getAka063());
/*  906 */       eiDTO.setAka065(((Kci4)kci4list.get(i)).getAka065());
/*  907 */       eiDTO.setAke003(((Kci4)kci4list.get(i)).getAke003());
/*  908 */       eiDTO.setAke007(((Kci4)kci4list.get(i)).getAke007());
/*  909 */       eiDTO.setEke010(((Kci4)kci4list.get(i)).getEke010());
/*      */       
/*  911 */       eiDTO.setAke001(((Kci4)kci4list.get(i)).getAke001());
/*  912 */       eiDTO.setAae013(((Kci4)kci4list.get(i)).getAae013());
/*  913 */       eiDTO.setEke057(((Kci4)kci4list.get(i)).getEke057());
/*      */       
/*  915 */       eiDTO.setEke009(((Kci4)kci4list.get(i)).getEke009());
/*      */       
/*      */       try {
/*  918 */         Query query1 = sess.createQuery("from Kb01 a where a.aaz107=" + ((Kci4)kci4list.get(i)).getAaz107());
/*  919 */         List<Kb01> Kb01Lst = query1.list();
/*  920 */         Kb01 kb01 = Kb01Lst.get(0);
/*      */         
/*  922 */         CallableStatement proc = sess.connection().prepareCall("{? = call ORAFGETDJXE(?,?,?,?)}");
/*      */         
/*  924 */         proc.setString(2, eiDTO.getAke001());
/*  925 */         proc.setString(3, qemDTO.getAkc021());
/*  926 */         Date sqlDate = new Date(((Kci4)kci4list.get(i)).getAke007().longValue());
/*  927 */         proc.setDate(4, sqlDate);
/*  928 */         proc.setString(5, kb01.getAkb023());
/*      */         
/*  930 */         proc.registerOutParameter(1, 8);
/*      */         
/*  932 */         proc.execute();
/*      */         
/*  934 */         Double xe = Double.valueOf(proc.getDouble(1));
/*  935 */         eiDTO.setDjxe(xe);
/*  936 */       } catch (SQLException e) {
/*  937 */         e.printStackTrace();
/*      */       } 
/*  939 */       dtolst.add(eiDTO);
/*      */     } 
/*  941 */     return dtolst;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<MedFundPaySectionDTO> findPayListInfo(Long aaz217) throws AppException {
/*  946 */     Query query = HBUtil.getHBSession().createQuery(
/*  947 */         "from Kci8 where aaz217=:aaz217 order by eke033");
/*  948 */     query.setLong("aaz217", aaz217.longValue());
/*  949 */     List<Kci8> kci8list = query.list();
/*      */     
/*  951 */     List<MedFundPaySectionDTO> dtolst = new ArrayList<MedFundPaySectionDTO>();
/*  952 */     for (int i = 0; i < kci8list.size(); i++) {
/*  953 */       MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/*  954 */       mfpsDTO.setEke034(((Kci8)kci8list.get(i)).getEke034());
/*  955 */       mfpsDTO.setEka014(((Kci8)kci8list.get(i)).getEka014());
/*  956 */       mfpsDTO.setEke031(((Kci8)kci8list.get(i)).getEke031());
/*  957 */       mfpsDTO.setEke032(((Kci8)kci8list.get(i)).getEke032());
/*  958 */       mfpsDTO.setAae185(((Kci8)kci8list.get(i)).getAae185());
/*  959 */       mfpsDTO.setAae013(((Kci8)kci8list.get(i)).getAae013());
/*  960 */       dtolst.add(mfpsDTO);
/*      */     } 
/*  962 */     return dtolst;
/*      */   }
/*      */ 
/*      */   
/*      */   public MedFundPaySectionDTO findAcountInfo(Long aaz217) throws AppException {
/*  967 */     HBSession sess = HBUtil.getHBSession();
/*  968 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/*  969 */     List<Kci5> kci5List1 = sess.createQuery("from Kci5 b where b.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/*  970 */     mfpsDTO.setKci5List1(kci5List1);
/*  971 */     return mfpsDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MedFundPaySectionDTO saveMedExpInf() throws AppException {
/*  982 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/*  983 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  985 */     JSONArray jList = JSONArray.fromObject(this.mrriDTO.getGrid1Data());
/*  986 */     Double akc264 = new Double(0.0D);
/*  987 */     for (int i = 0; i < jList.size(); i++) {
/*  988 */       JSONObject jObj = jList.getJSONObject(i);
/*  989 */       if (!jObj.getString("aka020").equals("")) {
/*  990 */         akc264 = Double.valueOf(akc264.doubleValue() + (new Double(jObj.getDouble("aae019"))).doubleValue());
/*      */       }
/*      */     } 
/*  993 */     this.mrriDTO.setAkc264(akc264);
/*      */     
/*  995 */     List<Kci5> kci5List = sess.createQuery("from Kci5 a where a.aaz217=:aaz217").setLong("aaz217", this.mrriDTO.getAaz217().longValue()).list();
/*  996 */     List<Kci1> kci1List = sess.createQuery("from Kci1 a where a.aaz218=:aaz218").setLong("aaz218", this.mrriDTO.getAaz218().longValue()).list();
/*  997 */     List<Kci2> kci2List = sess.createQuery("from Kci2 a where a.aaz217=:aaz217").setLong("aaz217", this.mrriDTO.getAaz217().longValue()).list();
/*  998 */     List<Kci3> kci3List = sess.createQuery("from Kci3 a where a.aaz217=:aaz217").setLong("aaz217", this.mrriDTO.getAaz217().longValue()).list();
/*  999 */     List<Kci4> kci4List = sess.createQuery("from Kci4 a where a.aaz217=:aaz217").setLong("aaz217", this.mrriDTO.getAaz217().longValue()).list();
/* 1000 */     if (kci5List.size() > 0) {
/*      */       
/* 1002 */       Kci1 kci11 = kci1List.get(0);
/* 1003 */       Kci2 kci21 = kci2List.get(0);
/* 1004 */       Kci3 kci31 = kci3List.get(0);
/*      */       int m;
/* 1006 */       for (m = 0; m < kci5List.size(); m++) {
/* 1007 */         Kci5 kci51 = kci5List.get(m);
/* 1008 */         sess.delete(kci51);
/*      */       } 
/* 1010 */       sess.delete(kci11);
/* 1011 */       sess.delete(kci21);
/* 1012 */       sess.delete(kci31);
/* 1013 */       for (m = 0; m < kci4List.size(); m++) {
/* 1014 */         Kci4 kci4 = kci4List.get(m);
/* 1015 */         sess.delete(kci4);
/*      */       } 
/* 1017 */       this.aeDTO.setAaz216(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ216"))));
/*      */     } else {
/* 1019 */       this.mrriDTO.setAaz218(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ218"))));
/* 1020 */       this.mrriDTO.setAaz217(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ217"))));
/* 1021 */       this.aeDTO.setAaz216(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ216"))));
/*      */     } 
/* 1023 */     if (!this.mrriDTO.getAke023().equals("")) {
/* 1024 */       List<Kf06> kf06List = sess.createQuery("from Kf06 where akf001=:akf001").setString("akf001", this.mrriDTO.getAke023()).list();
/* 1025 */       Kf06 kf06 = kf06List.get(0);
/* 1026 */       this.mrriDTO.setAkf001(this.mrriDTO.getAke023());
/* 1027 */       this.mrriDTO.setAke023(kf06.getAkf002());
/*      */     } 
/* 1029 */     DateUtil.parseDate(this.mrriDTO.getAae031());
/* 1030 */     this.mrriDTO.setAkc194(HBUtil.getSysdate());
/*      */ 
/*      */ 
/*      */     
/* 1034 */     this.mrriDTO.setAaz159(new Long("0"));
/*      */     
/* 1036 */     this.mrriDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1037 */     this.mrriDTO.setAae036(HBUtil.getSysdate());
/*      */     
/* 1039 */     List<Kb01> kb01List = sess.createQuery("from Kb01 where aaz107=:aaz107").setLong("aaz107", this.mrriDTO.getAaz107().longValue()).list();
/* 1040 */     Kb01 kb01 = kb01List.get(0);
/* 1041 */     this.mrriDTO.setAkb020(kb01.getAkb020());
/* 1042 */     this.eiDTO.setAkb020(kb01.getAkb020());
/*      */ 
/*      */     
/* 1045 */     if (kb01.getAaa027().substring(0, 2).equals("33")) {
/* 1046 */       if (kb01.getAaa027().substring(0, 4).equals("3300")) {
/* 1047 */         this.mrriDTO.setAkc184("23");
/* 1048 */       } else if (kb01.getAaa027().substring(0, 4).equals("3304")) {
/* 1049 */         if (kb01.getAaa027().equals("330400")) {
/* 1050 */           this.mrriDTO.setAkc184("10");
/*      */         } else {
/* 1052 */           this.mrriDTO.setAkc184("21");
/*      */         } 
/*      */       } else {
/* 1055 */         this.mrriDTO.setAkc184("22");
/*      */       } 
/*      */     } else {
/* 1058 */       this.mrriDTO.setAkc184("23");
/*      */     } 
/*      */     
/* 1061 */     List<Ac01> ac01List = sess.createQuery("from Ac01 where aac001=:aac001").setLong("aac001", this.mrriDTO.getAac001().longValue()).list();
/* 1062 */     Ac01 ac01 = ac01List.get(0);
/* 1063 */     this.mrriDTO.setEac001(ac01.getEac001());
/* 1064 */     this.mrriDTO.setAac003(ac01.getAac003());
/* 1065 */     this.mrriDTO.setAac004(ac01.getAac004());
/* 1066 */     this.mrriDTO.setAkc196(this.mrriDTO.getJbbm());
/* 1067 */     this.mrriDTO.setEkc005(this.mrriDTO.getEkc005());
/*      */     
/* 1069 */     this.eiDTO.setAaz210(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ210"))));
/* 1070 */     this.eiDTO.setAaz217(this.mrriDTO.getAaz217());
/* 1071 */     this.eiDTO.setAaz159(this.mrriDTO.getAaz159());
/* 1072 */     this.eiDTO.setAac001(this.mrriDTO.getAac001());
/* 1073 */     this.eiDTO.setAaz107(this.mrriDTO.getAaz107());
/* 1074 */     this.eiDTO.setAaz218(this.mrriDTO.getAaz218());
/* 1075 */     this.eiDTO.setAae072("0");
/* 1076 */     this.eiDTO.setAka017("0");
/* 1077 */     Long akc271 = DateUtil.strDateToNum(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 1078 */     this.eiDTO.setAkc271(akc271);
/* 1079 */     this.eiDTO.setAaa027("1");
/* 1080 */     this.eiDTO.setAkc268(new Double(0.0D));
/* 1081 */     this.eiDTO.setEke010(new Long(0L));
/* 1082 */     this.eiDTO.setAae283(new Long(1L));
/* 1083 */     this.eiDTO.setEkz007("1");
/* 1084 */     this.aeDTO.setAaz001(new Long(0L));
/* 1085 */     this.aeDTO.setAaz002(this.mrriDTO.getAaz002());
/* 1086 */     this.aeDTO.setAaz308(this.mrriDTO.getAaz308());
/* 1087 */     this.aeDTO.setAae283(this.eiDTO.getAae283());
/* 1088 */     this.aeDTO.setAaz217(this.mrriDTO.getAaz217());
/* 1089 */     this.aeDTO.setAaa027(this.eiDTO.getAaa027());
/* 1090 */     this.aeDTO.setAka030("1");
/* 1091 */     this.aeDTO.setAaz159(this.mrriDTO.getAaz159());
/* 1092 */     this.aeDTO.setAaz107(this.mrriDTO.getAaz107());
/* 1093 */     this.aeDTO.setEae020(this.mrriDTO.getEae020());
/* 1094 */     this.aeDTO.setAac001(this.mrriDTO.getAac001());
/* 1095 */     this.aeDTO.setAkc021(this.mrriDTO.getAkc021());
/* 1096 */     this.aeDTO.setEke082(this.mrriDTO.getEke082());
/* 1097 */     this.aeDTO.setAke010(DateUtil.sysDateToNum());
/* 1098 */     this.aeDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1099 */     this.aeDTO.setAae036(HBUtil.getSysdate());
/* 1100 */     this.aeDTO.setAae016("0");
/* 1101 */     if (!this.mrriDTO.getAaz267().equals("")) {
/* 1102 */       this.aeDTO.setAaz267(new Long(this.mrriDTO.getAaz267()));
/*      */     }
/* 1104 */     this.aeDTO.setEke113(this.mrriDTO.getEke113());
/* 1105 */     if (this.mrriDTO.getAaz308_7200() != null && !this.mrriDTO.getAaz308_7200().equals("") && !this.mrriDTO.getAaz308_7200().equals("null")) {
/* 1106 */       this.aeDTO.setAaz219(this.mrriDTO.getAaz308_7200().toString());
/*      */     }
/*      */     
/* 1109 */     Kci1 kci1 = new Kci1();
/* 1110 */     Kci2 kci2 = new Kci2();
/* 1111 */     Kci3 kci3 = new Kci3();
/* 1112 */     Kci5 kci5 = new Kci5();
/*      */     
/* 1114 */     this.mrriDTO.setAae030(this.mrriDTO.getAae030().substring(0, 10));
/* 1115 */     this.mrriDTO.setAae031(this.mrriDTO.getAae031().substring(0, 10));
/* 1116 */     this.aeDTO.setAae030(this.mrriDTO.getAae030());
/* 1117 */     this.aeDTO.setAae031(this.mrriDTO.getAae031());
/* 1118 */     CopyIgnoreProperty.copy(this.mrriDTO, kci1);
/* 1119 */     CopyIgnoreProperty.copy(this.mrriDTO, kci2);
/*      */     
/* 1121 */     kci2.setEke130(DateUtil.stringToDate(this.mrriDTO.getAae030(), "yyyy-MM-dd"));
/* 1122 */     kci2.setEke131(DateUtil.stringToDate(this.mrriDTO.getAae031(), "yyyy-MM-dd"));
/* 1123 */     kci2.setEke009(this.mrriDTO.getEke009());
/* 1124 */     kci2.setEke067(this.mrriDTO.getEke067());
/* 1125 */     kci2.setAke013(this.mrriDTO.getAke013());
/* 1126 */     kci2.setAae044(this.mrriDTO.getAae044());
/* 1127 */     kci2.setAkc184(this.mrriDTO.getAkc184());
/* 1128 */     kci2.setAae145(this.mrriDTO.getAae145());
/*      */     
/* 1130 */     Long ekc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC001")));
/* 1131 */     if (kci5List.size() == 0 && this.aeDTO.getAaz219() != null && !this.aeDTO.getAaz219().equals("") && !this.aeDTO.getAaz219().equals("null")) {
/* 1132 */       kci2.setEkc001(ekc001);
/* 1133 */       saveHandlingInfo(ekc001);
/*      */     } 
/*      */     
/* 1136 */     CopyIgnoreProperty.copy(this.eiDTO, kci3);
/* 1137 */     CopyIgnoreProperty.copy(this.aeDTO, kci5);
/* 1138 */     kci5.setAka130(this.mrriDTO.getAka130());
/* 1139 */     kci5.setAaz218(this.eiDTO.getAaz218());
/* 1140 */     if ("25".equals(this.mrriDTO.getEae020())) {
/* 1141 */       kci5.setAae140("25");
/*      */     } else {
/*      */       
/* 1144 */       kci5.setAae140("20");
/*      */     } 
/* 1146 */     if (kci5.getEke113() != null && kci5.getEke113().doubleValue() > 0.0D) {
/* 1147 */       kci5.setAae013("绱宸蹭粯璧蜂粯绾?" + kci5.getEke113() + ">");
/*      */     }
/* 1149 */     kci5.setAkc264(this.mrriDTO.getAkc264());
/*      */     
/* 1151 */     kci5.setAkc194(this.mrriDTO.getAkc194());
/* 1152 */     this.aeDTO.setAaz217(kci5.getAaz217());
/* 1153 */     this.aeDTO.setAaz218(kci5.getAaz218());
/* 1154 */     HBUtil.getHBSession().save(kci1);
/* 1155 */     HBUtil.getHBSession().save(kci2);
/* 1156 */     HBUtil.getHBSession().save(kci3);
/* 1157 */     HBUtil.getHBSession().save(kci5);
/* 1158 */     HBUtil.getHBSession().flush();
/*      */     
/* 1160 */     if (kci5List.size() == 0 && this.aeDTO.getAaz219() != null && !this.aeDTO.getAaz219().equals("") && !this.aeDTO.getAaz219().equals("null")) {
/* 1161 */       (new TaskTableBS()).SaveBj_8006Zhu(Long.valueOf(Long.parseLong(this.aeDTO.getAaz219())), kci5.getAaz001());
/*      */     }
/*      */     
/* 1164 */     for (int j = 0; j < jList.size(); j++) {
/* 1165 */       JSONObject jObj = jList.getJSONObject(j);
/* 1166 */       if (!jObj.getString("aka020").equals("")) {
/* 1167 */         Kci4 kci4 = new Kci4();
/* 1168 */         kci4.setAke005(jObj.getString("ake001"));
/* 1169 */         kci4.setAke006(jObj.getString("aka020"));
/* 1170 */         kci4.setAka063(jObj.getString("aka063"));
/* 1171 */         kci4.setAka065(jObj.getString("aka065"));
/* 1172 */         kci4.setAke003(jObj.getString("ake003"));
/* 1173 */         kci4.setAka070(jObj.getString("aka070"));
/* 1174 */         kci4.setAka067(jObj.getString("aka052"));
/* 1175 */         kci4.setAka074(jObj.getString("aka074"));
/* 1176 */         kci4.setAka068(Double.valueOf(jObj.getDouble("aka068")));
/* 1177 */         kci4.setAkc226(Double.valueOf(jObj.getDouble("akc226")));
/* 1178 */         kci4.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/* 1179 */         kci4.setAka069(Double.valueOf(jObj.getDouble("zfbl")));
/* 1180 */         kci4.setAkc228(Double.valueOf(jObj.getDouble("zffy")));
/* 1181 */         kci4.setEke022(Double.valueOf(jObj.getDouble("eke022")));
/* 1182 */         kci4.setAkc268(Double.valueOf(jObj.getDouble("akc268")));
/* 1183 */         kci4.setAae013(jObj.getString("aae013"));
/* 1184 */         kci4.setEke010(new Long(0L));
/* 1185 */         kci4.setEke044(new Double(0.0D));
/* 1186 */         kci4.setAaz210(this.eiDTO.getAaz210());
/* 1187 */         kci4.setAaz217(this.mrriDTO.getAaz217());
/* 1188 */         kci4.setAaz216(this.aeDTO.getAaz216());
/* 1189 */         kci4.setAac001(this.mrriDTO.getAac001());
/* 1190 */         kci4.setAaz107(this.mrriDTO.getAaz107());
/* 1191 */         kci4.setAaz218(this.mrriDTO.getAaz218());
/* 1192 */         if ("".equals(jObj.getString("ake007")) || jObj.getString("ake007") == null) {
/* 1193 */           kci4.setAke007(DateUtil.sysDateToNum());
/*      */         } else {
/*      */           
/* 1196 */           kci4.setAke007(Long.valueOf(jObj.getString("ake007")));
/*      */         } 
/* 1198 */         kci4.setAae283(new Long(1L));
/* 1199 */         kci4.setEkz007("1");
/* 1200 */         kci4.setAaz213(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ213"))));
/* 1201 */         if ("".equals(jObj.getString("eke057")) || jObj.getString("eke057") == null) {
/* 1202 */           kci4.setEke057(new Long(j));
/*      */         } else {
/*      */           
/* 1205 */           kci4.setEke057(Long.valueOf(jObj.getString("eke057")));
/*      */         } 
/* 1207 */         if ("".equals(jObj.getString("eke056")) || jObj.getString("eke056") == null) {
/* 1208 */           kci4.setEke056(new Long(1L));
/*      */         } else {
/*      */           
/* 1211 */           kci4.setEke056(Long.valueOf(jObj.getString("eke056")));
/*      */         } 
/* 1213 */         kci4.setAkb020(this.eiDTO.getAkb020());
/* 1214 */         kci4.setEke063("1");
/* 1215 */         kci4.setAke001(jObj.getString("ake001"));
/*      */         
/* 1217 */         kci4.setEke009(jObj.getString("eke009"));
/* 1218 */         if (kci5.getAka130().equals("18") && jObj.getString("ake003").equals("2")) {
/* 1219 */           List<?> list = sess.createSQLQuery(
/* 1220 */               "select 1 from ka30 a where a.ake001=:ake001 and :ake007 between aae030 and nvl(aae031,99999999) and aae100='1'").setString(
/* 1221 */               "ake001", jObj.getString("ake001")).setLong("ake007", kci4.getAke007().longValue()).list();
/* 1222 */           if (list.size() == 0) {
/* 1223 */             throw new AppException("鎱㈡€х梾闂ㄨ瘖涓嶅厑璁告姤閿€涓€鑸瘖鐤楄垂涔嬪鐨勮瘖鐤楅」鐩紒");
/*      */           }
/*      */         } 
/* 1226 */         sess.save(kci4);
/*      */       } 
/*      */     } 
/*      */     
/* 1230 */     sess.flush();
/*      */     
/* 1232 */     Connection conn = HBUtil.getHBSession().connection();
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/* 1237 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_Compute(?,?,?,?,?) }");
/*      */       
/* 1239 */       proc.setLong(1, this.mrriDTO.getAaz308().longValue());
/* 1240 */       proc.setLong(2, this.aeDTO.getAaz216().longValue());
/* 1241 */       proc.setInt(3, -1);
/* 1242 */       proc.registerOutParameter(4, 4);
/* 1243 */       proc.registerOutParameter(5, 12);
/* 1244 */       proc.execute();
/* 1245 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/*      */       
/* 1247 */       if (retcode.intValue() < 0) {
/* 1248 */         throw new AppException(proc.getString(5));
/*      */       }
/* 1250 */     } catch (SQLException e) {
/* 1251 */       e.printStackTrace();
/*      */     } 
/*      */     
/* 1254 */     mfpsDTO.setAaz216(this.aeDTO.getAaz216());
/* 1255 */     mfpsDTO.setAaz217(this.aeDTO.getAaz217());
/* 1256 */     mfpsDTO.setAaz218(this.aeDTO.getAaz218());
/* 1257 */     List<Kci5> kci5List1 = sess.createQuery("from Kci5 b where b.aaz216=:aaz216").setLong("aaz216", this.aeDTO.getAaz216().longValue()).list();
/* 1258 */     for (int k = 0; k < kci5List1.size(); k++) {
/* 1259 */       sess.refresh(kci5List1.get(k));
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
/* 1275 */     List<Kci8> queryList = sess.createQuery("from Kci8 a where a.aaz216=:aaz216 order by a.eke033").setLong("aaz216", this.aeDTO.getAaz216().longValue()).list();
/*      */     
/* 1277 */     mfpsDTO.setKci5List1(kci5List1);
/* 1278 */     mfpsDTO.setQueryList(queryList);
/*      */     
/* 1280 */     sess.flush();
/* 1281 */     mfpsDTO.setAaz217(this.mrriDTO.getAaz217());
/* 1282 */     return mfpsDTO;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MedFundPaySectionDTO update2(MedReiRegInfDTO mrriDTO) throws AppException {
/* 1351 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/* 1352 */     HBSession sess = HBUtil.getHBSession();
/* 1353 */     if (!"".equals(mrriDTO.getEkc001()) && mrriDTO.getEkc001() != null) {
/* 1354 */       List<Kcz6> list = sess.createQuery("from Kcz6 where ekc001=" + Long.valueOf(mrriDTO.getEkc001().longValue())).list();
/* 1355 */       if (list.size() > 0) {
/* 1356 */         Kcz6 kcz6 = list.get(0);
/* 1357 */         if (kcz6.getAae016().equals("0")) {
/* 1358 */           throw new AppException("璇ユ鎶ラ攢姝ｅ湪璋冩煡涓紝涓嶈兘杩涜缁撶畻鎿嶄綔");
/*      */         }
/*      */       } 
/*      */     } 
/* 1362 */     Long aac001 = mrriDTO.getAac001();
/* 1363 */     DateUtil.parseDate(mrriDTO.getAae031());
/* 1364 */     Date sqlDate = new Date(DateUtil.parseDate(mrriDTO.getAae031()).getTime());
/* 1365 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*      */     try {
/* 1367 */       tmp = MedicalCommonBS.getQualification1(aac001, sqlDate);
/* 1368 */     } catch (Exception e) {
/* 1369 */       e.printStackTrace();
/*      */     } 
/* 1371 */     mfpsDTO.setAae140((String)tmp.get(Integer.valueOf(1)));
/* 1372 */     mfpsDTO.setEae020((String)tmp.get(Integer.valueOf(2)));
/* 1373 */     mfpsDTO.setAac001(mrriDTO.getAac001());
/* 1374 */     List<Kci5> kci5List = sess.createQuery("from Kci5 where aaz217=:aaz217").setLong("aaz217", mrriDTO.getAaz217().longValue()).list();
/* 1375 */     for (int i = 0; i < kci5List.size(); i++) {
/* 1376 */       Kci5 kci5 = kci5List.get(i);
/*      */       
/* 1378 */       kci5.setAaz002(mrriDTO.getAaz002());
/* 1379 */       mfpsDTO.setAaz216(kci5.getAaz216());
/* 1380 */       mfpsDTO.setAaz308(kci5.getAaz308());
/* 1381 */       sess.update(kci5);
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
/*      */ 
/*      */ 
/*      */     
/* 1412 */     List<Kci1> kci1List = sess.createQuery("from Kci1 where aaz218=:aaz218").setLong("aaz218", mrriDTO.getAaz218().longValue()).list();
/* 1413 */     Kci1 kci1 = kci1List.get(0);
/* 1414 */     kci1.setAaz002(mrriDTO.getAaz002());
/* 1415 */     sess.update(kci1);
/* 1416 */     sess.flush();
/*      */     
/* 1418 */     Connection conn = HBUtil.getHBSession().connection();
/*      */     
/*      */     try {
/* 1421 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_SaveReimburse(?,?,?) }");
/*      */       
/* 1423 */       proc.setLong(1, mrriDTO.getAaz217().longValue());
/* 1424 */       proc.registerOutParameter(2, 4);
/* 1425 */       proc.registerOutParameter(3, 12);
/* 1426 */       proc.execute();
/* 1427 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 1428 */       if (retcode.intValue() < 0) {
/* 1429 */         throw new AppException(proc.getString(3));
/*      */       }
/* 1431 */     } catch (SQLException e) {
/* 1432 */       e.printStackTrace();
/*      */     } 
/* 1434 */     mfpsDTO.setAaz217(mrriDTO.getAaz217());
/* 1435 */     return mfpsDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MedFundPaySectionDTO saveInfo(ReimburseInfoDTO riDTO) throws AppException {
/* 1442 */     MedFundPaySectionDTO mfpsDTO = new MedFundPaySectionDTO();
/* 1443 */     HBSession sess = HBUtil.getHBSession();
/* 1444 */     Long aac001 = riDTO.getAac001a();
/* 1445 */     DateUtil.parseDate(riDTO.getAae031a());
/* 1446 */     Date sqlDate = new Date(DateUtil.parseDate(riDTO.getAae031a()).getTime());
/* 1447 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*      */     try {
/* 1449 */       tmp = MedicalCommonBS.getQualification1(aac001, sqlDate);
/* 1450 */     } catch (Exception e) {
/* 1451 */       e.printStackTrace();
/*      */     } 
/* 1453 */     mfpsDTO.setAae140((String)tmp.get(Integer.valueOf(1)));
/* 1454 */     mfpsDTO.setEae020((String)tmp.get(Integer.valueOf(2)));
/* 1455 */     List<Kci5> kci5List = sess.createQuery("from Kci5 where aaz217=:aaz217").setLong("aaz217", riDTO.getAaz217a().longValue()).list();
/* 1456 */     for (int i = 0; i < kci5List.size(); i++) {
/* 1457 */       Kci5 kci5 = kci5List.get(i);
/*      */       
/* 1459 */       kci5.setAaz002(riDTO.getAaz002a());
/* 1460 */       sess.update(kci5);
/*      */     } 
/* 1462 */     List<Kci1> kci1List = sess.createQuery("from Kci1 where aaz218=:aaz218").setLong("aaz218", riDTO.getAaz218a().longValue()).list();
/* 1463 */     Kci1 kci1 = kci1List.get(0);
/* 1464 */     kci1.setAaz002(riDTO.getAaz002a());
/* 1465 */     sess.update(kci1);
/* 1466 */     sess.flush();
/*      */     
/* 1468 */     Connection conn = HBUtil.getHBSession().connection();
/*      */     
/*      */     try {
/* 1471 */       CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.p_SaveReimburse(?,?,?) }");
/*      */       
/* 1473 */       proc.setLong(1, riDTO.getAaz217a().longValue());
/* 1474 */       proc.registerOutParameter(2, 4);
/* 1475 */       proc.registerOutParameter(3, 12);
/* 1476 */       proc.execute();
/* 1477 */       Integer retcode = Integer.valueOf(proc.getInt(2));
/* 1478 */       if (retcode.intValue() < 0) {
/* 1479 */         throw new AppException(proc.getString(3));
/*      */       }
/* 1481 */     } catch (SQLException e) {
/* 1482 */       e.printStackTrace();
/*      */     } 
/* 1484 */     mfpsDTO.setAaz217(riDTO.getAaz217a());
/* 1485 */     return mfpsDTO;
/*      */   }
/*      */ 
/*      */   
/*      */   public void reimburseDel(Long aaz217) throws AppException {
/* 1490 */     HBSession sess = HBUtil.getHBSession();
/* 1491 */     List<Kci5> kci5List = sess.createQuery("from Kci5 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/*      */     
/* 1493 */     if (kci5List.size() > 0) {
/* 1494 */       Kci5 kci5 = kci5List.get(0);
/* 1495 */       List<Kci1> kci1List = sess.createQuery("from Kci1 a where a.aaz218=:aaz218").setLong("aaz218", kci5.getAaz218().longValue()).list();
/* 1496 */       Kci1 kci1 = kci1List.get(0);
/* 1497 */       List<Kci2> kci2List = sess.createQuery("from Kci2 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/* 1498 */       List<Kci3> kci3List = sess.createQuery("from Kci3 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/* 1499 */       List<Kci4> kci4List = sess.createQuery("from Kci4 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/* 1500 */       List<Kci6> kci6List = sess.createQuery("from Kci6 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/* 1501 */       List<Kci7> kci7List = sess.createQuery("from Kci7 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/* 1502 */       List<Kci8> kci8List = sess.createQuery("from Kci8 a where a.aaz217=:aaz217").setLong("aaz217", aaz217.longValue()).list();
/* 1503 */       List<Kcia> kciaList = sess.createQuery("from Kcia a where a.aaz308=:aaz308").setLong("aaz308", kci5.getAaz308().longValue()).list();
/* 1504 */       int s = kci4List.size();
/* 1505 */       for (int i = 0; i < s; i++) {
/* 1506 */         Kci4 kci4 = kci4List.get(i);
/* 1507 */         sess.delete(kci4);
/*      */       } 
/* 1509 */       Kci2 kci2 = kci2List.get(0);
/* 1510 */       Kci3 kci3 = kci3List.get(0);
/*      */       
/* 1512 */       if (kci6List.size() > 0) {
/* 1513 */         Kci6 kci6 = kci6List.get(0);
/* 1514 */         sess.delete(kci6);
/*      */       } 
/* 1516 */       Kci7 kci7 = kci7List.get(0);
/* 1517 */       if (kci8List.size() > 0) {
/* 1518 */         Kci8 kci8 = kci8List.get(0);
/* 1519 */         sess.delete(kci8);
/*      */       } 
/* 1521 */       if (kciaList.size() > 0) {
/* 1522 */         Kcia kcia = kciaList.get(0);
/* 1523 */         sess.delete(kcia);
/*      */       } 
/* 1525 */       sess.delete(kci1);
/* 1526 */       sess.delete(kci2);
/* 1527 */       sess.delete(kci3);
/* 1528 */       sess.delete(kci5);
/*      */       
/* 1530 */       sess.delete(kci7);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public RetCodeDTO getAddress(SearchDTO dto) throws AppException {
/* 1541 */     RetCodeDTO retcode = new RetCodeDTO();
/* 1542 */     HBSession sess = HBUtil.getHBSession();
/* 1543 */     Kc54 kc54 = null;
/* 1544 */     String s = " from Kc54 where aae100='1' and aac001= " + dto.getAac001() + " and aae145 in (" + dto.getAae145() + ") and rownum=1 ";
/* 1545 */     kc54 = (Kc54)sess.createQuery(String.valueOf(s) + " and aae061='1'").uniqueResult();
/* 1546 */     if (kc54 == null) {
/* 1547 */       kc54 = (Kc54)sess.createQuery(String.valueOf(s) + " and eaz050='1'").uniqueResult();
/*      */     }
/* 1549 */     if (kc54 == null) {
/* 1550 */       kc54 = (Kc54)sess.createQuery(String.valueOf(s) + " and eaz050='2'").uniqueResult();
/*      */     }
/* 1552 */     if (kc54 == null) {
/* 1553 */       return retcode;
/*      */     }
/* 1555 */     if (kc54.getAae145().equals("11")) {
/* 1556 */       String eaz050 = kc54.getEaz050();
/* 1557 */       if (eaz050 != null && !eaz050.equals("") && eaz050.equals("1")) {
/* 1558 */         eaz050 = "缁戝畾";
/*      */       }
/* 1560 */       if (eaz050 == null || eaz050.equals("") || eaz050.equals("2")) {
/* 1561 */         eaz050 = "鑷畾涔?;
/*      */       }
/* 1563 */       retcode.setAae006(kc54.getAae009() + ";" + kc54.getAae010() + ";" + eaz050);
/*      */     } 
/* 1565 */     if (kc54.getAae145().equals("12")) {
/* 1566 */       retcode.setAae006(" " + kc54.getEac015() + ";" + kc54.getEac016() + " ; " + kc54.getEac014());
/*      */     }
/* 1568 */     if (kc54.getAae145().equals("51"))
/*      */     {
/*      */ 
/*      */ 
/*      */       
/* 1573 */       retcode.setAae006(CodeManager.getValueByCode("AAE008", kc54.getAae008()) + ";" + kc54.getAae009() + ";" + kc54.getAae010());
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1579 */     retcode.setEke100(kc54.getEke100());
/*      */     
/* 1581 */     return retcode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getPrint(MedFundPaySectionDTO mfpsDTO) throws AppException {
/* 1589 */     HBSession sess = HBUtil.getHBSession();
/* 1590 */     Dybz d = new Dybz();
/* 1591 */     d.setAaz308(mfpsDTO.getAaz308());
/* 1592 */     d.setAac001(mfpsDTO.getAac001());
/* 1593 */     d.setAae013("0");
/* 1594 */     sess.save(d);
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
/*      */   public List<ywslInfoReturnDto> getywslInfo(Long aac001) throws AppException {
/* 1606 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/* 1608 */     SQLQuery sQLQuery = sess.createSQLQuery("select b.aae610,b.aae014,b.aae030,b.aae031,a.aac003,a.eac001,a.aae135,b.ake013,b.aae145, c.aae009 || ',' || sbp_public.f_Get_Codeview('AAE008',c.aae008) || ',' || c.aae010 || ',' || sbp_public.f_Get_Codeview('EAZ050',nvl(b.eaz050,'2')) xgxx,b.aae600,b.aae602,b.aae604,b.aae607,b.aae603,b.aae608,b.aae044,b.aaz107 aaz107 from ac01 a,ywsl b left join kc54 c on (c.aae145 in ('11','51') and c.aae100='1' and b.aac001=c.aac001 and b.eaz050=nvl(c.eaz050,'2'))  where a.aac001=b.aac001  and to_char(b.aae014,'yyyymmdd') >= to_char(last_day(add_months(sysdate,-4))+1,'yyyymmdd')  and b.aae100='1'  and a.aac001=:aac001  order by aae014");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1615 */     sQLQuery.setLong("aac001", aac001.longValue());
/* 1616 */     List<ywslInfoReturnDto> list = new ArrayList();
/* 1617 */     Iterator<?> iterator = sQLQuery.list().iterator();
/* 1618 */     while (iterator.hasNext()) {
/* 1619 */       ywslInfoReturnDto dto = new ywslInfoReturnDto();
/* 1620 */       Object[] obj = (Object[])iterator.next();
/* 1621 */       dto.setAae610(Long.valueOf(obj[0].toString()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1629 */       dto.setAae014(obj[1].toString().trim());
/* 1630 */       if (obj[2] != null) {
/* 1631 */         dto.setAae030(Long.valueOf(obj[2].toString()));
/*      */       }
/* 1633 */       if (obj[3] != null) {
/* 1634 */         dto.setAae031(Long.valueOf(obj[3].toString()));
/*      */       }
/* 1636 */       if (obj[4] != null) {
/* 1637 */         dto.setAac003(obj[4].toString());
/*      */       }
/* 1639 */       if (obj[5] != null) {
/* 1640 */         dto.setEac001(obj[5].toString());
/*      */       }
/* 1642 */       if (obj[6] != null) {
/* 1643 */         dto.setAae135(obj[6].toString());
/*      */       }
/* 1645 */       if (obj[7] != null) {
/* 1646 */         dto.setAke013(obj[7].toString());
/*      */       }
/* 1648 */       if (obj[8] != null) {
/* 1649 */         dto.setAae145(obj[8].toString());
/*      */       }
/* 1651 */       if (obj[9] != null) {
/* 1652 */         dto.setXgxx(obj[9].toString());
/*      */       }
/* 1654 */       if (obj[10] != null) {
/* 1655 */         dto.setAae600(obj[10].toString());
/*      */       }
/* 1657 */       if (obj[11] != null) {
/* 1658 */         dto.setAae602(Double.valueOf(obj[11].toString()));
/*      */       }
/* 1660 */       if (obj[12] != null) {
/* 1661 */         dto.setAae604(obj[12].toString());
/*      */       }
/* 1663 */       if (obj[13] != null) {
/* 1664 */         dto.setAae607(Double.valueOf(obj[13].toString()));
/*      */       }
/* 1666 */       if (obj[14] != null) {
/* 1667 */         dto.setAae603(obj[14].toString());
/*      */       }
/* 1669 */       if (obj[15] != null) {
/* 1670 */         dto.setAae608(obj[15].toString());
/*      */       }
/* 1672 */       if (obj[16] != null) {
/* 1673 */         dto.setAae044(obj[16].toString());
/*      */       }
/* 1675 */       if (obj[17] != null) {
/* 1676 */         dto.setAaz107(Long.valueOf(obj[17].toString().trim()));
/*      */       }
/*      */       
/* 1679 */       list.add(dto);
/*      */     } 
/*      */     
/* 1682 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ExpenseEntryDTO getHandlingInfo(ExpenseEntryDTO dto) throws AppException {
/* 1692 */     HBSession sess = HBUtil.getHBSession();
/* 1693 */     ExpenseEntryDTO eedto = new ExpenseEntryDTO();
/* 1694 */     String hql = "from Kc01 a,Ac01 b,Kc54 c,Sysuser s,Ab52 d where b.aac001=a.aac001 and s.username=a.aae011  and c.eke100(+)=a.eke100 and a.aae100='1' and a.aka130='53' and a.aae016='1' and d.aae008(+)=c.aae008  and not exists (select d from Kc25 d, Kc29 e where e.aaz217 = d.aaz217 and d.aka077 = '0' and d.aac001 = a.aac001 and e.ekc001=a.ekc001)";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1701 */     if (dto.getAac001().longValue() > 0L) {
/* 1702 */       hql = String.valueOf(hql) + " and a.aac001=" + dto.getAac001();
/*      */     }
/* 1704 */     List<?> list = sess.createQuery(hql).list();
/* 1705 */     eedto.setList(list);
/* 1706 */     return eedto;
/*      */   }
/*      */   
/*      */   public void saveHandlingInfo(Long ekc001) throws AppException {
/* 1710 */     HBSession sess = HBUtil.getHBSession();
/* 1711 */     Kc01 kc01 = new Kc01();
/* 1712 */     kc01.setEkc001(ekc001);
/* 1713 */     Long aaz002 = BusinessLogBS.initializeBusLog("K10067", "2");
/* 1714 */     kc01.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "KC01"));
/* 1715 */     kc01.setAaz002(aaz002);
/* 1716 */     kc01.setAac001(this.mrriDTO.getAac001());
/* 1717 */     kc01.setAaz107(this.mrriDTO.getAaz107());
/* 1718 */     kc01.setEkz001("0");
/* 1719 */     kc01.setAkc264(this.mrriDTO.getAkc264());
/* 1720 */     kc01.setAae030(DateUtil.sysDateToNum());
/* 1721 */     kc01.setAae031(DateUtil.sysDateToNum());
/* 1722 */     kc01.setAae145(this.mrriDTO.getAae145());
/* 1723 */     kc01.setAae100("1");
/* 1724 */     kc01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1725 */     kc01.setAae036(HBUtil.getSysdate());
/* 1726 */     kc01.setAae016("1");
/* 1727 */     kc01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1728 */     kc01.setAae015(HBUtil.getSysdate());
/* 1729 */     kc01.setEae007(Long.valueOf(Long.parseLong(this.mrriDTO.getAae030().replace("-", ""))));
/* 1730 */     kc01.setEae008(Long.valueOf(Long.parseLong(this.mrriDTO.getAae031().replace("-", ""))));
/* 1731 */     kc01.setAka130(this.mrriDTO.getAka130());
/* 1732 */     sess.save(kc01);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReiExpEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
