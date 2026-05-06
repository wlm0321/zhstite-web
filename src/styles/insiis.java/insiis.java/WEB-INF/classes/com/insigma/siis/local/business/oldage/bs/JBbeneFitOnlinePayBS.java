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
/*      */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.BenefitDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*      */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic05_assist;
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
/*      */ public class JBbeneFitOnlinePayBS implements IEvent {
/*      */   private Long aaz002;
/*      */   private BenefitOncePayFormDTO benefitOncePayFormDTO;
/*      */   
/*      */   public Long getAaz002() {
/*   48 */     return this.aaz002;
/*      */   }
/*      */ 
/*      */   
/*      */   public JBbeneFitOnlinePayBS() {}
/*      */ 
/*      */   
/*      */   public JBbeneFitOnlinePayBS(Long aaz002) {
/*   56 */     this.aaz002 = aaz002;
/*      */   }
/*      */   
/*      */   public JBbeneFitOnlinePayBS(Long aaz002, BenefitOncePayFormDTO benefitOncePayFormDTO) {
/*   60 */     this.aaz002 = aaz002;
/*   61 */     this.benefitOncePayFormDTO = benefitOncePayFormDTO;
/*      */   }
/*      */ 
/*      */   
/*      */   public BenefitCalculateDTO benifitInitialization(BenefitCalculateDTO benefitCalculateDTO) throws AppException {
/*   66 */     benefitCalculateDTO.setAae200(new Long(0L));
/*   67 */     benefitCalculateDTO.setAae201(new Long(0L));
/*   68 */     benefitCalculateDTO.setEic014(Double.valueOf(0.0D));
/*   69 */     benefitCalculateDTO.setEic005(Double.valueOf(0.0D));
/*   70 */     benefitCalculateDTO.setEic006(Double.valueOf(0.0D));
/*   71 */     benefitCalculateDTO.setEic007(Double.valueOf(0.0D));
/*   72 */     benefitCalculateDTO.setEic008(Double.valueOf(0.0D));
/*   73 */     if (benefitCalculateDTO.getFlag1().equals("1")) {
/*   74 */       benefitCalculateDTO.setAic249(Double.valueOf(0.0D));
/*   75 */       benefitCalculateDTO.setAic250(Double.valueOf(0.0D));
/*      */     } 
/*   77 */     benefitCalculateDTO.setEic015(Double.valueOf(0.0D));
/*   78 */     benefitCalculateDTO.setEac046(Double.valueOf(0.0D));
/*   79 */     return benefitCalculateDTO;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<KeyAndValueDTO<String, String>> getCheckPerson(Long aac001) throws AppException {
/*   88 */     LinkedList<KeyAndValueDTO<String, String>> dto = null;
/*   89 */     List<Long> list_aaz159 = null;
/*   90 */     HBSession session = HBUtil.getHBSession();
/*   91 */     Query query = session.createQuery("from Ac70 where aac001 =:aac001 ");
/*   92 */     query.setLong("aac001", aac001.longValue());
/*      */ 
/*      */     
/*   95 */     query.list().size();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  103 */     query = session.createQuery("from Ac02 where aac001 =:aac001 and aac008 = '4' and eac070 in ('0','1') and aae140 like '1%' ");
/*  104 */     query.setLong("aac001", aac001.longValue());
/*  105 */     List<Ac02> list = query.list();
/*  106 */     if (list == null || list.isEmpty())
/*  107 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  108 */     list_aaz159 = new ArrayList<Long>();
/*  109 */     for (int i = 0; i < list.size(); i++) {
/*  110 */       list_aaz159.add(((Ac02)list.get(i)).getAaz159());
/*      */     }
/*  112 */     SQLQuery sqlquery = session.createSQLQuery("Select a.aae140,sbp_public.f_Get_Codeview('AAE140',a.aae140) From ac02 a Where Not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) And Not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159) And a.aaz159 in (:aaz159)");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  117 */     sqlquery.setParameterList("aaz159", list_aaz159);
/*  118 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  119 */     if (!ite.hasNext())
/*  120 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  121 */     dto = new LinkedList<KeyAndValueDTO<String, String>>();
/*  122 */     while (ite.hasNext()) {
/*  123 */       KeyAndValueDTO<String, String> dto_aae140 = new KeyAndValueDTO();
/*  124 */       Object[] obj = ite.next();
/*  125 */       dto_aae140.setKey(obj[0].toString());
/*  126 */       dto_aae140.setValue(obj[1].toString());
/*  127 */       dto.add(dto_aae140);
/*      */     } 
/*  129 */     if (dto.size() > 1)
/*  130 */       dto.addFirst(new KeyAndValueDTO("-1", "鎵€鏈?)); 
/*  131 */     return dto;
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
/*      */   public Long checkPersonInsure(Long aac001, String aae140, String eac070) throws AppException {
/*  143 */     HBSession session = HBUtil.getHBSession();
/*  144 */     Query query = session.createQuery("from Ac02 where aac001 = :aac001 and aae140 =:aae140");
/*  145 */     query.setLong("aac001", aac001.longValue());
/*  146 */     query.setString("aae140", aae140);
/*  147 */     List<Ac02> list_ac02 = query.list();
/*  148 */     if (list_ac02 == null || list_ac02.isEmpty())
/*  149 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪" + CodeManager.getValueByCode("AAE140", aae140) + "鍙備繚璁板綍"); 
/*  150 */     if (list_ac02.size() > 1)
/*  151 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "瀛樺湪澶氭潯鍙備繚璁板綍"); 
/*  152 */     Ac02 ac02 = list_ac02.get(0);
/*  153 */     if (!"4".equals(ac02.getAac008()))
/*  154 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "鏈粓姝?); 
/*  155 */     if ("0".equals(eac070)) {
/*  156 */       if (!"0".equals(ac02.getEac070()) && !"1".equals(ac02.getEac070())) {
/*  157 */         throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "闈炲湪鑱?);
/*      */       }
/*  159 */     } else if ("1".equals(eac070) && (
/*  160 */       "0".equals(ac02.getEac070()) || "1".equals(ac02.getEac070()))) {
/*  161 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "闈為€€浼?);
/*      */     } 
/*  163 */     SQLQuery sqlquery = session.createSQLQuery("select c.aaa121,c.aae016 from ic03 a,aa50 b,ae02 c where a.aaz308 = b.aaz308 and b.aaz002 = c.aaz002 and a.aaz159 = :aaz159 and a.aae160 in ('60','62')");
/*      */     
/*  165 */     sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/*  166 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  167 */     if (ite.hasNext()) {
/*  168 */       Object[] obj = ite.next();
/*  169 */       String aaa121 = obj[0].toString();
/*  170 */       String aae016 = obj[1].toString();
/*  171 */       if (!"0".equals(aae016)) {
/*  172 */         throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鍔炵悊杩? + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛?);
/*      */       }
/*  174 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鐢宠鍔炵悊" + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛屼絾鏈鏍革紒");
/*      */     } 
/*      */     
/*  177 */     sqlquery = session.createSQLQuery("select c.aaa121,c.aae016 from ic05 a,aa50 b,ae02 c where a.aaz308 = b.aaz308 and b.aaz002 = c.aaz002 and a.aaz159 = :aaz159");
/*      */     
/*  179 */     sqlquery.setLong("aaz159", ac02.getAaz159().longValue());
/*  180 */     ite = sqlquery.list().iterator();
/*  181 */     if (ite.hasNext()) {
/*  182 */       Object[] obj = ite.next();
/*  183 */       String aaa121 = obj[0].toString();
/*  184 */       String aae016 = obj[1].toString();
/*  185 */       if (!"0".equals(aae016)) {
/*  186 */         throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鍔炵悊杩? + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛?);
/*      */       }
/*  188 */       throw new AppException("璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", aae140) + "宸茬粡鐢宠鍔炵悊" + CodeManager.getValueByCode("AAA121", aaa121) + "涓氬姟锛屼絾鏈鏍革紒");
/*      */     } 
/*      */     
/*  191 */     return ac02.getAaz159();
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
/*      */   public List<BenefitDTO> calculateBenefitOnline(Long aac001, String aae140) throws AppException {
/*  203 */     HBSession session = HBUtil.getHBSession();
/*  204 */     SQLQuery sqlquery = null;
/*  205 */     List<BenefitDTO> list_aaz159 = null;
/*  206 */     if ("-1".equals(aae140)) {
/*  207 */       sqlquery = session.createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 like '1%' and a.eac070 in ('0','1')  and a.aac008 = '4' and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  212 */       sqlquery.setLong("aac001", aac001.longValue());
/*      */     } else {
/*  214 */       sqlquery = session.createSQLQuery("select a.aaz159,a.aae140,nvl(a.aic001,0) aic001 from ac02 a where a.aac001 = :aac001 and a.aae140 =:aae140 and a.eac070 in ('0','1')  and a.aac008 = '4' and not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) and not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159)");
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  219 */       sqlquery.setLong("aac001", aac001.longValue());
/*  220 */       sqlquery.setString("aae140", aae140);
/*      */     } 
/*  222 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  223 */     if (!ite.hasNext())
/*  224 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲鏀粯鐨勫湪鑱屽吇鑰侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  225 */     list_aaz159 = new ArrayList<BenefitDTO>();
/*  226 */     while (ite.hasNext()) {
/*  227 */       Object[] obj = ite.next();
/*  228 */       Long aaz159_temp = Long.valueOf(obj[0].toString());
/*  229 */       String aae140_temp = obj[1].toString();
/*  230 */       Long aic001_temp = Long.valueOf(obj[2].toString());
/*  231 */       list_aaz159.add(new BenefitDTO(aaz159_temp, aae140_temp, Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), aic001_temp));
/*      */     } 
/*  233 */     return list_aaz159;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public KeyAndValueDTO<Double, Double> getIncumbencyPersonnelAccount(List<BenefitDTO> list_aaz159) throws AppException {
/*  243 */     List<Long> list = null;
/*  244 */     KeyAndValueDTO<Double, Double> dto = new KeyAndValueDTO(Double.valueOf(0.0D), Double.valueOf(0.0D));
/*  245 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  246 */       return dto; 
/*  247 */     list = new ArrayList<Long>();
/*  248 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  249 */       if (!"13".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()))
/*      */       {
/*  251 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159()); } 
/*      */     } 
/*  253 */     if (list.isEmpty())
/*  254 */       return dto; 
/*  255 */     HBSession session = HBUtil.getHBSession();
/*  256 */     SQLQuery sqlquery = session.createSQLQuery("Select nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0) eic005,nvl(Sum(a.eac028+a.eac030),0) eic006  From Ic02 a,(Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159) Group By a.aaz159) b Where a.aaz159 = b.aaz159 And a.aae001 = b.aae001 ");
/*      */ 
/*      */ 
/*      */     
/*  260 */     sqlquery.setParameterList("aaz159", list);
/*  261 */     Object[] obj = (Object[])sqlquery.uniqueResult();
/*  262 */     if (obj != null) {
/*  263 */       dto.setKey(Double.valueOf(obj[0].toString()));
/*  264 */       dto.setValue(Double.valueOf(obj[1].toString()));
/*      */     } 
/*  266 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getIncumbencyPersonnelAccount2(Long aac001, String aae140) throws AppException {
/*  276 */     HBSession session = HBUtil.getHBSession();
/*  277 */     SQLQuery sqlquery = session.createSQLQuery("Select nvl(sum(  a.eac028 +   a.eac030), 0) eic005,nvl(Sum(a.eac028+a.eac030),0) eic006 From Ic02 a, (Select Max(a.aae001) aae001, a.aaz159 From ic02 a Where a.aac001=:aac001 \tand a.aaa119=:aae140 Group By a.aaz159) b Where a.aaz159 = b.aaz159 And a.aae001 = b.aae001");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  286 */     sqlquery.setLong("aac001", aac001.longValue());
/*  287 */     sqlquery.setString("aae140", aae140);
/*  288 */     System.out.println(sqlquery.uniqueResult());
/*  289 */     Object[] obj = (Object[])sqlquery.uniqueResult();
/*  290 */     Double obj1 = Double.valueOf(0.0D);
/*  291 */     if (obj != null) {
/*  292 */       obj1 = Double.valueOf(obj[0].toString());
/*      */     }
/*  294 */     return obj1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<BenefitDTO> getIncumbencyPersonnelAccountByAae140(List<BenefitDTO> list_aaz159) throws AppException {
/*  305 */     List<BenefitDTO> list_ic02 = new ArrayList<BenefitDTO>();
/*  306 */     List<Long> list_temp = new ArrayList<Long>();
/*  307 */     List<Long> list = null;
/*  308 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  309 */       return null; 
/*  310 */     list = new ArrayList<Long>();
/*  311 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  312 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*      */     }
/*  314 */     if (list.isEmpty())
/*  315 */       return null; 
/*  316 */     HBSession session = HBUtil.getHBSession();
/*  317 */     SQLQuery sqlquery = session.createSQLQuery("Select a.aaz159,c.aae140, decode(c.aae140,'13',0,nvl(sum(a.eac027+a.eac028+a.eac029+a.eac030),0)) eic005,decode(c.aae140,'13',0,nvl(Sum(a.eac028+a.eac030),0)) eic006,decode(c.aae140,'13',0,nvl(Sum(a.eac058),0)) aic079,decode(c.aae140,'13','0',nvl(sum(c.aic001),0)) aic001 From Ic02 a, (Select Max(a.aae001) aae001,a.aaz159 From ic02 a Where a.aaz159 In (:aaz159)  Group By a.aaz159) b,Ac02 c Where a.aaz159 = b.aaz159 and a.aaz159 = c.aaz159 And a.aae001 = b.aae001 group by a.aaz159,c.aae140 order by c.aae140");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  327 */     sqlquery.setParameterList("aaz159", list);
/*  328 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  329 */     while (ite.hasNext()) {
/*  330 */       Object[] obj = ite.next();
/*  331 */       BenefitDTO dto = new BenefitDTO();
/*  332 */       dto.setAaz159(Long.valueOf(obj[0].toString()));
/*  333 */       dto.setAae140(obj[1].toString());
/*  334 */       dto.setEic005(Double.valueOf(obj[2].toString()));
/*  335 */       dto.setEic006(Double.valueOf(obj[3].toString()));
/*  336 */       dto.setAic079(Long.valueOf(obj[4].toString()));
/*  337 */       dto.setAic001(Long.valueOf(obj[5].toString()));
/*  338 */       list_ic02.add(dto);
/*  339 */       list_temp.add(Long.valueOf(obj[0].toString()));
/*      */     } 
/*  341 */     if (list_temp.isEmpty()) {
/*  342 */       for (int k = 0; k < list_aaz159.size(); k++)
/*  343 */         list_ic02.add(new BenefitDTO(((BenefitDTO)list_aaz159.get(k)).getAaz159(), ((BenefitDTO)list_aaz159.get(k)).getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), ((BenefitDTO)list_aaz159.get(k)).getAic001())); 
/*  344 */       return list_ic02;
/*      */     } 
/*  346 */     if (!list_temp.isEmpty() && list_temp.containsAll(list))
/*  347 */       return list_ic02; 
/*  348 */     for (int j = 0; j < list_aaz159.size(); j++) {
/*  349 */       if (!list_temp.contains(((BenefitDTO)list_aaz159.get(j)).getAaz159()))
/*      */       {
/*  351 */         list_ic02.add(new BenefitDTO(((BenefitDTO)list_aaz159.get(j)).getAaz159(), ((BenefitDTO)list_aaz159.get(j)).getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), ((BenefitDTO)list_aaz159.get(j)).getAic001())); } 
/*      */     } 
/*  353 */     return list_ic02;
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
/*      */   public Long getAae041(List<BenefitDTO> list_aaz159, Long aac001, String eac040) throws AppException {
/*  366 */     Long aae041 = null;
/*  367 */     List<Long> list = new ArrayList<Long>();
/*  368 */     List<String> list_aae140 = new ArrayList<String>();
/*  369 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  370 */       return null; 
/*  371 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  372 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*  373 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*      */     } 
/*  375 */     if (list.isEmpty())
/*  376 */       return null; 
/*  377 */     HBSession session = HBUtil.getHBSession();
/*  378 */     List<Long> list_aaz223 = new ArrayList<Long>();
/*  379 */     List<Ac43> list_ac43 = null;
/*  380 */     if ("2".equals(eac040) || "3".equals(eac040) || "4".equals(eac040) || "6".equals(eac040)) {
/*  381 */       SQLQuery query = session.createSQLQuery("Select aaz223 From ac43 Where Aaz159 in (:aaz159) And aae078 = '0' and eac002 = '0' and aae017 = '0' And aae140 in ('10','11') And  Aae003 >=Sbp_Public.f_Add_Month(Sbp_Public.f_Get_Yearmonth(Sysdate, 1),-1 *Sbp_Public.f_Get_Policypara('JFDZZHYS'))");
/*      */ 
/*      */ 
/*      */       
/*  385 */       query.setParameterList("aaz159", list);
/*  386 */       Iterator ite = query.list().iterator();
/*  387 */       while (ite.hasNext()) {
/*  388 */         Object aaz223 = ite.next();
/*  389 */         list_aaz223.add(Long.valueOf(aaz223.toString()));
/*      */       } 
/*  391 */       if (list_aaz223 != null && !list_aaz223.isEmpty()) {
/*  392 */         Query query_ac43 = session.createQuery("select a from Ac43 a where a.aaz223 in (:aaz223)");
/*  393 */         query_ac43.setParameterList("aaz223", list_aaz223);
/*  394 */         list_ac43 = query_ac43.list();
/*  395 */         if (list_ac43 != null && !list_ac43.isEmpty()) {
/*  396 */           for (int j = 0; j < list_ac43.size(); j++) {
/*  397 */             ((Ac43)list_ac43.get(j)).setAae078("3");
/*  398 */             session.update(list_ac43.get(j));
/*      */           } 
/*      */         }
/*      */       } 
/*  402 */       session.flush();
/*      */     } 
/*  404 */     SQLQuery sqlquery = session.createSQLQuery(" Select Max(aae003) From  (select max(aae003) aae003 from Ac43 where aaz159 in (:aaz159)  and aae017 = '0' and aae078<>'0' and eac002 = '0' Union All  Select max(to_number(aae001||Lpad(aic079,2,'0'))) aae003 From  ica5 Where aac001 = :aac001 And aae140 in (:aae140) and aae001<1998 And aic079<>0)");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  409 */     sqlquery.setParameterList("aaz159", list);
/*  410 */     sqlquery.setParameterList("aae140", list_aae140);
/*  411 */     sqlquery.setLong("aac001", aac001.longValue());
/*  412 */     Object obj = sqlquery.uniqueResult();
/*  413 */     if (obj != null)
/*  414 */       aae041 = Long.valueOf(obj.toString()); 
/*  415 */     if (list_ac43 != null && !list_ac43.isEmpty()) {
/*  416 */       for (int j = 0; j < list_ac43.size(); j++) {
/*  417 */         ((Ac43)list_ac43.get(j)).setAae078("0");
/*  418 */         session.update(list_ac43.get(j));
/*      */       } 
/*      */     }
/*  421 */     session.flush();
/*  422 */     return aae041;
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
/*      */   public KeyAndValueDTO<Double, Long> getCalcAvgWageIndex(List<BenefitDTO> list_aaz159, Long aac001, Long aac006, String eac044) throws AppException {
/*  435 */     Double eac014 = Double.valueOf(0.0D);
/*  436 */     Long aab050 = Long.valueOf(0L);
/*  437 */     Long aic001 = Long.valueOf(0L);
/*  438 */     KeyAndValueDTO<Double, Long> dto = new KeyAndValueDTO(eac014, aab050);
/*  439 */     if (!"02".equals(eac044) && !"03".equals(eac044))
/*  440 */       return dto; 
/*  441 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  442 */       return dto; 
/*  443 */     List<Long> list = new ArrayList<Long>();
/*  444 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  445 */       if ("10".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()) && 
/*  446 */         !list.contains(((BenefitDTO)list_aaz159.get(i)).getAaz159())) {
/*  447 */         list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*      */       }
/*      */     } 
/*  450 */     if (list.isEmpty())
/*  451 */       return dto; 
/*  452 */     if (list.size() > 1)
/*  453 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉′紒涓氬吇鑰佸弬淇濊褰曪紒"); 
/*  454 */     HBSession session = HBUtil.getHBSession();
/*  455 */     Ac02 ac02 = (Ac02)session.get(Ac02.class, list.get(0));
/*  456 */     if (ac02 == null)
/*  457 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浼佷笟鍏昏€佸弬淇濊褰曪紒"); 
/*  458 */     if (ac02.getAic001() != null)
/*  459 */       aic001 = ac02.getAic001(); 
/*  460 */     aab050 = ac02.getAab050();
/*  461 */     list_aaz159.clear();
/*  462 */     list_aaz159.add(new BenefitDTO(ac02.getAaz159(), ac02.getAae140(), Double.valueOf(0.0D), Double.valueOf(0.0D), Long.valueOf(0L), Long.valueOf(0L)));
/*  463 */     Long lasttime = getAae041(list_aaz159, aac001, "2");
/*  464 */     if (lasttime.intValue() > aac006.intValue())
/*  465 */       aac006 = lasttime; 
/*  466 */     Double eac015 = getCalcAvgWageTow(ac02.getAac001(), ac02.getAaz159(), aac006, aic001);
/*  467 */     SQLQuery sqlquery = session.createSQLQuery("select round(a.eaa023/12,2) eaa023 from Aa02 a where eaa022='02' and  a.eaa021= (select Max(eaa021) from Aa02  where eaa022='02'  and SubStr(eaa021,1,4) <= :eaa021)");
/*      */ 
/*      */     
/*  470 */     sqlquery.setString("eaa021", aac006.toString().substring(0, 4));
/*  471 */     Object obj = sqlquery.uniqueResult();
/*  472 */     if (obj == null)
/*  473 */       throw new AppException("鍙栦笉鍒板叏鐪佸湪宀楄亴宸ュ钩鍧囧伐璧勫弬鏁?"); 
/*  474 */     if (eac044.equalsIgnoreCase("02")) {
/*  475 */       double ym = getEac003Sum(ac02.getAac001(), "2").doubleValue();
/*  476 */       sqlquery.setString("eaa021", "1997");
/*  477 */       Object obj1 = sqlquery.uniqueResult();
/*  478 */       if (obj1 == null)
/*  479 */         throw new AppException("鍙栦笉鍒板叏鐪佸湪宀楄亴宸ュ钩鍧囧伐璧勫弬鏁?"); 
/*  480 */       double month_sum = ym + aic001.longValue();
/*  481 */       Double year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + month_sum + "/12) ", " dual ", ""));
/*  482 */       Double aae006 = Double.valueOf(Arith.round(Arith.mul(Double.valueOf(obj1.toString()).doubleValue(), eac015.doubleValue()), 2));
/*  483 */       eac014 = Double.valueOf(Arith.mul(Arith.round(Arith.mul(aae006.doubleValue(), year.doubleValue()), 2), 2.0D));
/*  484 */       ym = getEac003Sum(ac02.getAac001(), "3").doubleValue();
/*  485 */       year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + ym + "/12) ", " dual ", ""));
/*  486 */       aae006 = Double.valueOf(Arith.round(Arith.mul(Double.valueOf(obj.toString()).doubleValue(), eac015.doubleValue()), 2));
/*  487 */       eac014 = Double.valueOf(Arith.add(eac014.doubleValue(), Arith.round(Arith.mul(aae006.doubleValue(), year.doubleValue()), 2)));
/*  488 */       dto.setKey(eac014);
/*  489 */       dto.setValue(aab050);
/*      */     }
/*  491 */     else if (eac044.equalsIgnoreCase("03")) {
/*  492 */       double ym = getEac003Sum(ac02.getAac001(), "1").doubleValue();
/*  493 */       double month_sum = ym + aic001.longValue();
/*  494 */       Double year = Double.valueOf(HBUtil.getValueFromTab(" floor(" + month_sum + "/12) ", " dual ", ""));
/*  495 */       Double aae006 = Double.valueOf(Arith.round(Arith.mul(Double.valueOf(obj.toString()).doubleValue(), eac015.doubleValue()), 2));
/*  496 */       eac014 = Double.valueOf(Arith.round(Arith.mul(aae006.doubleValue(), year.doubleValue()), 2));
/*  497 */       dto.setKey(eac014);
/*  498 */       dto.setValue(aab050);
/*      */     } 
/*  500 */     return dto;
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
/*      */   private Double getCalcAvgWageTow(Long aac001, Long aaz159, Long aae042, Long aic001) throws AppException {
/*  513 */     String field = "sbp_benefitpay.F_CalcAvgWageIndexJob( " + aac001 + "," + aaz159 + "," + aic001 + "," + aae042 + ")";
/*  514 */     String avgWage = HBUtil.getValueFromTab(field, "dual", "");
/*  515 */     if (avgWage == null || avgWage.equals("")) {
/*  516 */       return Double.valueOf(0.0D);
/*      */     }
/*  518 */     return Double.valueOf(avgWage);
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
/*      */   private Long getEac003Sum(Long aac001, String flag) throws AppException {
/*  530 */     HBSession session = HBUtil.getHBSession();
/*  531 */     StringBuffer sql = new StringBuffer();
/*  532 */     if (flag.equals("1")) {
/*  533 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aac001=:aac001");
/*  534 */     } else if (flag.equals("2")) {
/*  535 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aae001<=1997 and aac001=:aac001");
/*  536 */     } else if (flag.equals("3")) {
/*  537 */       sql.append("select nvl(sum(eac003),0) eac003 from ic13 where aae001>=1998 and aac001=:aac001");
/*      */     } 
/*  539 */     SQLQuery sqlquery = session.createSQLQuery(sql.toString());
/*  540 */     sqlquery.setLong("aac001", aac001.longValue());
/*  541 */     return Long.valueOf(sqlquery.uniqueResult().toString());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Double getEic008all(List<BenefitDTO> list_aaz159) throws AppException {
/*  552 */     Double eic008 = Double.valueOf(0.0D);
/*  553 */     List<Long> list_13 = new ArrayList<Long>();
/*  554 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  555 */       return eic008; 
/*  556 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  557 */       if ("13".equals(((BenefitDTO)list_aaz159.get(i)).getAae140()))
/*  558 */         list_13.add(((BenefitDTO)list_aaz159.get(i)).getAaz159()); 
/*      */     } 
/*  560 */     if (list_13.isEmpty())
/*  561 */       return eic008; 
/*  562 */     HBSession session = HBUtil.getHBSession();
/*  563 */     SQLQuery sqlquery = session.createSQLQuery("select round(nvl(sum(a.aae022),0)*0.3,2) from Ac43 a where a.aaz159 in (:aaz159) and  a.aae078<>'0' and a.eac002 = '0' and a.aae017 = '0'");
/*      */     
/*  565 */     sqlquery.setParameterList("aaz159", list_13);
/*  566 */     eic008 = Double.valueOf(sqlquery.uniqueResult().toString());
/*  567 */     return eic008;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void createElementInfo(Long aac001, Long aae042) throws AppException {
/*  578 */     Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 ");
/*  579 */     query_ac02.setLong("aac001", aac001.longValue());
/*  580 */     query_ac02.setString("aae140", "10");
/*  581 */     List<Ac02> list_ac02 = query_ac02.list();
/*  582 */     if (list_ac02.size() > 0) {
/*  583 */       Ac02 ac02 = list_ac02.get(0);
/*  584 */       List<OldAgeElementDTO> list = (new OldAgeElementBS()).newElementInfo(aac001, ac02.getAaz159(), aae042);
/*  585 */       if (!list.isEmpty()) {
/*  586 */         HBSession sess = HBUtil.getHBSession();
/*      */         
/*  588 */         List<Ic13> ic13Lst = sess.createQuery("from Ic13 t where t.id.aac001=:aac001").setLong("aac001", aac001.longValue()).list();
/*  589 */         for (int j = 0; j < ic13Lst.size(); j++) {
/*  590 */           sess.delete(ic13Lst.get(j));
/*      */         }
/*  592 */         sess.flush();
/*  593 */         for (OldAgeElementDTO dto : list) {
/*  594 */           Ic13 ic13 = new Ic13();
/*  595 */           Ic13Id id = new Ic13Id();
/*  596 */           BeanUtil.propertyCopy(dto, ic13);
/*  597 */           BeanUtil.propertyCopy(dto, id);
/*  598 */           ic13.setId(id);
/*  599 */           sess.save(ic13);
/*      */         } 
/*  601 */         sess.flush();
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
/*      */   public void OldAccountAccrual(List<BenefitDTO> list, String eac040, Long aae030) throws AppException {
/*  614 */     OldageTransoutApplyEventBS bs = new OldageTransoutApplyEventBS();
/*  615 */     if (list == null || list.isEmpty())
/*      */       return; 
/*  617 */     for (int i = 0; i < list.size(); i++) {
/*  618 */       if (!"13".equals(((BenefitDTO)list.get(i)).getAae140()))
/*      */       {
/*  620 */         bs.OldAccountCalculate(((BenefitDTO)list.get(i)).getAaz159(), aae030, eac040);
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
/*      */   private Long getUnitId(List<BenefitDTO> list_aaz159, Long aac001) throws AppException {
/*  633 */     HBSession session = HBUtil.getHBSession();
/*  634 */     Long aaz001 = Long.valueOf(0L);
/*  635 */     if (list_aaz159 == null || list_aaz159.isEmpty())
/*  636 */       return aaz001; 
/*  637 */     List<Long> list = new ArrayList<Long>();
/*  638 */     List<String> list_aae140 = new ArrayList<String>();
/*  639 */     for (int i = 0; i < list_aaz159.size(); i++) {
/*  640 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*  641 */       list_aae140.add(((BenefitDTO)list_aaz159.get(i)).getAae140());
/*      */     } 
/*  643 */     SQLQuery sqlquery = session.createSQLQuery("Select distinct a.aaz001,a.aae140 From ac43 a  Where a.aaz159 In (:aaz159) And a.aae140 In ('10','11') And  a.aae003 = (Select Max(aae003) From ac43  Where aaz159 In (:aaz159) And aae140  In ('10','11') and eac002 = '0' and aae017 = '0' and aae078<>'0' ) and  a.eac002 = '0' and a.aae017 = '0' and a.aae078<>'0' Order By a.aae140 Desc");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  648 */     sqlquery.setParameterList("aaz159", list);
/*  649 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  650 */     if (ite.hasNext()) {
/*  651 */       Object[] arrayOfObject = ite.next();
/*  652 */       aaz001 = Long.valueOf(arrayOfObject[0].toString());
/*  653 */       return aaz001;
/*      */     } 
/*  655 */     sqlquery = session.createSQLQuery("Select distinct a.aaz001,a.aae140 From ac43 a  Where a.aaz159 In (:aaz159) And a.aae140 not In ('10','11') And  a.aae003 = (Select Max(aae003) From ac43  Where aaz159 In (:aaz159) And aae140 not In ('10','11') and eac002 = '0' and aae017 = '0' and aae078<>'0' ) and  a.eac002 = '0' and a.aae017 = '0' and a.aae078<>'0' Order By a.aae140 Desc");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  660 */     sqlquery.setParameterList("aaz159", list);
/*  661 */     ite = sqlquery.list().iterator();
/*  662 */     if (ite.hasNext()) {
/*  663 */       Object[] arrayOfObject = ite.next();
/*  664 */       aaz001 = Long.valueOf(arrayOfObject[0].toString());
/*  665 */       return aaz001;
/*      */     } 
/*  667 */     sqlquery = session.createSQLQuery("Select a.aaz001 From ica5 a Where a.aac001 = :aac001 And  a.aae001 = (Select Max(aae001) From ica5  Where aac001 = :aac001 And  aae001 <1998 And aae140 in (:aae140) and aic079<>0) and a.aae140 in (:aae140)");
/*      */ 
/*      */ 
/*      */     
/*  671 */     sqlquery.setLong("aac001", aac001.longValue());
/*  672 */     sqlquery.setParameterList("aae140", list_aae140);
/*  673 */     Object obj = sqlquery.uniqueResult();
/*  674 */     if (obj != null)
/*  675 */       return Long.valueOf(obj.toString()); 
/*  676 */     return aaz001;
/*      */   }
/*      */   
/*      */   private Long getBefore98Month(Long aac001) throws AppException {
/*  680 */     HBSession session = HBUtil.getHBSession();
/*  681 */     SQLQuery query = session.createSQLQuery("select nvl(sum(eac003),0) from ic13 where aac001=:aac001 and aae001<1998");
/*  682 */     query.setLong("aac001", aac001.longValue());
/*  683 */     return Long.valueOf(query.uniqueResult().toString());
/*      */   }
/*      */   
/*      */   public Object save() throws AppException {
/*  687 */     HBSession session = HBUtil.getHBSession();
/*  688 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  689 */     eventDto.setAaz002(this.aaz002);
/*  690 */     eventDto.setAaz309("Ic05");
/*  691 */     Long aae002 = (new SysCal()).getPyym();
/*  692 */     List<BenefitDTO> list_aaz159 = calculateBenefitOnline(this.benefitOncePayFormDTO.getAac001(), this.benefitOncePayFormDTO.getAae140());
/*  693 */     Long aaz001 = getUnitId(list_aaz159, this.benefitOncePayFormDTO.getAac001());
/*  694 */     checkAc43(list_aaz159, this.benefitOncePayFormDTO.getAac001());
/*  695 */     List<BenefitDTO> list_ic02 = getIncumbencyPersonnelAccountByAae140(list_aaz159);
/*  696 */     for (int i = 0; i < list_ic02.size(); i++) {
/*  697 */       Long aaz308; double sum_money = 0.0D;
/*  698 */       Ic05 ic05 = new Ic05();
/*  699 */       CopyEventBeanExtends.copy(this.benefitOncePayFormDTO, ic05);
/*      */       
/*      */       try {
/*  702 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  703 */       } catch (Exception e) {
/*  704 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*      */       } 
/*  706 */       ic05.setAaz001(aaz001);
/*  707 */       ic05.setAaz308(aaz308);
/*  708 */       ic05.setAaz002(this.aaz002);
/*  709 */       ic05.setAae002(aae002);
/*  710 */       ic05.setEae009(Long.valueOf(0L));
/*  711 */       ic05.setAac001(this.benefitOncePayFormDTO.getAac001());
/*  712 */       ic05.setAaz159(((BenefitDTO)list_ic02.get(i)).getAaz159());
/*  713 */       ic05.setAae140(((BenefitDTO)list_ic02.get(i)).getAae140());
/*  714 */       ic05.setEac044(this.benefitOncePayFormDTO.getEac044());
/*  715 */       ic05.setAae042(this.benefitOncePayFormDTO.getAae042());
/*  716 */       ic05.setAae013(this.benefitOncePayFormDTO.getAae013());
/*  717 */       ic05.setEic005(((BenefitDTO)list_ic02.get(i)).getEic005());
/*  718 */       ic05.setAae201(((BenefitDTO)list_ic02.get(i)).getAic079());
/*      */       
/*  720 */       if (this.benefitOncePayFormDTO.getAae005() != null && !"".equals(this.benefitOncePayFormDTO.getAae005())) {
/*  721 */         ic05.setAae005(this.benefitOncePayFormDTO.getAae005());
/*      */       }
/*      */       
/*  724 */       if ("10".equals(ic05.getAae140())) {
/*  725 */         ic05.setAae200(getBefore98Month(this.benefitOncePayFormDTO.getAac001()));
/*      */       } else {
/*  727 */         ic05.setAae200(Long.valueOf(0L));
/*      */       } 
/*      */       
/*  730 */       ic05.setAic281(Long.valueOf(0L));
/*  731 */       ic05.setAic282(Double.valueOf(0.0D));
/*  732 */       ic05.setEic006(((BenefitDTO)list_ic02.get(i)).getEic006());
/*      */       
/*  734 */       if (this.benefitOncePayFormDTO.getNewPolicy() != null && this.benefitOncePayFormDTO.getNewPolicy().equals("1")) {
/*  735 */         sum_money = Arith.add(sum_money, this.benefitOncePayFormDTO.getJfbtzh().doubleValue());
/*      */       }
/*      */       
/*  738 */       if ("01".equals(this.benefitOncePayFormDTO.getEac044())) {
/*  739 */         ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic006());
/*      */       } else {
/*  741 */         ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic005());
/*  742 */       }  sum_money = Arith.add(sum_money, ic05.getEic007().doubleValue());
/*      */       
/*  744 */       if ("13".equals(((BenefitDTO)list_ic02.get(i)).getAae140())) {
/*  745 */         ic05.setAae200(Long.valueOf(0L));
/*  746 */         ic05.setAae201(Long.valueOf(0L));
/*  747 */         ic05.setEic008(this.benefitOncePayFormDTO.getEic008());
/*      */       } else {
/*      */         
/*  750 */         ic05.setEic008(Double.valueOf(0.0D));
/*      */       } 
/*  752 */       sum_money = Arith.add(sum_money, ic05.getEic008().doubleValue());
/*      */       
/*  754 */       if (i == 0) {
/*  755 */         ic05.setAic249(this.benefitOncePayFormDTO.getAic249());
/*  756 */         ic05.setAic250(this.benefitOncePayFormDTO.getAic250());
/*  757 */         ic05.setEic015(this.benefitOncePayFormDTO.getEic015());
/*      */       } else {
/*  759 */         ic05.setAic249(Double.valueOf(0.0D));
/*  760 */         ic05.setAic250(Double.valueOf(0.0D));
/*  761 */         ic05.setEic015(Double.valueOf(0.0D));
/*      */       } 
/*  763 */       sum_money = Arith.add(sum_money, ic05.getAic249().doubleValue());
/*  764 */       sum_money = Arith.add(sum_money, ic05.getAic250().doubleValue());
/*  765 */       sum_money = Arith.sub(sum_money, ic05.getEic015().doubleValue());
/*      */       
/*  767 */       if ("10".equals(((BenefitDTO)list_ic02.get(i)).getAae140())) {
/*  768 */         ic05.setEic014(this.benefitOncePayFormDTO.getEic014());
/*      */       } else {
/*  770 */         ic05.setEic014(Double.valueOf(0.0D));
/*  771 */       }  sum_money = Arith.add(sum_money, ic05.getEic014().doubleValue());
/*  772 */       if (this.benefitOncePayFormDTO.getAae140().equals("17")) {
/*  773 */         ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic006());
/*  774 */         ic05.setEac046(((BenefitDTO)list_ic02.get(i)).getEic006());
/*      */       } else {
/*  776 */         if ("01".equals(this.benefitOncePayFormDTO.getEac044())) {
/*  777 */           ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic006());
/*      */         } else {
/*  779 */           ic05.setEic007(((BenefitDTO)list_ic02.get(i)).getEic005());
/*  780 */         }  ic05.setEac046(Double.valueOf(sum_money));
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  785 */       session.save(ic05);
/*      */       
/*  787 */       if (this.benefitOncePayFormDTO.getNewPolicy() != null && !this.benefitOncePayFormDTO.getNewPolicy().equals("") && this.benefitOncePayFormDTO.getNewPolicy().equals("1")) {
/*  788 */         Ic05_assist ic05_assist = new Ic05_assist();
/*  789 */         ic05_assist.setAaz308(aaz308);
/*  790 */         ic05_assist.setAac001(this.benefitOncePayFormDTO.getAac001());
/*  791 */         ic05_assist.setGrjfzh(this.benefitOncePayFormDTO.getGrjfzh());
/*  792 */         ic05_assist.setJfbtzh(this.benefitOncePayFormDTO.getJfbtzh());
/*  793 */         session.save(ic05_assist);
/*      */       } 
/*      */     } 
/*  796 */     session.flush();
/*  797 */     return this.aaz002;
/*      */   }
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
/*      */   private List<ItemDTO> createPayItem(String aae140, Double eic007, Double eic008, Double aic249, Double aic250, Double eic014, String aac013, Double eic006) throws AppException {
/*  816 */     List<ItemDTO> list = new ArrayList<ItemDTO>();
/*      */ 
/*      */ 
/*      */     
/*  820 */     if ("10".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  821 */       ItemDTO dto = new ItemDTO();
/*  822 */       dto.setAaa157("100011");
/*  823 */       dto.setEad018(eic007);
/*  824 */       list.add(dto);
/*      */     }
/*  826 */     else if ("11".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  827 */       ItemDTO dto = new ItemDTO();
/*  828 */       dto.setAaa157("110011");
/*  829 */       dto.setEad018(eic007);
/*  830 */       list.add(dto);
/*      */     }
/*  832 */     else if ("12".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  833 */       ItemDTO dto = new ItemDTO();
/*  834 */       if ("2".equals(aac013) && aac013 != null && aac013 != "") {
/*  835 */         dto.setAaa157("120571");
/*      */       } else {
/*  837 */         dto.setAaa157("120570");
/*      */       } 
/*  839 */       dto.setEad018(eic007);
/*  840 */       list.add(dto);
/*      */     }
/*  842 */     else if ("17".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  843 */       ItemDTO dto = new ItemDTO();
/*  844 */       if ("2".equals(aac013) && aac013 != null && aac013 != "") {
/*  845 */         dto.setAaa157("120571");
/*      */       } else {
/*  847 */         dto.setAaa157("120570");
/*      */       } 
/*  849 */       dto.setEad018(eic006);
/*  850 */       list.add(dto);
/*      */     }
/*  852 */     else if ("13".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  853 */       ItemDTO dto = new ItemDTO();
/*  854 */       dto.setAaa157("100034");
/*  855 */       dto.setEad018(eic007);
/*  856 */       list.add(dto);
/*      */     }
/*  858 */     else if ("16".equals(aae140) && eic007.doubleValue() != 0.0D) {
/*  859 */       ItemDTO dto = new ItemDTO();
/*  860 */       dto.setAaa157("100036");
/*  861 */       dto.setEad018(eic007);
/*  862 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  867 */     if ("13".equals(aae140) && eic008.doubleValue() != 0.0D) {
/*  868 */       ItemDTO dto = new ItemDTO();
/*  869 */       dto.setAaa157("100034");
/*  870 */       dto.setEad018(eic008);
/*  871 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  876 */     if ("10".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  877 */       ItemDTO dto = new ItemDTO();
/*  878 */       dto.setAaa157("100030");
/*  879 */       dto.setEad018(aic249);
/*  880 */       list.add(dto);
/*      */     }
/*  882 */     else if ("11".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  883 */       ItemDTO dto = new ItemDTO();
/*  884 */       dto.setAaa157("110032");
/*  885 */       dto.setEad018(aic249);
/*  886 */       list.add(dto);
/*      */     }
/*  888 */     else if ("13".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  889 */       ItemDTO dto = new ItemDTO();
/*  890 */       dto.setAaa157("100039");
/*  891 */       dto.setEad018(aic249);
/*  892 */       list.add(dto);
/*      */     }
/*  894 */     else if ("16".equals(aae140) && aic249.doubleValue() != 0.0D) {
/*  895 */       ItemDTO dto = new ItemDTO();
/*  896 */       dto.setAaa157("100040");
/*  897 */       dto.setEad018(aic249);
/*  898 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */     
/*  902 */     if ("10".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  903 */       ItemDTO dto = new ItemDTO();
/*  904 */       dto.setAaa157("100030");
/*  905 */       dto.setEad018(aic250);
/*  906 */       list.add(dto);
/*      */     }
/*  908 */     else if ("11".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  909 */       ItemDTO dto = new ItemDTO();
/*  910 */       dto.setAaa157("110032");
/*  911 */       dto.setEad018(aic250);
/*  912 */       list.add(dto);
/*      */     }
/*  914 */     else if ("13".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  915 */       ItemDTO dto = new ItemDTO();
/*  916 */       dto.setAaa157("100039");
/*  917 */       dto.setEad018(aic250);
/*  918 */       list.add(dto);
/*      */     }
/*  920 */     else if ("16".equals(aae140) && aic250.doubleValue() != 0.0D) {
/*  921 */       ItemDTO dto = new ItemDTO();
/*  922 */       dto.setAaa157("100040");
/*  923 */       dto.setEad018(aic250);
/*  924 */       list.add(dto);
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  929 */     if ("10".equals(aae140) && eic014.doubleValue() != 0.0D) {
/*  930 */       ItemDTO dto = new ItemDTO();
/*  931 */       dto.setAaa157("100011");
/*  932 */       dto.setEad018(eic014);
/*  933 */       list.add(dto);
/*      */     } 
/*  935 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit() throws AppException {
/*  941 */     HBSession session = HBUtil.getHBSession();
/*  942 */     SQLQuery query = session.createSQLQuery("Select e.aaa121,a.aaz002,a.aae002, a.eac046,a.aac001,b.eac001,b.aac003,a.aaz001,c.aab001,f.aab004, c.aab019,c.aab020,a.aae140, a.eic014,a.eic007,a.eic008,a.aic249,a.aic250,g.aac013, Sbp_public.f_get_codeview('AAE008',a.aae008), a.aae010, a.eaz049, a.aae009, a.eae021, a.aae133, a.aae136,a.aaz308 From ic05 a,ac01 b,ab01 c,aa50 d, ae02 e,ae10 f,ac20 g Where a.aac001 = b.aac001 and a.aac001 = g.aac001 And a.aaz001 = c.aaz001  And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And  d.aaz002 = e.aaz002 and g.aae140 ='12' And a.aaz002 = :aaz002");
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  951 */     query.setLong("aaz002", this.aaz002.longValue());
/*  952 */     Iterator<Object[]> ite = query.list().iterator();
/*  953 */     if (!ite.hasNext()) {
/*  954 */       throw new AppException("鏈壘鍒板吇鑰佸湪鑱岀粓姝竴娆℃€ф敮浠樹簨浠?);
/*      */     }
/*      */     
/*  957 */     FinancePayDTO ft = new FinancePayDTO();
/*      */     
/*  959 */     List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*      */     
/*  961 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*  962 */     while (ite.hasNext()) {
/*  963 */       Object[] obj = ite.next();
/*  964 */       String aaa121 = obj[0].toString();
/*  965 */       Long aaz002 = Long.valueOf(obj[1].toString());
/*  966 */       Long aae002 = Long.valueOf(obj[2].toString());
/*  967 */       Double eac046 = Double.valueOf(obj[3].toString());
/*  968 */       Long aac001 = Long.valueOf(obj[4].toString());
/*      */       
/*  970 */       Double jfbtzh = Double.valueOf(0.0D);
/*  971 */       if (obj[26] != null) {
/*  972 */         Query queryic05_assist = session.createQuery("from Ic05_assist where aaz308=:aaz308");
/*  973 */         Long aaz308 = Long.valueOf(obj[26].toString());
/*  974 */         queryic05_assist.setLong("aaz308", aaz308.longValue());
/*  975 */         List<Ic05_assist> ic05_assist = queryic05_assist.list();
/*  976 */         if (ic05_assist.size() > 0) {
/*  977 */           jfbtzh = ((Ic05_assist)ic05_assist.get(0)).getJfbtzh();
/*      */         }
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/*  983 */       String eac001 = obj[5].toString();
/*  984 */       String aac003 = obj[6].toString();
/*  985 */       Long aaz001 = Long.valueOf(obj[7].toString());
/*  986 */       String aab001 = obj[8].toString();
/*  987 */       String aab004 = obj[9].toString();
/*  988 */       String aab019 = obj[10].toString();
/*  989 */       String aab020 = obj[11].toString();
/*  990 */       String aae140 = obj[12].toString();
/*  991 */       Double eic014 = Double.valueOf(obj[13].toString());
/*  992 */       Double eic007 = Double.valueOf(obj[14].toString());
/*  993 */       Double eic008 = Double.valueOf(obj[15].toString());
/*  994 */       Double aic249 = Double.valueOf(obj[16].toString());
/*  995 */       Double aic250 = Double.valueOf(obj[17].toString());
/*  996 */       String aac013 = obj[18].toString();
/*      */       
/*  998 */       if (obj[19] != null) {
/*  999 */         String aae008 = obj[19].toString();
/* 1000 */         ft.setAae008(aae008);
/*      */       } 
/* 1002 */       if (obj[20] != null) {
/* 1003 */         String aae010 = obj[20].toString();
/* 1004 */         ft.setAae010(aae010);
/*      */       } 
/* 1006 */       if (obj[21] != null) {
/* 1007 */         String str = obj[21].toString();
/*      */       }
/* 1009 */       if (obj[22] != null) {
/* 1010 */         String aae009 = obj[22].toString();
/* 1011 */         ft.setAae009(aae009);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1019 */       ft.setAaa121(aaa121);
/* 1020 */       ft.setAaz002(aaz002);
/* 1021 */       ft.setAae002(aae002);
/*      */       
/* 1023 */       if (obj[26] != null)
/* 1024 */       { if (ft.getEad031() != null) {
/* 1025 */           ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue())));
/*      */         } else {
/* 1027 */           ft.setEad031(Double.valueOf(eac046.doubleValue()));
/*      */         }
/*      */          }
/* 1030 */       else if (ft.getEad031() != null)
/* 1031 */       { ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue()))); }
/* 1032 */       else { ft.setEad031(Double.valueOf(eac046.doubleValue())); }
/*      */ 
/*      */ 
/*      */       
/* 1036 */       ft.setAac001(aac001);
/* 1037 */       ft.setAaz001(aaz001);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1042 */       fpa.setAab004(aab004);
/* 1043 */       fpa.setAab001(aab001);
/* 1044 */       fpa.setEac001(eac001);
/* 1045 */       fpa.setAac003(aac003);
/* 1046 */       fpa.setAab019(aab019);
/* 1047 */       fpa.setAab020(aab020);
/*      */       
/* 1049 */       if (obj[23] != null) {
/* 1050 */         String eae021 = obj[23].toString();
/* 1051 */         fpa.setEae021(eae021);
/*      */       } 
/* 1053 */       if (obj[24] != null) {
/* 1054 */         String aae133 = obj[24].toString();
/* 1055 */         fpa.setAae133(aae133);
/*      */       } 
/* 1057 */       if (obj[25] != null) {
/* 1058 */         String aae136 = obj[25].toString();
/* 1059 */         fpa.setAae136(aae136);
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1065 */       if (obj[26] != null && aae140.equals("12")) {
/* 1066 */         System.out.println(eic007);
/* 1067 */         eic007 = Double.valueOf(eic007.doubleValue() + jfbtzh.doubleValue());
/* 1068 */         System.out.println(eic007);
/* 1069 */         List<ItemDTO> list1 = createPayItem(aae140, eic007, eic008, aic249, aic250, eic014, aac013, eic007);
/* 1070 */         if (list1 != null && !list1.isEmpty())
/* 1071 */           fundList.addAll(list1);  continue;
/*      */       } 
/* 1073 */       List<ItemDTO> list = createPayItem(aae140, eic007, eic008, aic249, aic250, eic014, aac013, eic007);
/* 1074 */       if (list != null && !list.isEmpty()) {
/* 1075 */         fundList.addAll(list);
/*      */       }
/*      */     } 
/* 1078 */     ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1079 */     StringBuffer sb = new StringBuffer();
/* 1080 */     JSONObject jsonin = JSONObject.fromObject(ft);
/* 1081 */     sb.append(jsonin.toString());
/* 1082 */     sb.append(";");
/* 1083 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 1084 */     sb.append(jsonarr.toString());
/* 1085 */     sb.append(";");
/* 1086 */     jsonin = JSONObject.fromObject(fpa);
/* 1087 */     sb.append(jsonin.toString());
/*      */     
/* 1089 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 1090 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 1091 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 1092 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*      */     }
/*      */   }
/*      */   
/*      */   public void checkAc43(List<BenefitDTO> list_aaz159, Long aac001) throws AppException {
/* 1097 */     HBSession session = HBUtil.getHBSession();
/* 1098 */     List<Long> list = new ArrayList<Long>();
/* 1099 */     for (int i = 0; i < list_aaz159.size(); i++) {
/* 1100 */       list.add(((BenefitDTO)list_aaz159.get(i)).getAaz159());
/*      */     }
/* 1102 */     SQLQuery sqlquery = session.createSQLQuery("select a.aac001 from ac43 a where a.aaz159 in (:aaz159) and a.aae017='0' and a.eac002='0' and a.aae078='0' and a.aac001=:aac001");
/*      */     
/* 1104 */     sqlquery.setParameterList("aaz159", list);
/* 1105 */     sqlquery.setLong("aac001", aac001.longValue());
/* 1106 */     List<?> list1 = sqlquery.list();
/* 1107 */     if (!list1.isEmpty()) {
/* 1108 */       throw new AppException("2012骞存湭鍒拌处锛岃鍙栨秷鏈埌璐︽暟鎹?);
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
/*      */   public BenefitOncePayFormDTO takeBindingBankCard(Long aac001) throws AppException {
/* 1120 */     BenefitOncePayFormDTO dto = new BenefitOncePayFormDTO();
/* 1121 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 where aac001='" + aac001 + "'" + 
/* 1122 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 1123 */     HBSession sess = HBUtil.getHBSession();
/* 1124 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 1125 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 1126 */     if (ite.hasNext()) {
/* 1127 */       Object[] obj = ite.next();
/* 1128 */       if (obj[0] != null && !obj[0].equals("")) {
/* 1129 */         dto.setAae008(obj[0].toString());
/* 1130 */         dto.setAae010(obj[1].toString());
/* 1131 */         if (obj[2] != null) {
/* 1132 */           dto.setEaz049(obj[2].toString());
/*      */         }
/* 1134 */         dto.setAae009(obj[3].toString());
/*      */       } 
/*      */     } 
/* 1137 */     return dto;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 1147 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/* 1148 */     HBSession sess = HBUtil.getHBSession();
/* 1149 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/* 1150 */       .setString("aae136", aae136).list();
/* 1151 */     if (list_kc54.size() > 0) {
/*      */       
/* 1153 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/* 1154 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/* 1155 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*      */     } 
/* 1157 */     return dto;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBbeneFitOnlinePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
