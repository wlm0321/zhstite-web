/*      */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.odin.framework.util.Arith;
/*      */ import com.insigma.odin.framework.util.BeanUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransoutApplyEventBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*      */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ae08;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic13;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic13Id;
/*      */ import com.insigma.siis.local.common.IEvent;
/*      */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepay.BenefitOncePayFormDTO;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Iterator;
/*      */ import java.util.LinkedList;
/*      */ import java.util.List;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ 
/*      */ public class BeneFitOnlinePayBS implements IEvent {
/*      */   private Long aaz002;
/*      */   private BenefitOncePayFormDTO benefitOncePayFormDTO;
/*      */   
/*      */   public Long getAaz002() {
/*   46 */     return this.aaz002;
/*      */   }
/*      */ 
/*      */   
/*      */   public BeneFitOnlinePayBS() {}
/*      */ 
/*      */   
/*      */   public BeneFitOnlinePayBS(Long aaz002) {
/*   54 */     this.aaz002 = aaz002;
/*      */   }
/*      */ 
/*      */   
/*      */   public BeneFitOnlinePayBS(Long aaz002, BenefitOncePayFormDTO benefitOncePayFormDTO) {
/*   59 */     this.aaz002 = aaz002;
/*   60 */     this.benefitOncePayFormDTO = benefitOncePayFormDTO;
/*      */   }
/*      */   public boolean checkIndustrialInjuries(Long aac001) {
/*   63 */     HBSession sess = HBUtil.getHBSession();
/*   64 */     Query query = sess.createQuery("select count(*) from Ac60 where eae003='30' and aac001=:aac001 and aae116='0'");
/*   65 */     query.setLong("aac001", aac001.longValue());
/*   66 */     List<Long> list = query.list();
/*   67 */     if (((Long)list.get(0)).longValue() < 1L) {
/*   68 */       return false;
/*      */     }
/*   70 */     return true;
/*      */   }
/*      */   
/*      */   public BenefitCalculateDTO benifitInitialization(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*   74 */     benefitCalculateDTO.setAae200(new Long(0L));
/*   75 */     benefitCalculateDTO.setAae201(new Long(0L));
/*   76 */     benefitCalculateDTO.setEic014(Double.valueOf(0.0D));
/*   77 */     benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*   78 */     benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*   79 */     benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*   80 */     benefitCalculateDTO.setEic008(Double.valueOf(0.0D));
/*   81 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/*   82 */       benefitCalculateDTO.setAic249(Double.valueOf(0.0D));
/*   83 */       benefitCalculateDTO.setAic250(Double.valueOf(0.0D));
/*      */     } 
/*   85 */     benefitCalculateDTO.setEic015(Double.valueOf(0.0D));
/*   86 */     benefitCalculateDTO.setEac046(Double.valueOf(0.0D));
/*   87 */     return benefitCalculateDTO;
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
/*      */   public List<KeyAndValueDTO<String, String>> getCheckPerson(Long aac001) throws AppException {
/*   99 */     LinkedList<KeyAndValueDTO<String, String>> dto = null;
/*  100 */     List<Long> list_aaz159 = null;
/*  101 */     HBSession session = HBUtil.getHBSession();
/*  102 */     Query query = session
/*  103 */       .createQuery("from Ac02 where aac001 =:aac001 and aac008 = '4' and eac070 in ('0','1') and aae140 like '1%' and aae140 not in ('12','17') ");
/*  104 */     query.setLong("aac001", aac001.longValue());
/*  105 */     List<Ac02> list = query.list();
/*  106 */     if (list == null || list.isEmpty())
/*  107 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  108 */     list_aaz159 = new ArrayList<Long>();
/*  109 */     for (int i = 0; i < list.size(); i++) {
/*  110 */       list_aaz159.add(((Ac02)list.get(i)).getAaz159());
/*      */     }
/*      */     
/*  113 */     SQLQuery sqlquery = session
/*  114 */       .createSQLQuery("Select a.aae140,sbp_public.f_Get_Codeview('AAE140',a.aae140) From ac02 a Where Not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) And Not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159) And a.aaz159 in (:aaz159)");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  119 */     sqlquery.setParameterList("aaz159", list_aaz159);
/*  120 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  121 */     if (!ite.hasNext())
/*  122 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  123 */     dto = new LinkedList<KeyAndValueDTO<String, String>>();
/*  124 */     while (ite.hasNext()) {
/*  125 */       KeyAndValueDTO<String, String> dto_aae140 = new KeyAndValueDTO();
/*  126 */       Object[] obj = ite.next();
/*  127 */       dto_aae140.setKey(obj[0].toString());
/*  128 */       dto_aae140.setValue(obj[1].toString());
/*  129 */       dto.add(dto_aae140);
/*      */     } 
/*  131 */     if (dto.size() > 1)
/*  132 */       dto.addFirst(new KeyAndValueDTO("-1", "鎵€鏈?)); 
/*  133 */     return dto;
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
/*      */   public Long checkPersonInsure(Long aac001, String aae140, String eac070) throws AppException {
/*  150 */     HBSession session = HBUtil.getHBSession();
/*  151 */     Query query = session
/*  152 */       .createQuery("from Ac02 where aac001 = :aac001 and aae140 =:aae140");
/*  153 */     query.setLong("aac001", aac001.longValue());
/*  154 */     query.setString("aae140", aae140);
/*  155 */     List<Ac02> list_ac02 = query.list();
/*  156 */     if (list_ac02 == null || list_ac02.isEmpty())
/*  157 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪" + 
/*  158 */           CodeManager.getValueByCode("AAE140", aae140) + "鍙備繚璁板綍"); 
/*  159 */     if (list_ac02.size() > 1)
/*  160 */       throw new AppException("璇ヤ汉鍛? + 
/*  161 */           CodeManager.getValueByCode("AAE10", aae140) + "瀛樺湪澶氭潯鍙備繚璁板綍"); 
/*  162 */     Ac02 ac02 = list_ac02.get(0);
/*  163 */     if (!"4".equals(ac02.getAac008()))
/*  164 */       throw new AppException("璇ヤ汉鍛? + 
/*  165 */           CodeManager.getValueByCode("AAE140", aae140) + "鏈粓姝?); 
/*  166 */     if ("0".equals(eac070)) {
/*  167 */       if (!"0".equals(ac02.getEac070()) && !"1".equals(ac02.getEac070()))
/*  168 */         throw new AppException("璇ヤ汉鍛? + 
/*  169 */             CodeManager.getValueByCode("AAE140", aae140) + "闈炲湪鑱?); 
/*  170 */     } else if ("1".equals(eac070) && (
/*  171 */       "0".equals(ac02.getEac070()) || "1".equals(ac02.getEac070()))) {
/*  172 */       throw new AppException("璇ヤ汉鍛? + 
/*  173 */           CodeManager.getValueByCode("AAE140", aae140) + "闈為€€浼?);
/*      */     } 
/*  175 */     SQLQuery sqlquery = session
/*  176 */       .createSQLQuery("select c.aaa121,c.aae016 from ic03 a,aa50 b,ae02 c where a.aaz308 = b.aaz308 and b.aaz002 = c.aaz002 and a.aaz159 = :aaz159 and a.aae160 in ('60','62')");
/*      */     
/*  178 */     sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/*  179 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  180 */     if (ite.hasNext()) {
/*  181 */       Object[] obj = ite.next();
/*  182 */       String aaa121 = obj[0].toString();
/*  183 */       String aae016 = obj[1].toString();
/*  184 */       if (!"0".equals(aae016)) {
/*  185 */         throw new AppException("璇ヤ汉鍛? + 
/*  186 */             CodeManager.getValueByCode("AAE140", aae140) + 
/*  187 */             "宸茬粡鍔炵悊杩? + 
/*  188 */             CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛?);
/*      */       }
/*  190 */       throw new AppException("璇ヤ汉鍛? + 
/*  191 */           CodeManager.getValueByCode("AAE140", aae140) + 
/*  192 */           "宸茬粡鐢宠鍔炵悊" + 
/*  193 */           CodeManager.getValueByCode("AAA121", aaa121) + 
/*  194 */           "涓氬姟锛屼絾鏈鏍革紒");
/*      */     } 
/*      */     
/*  197 */     sqlquery = session
/*  198 */       .createSQLQuery("select c.aaa121,c.aae016 from ic05 a,aa50 b,ae02 c where a.aaz308 = b.aaz308 and b.aaz002 = c.aaz002 and a.aaz159 = :aaz159");
/*      */     
/*  200 */     sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/*  201 */     ite = sqlquery.list().iterator();
/*  202 */     if (ite.hasNext()) {
/*  203 */       Object[] obj = ite.next();
/*  204 */       String aaa121 = obj[0].toString();
/*  205 */       String aae016 = obj[1].toString();
/*  206 */       if (!"0".equals(aae016)) {
/*  207 */         throw new AppException("璇ヤ汉鍛? + 
/*  208 */             CodeManager.getValueByCode("AAE140", aae140) + 
/*  209 */             "宸茬粡鍔炵悊杩? + 
/*  210 */             CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛?);
/*      */       }
/*  212 */       throw new AppException("璇ヤ汉鍛? + 
/*  213 */           CodeManager.getValueByCode("AAE140", aae140) + 
/*  214 */           "宸茬粡鐢宠鍔炵悊" + 
/*  215 */           CodeManager.getValueByCode("AAA121", aaa121) + 
/*  216 */           "涓氬姟锛屼絾鏈鏍革紒");
/*      */     } 
/*      */     
/*  219 */     return ac02.getAaz159();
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
/*      */   public List<BenefitDTO> calculateBenefitOnline(Long aac001, String aae140) throws AppException {
/*  235 */     HBSession session = HBUtil.getHBSession();
/*  236 */     SQLQuery sqlquery = null;
/*  237 */     List<BenefitDTO> list_aaz159 = null;
/*  238 */     if ("-1".equals(aae140)) {
/*  239 */       sqlquery = session
/*  240 */         .createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 like '1%' and a.eac070 in ('0','1') and a.aae140 not in ('12','17')  and a.aac008 = '4' and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists (Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  245 */       sqlquery.setLong("aac001", aac001.longValue());
/*      */     } else {
/*  247 */       sqlquery = session
/*  248 */         .createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 =:aae140 and a.eac070 in ('0','1')  and a.aac008 = '4' and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists (Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  253 */       sqlquery.setLong("aac001", aac001.longValue());
/*  254 */       sqlquery.setString("aae140", aae140);
/*      */     } 
/*  256 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  257 */     if (!ite.hasNext())
/*  258 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  259 */     list_aaz159 = new ArrayList<BenefitDTO>();
/*  260 */     while (ite.hasNext()) {
/*  261 */       Object[] obj = ite.next();
/*  262 */       Long aaz159_temp = Long.valueOf(obj[0].toString());
/*  263 */       String aae140_temp = obj[1].toString();
/*  264 */       Long aic001_temp = Long.valueOf(obj[2].toString());
/*  265 */       list_aaz159.add(new BenefitDTO(aaz159_temp, aae140_temp, Double.valueOf(0.0D), Double.valueOf(0.0D), 
/*  266 */             Long.valueOf(0L), aic001_temp));
/*      */     } 
/*  268 */     return list_aaz159;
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
/*      */   public KeyAndValueDTO<Double, Double> getIncumbencyPersonnelAccount(List<BenefitDTO> list_aaz159) throws AppException {
/*  280 */     List<Long> list = null;
/*  281 */     KeyAndValueDTO<Double, Double> dto = new KeyAndValueDTO(
/*  282 */         Double.valueOf(0.0D), Double.valueOf(0.0D));
/*  283 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  284 */       return dto; 
/*  285 */     list = new ArrayList<Long>();
/*  286 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  287 */       if (!"13".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()))
/*      */       {
/*  289 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159()); } 
/*      */     } 
/*  291 */     if (list.isEmpty())
/*  292 */       return dto; 
/*  293 */     HBSession session = HBUtil.getHBSession();
/*  294 */     SQLQuery sqlquery = session
/*  295 */       .createSQLQuery("Select nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0) eic005,nvl(Sum(a.eac028+a.eac030),0) eic006  From Ic02 a,(Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159) Group By a.aaz159) b Where a.aaz159 = b.aaz159 And a.aae001 = b.aae001 ");
/*      */ 
/*      */ 
/*      */     
/*  299 */     sqlquery.setParameterList("aaz159", list);
/*  300 */     Object[] obj = (Object[])sqlquery.uniqueResult();
/*  301 */     if (obj != null) {
/*  302 */       dto.setKey(Double.valueOf(obj[0].toString()));
/*  303 */       dto.setValue(Double.valueOf(obj[1].toString()));
/*      */     } 
/*  305 */     return dto;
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
/*      */   public List<BenefitDTO> getIncumbencyPersonnelAccountByAae140(List<BenefitDTO> list_aaz159) throws AppException {
/*  318 */     List<BenefitDTO> list_ic02 = new ArrayList<BenefitDTO>();
/*  319 */     List<Long> list_temp = new ArrayList<Long>();
/*  320 */     List<Long> list = null;
/*  321 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  322 */       return null; 
/*  323 */     list = new ArrayList<Long>();
/*  324 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  325 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*      */     }
/*  327 */     if (list.isEmpty())
/*  328 */       return null; 
/*  329 */     HBSession session = HBUtil.getHBSession();
/*  330 */     SQLQuery sqlquery = session
/*  331 */       .createSQLQuery("Select a.aaz159,c.aae140, decode(c.aae140,'13',0,nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0)) eic005,decode(c.aae140,'13',0,nvl(Sum(a.eac028+a.eac030),0)) eic006,decode(c.aae140,'13',0,nvl(Sum(a.eac058),0)) aic079,decode(c.aae140,'13','0',nvl(sum(c.aic001),0)) aic001 From Ic02 a, (Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159)  Group By a.aaz159) b,Ac02 c Where a.aaz159 = b.aaz159 and a.aaz159 = c.aaz159 And a.aae001 = b.aae001 group by a.aaz159,c.aae140 order by c.aae140");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  341 */     sqlquery.setParameterList("aaz159", list);
/*  342 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  343 */     while (ite.hasNext()) {
/*  344 */       Object[] obj = ite.next();
/*  345 */       BenefitDTO dto = new BenefitDTO();
/*  346 */       dto.setAaz159(Long.valueOf(obj[0].toString()));
/*  347 */       dto.setAae140(obj[1].toString());
/*  348 */       dto.setEic005(Double.valueOf(obj[2].toString()));
/*  349 */       dto.setEic006(Double.valueOf(obj[3].toString()));
/*  350 */       dto.setAic079(Long.valueOf(obj[4].toString()));
/*  351 */       dto.setAic001(Long.valueOf(obj[5].toString()));
/*  352 */       list_ic02.add(dto);
/*  353 */       list_temp.add(Long.valueOf(obj[0].toString()));
/*      */     } 
/*  355 */     if (list_temp.isEmpty()) {
/*  356 */       for (int k = 0; k < list_aaz159.size(); k++)
/*  357 */         list_ic02.add(new BenefitDTO(((BenefitDTO)list_aaz159.get(k)).getAaz159(), (
/*  358 */               (BenefitDTO)list_aaz159.get(k)).getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), (
/*  359 */               (BenefitDTO)list_aaz159.get(k)).getAic001())); 
/*  360 */       return list_ic02;
/*  361 */     }  if (!list_temp.isEmpty() && list_temp.containsAll(list))
/*  362 */       return list_ic02; 
/*  363 */     for (int j = 0; j < list_aaz159.size(); j++) {
/*  364 */       if (!list_temp.contains(((BenefitDTO)list_aaz159.get(j)).getAaz159()))
/*      */       {
/*  366 */         list_ic02.add(new BenefitDTO(((BenefitDTO)list_aaz159.get(j)).getAaz159(), (
/*  367 */               (BenefitDTO)list_aaz159.get(j)).getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), (
/*  368 */               (BenefitDTO)list_aaz159.get(j)).getAic001())); } 
/*      */     } 
/*  370 */     return list_ic02;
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
/*      */   public Long getAae041(List<BenefitDTO> list_aaz159, Long aac001, String eac040) throws AppException {
/*  385 */     Long aae041 = null;
/*  386 */     List<Long> list = new ArrayList<Long>();
/*  387 */     List<String> list_aae140 = new ArrayList<String>();
/*  388 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  389 */       return null; 
/*  390 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  391 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*  392 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*      */     } 
/*  394 */     if (list.isEmpty())
/*  395 */       return null; 
/*  396 */     HBSession session = HBUtil.getHBSession();
/*  397 */     List<Long> list_aaz223 = new ArrayList<Long>();
/*  398 */     List<Ac43> list_ac43 = null;
/*  399 */     if ("2".equals(eac040) || "3".equals(eac040) || "4".equals(eac040) || 
/*  400 */       "6".equals(eac040)) {
/*  401 */       SQLQuery query = session
/*  402 */         .createSQLQuery("Select aaz223 From ac43 Where Aaz159 in (:aaz159) And aae078 = '0' and eac002 = '0' and aae017 = '0' And aae140 in ('10','11') And  Aae003 >Sbp_Public.f_Add_Month(Sbp_Public.f_Get_Yearmonth(Sysdate, 1),-1 *Sbp_Public.f_Get_Policypara('JFDZZHYS'))");
/*      */ 
/*      */ 
/*      */       
/*  406 */       query.setParameterList("aaz159", list);
/*  407 */       Iterator ite = query.list().iterator();
/*  408 */       while (ite.hasNext()) {
/*  409 */         Object aaz223 = ite.next();
/*  410 */         list_aaz223.add(Long.valueOf(aaz223.toString()));
/*      */       } 
/*  412 */       if (list_aaz223 != null && !list_aaz223.isEmpty()) {
/*  413 */         Query query_ac43 = session
/*  414 */           .createQuery("select a from Ac43 a where a.aaz223 in (:aaz223)");
/*  415 */         query_ac43.setParameterList("aaz223", list_aaz223);
/*  416 */         list_ac43 = query_ac43.list();
/*  417 */         if (list_ac43 != null && !list_ac43.isEmpty()) {
/*  418 */           for (int j = 0; j < list_ac43.size(); j++) {
/*  419 */             ((Ac43)list_ac43.get(j)).setAae078("3");
/*  420 */             session.update(list_ac43.get(j));
/*      */           } 
/*      */         }
/*      */       } 
/*  424 */       session.flush();
/*      */     } 
/*  426 */     SQLQuery sqlquery = session
/*  427 */       .createSQLQuery(" Select Max(aae003) From  (select max(aae003) aae003 from Ac43 where aaz159 in (:aaz159)  and aae017 = '0' and aae078<>'0' and eac002 = '0' Union All  Select max(to_number(aae001||Lpad(aic079,2,'0'))) aae003 From  ica5 Where aac001 = :aac001 And aae140 in (:aae140) and aae001<1998 And aic079<>0)");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  432 */     sqlquery.setParameterList("aaz159", list);
/*  433 */     sqlquery.setParameterList("aae140", list_aae140);
/*  434 */     sqlquery.setLong("aac001", aac001.longValue());
/*  435 */     Object obj = sqlquery.uniqueResult();
/*  436 */     if (obj != null)
/*  437 */       aae041 = Long.valueOf(obj.toString()); 
/*  438 */     if (list_ac43 != null && !list_ac43.isEmpty()) {
/*  439 */       for (int j = 0; j < list_ac43.size(); j++) {
/*  440 */         ((Ac43)list_ac43.get(j)).setAae078("0");
/*  441 */         session.update(list_ac43.get(j));
/*      */       } 
/*      */     }
/*  444 */     session.flush();
/*  445 */     return aae041;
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
/*      */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(List<BenefitDTO> list_aaz159, Long aac001, Long aac006, String eac044) throws AppException {
/*  460 */     Double eac014 = Double.valueOf(0.0D);
/*  461 */     Long aab050 = Long.valueOf(0L);
/*  462 */     Long aic001 = Long.valueOf(0L);
/*  463 */     KeyAndValueDTO<Double, Long> dto = new KeyAndValueDTO(
/*  464 */         eac014, aab050);
/*  465 */     if (!"02".equals(eac044) && !"03".equals(eac044))
/*  466 */       return dto; 
/*  467 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  468 */       return dto; 
/*  469 */     List<Long> list = new ArrayList<Long>();
/*  470 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  471 */       if ("10".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()) && 
/*  472 */         !list.contains(((BenefitDTO)list_aaz159.get(i)).getAaz159())) {
/*  473 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*      */       }
/*      */     } 
/*  476 */     if (list.isEmpty())
/*  477 */       return dto; 
/*  478 */     if (list.size() > 1)
/*  479 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉′紒涓氬吇鑰佸弬淇濊褰曪紒"); 
/*  480 */     HBSession session = HBUtil.getHBSession();
/*  481 */     Ac02 ac02 = (Ac02)session.get(Ac02.class, list.get(0));
/*  482 */     if (ac02 == null)
/*  483 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浼佷笟鍏昏€佸弬淇濊褰曪紒"); 
/*  484 */     if (ac02.getAic001() != null)
/*  485 */       aic001 = ac02.getAic001(); 
/*  486 */     aab050 = ac02.getAab050();
/*  487 */     list_aaz159.clear();
/*  488 */     list_aaz159.add(new BenefitDTO(ac02.getAaz159(), ac02.getAae140(), Double.valueOf(0.0D), 
/*  489 */           Double.valueOf(0.0D), Long.valueOf(0L), Long.valueOf(0L)));
/*  490 */     Long lasttime = getAae041(list_aaz159, aac001, "2");
/*  491 */     if (lasttime.intValue() > aac006.intValue())
/*  492 */       aac006 = lasttime; 
/*  493 */     Double eac015 = getCalcAvgWageTow(ac02.getAac001(), ac02.getAaz159(), 
/*  494 */         aac006, aic001);
/*  495 */     SQLQuery sqlquery = session
/*  496 */       .createSQLQuery("select round(a.eaa023/12,2) eaa023 from Aa02 a where eaa022='02' and  a.eaa021= (select Max(eaa021) from Aa02  where eaa022='02'  and SubStr(eaa021,1,4) <= :eaa021)");
/*      */ 
/*      */     
/*  499 */     sqlquery.setString("eaa021", aac006.toString().substring(0, 4));
/*  500 */     Object obj = sqlquery.uniqueResult();
/*  501 */     if (obj == null)
/*  502 */       throw new AppException("鍙栦笉鍒板叏鐪佸湪宀楄亴宸ュ钩鍧囧伐璧勫弬鏁?"); 
/*  503 */     if (eac044.equalsIgnoreCase("02")) {
/*      */       
/*  505 */       double ym = getEac003Sum(ac02.getAac001(), "2").doubleValue();
/*  506 */       sqlquery.setString("eaa021", "1997");
/*  507 */       Object obj1 = sqlquery.uniqueResult();
/*  508 */       if (obj1 == null)
/*  509 */         throw new AppException("鍙栦笉鍒板叏鐪佸湪宀楄亴宸ュ钩鍧囧伐璧勫弬鏁?"); 
/*  510 */       double month_sum = ym + aic001.longValue();
/*  511 */       Double year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + 
/*  512 */             month_sum + "/12) ", " dual ", ""));
/*  513 */       Double aae006 = Double.valueOf(Arith.round(Arith.mul(Double.valueOf(
/*  514 */                 obj1.toString()).doubleValue(), eac015.doubleValue()), 2));
/*  515 */       eac014 = Double.valueOf(Arith.mul(Arith.round(Arith.mul(aae006.doubleValue(), 
/*  516 */                 year.doubleValue()), 2), 2.0D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  526 */       dto.setKey(eac014);
/*  527 */       dto.setValue(aab050);
/*      */     }
/*  529 */     else if (eac044.equalsIgnoreCase("03")) {
/*  530 */       double ym = getEac003Sum(ac02.getAac001(), "1").doubleValue();
/*  531 */       double month_sum = ym + aic001.longValue();
/*  532 */       Double year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + 
/*  533 */             month_sum + "/12) ", " dual ", ""));
/*  534 */       Double aae006 = Double.valueOf(Arith.round(Arith.mul(
/*  535 */               Double.valueOf(obj.toString()).doubleValue(), 
/*  536 */               eac015.doubleValue()), 2));
/*  537 */       eac014 = Double.valueOf(Arith.round(Arith.mul(aae006.doubleValue(), 
/*  538 */               year.doubleValue()), 2));
/*  539 */       dto.setKey(eac014);
/*  540 */       dto.setValue(aab050);
/*      */     } 
/*  542 */     return dto;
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
/*      */   private Double getCalcAvgWageTow(Long aac001, Long aaz159, Long aae042, Long aic001) throws AppException {
/*  557 */     String field = "sbp_benefitpay.F_CalcAvgWageIndexJob( " + aac001 + "," + 
/*  558 */       aaz159 + "," + aic001 + "," + aae042 + ")";
/*  559 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/*  560 */     if (avgWage == null || avgWage.equals("")) {
/*  561 */       return Double.valueOf(0.0D);
/*      */     }
/*  563 */     return Double.valueOf(avgWage);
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
/*      */   private Long getEac003Sum(Long aac001, String flag) throws AppException {
/*  576 */     HBSession session = HBUtil.getHBSession();
/*  577 */     StringBuffer sql = new StringBuffer();
/*  578 */     if (flag.equals("1")) {
/*  579 */       sql
/*  580 */         .append("select nvl(sum(eac003),0) eac003 from ic13 where aac001=:aac001");
/*  581 */     } else if (flag.equals("2")) {
/*  582 */       sql
/*  583 */         .append("select nvl(sum(eac003),0) eac003 from ic13 where aae001<=1997 and aac001=:aac001");
/*  584 */     } else if (flag.equals("3")) {
/*  585 */       sql
/*  586 */         .append("select nvl(sum(eac003),0) eac003 from ic13 where aae001>=1998 and aac001=:aac001");
/*      */     } 
/*  588 */     SQLQuery sqlquery = session.createSQLQuery(sql.toString());
/*  589 */     sqlquery.setLong("aac001", aac001.longValue());
/*  590 */     return Long.valueOf(sqlquery.uniqueResult().toString());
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
/*      */   public Double getEic008all(List<BenefitDTO> list_aaz159) throws AppException {
/*  603 */     Double eic008 = Double.valueOf(0.0D);
/*  604 */     List<Long> list_13 = new ArrayList<Long>();
/*  605 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  606 */       return eic008; 
/*  607 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  608 */       if ("13".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()))
/*  609 */         list_13.add(((BenefitDTO)list_aaz159.get(i)).getAaz159()); 
/*      */     } 
/*  611 */     if (list_13.isEmpty())
/*  612 */       return eic008; 
/*  613 */     HBSession session = HBUtil.getHBSession();
/*  614 */     SQLQuery sqlquery = session
/*  615 */       .createSQLQuery("select round(nvl(sum(a.aae022),0)*0.3,2) from Ac43 a where a.aaz159 in (:aaz159) and  a.aae078<>'0' and a.eac002 = '0' and a.aae017 = '0'");
/*      */     
/*  617 */     sqlquery.setParameterList("aaz159", list_13);
/*  618 */     eic008 = Double.valueOf(sqlquery.uniqueResult().toString());
/*  619 */     return eic008;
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
/*      */   public void createElementInfo(Long aac001, Long aae042) throws AppException {
/*  631 */     Query query_ac02 = HBUtil.getHBSession().createQuery(
/*  632 */         "from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 ");
/*  633 */     query_ac02.setLong("aac001", aac001.longValue());
/*  634 */     query_ac02.setString("aae140", "10");
/*  635 */     List<Ac02> list_ac02 = query_ac02.list();
/*  636 */     if (list_ac02.size() > 0) {
/*  637 */       Ac02 ac02 = list_ac02.get(0);
/*  638 */       List<OldAgeElementDTO> list = (new OldAgeElementBS()).newElementInfo(
/*  639 */           aac001, ac02.getAaz159(), aae042);
/*  640 */       if (!list.isEmpty()) {
/*  641 */         HBSession sess = HBUtil.getHBSession();
/*      */         
/*  643 */         List<Ic13> ic13Lst = sess.createQuery(
/*  644 */             "from Ic13 t where t.id.aac001=:aac001").setLong(
/*  645 */             "aac001", aac001.longValue()).list();
/*  646 */         for (int j = 0; j < ic13Lst.size(); j++) {
/*  647 */           sess.delete(ic13Lst.get(j));
/*      */         }
/*  649 */         sess.flush();
/*  650 */         for (OldAgeElementDTO dto : list) {
/*  651 */           Ic13 ic13 = new Ic13();
/*  652 */           Ic13Id id = new Ic13Id();
/*  653 */           BeanUtil.propertyCopy(dto, ic13);
/*  654 */           BeanUtil.propertyCopy(dto, id);
/*  655 */           ic13.setId(id);
/*  656 */           sess.save(ic13);
/*      */         } 
/*  658 */         sess.flush();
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
/*      */ 
/*      */   
/*      */   public void OldAccountAccrual(List<BenefitDTO> list, String eac040, Long aae030) throws AppException {
/*  673 */     OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/*  674 */     if (list == null || list.isEmpty())
/*      */       return; 
/*  676 */     for (int i = 0; i < list.size(); i++) {
/*  677 */       if (!"13".equals(((BenefitDTO)list.get(i)).getAae140()))
/*      */       {
/*  679 */         bs.OldAccountCalculate(((BenefitDTO)list.get(i)).getAaz159(), aae030, eac040);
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
/*      */   
/*      */   private Long getUnitId(List<BenefitDTO> list_aaz159, Long aac001) throws AppException {
/*  693 */     HBSession session = HBUtil.getHBSession();
/*  694 */     Long aaz001 = Long.valueOf(0L);
/*  695 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  696 */       return aaz001; 
/*  697 */     List<Long> list = new ArrayList<Long>();
/*  698 */     List<String> list_aae140 = new ArrayList<String>();
/*  699 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  700 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*  701 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*      */     } 
/*  703 */     SQLQuery sqlquery = session
/*  704 */       .createSQLQuery("Select distinct a.aaz001,a.aae140 From ac43 a  Where a.aaz159 In (:aaz159) And a.aae140 In ('10','11') And  a.aae003 = (Select Max(aae003) From ac43  Where aaz159 In (:aaz159) And aae140  In ('10','11') and eac002 = '0' and aae017 = '0' and aae078<>'0' ) and  a.eac002 = '0' and a.aae017 = '0' and a.aae078<>'0' Order By a.aae140 Desc");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  709 */     sqlquery.setParameterList("aaz159", list);
/*  710 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  711 */     if (ite.hasNext()) {
/*  712 */       Object[] arrayOfObject = ite.next();
/*  713 */       aaz001 = Long.valueOf(arrayOfObject[0].toString());
/*  714 */       return aaz001;
/*      */     } 
/*  716 */     sqlquery = session
/*  717 */       .createSQLQuery("Select distinct a.aaz001,a.aae140 From ac43 a  Where a.aaz159 In (:aaz159) And a.aae140 not In ('10','11') And  a.aae003 = (Select Max(aae003) From ac43  Where aaz159 In (:aaz159) And aae140 not In ('10','11') and eac002 = '0' and aae017 = '0' and aae078<>'0' ) and  a.eac002 = '0' and a.aae017 = '0' and a.aae078<>'0' Order By a.aae140 Desc");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  722 */     sqlquery.setParameterList("aaz159", list);
/*  723 */     ite = sqlquery.list().iterator();
/*  724 */     if (ite.hasNext()) {
/*  725 */       Object[] arrayOfObject = ite.next();
/*  726 */       aaz001 = Long.valueOf(arrayOfObject[0].toString());
/*  727 */       return aaz001;
/*      */     } 
/*  729 */     sqlquery = session
/*  730 */       .createSQLQuery("Select a.aaz001 From ica5 a Where a.aac001 = :aac001 And  a.aae001 = (Select Max(aae001) From ica5  Where aac001 = :aac001 And  aae001 <1998 And aae140 in (:aae140) and aic079<>0) and a.aae140 in (:aae140)");
/*      */ 
/*      */ 
/*      */     
/*  734 */     sqlquery.setLong("aac001", aac001.longValue());
/*  735 */     sqlquery.setParameterList("aae140", list_aae140);
/*  736 */     Object obj = sqlquery.uniqueResult();
/*  737 */     if (obj != null)
/*  738 */       return Long.valueOf(obj.toString()); 
/*  739 */     return aaz001;
/*      */   }
/*      */   
/*      */   private Long getBefore98Month(Long aac001) throws AppException {
/*  743 */     HBSession session = HBUtil.getHBSession();
/*  744 */     SQLQuery query = session
/*  745 */       .createSQLQuery("select nvl(sum(eac003),0) from ic13 where aac001=:aac001 and aae001<1998");
/*  746 */     query.setLong("aac001", aac001.longValue());
/*  747 */     return Long.valueOf(query.uniqueResult().toString());
/*      */   }
/*      */   
/*      */   public Object save() throws AppException {
/*  751 */     HBSession session = HBUtil.getHBSession();
/*  752 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  753 */     eventDto.setAaz002(this.aaz002);
/*  754 */     eventDto.setAaz309("Ic05");
/*  755 */     Long aae002 = (new SysCal()).getPyym();
/*  756 */     List<BenefitDTO> list_aaz159 = calculateBenefitOnline(
/*  757 */         this.benefitOncePayFormDTO.getAac001(), 
/*  758 */         this.benefitOncePayFormDTO.getAae140());
/*  759 */     Long aaz001 = getUnitId(list_aaz159, 
/*  760 */         this.benefitOncePayFormDTO.getAac001());
/*  761 */     List<BenefitDTO> list_ic02 = getIncumbencyPersonnelAccountByAae140(list_aaz159);
/*  762 */     for (int i = 0; i < list_ic02.size(); i++) {
/*  763 */       if (!((BenefitDTO)list_ic02.get(i)).getAae140().equalsIgnoreCase("12") && 
/*  764 */         !((BenefitDTO)list_ic02.get(i)).getAae140().equalsIgnoreCase("17")) {
/*  765 */         Long aaz308; double sum_money = 0.0D;
/*  766 */         Ic05 ic05 = new Ic05();
/*  767 */         CopyEventBeanExtends.copy(this.benefitOncePayFormDTO, ic05);
/*      */         
/*      */         try {
/*  770 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  771 */         } catch (Exception e) {
/*  772 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*      */         } 
/*  774 */         ic05.setAaz001(aaz001);
/*  775 */         ic05.setAaz308(aaz308);
/*  776 */         ic05.setAaz002(this.aaz002);
/*  777 */         ic05.setAae002(aae002);
/*  778 */         ic05.setEae009(Long.valueOf(0L));
/*  779 */         ic05.setAac001(this.benefitOncePayFormDTO.getAac001());
/*  780 */         ic05.setAaz159(((BenefitDTO)list_ic02.get(i)).getAaz159());
/*  781 */         ic05.setAae140(((BenefitDTO)list_ic02.get(i)).getAae140());
/*  782 */         ic05.setEac044(this.benefitOncePayFormDTO.getEac044());
/*  783 */         ic05.setAae042(this.benefitOncePayFormDTO.getAae042());
/*  784 */         ic05.setAae013(this.benefitOncePayFormDTO.getAae013());
/*  785 */         ic05.setEic005(((BenefitDTO)list_ic02.get(i)).getEic005());
/*  786 */         ic05.setAae201(((BenefitDTO)list_ic02.get(i)).getAic079());
/*  787 */         if ("10".equals(ic05.getAae140())) {
/*  788 */           ic05.setAae200(
/*  789 */               getBefore98Month(this.benefitOncePayFormDTO.getAac001()));
/*      */         } else {
/*  791 */           ic05.setAae200(Long.valueOf(0L));
/*      */         } 
/*      */         
/*  794 */         ic05.setAic281(Long.valueOf(0L));
/*  795 */         ic05.setAic282(Double.valueOf(0.0D));
/*  796 */         ic05.setEic006(((BenefitDTO)list_ic02.get(i)).getEic006());
/*  797 */         if ("01".equals(this.benefitOncePayFormDTO.getEac044())) {
/*  798 */           ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic006());
/*      */         } else {
/*  800 */           ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic005());
/*  801 */         }  sum_money = 
/*  802 */           Arith.add(sum_money, ic05.getEic007().doubleValue());
/*      */         
/*  804 */         if ("13".equals(((BenefitDTO)list_ic02.get(i)).getAae140())) {
/*  805 */           ic05.setAae200(Long.valueOf(0L));
/*  806 */           ic05.setAae201(Long.valueOf(0L));
/*  807 */           ic05.setEic008(this.benefitOncePayFormDTO.getEic008());
/*      */         } else {
/*  809 */           ic05.setEic008(Double.valueOf(0.0D));
/*      */         } 
/*  811 */         sum_money = 
/*  812 */           Arith.add(sum_money, ic05.getEic008().doubleValue());
/*      */         
/*  814 */         if (i == 0) {
/*  815 */           ic05.setAic249(this.benefitOncePayFormDTO.getAic249());
/*  816 */           ic05.setAic250(this.benefitOncePayFormDTO.getAic250());
/*  817 */           ic05.setEic015(this.benefitOncePayFormDTO.getEic015());
/*      */         } else {
/*  819 */           ic05.setAic249(Double.valueOf(0.0D));
/*  820 */           ic05.setAic250(Double.valueOf(0.0D));
/*  821 */           ic05.setEic015(Double.valueOf(0.0D));
/*      */         } 
/*  823 */         sum_money = 
/*  824 */           Arith.add(sum_money, ic05.getAic249().doubleValue());
/*  825 */         sum_money = 
/*  826 */           Arith.add(sum_money, ic05.getAic250().doubleValue());
/*  827 */         sum_money = 
/*  828 */           Arith.sub(sum_money, ic05.getEic015().doubleValue());
/*      */         
/*  830 */         if ("10".equals(((BenefitDTO)list_ic02.get(i)).getAae140())) {
/*  831 */           ic05.setEic014(this.benefitOncePayFormDTO.getEic014());
/*      */         } else {
/*  833 */           ic05.setEic014(Double.valueOf(0.0D));
/*  834 */         }  sum_money = 
/*  835 */           Arith.add(sum_money, ic05.getEic014().doubleValue());
/*  836 */         ic05.setEac046(Double.valueOf(sum_money));
/*  837 */         session.save(ic05);
/*      */       } 
/*      */     } 
/*  840 */     session.flush();
/*  841 */     return this.aaz002;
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
/*      */   public void load(Long aaz308) throws AppException {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private List<ItemDTO> createPayItem(String aae140, Double eic007, Double eic008, Double aic249, Double aic250, Double eic014) throws AppException {
/*  863 */     List<ItemDTO> list = new ArrayList<ItemDTO>();
/*      */ 
/*      */ 
/*      */     
/*  867 */     if ("10".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  868 */       ItemDTO dto = new ItemDTO();
/*  869 */       dto.setAaa157("100011");
/*  870 */       dto.setEad018(eic007);
/*  871 */       list.add(dto);
/*  872 */     } else if ("11".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  873 */       ItemDTO dto = new ItemDTO();
/*  874 */       dto.setAaa157("110011");
/*  875 */       dto.setEad018(eic007);
/*  876 */       list.add(dto);
/*  877 */     } else if ("13".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  878 */       ItemDTO dto = new ItemDTO();
/*  879 */       dto.setAaa157("100034");
/*  880 */       dto.setEad018(eic007);
/*  881 */       list.add(dto);
/*  882 */     } else if ("16".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  883 */       ItemDTO dto = new ItemDTO();
/*  884 */       dto.setAaa157("100036");
/*  885 */       dto.setEad018(eic007);
/*  886 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  891 */     if ("13".equals(aae140) && eic008.doubleValue() != 0.0D) {
/*  892 */       ItemDTO dto = new ItemDTO();
/*  893 */       dto.setAaa157("100034");
/*  894 */       dto.setEad018(eic008);
/*  895 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  900 */     if ("10".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  901 */       ItemDTO dto = new ItemDTO();
/*  902 */       dto.setAaa157("100030");
/*  903 */       dto.setEad018(aic249);
/*  904 */       list.add(dto);
/*  905 */     } else if ("11".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  906 */       ItemDTO dto = new ItemDTO();
/*  907 */       dto.setAaa157("110032");
/*  908 */       dto.setEad018(aic249);
/*  909 */       list.add(dto);
/*  910 */     } else if ("13".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  911 */       ItemDTO dto = new ItemDTO();
/*  912 */       dto.setAaa157("100039");
/*  913 */       dto.setEad018(aic249);
/*  914 */       list.add(dto);
/*  915 */     } else if ("16".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  916 */       ItemDTO dto = new ItemDTO();
/*  917 */       dto.setAaa157("100040");
/*  918 */       dto.setEad018(aic249);
/*  919 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  924 */     if ("10".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  925 */       ItemDTO dto = new ItemDTO();
/*  926 */       dto.setAaa157("100030");
/*  927 */       dto.setEad018(aic250);
/*  928 */       list.add(dto);
/*  929 */     } else if ("11".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  930 */       ItemDTO dto = new ItemDTO();
/*  931 */       dto.setAaa157("110032");
/*  932 */       dto.setEad018(aic250);
/*  933 */       list.add(dto);
/*  934 */     } else if ("13".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  935 */       ItemDTO dto = new ItemDTO();
/*  936 */       dto.setAaa157("100039");
/*  937 */       dto.setEad018(aic250);
/*  938 */       list.add(dto);
/*  939 */     } else if ("16".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  940 */       ItemDTO dto = new ItemDTO();
/*  941 */       dto.setAaa157("100040");
/*  942 */       dto.setEad018(aic250);
/*  943 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  948 */     if ("10".equals(aae140) && eic014.doubleValue() != 0.0D) {
/*  949 */       ItemDTO dto = new ItemDTO();
/*  950 */       dto.setAaa157("100011");
/*  951 */       dto.setEad018(eic014);
/*  952 */       list.add(dto);
/*      */     } 
/*      */     
/*  955 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/*  961 */     HBSession session = HBUtil.getHBSession();
/*  962 */     SQLQuery query = session
/*  963 */       .createSQLQuery("Select e.aaa121,a.aaz002,a.aae002, a.eac046,a.aac001,b.eac001,b.aac003,a.aaz001,c.aab001,f.aab004, c.aab019,c.aab020,a.aae140, a.eic014,a.eic007,a.eic008,a.aic249,a.aic250,a.aae008,a.aae009,a.aae010,a.eaz049 From ic05 a,ac01 b,ab01 c,aa50 d, ae02 e,ae10 f Where a.aac001 = b.aac001 And a.aaz001 = c.aaz001  And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And  d.aaz002 = e.aaz002 And a.aaz002 = :aaz002");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  971 */     query.setLong("aaz002", this.aaz002.longValue());
/*  972 */     Iterator<Object[]> ite = query.list().iterator();
/*  973 */     if (!ite.hasNext()) {
/*  974 */       throw new AppException("鏈壘鍒板吇鑰佸湪鑱岀粓姝竴娆℃€ф敮浠樹簨浠?);
/*      */     }
/*  976 */     FinancePayDTO ft = new FinancePayDTO();
/*      */     
/*  978 */     List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*      */     
/*  980 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*  981 */     while (ite.hasNext()) {
/*  982 */       Object[] obj = ite.next();
/*  983 */       String aaa121 = obj[0].toString();
/*  984 */       Long aaz002 = Long.valueOf(obj[1].toString());
/*  985 */       Long aae002 = Long.valueOf(obj[2].toString());
/*  986 */       Double eac046 = Double.valueOf(obj[3].toString());
/*  987 */       Long aac001 = Long.valueOf(obj[4].toString());
/*  988 */       String eac001 = obj[5].toString();
/*  989 */       String aac003 = obj[6].toString();
/*  990 */       Long aaz001 = Long.valueOf(obj[7].toString());
/*  991 */       String aab001 = obj[8].toString();
/*  992 */       String aab004 = obj[9].toString();
/*  993 */       String aab019 = obj[10].toString();
/*  994 */       String aab020 = obj[11].toString();
/*  995 */       String aae140 = obj[12].toString();
/*  996 */       Double eic014 = Double.valueOf(obj[13].toString());
/*  997 */       Double eic007 = Double.valueOf(obj[14].toString());
/*  998 */       Double eic008 = Double.valueOf(obj[15].toString());
/*  999 */       Double aic249 = Double.valueOf(obj[16].toString());
/* 1000 */       Double aic250 = Double.valueOf(obj[17].toString());
/* 1001 */       if (obj[18] != null) {
/* 1002 */         String aae008 = obj[18].toString();
/* 1003 */         ft.setAae008(aae008);
/*      */       } 
/* 1005 */       if (obj[19] != null) {
/* 1006 */         String aae009 = obj[19].toString();
/* 1007 */         ft.setAae009(aae009);
/*      */       } 
/* 1009 */       if (obj[20] != null) {
/* 1010 */         String aae010 = obj[20].toString();
/* 1011 */         ft.setAae010(aae010);
/*      */       } 
/*      */       
/* 1014 */       if ((ft.getAae008() == null || ft.getAae008().equals("")) && 
/* 1015 */         obj[21] != null) {
/* 1016 */         String eaz049 = obj[21].toString();
/* 1017 */         ft.setAae008(eaz049);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1022 */       ft.setAaa121(aaa121);
/* 1023 */       ft.setAaz002(aaz002);
/* 1024 */       ft.setAae002(aae002);
/* 1025 */       ft.setEad031(
/* 1026 */           Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue())));
/* 1027 */       ft.setAac001(aac001);
/* 1028 */       ft.setAaz001(aaz001);
/*      */ 
/*      */       
/* 1031 */       fpa.setAab004(aab004);
/* 1032 */       fpa.setAab001(aab001);
/* 1033 */       fpa.setEac001(eac001);
/* 1034 */       fpa.setAac003(aac003);
/* 1035 */       fpa.setAab019(aab019);
/* 1036 */       fpa.setAab020(aab020);
/*      */       
/* 1038 */       List<ItemDTO> list = createPayItem(aae140, eic007, eic008, aic249, 
/* 1039 */           aic250, eic014);
/* 1040 */       if (list != null && !list.isEmpty())
/* 1041 */         fundList.addAll(list); 
/*      */     } 
/* 1043 */     ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1044 */     StringBuffer sb = new StringBuffer();
/* 1045 */     JSONObject jsonin = JSONObject.fromObject(ft);
/* 1046 */     sb.append(jsonin.toString());
/* 1047 */     sb.append(";");
/* 1048 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 1049 */     sb.append(jsonarr.toString());
/* 1050 */     sb.append(";");
/* 1051 */     jsonin = JSONObject.fromObject(fpa);
/* 1052 */     sb.append(jsonin.toString());
/*      */     
/* 1054 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 1055 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 1056 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 1057 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*      */     }
/*      */   }
/*      */   
/*      */   public void freeze(Long aac001) throws AppException {
/* 1062 */     HBSession hb = HBUtil.getHBSession();
/* 1063 */     String hql = null;
/* 1064 */     hql = "from Ae08 t where t.aac001=" + aac001;
/* 1065 */     Query query = hb.createQuery(hql);
/*      */     
/* 1067 */     List<Ae08> list = query.list();
/* 1068 */     if (list.size() > 0)
/* 1069 */       throw new AppException("璇ョ敤鎴峰凡琚喕缁擄紒锛?); 
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BeneFitOnlinePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
