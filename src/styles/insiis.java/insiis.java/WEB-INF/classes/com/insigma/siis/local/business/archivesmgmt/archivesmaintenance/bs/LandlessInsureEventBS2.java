/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.oldage.entity.Ic14;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*      */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*      */ import com.insigma.siis.local.module.landlessmgmt.landlessinsurereg.InsureTakeLandDTO;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class LandlessInsureEventBS2
/*      */   extends BSSupport
/*      */ {
/*      */   public Object save(InsureTakeLandDTO dto) throws Exception {
/*   57 */     HBSession sess = HBUtil.getHBSession();
/*   58 */     SysCal syscal = new SysCal();
/*   59 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*   60 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*   61 */     eventDto.setAaz002(dto.getAaz002());
/*   62 */     List<AB02DTO> list1 = dto.getList1Data();
/*   63 */     List<BatchInsureAndTerminateDTO> list2 = dto.getList2Data();
/*   64 */     List<BatchInsureAndTerminateDTO> list3 = dto.getList3Data();
/*   65 */     List<Ac02DTO> ac02list = new ArrayList<Ac02DTO>();
/*   66 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*   67 */     InsuranceRelation insurance = new InsuranceRelation();
/*   68 */     List<Ac31> li_ac31 = new ArrayList<Ac31>();
/*   69 */     if ((list2 == null || list2.isEmpty()) && (list3 == null || list3.isEmpty())) {
/*   70 */       for (int i = 0; i < list1.size(); i++) {
/*   71 */         Long aaz159; Double aic020 = Double.valueOf("0");
/*      */ 
/*      */         
/*   74 */         if (((AB02DTO)list1.get(i)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(i)).getAae180_upper().doubleValue() != 0.0D && (
/*   75 */           (AB02DTO)list1.get(i)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(i)).getAae180_upper().doubleValue()) {
/*   76 */           aic020 = ((AB02DTO)list1.get(i)).getAae180_lower();
/*      */         }
/*      */ 
/*      */         
/*   80 */         Ac02DTO ac02dto = new Ac02DTO();
/*   81 */         ac02dto.setAae140(((AB02DTO)list1.get(i)).getAae140());
/*   82 */         ac02dto.setAaa027(((AB02DTO)list1.get(i)).getAaa027());
/*   83 */         ac02dto.setAac001(dto.getAac001());
/*   84 */         ac02dto.setAic001(Long.valueOf(0L));
/*   85 */         ac02dto.setEac086(((AB02DTO)list1.get(i)).getEac086());
/*   86 */         ac02list.add(ac02dto);
/*   87 */         relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */         
/*   91 */         Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*   92 */         query.setLong("aac001", dto.getAac001().longValue());
/*   93 */         query.setString("aae140", ((AB02DTO)list1.get(i)).getAae140());
/*   94 */         List<Ac02> list_ac02 = query.list();
/*   95 */         if (list_ac02.size() > 0) {
/*   96 */           aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */         } else {
/*   98 */           eventDto.setAaz309("AC21");
/*   99 */           Long aaz308 = null;
/*      */           try {
/*  101 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  102 */           } catch (Exception e) {
/*  103 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  105 */           aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  106 */           Ac21 ac21 = new Ac21();
/*  107 */           ac21.setAaz159(aaz159);
/*  108 */           ac21.setAaz308(aaz308);
/*  109 */           ac21.setAaa027(((AB02DTO)list1.get(i)).getAaa027());
/*  110 */           ac21.setAac001(dto.getAac001());
/*  111 */           ac21.setAae140(((AB02DTO)list1.get(i)).getAae140());
/*  112 */           ac21.setAac050(dto.getAac050());
/*  113 */           ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  114 */           ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  115 */           ac21.setAic001(Long.valueOf(0L));
/*  116 */           ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  117 */           ac21.setEac086(((AB02DTO)list1.get(i)).getEac086());
/*  118 */           ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  119 */           ac21.setAae036(HBUtil.getSysdate());
/*  120 */           ac21.setAae011(name);
/*  121 */           ac21.setEac070(dto.getEac070());
/*  122 */           if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  123 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */           }
/*  125 */           sess.save(ac21);
/*      */         } 
/*      */ 
/*      */         
/*  129 */         eventDto.setAaz309("AC22");
/*  130 */         Long aaz308_ac22 = null;
/*      */         try {
/*  132 */           aaz308_ac22 = 
/*  133 */             BusinessLogBS.initializeBusEvent(eventDto);
/*  134 */         } catch (Exception e) {
/*  135 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */         } 
/*  137 */         Ac22 ac22 = new Ac22();
/*  138 */         ac22.setAaz308(aaz308_ac22);
/*  139 */         ac22.setAaz159(aaz159);
/*  140 */         ac22.setAaa027(((AB02DTO)list1.get(i)).getAaa027());
/*  141 */         ac22.setAaz001(dto.getAaz001_1());
/*  142 */         ac22.setAac001(dto.getAac001());
/*  143 */         ac22.setAae140(((AB02DTO)list1.get(i)).getAae140());
/*  144 */         ac22.setEzd001(((AB02DTO)list1.get(i)).getEzd001());
/*  145 */         ac22.setEac066(dto.getEac066());
/*  146 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  147 */         ac22.setAac050(dto.getAac050());
/*  148 */         ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(i)).getAaz289()));
/*  149 */         ac22.setAab033(((AB02DTO)list1.get(i)).getAab033());
/*  150 */         ac22.setAic020(aic020);
/*  151 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  152 */         ac22.setAae036(HBUtil.getSysdate());
/*  153 */         ac22.setAae011(name);
/*  154 */         sess.save(ac22);
/*      */       } 
/*      */       
/*  157 */       insurance.Relation(relationdto, dto.getEac066());
/*  158 */       PeopertyDTO ssdto = new PeopertyDTO();
/*  159 */       ssdto.setAab301(dto.getAab301());
/*  160 */       ssdto.setEab009(dto.getEab009());
/*  161 */       ssdto.setEab030(dto.getEab030());
/*  162 */       ssdto.setAac012(dto.getAac012());
/*  163 */       ssdto.setEac200(dto.getEac200());
/*  164 */       ssdto.setEac147(dto.getEac147());
/*  165 */       ssdto.setEaa082(dto.getEaa082().toString());
/*  166 */       ssdto.setEaa083(dto.getEaa083().toString());
/*  167 */       eventDto.setAaz309("AC30");
/*  168 */       Long aaz308_ac30 = null;
/*      */       try {
/*  170 */         aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  171 */       } catch (Exception e) {
/*  172 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */       } 
/*  174 */       Long aaz308_final = aaz308_ac30;
/*  175 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  176 */       PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  202 */       Ac30 ac30 = new Ac30();
/*  203 */       ac30.setAaz308(aaz308_ac30);
/*  204 */       ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/*  205 */       ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  206 */       ac30.setAae160(dto.getAae160());
/*  207 */       ac30.setAae036(HBUtil.getSysdate());
/*  208 */       ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  209 */       sess.save(ac30);
/*  210 */       li_ac31.addAll(getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()), ssdto, aaz308_ac30));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  220 */       YgDTO dto1 = new YgDTO();
/*  221 */       dto1.setAaa121("A1901");
/*  222 */       dto1.setAac001(dto.getAac001().toString());
/*  223 */       dto1.setFunctionid("A1901");
/*  224 */       dto1.setSyncStatus("I");
/*  225 */       dto1.setSystemid("003");
/*  226 */       dto1.setFromdata("0");
/*  227 */       dto1.setEae024("0");
/*  228 */       YgBS ygbs = new YgBS();
/*  229 */       ygbs.shenbao(dto1);
/*      */ 
/*      */       
/*  232 */       Thread.sleep(2000L);
/*      */ 
/*      */       
/*  235 */       YgDTO dto2 = new YgDTO();
/*  236 */       dto2.setAaa121("A1902");
/*  237 */       dto2.setAac001(dto.getAac001().toString());
/*  238 */       dto2.setFunctionid("A1902");
/*  239 */       dto2.setSyncStatus("I");
/*  240 */       dto2.setSystemid("003");
/*  241 */       dto2.setFromdata("0");
/*  242 */       dto2.setEae024("0");
/*  243 */       YgBS ygbs2 = new YgBS();
/*  244 */       ygbs2.shouli(dto2);
/*  245 */     } else if (list2 != null && !list2.isEmpty() && (list3 == null || list3.isEmpty())) {
/*  246 */       IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  247 */       for (int i = 0; i < list2.size(); i++) {
/*  248 */         String aae135 = ((BatchInsureAndTerminateDTO)list2.get(i)).getAae135();
/*  249 */         String aac003 = ((BatchInsureAndTerminateDTO)list2.get(i)).getAac003();
/*  250 */         System.out.println(String.valueOf(aae135) + "--" + aac003);
/*  251 */         Long aac001 = checkPersonInfo(aae135, aac003);
/*  252 */         if (aac001 == null || aac001.toString().equals("") || aac001.longValue() == 0L) {
/*  253 */           eventDto.setAaz309("AC17");
/*  254 */           Long aaz308_ac17 = null;
/*      */           try {
/*  256 */             aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  257 */           } catch (Exception e) {
/*  258 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  260 */           Ac17 ac17 = new Ac17();
/*  261 */           ac17.setAac003(aac003);
/*  262 */           ac17.setAae135(aae135);
/*  263 */           aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  264 */           ((BatchInsureAndTerminateDTO)list2.get(i)).setAac001(aac001);
/*  265 */           ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  266 */           ac17.setAaa084("1");
/*  267 */           ac17.setAac001(aac001);
/*  268 */           ac17.setAaz308(aaz308_ac17);
/*  269 */           ac17.setAac007(Long.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa082() + "01"));
/*      */           
/*  271 */           ac17.setAaa029("1");
/*  272 */           ac17.setAab301(((BatchInsureAndTerminateDTO)list2.get(i)).getAab301());
/*  273 */           ac17.setEab009(((BatchInsureAndTerminateDTO)list2.get(i)).getEab009());
/*  274 */           ac17.setEab030(((BatchInsureAndTerminateDTO)list2.get(i)).getEab030());
/*  275 */           if (((BatchInsureAndTerminateDTO)list2.get(i)).getAac009() == null || ((BatchInsureAndTerminateDTO)list2.get(i)).getAac009().equals("")) {
/*  276 */             ac17.setAac009("11");
/*      */           } else {
/*  278 */             ac17.setAac009(((BatchInsureAndTerminateDTO)list2.get(i)).getAac009());
/*      */           } 
/*  280 */           if (((BatchInsureAndTerminateDTO)list2.get(i)).getEac101() != null && !((BatchInsureAndTerminateDTO)list2.get(i)).getEac101().equals("")) {
/*  281 */             ac17.setEac101(((BatchInsureAndTerminateDTO)list2.get(i)).getEac101());
/*      */           }
/*  283 */           if (((BatchInsureAndTerminateDTO)list2.get(i)).getAae006() != null && !((BatchInsureAndTerminateDTO)list2.get(i)).getAae006().equals("")) {
/*  284 */             ac17.setAae006(((BatchInsureAndTerminateDTO)list2.get(i)).getAae006());
/*      */           }
/*  286 */           ac17.setAac005("01");
/*  287 */           ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((BatchInsureAndTerminateDTO)list2.get(i)).getAae135())));
/*  288 */           String time = idCardManageBS.getBirthdayFromIdCard(((BatchInsureAndTerminateDTO)list2.get(i)).getAae135());
/*  289 */           String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  290 */           ac17.setAac006(Long.valueOf(time2));
/*  291 */           ac17.setAac012(dto.getAac012());
/*  292 */           ac17.setAae147("1");
/*  293 */           ac17.setAac028("1");
/*  294 */           sess.save(ac17);
/*      */           
/*  296 */           for (int j = 0; j < list1.size(); j++) {
/*  297 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  298 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  299 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  300 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  304 */             Ac02DTO ac02dto = new Ac02DTO();
/*  305 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  306 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  307 */             ac02dto.setAac001(aac001);
/*  308 */             ac02dto.setAic001(Long.valueOf(0L));
/*  309 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  310 */             ac02list.add(ac02dto);
/*  311 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  317 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  318 */             query.setLong("aac001", ((BatchInsureAndTerminateDTO)list2.get(i)).getAac001().longValue());
/*  319 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  320 */             List<Ac02> list_ac02 = query.list();
/*  321 */             if (list_ac02.size() > 0) {
/*  322 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  324 */               eventDto.setAaz309("AC21");
/*  325 */               Long aaz308 = null;
/*      */               try {
/*  327 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  328 */               } catch (Exception e) {
/*  329 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  331 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  332 */               Ac21 ac21 = new Ac21();
/*  333 */               ac21.setAaz159(aaz159);
/*  334 */               ac21.setAaz308(aaz308);
/*  335 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  336 */               ac21.setAac001(aac001);
/*  337 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  338 */               ac21.setAac050(dto.getAac050());
/*  339 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  340 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  341 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  342 */               ac21.setAic001(Long.valueOf(0L));
/*  343 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  344 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  345 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  346 */               ac21.setAae036(HBUtil.getSysdate());
/*  347 */               ac21.setAae011(name);
/*  348 */               ac21.setEac070(dto.getEac070());
/*  349 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  350 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  352 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  357 */             eventDto.setAaz309("AC22");
/*  358 */             Long aaz308_ac22 = null;
/*      */             try {
/*  360 */               aaz308_ac22 = 
/*  361 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  362 */             } catch (Exception e) {
/*  363 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  365 */             Ac22 ac22 = new Ac22();
/*  366 */             ac22.setAaz308(aaz308_ac22);
/*  367 */             ac22.setAaz159(aaz159);
/*  368 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  369 */             ac22.setAaz001(dto.getAaz001_1());
/*  370 */             ac22.setAac001(aac001);
/*  371 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  372 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  373 */             ac22.setEac066(dto.getEac066());
/*  374 */             ac22.setAac050(dto.getAac050());
/*  375 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  376 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  377 */             ac22.setAic020(aic020);
/*  378 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  379 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  380 */             ac22.setAae036(HBUtil.getSysdate());
/*  381 */             ac22.setAae011(name);
/*  382 */             sess.save(ac22);
/*      */           } 
/*  384 */           insurance.Relation(relationdto, dto.getEac066());
/*  385 */           eventDto.setAaz309("AC30");
/*  386 */           Long aaz308_ac30 = null;
/*      */           try {
/*  388 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  389 */           } catch (Exception e) {
/*  390 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  392 */           Ac30 ac30 = new Ac30();
/*  393 */           ac30.setAaz308(aaz308_ac30);
/*  394 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  395 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  396 */           ac30.setAae160(dto.getAae160());
/*  397 */           ac30.setAae036(HBUtil.getSysdate());
/*  398 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  399 */           sess.save(ac30);
/*  400 */           Ac31 ac31 = new Ac31();
/*  401 */           ac31.setAae122("Eaa082");
/*  402 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  403 */           ac31.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa082()));
/*  404 */           ac31.setAaz308(aaz308_ac30);
/*  405 */           sess.save(ac31);
/*  406 */           Ac31 ac31_1 = new Ac31();
/*  407 */           ac31_1.setAae122("Eaa083");
/*  408 */           ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  409 */           ac31_1.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa083()));
/*  410 */           ac31_1.setAaz308(aaz308_ac30);
/*  411 */           sess.save(ac31_1);
/*  412 */           Ac31 ac31_2 = new Ac31();
/*  413 */           ac31_2.setAae122("EAC200");
/*  414 */           ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  415 */           ac31_2.setAae124(dto.getEac200());
/*  416 */           ac31_2.setAaz308(aaz308_ac30);
/*  417 */           sess.save(ac31_2);
/*  418 */           Ac31 ac31_3 = new Ac31();
/*  419 */           ac31_3.setAae122("EAC147");
/*  420 */           ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  421 */           ac31_3.setAae124(dto.getEac147());
/*  422 */           ac31_3.setAaz308(aaz308_ac30);
/*  423 */           sess.save(ac31_3);
/*      */         } else {
/*  425 */           PeopertyDTO ssdto = new PeopertyDTO();
/*  426 */           for (int j = 0; j < list1.size(); j++) {
/*  427 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  428 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  429 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  430 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  434 */             Ac02DTO ac02dto = new Ac02DTO();
/*  435 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  436 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  437 */             ac02dto.setAac001(aac001);
/*  438 */             ac02dto.setAic001(Long.valueOf(0L));
/*  439 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  440 */             ac02list.add(ac02dto);
/*  441 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  446 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  447 */             query.setLong("aac001", aac001.longValue());
/*      */             
/*  449 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  450 */             List<Ac02> list_ac02 = query.list();
/*  451 */             if (list_ac02.size() > 0) {
/*  452 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  454 */               eventDto.setAaz309("AC21");
/*  455 */               Long aaz308 = null;
/*      */               try {
/*  457 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  458 */               } catch (Exception e) {
/*  459 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  461 */               Ac21 ac21 = new Ac21();
/*  462 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  463 */               ac21.setAaz159(aaz159);
/*  464 */               ac21.setAaz308(aaz308);
/*  465 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  466 */               ac21.setAac001(aac001);
/*  467 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  468 */               ac21.setAac050(dto.getAac050());
/*  469 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  470 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  471 */               ac21.setAic001(Long.valueOf(0L));
/*  472 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  473 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  474 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  475 */               ac21.setAae036(HBUtil.getSysdate());
/*  476 */               ac21.setAae011(name);
/*  477 */               ac21.setEac070(dto.getEac070());
/*  478 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  479 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  481 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  486 */             eventDto.setAaz309("AC22");
/*  487 */             Long aaz308_ac22 = null;
/*      */             try {
/*  489 */               aaz308_ac22 = 
/*  490 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  491 */             } catch (Exception e) {
/*  492 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  494 */             Ac22 ac22 = new Ac22();
/*  495 */             ac22.setAaz308(aaz308_ac22);
/*  496 */             ac22.setAaz159(aaz159);
/*  497 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  498 */             ac22.setAaz001(dto.getAaz001_1());
/*  499 */             ac22.setAac001(aac001);
/*  500 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  501 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  502 */             ac22.setEac066(dto.getEac066());
/*  503 */             ac22.setAac050(dto.getAac050());
/*  504 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  505 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  506 */             ac22.setAic020(aic020);
/*  507 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  508 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  509 */             ac22.setAae036(HBUtil.getSysdate());
/*  510 */             ac22.setAae011(name);
/*  511 */             sess.save(ac22);
/*      */             
/*  513 */             ssdto.setAab301(((BatchInsureAndTerminateDTO)list2.get(i)).getAab301());
/*  514 */             ssdto.setEab009(((BatchInsureAndTerminateDTO)list2.get(i)).getEab009());
/*  515 */             ssdto.setEab030(((BatchInsureAndTerminateDTO)list2.get(i)).getEab030());
/*  516 */             ssdto.setEac101(((BatchInsureAndTerminateDTO)list2.get(i)).getEac101());
/*  517 */             ssdto.setEaa082(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa082()));
/*  518 */             ssdto.setEaa083(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa083()));
/*      */           } 
/*  520 */           insurance.Relation(relationdto, dto.getEac066());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  562 */           ssdto.setAac012(dto.getAac012());
/*  563 */           ssdto.setEac200(dto.getEac200());
/*  564 */           ssdto.setEac147(dto.getEac147());
/*      */           
/*  566 */           eventDto.setAaz309("AC30");
/*  567 */           Long aaz308_ac30 = null;
/*      */           try {
/*  569 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  570 */           } catch (Exception e) {
/*  571 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  573 */           Long aaz308_final = aaz308_ac30;
/*  574 */           ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  575 */           li_ac31.addAll(getPeopertyDTO1(aac001, ssdto, aaz308_ac30));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  601 */           Ac30 ac30 = new Ac30();
/*  602 */           ac30.setAaz308(aaz308_ac30);
/*  603 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  604 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  605 */           ac30.setAae160(dto.getAae160());
/*  606 */           ac30.setAae036(HBUtil.getSysdate());
/*  607 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  608 */           sess.save(ac30);
/*      */         } 
/*      */ 
/*      */         
/*  612 */         YgDTO dto1 = new YgDTO();
/*  613 */         dto1.setAaa121("A1901");
/*  614 */         dto1.setAac001(aac001.toString());
/*  615 */         dto1.setFunctionid("A1901");
/*  616 */         dto1.setSyncStatus("I");
/*  617 */         dto1.setSystemid("003");
/*  618 */         dto1.setFromdata("0");
/*  619 */         dto1.setEae024("0");
/*  620 */         YgBS ygbs = new YgBS();
/*  621 */         ygbs.shenbao(dto1);
/*      */ 
/*      */         
/*  624 */         Thread.sleep(2000L);
/*      */ 
/*      */         
/*  627 */         YgDTO dto2 = new YgDTO();
/*  628 */         dto2.setAaa121("A1902");
/*  629 */         dto2.setAac001(aac001.toString());
/*  630 */         dto2.setFunctionid("A1902");
/*  631 */         dto2.setSyncStatus("I");
/*  632 */         dto2.setSystemid("003");
/*  633 */         dto2.setFromdata("0");
/*  634 */         dto2.setEae024("0");
/*  635 */         YgBS ygbs2 = new YgBS();
/*  636 */         ygbs2.shouli(dto2);
/*      */       }
/*      */     
/*      */     }
/*  640 */     else if (list3 != null && !list3.isEmpty() && (list2 == null || list2.isEmpty())) {
/*  641 */       IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  642 */       for (int i = 0; i < list3.size(); i++) {
/*  643 */         String aae135 = ((BatchInsureAndTerminateDTO)list3.get(i)).getAae135();
/*  644 */         String aac003 = ((BatchInsureAndTerminateDTO)list3.get(i)).getAac003();
/*  645 */         Long aac001 = checkPersonInfo(aae135, aac003);
/*  646 */         if (aac001 == null || aac001.toString().equals("") || aac001.longValue() == 0L) {
/*  647 */           eventDto.setAaz309("AC17");
/*  648 */           Long aaz308_ac17 = null;
/*      */           try {
/*  650 */             aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  651 */           } catch (Exception e) {
/*  652 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  654 */           Ac17 ac17 = new Ac17();
/*  655 */           ac17.setAac003(aac003);
/*  656 */           ac17.setAae135(aae135);
/*  657 */           aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  658 */           ((BatchInsureAndTerminateDTO)list3.get(i)).setAac001(aac001);
/*  659 */           ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  660 */           ac17.setAaa084("1");
/*  661 */           ac17.setAac001(aac001);
/*  662 */           ac17.setAaz308(aaz308_ac17);
/*  663 */           ac17.setAac007(Long.valueOf(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()) + "01"));
/*  664 */           System.out.println(Long.valueOf(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()) + "01"));
/*  665 */           ac17.setAaa029("1");
/*  666 */           ac17.setAab301(((BatchInsureAndTerminateDTO)list3.get(i)).getAab301());
/*  667 */           ac17.setEab009(((BatchInsureAndTerminateDTO)list3.get(i)).getEab009());
/*  668 */           ac17.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*  669 */           if (((BatchInsureAndTerminateDTO)list3.get(i)).getAac009() == null || ((BatchInsureAndTerminateDTO)list3.get(i)).getAac009().equals("")) {
/*  670 */             ac17.setAac009("11");
/*      */           } else {
/*  672 */             ac17.setAac009(((BatchInsureAndTerminateDTO)list3.get(i)).getAac009());
/*      */           } 
/*  674 */           if (((BatchInsureAndTerminateDTO)list3.get(i)).getEac101() != null && !((BatchInsureAndTerminateDTO)list3.get(i)).getEac101().equals("")) {
/*  675 */             ac17.setEac101(((BatchInsureAndTerminateDTO)list3.get(i)).getEac101());
/*      */           }
/*  677 */           if (((BatchInsureAndTerminateDTO)list3.get(i)).getAae006() != null && !((BatchInsureAndTerminateDTO)list3.get(i)).getAae006().equals("")) {
/*  678 */             ac17.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*      */           }
/*  680 */           ac17.setAac005("01");
/*  681 */           ac17.setAac004(((BatchInsureAndTerminateDTO)list3.get(i)).getAac004());
/*  682 */           String time = idCardManageBS.getBirthdayFromIdCard(((BatchInsureAndTerminateDTO)list3.get(i)).getAae135());
/*  683 */           String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  684 */           ac17.setAac006(Long.valueOf(time2));
/*  685 */           ac17.setAac012(dto.getAac012());
/*  686 */           ac17.setAae147("1");
/*  687 */           ac17.setAac028("1");
/*  688 */           sess.save(ac17);
/*      */           
/*  690 */           for (int j = 0; j < list1.size(); j++) {
/*  691 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  692 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  693 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  694 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  698 */             Ac02DTO ac02dto = new Ac02DTO();
/*  699 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  700 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  701 */             ac02dto.setAac001(aac001);
/*  702 */             ac02dto.setAic001(Long.valueOf(0L));
/*  703 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  704 */             ac02list.add(ac02dto);
/*  705 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  710 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  711 */             query.setLong("aac001", ((BatchInsureAndTerminateDTO)list3.get(i)).getAac001().longValue());
/*  712 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  713 */             List<Ac02> list_ac02 = query.list();
/*  714 */             if (list_ac02.size() > 0) {
/*  715 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  717 */               eventDto.setAaz309("AC21");
/*  718 */               Long aaz308 = null;
/*      */               try {
/*  720 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  721 */               } catch (Exception e) {
/*  722 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  724 */               Ac21 ac21 = new Ac21();
/*  725 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  726 */               ac21.setAaz159(aaz159);
/*  727 */               ac21.setAaz308(aaz308);
/*  728 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  729 */               ac21.setAac001(aac001);
/*  730 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  731 */               ac21.setAac050(dto.getAac050());
/*  732 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  733 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  734 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  735 */               ac21.setAic001(Long.valueOf(0L));
/*  736 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  737 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  738 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  739 */               ac21.setAae036(HBUtil.getSysdate());
/*  740 */               ac21.setAae011(name);
/*  741 */               ac21.setEac070(dto.getEac070());
/*  742 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  743 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  745 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  750 */             eventDto.setAaz309("AC22");
/*  751 */             Long aaz308_ac22 = null;
/*      */             try {
/*  753 */               aaz308_ac22 = 
/*  754 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  755 */             } catch (Exception e) {
/*  756 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  758 */             Ac22 ac22 = new Ac22();
/*  759 */             ac22.setAaz308(aaz308_ac22);
/*  760 */             ac22.setAaz159(aaz159);
/*  761 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  762 */             ac22.setAaz001(dto.getAaz001_1());
/*  763 */             ac22.setAac001(aac001);
/*  764 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  765 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  766 */             ac22.setEac066(dto.getEac066());
/*  767 */             ac22.setAac050(dto.getAac050());
/*  768 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  769 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  770 */             ac22.setAic020(aic020);
/*  771 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  772 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  773 */             ac22.setAae036(HBUtil.getSysdate());
/*  774 */             ac22.setAae011(name);
/*  775 */             sess.save(ac22);
/*      */ 
/*      */             
/*  778 */             eventDto.setAaz309("IC14");
/*  779 */             Long aaz308_Ic14 = null;
/*      */             try {
/*  781 */               aaz308_Ic14 = 
/*  782 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  783 */             } catch (Exception e) {
/*  784 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  786 */             Ic14 ic14 = new Ic14();
/*  787 */             ic14.setAaz308(aaz308_Ic14);
/*  788 */             ic14.setAaz002(dto.getAaz002());
/*  789 */             ic14.setAae002(syscal.getPyym());
/*  790 */             ic14.setAac001(aac001);
/*  791 */             ic14.setAaz159(aaz159);
/*  792 */             ic14.setAaz001(dto.getAaz001_1());
/*  793 */             ic14.setEae030(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/*  794 */             ic14.setEae031(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/*  795 */             ic14.setEic019(((BatchInsureAndTerminateDTO)list3.get(i)).getEic019());
/*  796 */             ic14.setEic020(((BatchInsureAndTerminateDTO)list3.get(i)).getEic022());
/*  797 */             ic14.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  798 */             ic14.setEab009(((BatchInsureAndTerminateDTO)list3.get(i)).getEab009());
/*  799 */             ic14.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*  800 */             ic14.setAae007(((BatchInsureAndTerminateDTO)list3.get(i)).getAae007());
/*  801 */             ic14.setAae005(((BatchInsureAndTerminateDTO)list3.get(i)).getAae005());
/*  802 */             ic14.setAic165(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getJfje().doubleValue()));
/*  803 */             ic14.setAac054(((BatchInsureAndTerminateDTO)list3.get(i)).getJfsj());
/*  804 */             ic14.setAic162(((BatchInsureAndTerminateDTO)list3.get(i)).getAic162());
/*  805 */             ic14.setEic009(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getFfje().doubleValue()));
/*  806 */             if (((BatchInsureAndTerminateDTO)list3.get(i)).getEac063() == null || ((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().equals("")) {
/*  807 */               ic14.setEac063(Double.valueOf(0.0D));
/*      */             } else {
/*  809 */               ic14.setEac063(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().doubleValue()));
/*      */             } 
/*  811 */             ic14.setAae008(((BatchInsureAndTerminateDTO)list3.get(i)).getAae008());
/*  812 */             ic14.setAae010(((BatchInsureAndTerminateDTO)list3.get(i)).getAae010());
/*  813 */             if (ic14.getAaz289().longValue() >= 1300L && ic14.getAaz289().longValue() <= 1399L) {
/*  814 */               sess.save(ic14);
/*      */             }
/*      */           } 
/*  817 */           insurance.Relation(relationdto, dto.getEac066());
/*  818 */           eventDto.setAaz309("AC30");
/*  819 */           Long aaz308_ac30 = null;
/*      */           try {
/*  821 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  822 */           } catch (Exception e) {
/*  823 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  825 */           Ac30 ac30 = new Ac30();
/*  826 */           ac30.setAaz308(aaz308_ac30);
/*  827 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  828 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  829 */           ac30.setAae160(dto.getAae160());
/*  830 */           ac30.setAae036(HBUtil.getSysdate());
/*  831 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  832 */           sess.save(ac30);
/*  833 */           Ac31 ac31 = new Ac31();
/*  834 */           ac31.setAae122("Eaa082");
/*  835 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  836 */           ac31.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/*  837 */           ac31.setAaz308(aaz308_ac30);
/*  838 */           sess.save(ac31);
/*  839 */           Ac31 ac31_1 = new Ac31();
/*  840 */           ac31_1.setAae122("Eaa083");
/*  841 */           ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  842 */           ac31_1.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/*  843 */           ac31_1.setAaz308(aaz308_ac30);
/*  844 */           sess.save(ac31_1);
/*  845 */           Ac31 ac31_2 = new Ac31();
/*  846 */           ac31_2.setAae122("EAC200");
/*  847 */           ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  848 */           ac31_2.setAae124(dto.getEac200());
/*  849 */           ac31_2.setAaz308(aaz308_ac30);
/*  850 */           sess.save(ac31_2);
/*  851 */           Ac31 ac31_3 = new Ac31();
/*  852 */           ac31_3.setAae122("EAC147");
/*  853 */           ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  854 */           ac31_3.setAae124(dto.getEac147());
/*  855 */           ac31_3.setAaz308(aaz308_ac30);
/*  856 */           sess.save(ac31_3);
/*      */         } else {
/*  858 */           for (int j = 0; j < list1.size(); j++) {
/*  859 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  860 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  861 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  862 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  866 */             Ac02DTO ac02dto = new Ac02DTO();
/*  867 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  868 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  869 */             ac02dto.setAac001(aac001);
/*  870 */             ac02dto.setAic001(Long.valueOf(0L));
/*  871 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  872 */             ac02list.add(ac02dto);
/*  873 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  880 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  881 */             query.setLong("aac001", aac001.longValue());
/*  882 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  883 */             List<Ac02> list_ac02 = query.list();
/*  884 */             if (list_ac02.size() > 0) {
/*  885 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  887 */               eventDto.setAaz309("AC21");
/*  888 */               Long aaz308 = null;
/*      */               try {
/*  890 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  891 */               } catch (Exception e) {
/*  892 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  894 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  895 */               Ac21 ac21 = new Ac21();
/*  896 */               ac21.setAaz159(aaz159);
/*  897 */               ac21.setAaz308(aaz308);
/*  898 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  899 */               ac21.setAac001(aac001);
/*  900 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  901 */               ac21.setAac050(dto.getAac050());
/*  902 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  903 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  904 */               ac21.setAic001(Long.valueOf(0L));
/*  905 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  906 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  907 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  908 */               ac21.setAae036(HBUtil.getSysdate());
/*  909 */               ac21.setAae011(name);
/*  910 */               ac21.setEac070(dto.getEac070());
/*  911 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  912 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  914 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  919 */             eventDto.setAaz309("AC22");
/*  920 */             Long aaz308_ac22 = null;
/*      */             try {
/*  922 */               aaz308_ac22 = 
/*  923 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  924 */             } catch (Exception e) {
/*  925 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  927 */             Ac22 ac22 = new Ac22();
/*  928 */             ac22.setAaz308(aaz308_ac22);
/*  929 */             ac22.setAaz159(aaz159);
/*  930 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  931 */             ac22.setAaz001(dto.getAaz001_1());
/*  932 */             ac22.setAac001(aac001);
/*  933 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  934 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  935 */             ac22.setEac066(dto.getEac066());
/*  936 */             ac22.setAac050(dto.getAac050());
/*  937 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  938 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  939 */             ac22.setAic020(aic020);
/*  940 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  941 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  942 */             ac22.setAae036(HBUtil.getSysdate());
/*  943 */             ac22.setAae011(name);
/*  944 */             sess.save(ac22);
/*      */ 
/*      */             
/*  947 */             eventDto.setAaz309("IC14");
/*  948 */             Long aaz308_Ic14 = null;
/*      */             try {
/*  950 */               aaz308_Ic14 = 
/*  951 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  952 */             } catch (Exception e) {
/*  953 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  955 */             Ic14 ic14 = new Ic14();
/*  956 */             ic14.setAaz308(aaz308_Ic14);
/*  957 */             ic14.setAaz002(dto.getAaz002());
/*  958 */             ic14.setAae002(syscal.getPyym());
/*  959 */             ic14.setAac001(aac001);
/*  960 */             ic14.setAaz159(aaz159);
/*  961 */             ic14.setAaz001(dto.getAaz001_1());
/*  962 */             ic14.setEae030(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/*  963 */             ic14.setEae031(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/*  964 */             ic14.setEic019(((BatchInsureAndTerminateDTO)list3.get(i)).getEic019());
/*  965 */             ic14.setEic020(((BatchInsureAndTerminateDTO)list3.get(i)).getEic022());
/*  966 */             ic14.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  967 */             ic14.setEab009(((BatchInsureAndTerminateDTO)list3.get(i)).getEab009());
/*  968 */             ic14.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*  969 */             ic14.setAae007(((BatchInsureAndTerminateDTO)list3.get(i)).getAae007());
/*  970 */             ic14.setAae005(((BatchInsureAndTerminateDTO)list3.get(i)).getAae005());
/*  971 */             ic14.setAic165(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getJfje().doubleValue()));
/*  972 */             ic14.setAac054(((BatchInsureAndTerminateDTO)list3.get(i)).getJfsj());
/*  973 */             ic14.setAic162(((BatchInsureAndTerminateDTO)list3.get(i)).getAic162());
/*  974 */             ic14.setEic009(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getFfje().doubleValue()));
/*  975 */             if (((BatchInsureAndTerminateDTO)list3.get(i)).getEac063() == null || ((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().equals("")) {
/*  976 */               ic14.setEac063(Double.valueOf(0.0D));
/*      */             } else {
/*  978 */               ic14.setEac063(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().doubleValue()));
/*      */             } 
/*  980 */             ic14.setAae008(((BatchInsureAndTerminateDTO)list3.get(i)).getAae008());
/*  981 */             ic14.setAae010(((BatchInsureAndTerminateDTO)list3.get(i)).getAae010());
/*  982 */             if (ic14.getAaz289().longValue() >= 1300L && ic14.getAaz289().longValue() <= 1399L) {
/*  983 */               sess.save(ic14);
/*      */             }
/*      */           } 
/*      */           
/*  987 */           insurance.Relation(relationdto, dto.getEac066());
/*  988 */           eventDto.setAaz309("AC30");
/*  989 */           Long aaz308_ac30 = null;
/*      */           try {
/*  991 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  992 */           } catch (Exception e) {
/*  993 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  995 */           Ac30 ac30 = new Ac30();
/*  996 */           ac30.setAaz308(aaz308_ac30);
/*  997 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  998 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  999 */           ac30.setAae160(dto.getAae160());
/* 1000 */           ac30.setAae036(HBUtil.getSysdate());
/* 1001 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1002 */           sess.save(ac30);
/* 1003 */           Ac31 ac31 = new Ac31();
/* 1004 */           ac31.setAae122("Eaa082");
/* 1005 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1006 */           ac31.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/* 1007 */           ac31.setAaz308(aaz308_ac30);
/* 1008 */           sess.save(ac31);
/* 1009 */           Ac31 ac31_1 = new Ac31();
/* 1010 */           ac31_1.setAae122("Eaa083");
/* 1011 */           ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1012 */           ac31_1.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/* 1013 */           ac31_1.setAaz308(aaz308_ac30);
/* 1014 */           sess.save(ac31_1);
/* 1015 */           Ac31 ac31_2 = new Ac31();
/* 1016 */           ac31_2.setAae122("EAC200");
/* 1017 */           ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1018 */           ac31_2.setAae124(dto.getEac200());
/* 1019 */           ac31_2.setAaz308(aaz308_ac30);
/* 1020 */           sess.save(ac31_2);
/* 1021 */           Ac31 ac31_3 = new Ac31();
/* 1022 */           ac31_3.setAae122("EAC147");
/* 1023 */           ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1024 */           ac31_3.setAae124(dto.getEac147());
/* 1025 */           ac31_3.setAaz308(aaz308_ac30);
/* 1026 */           sess.save(ac31_3);
/*      */         } 
/*      */         
/* 1029 */         YgDTO dto1 = new YgDTO();
/* 1030 */         dto1.setAaa121("A1901");
/* 1031 */         dto1.setAac001(aac001.toString());
/* 1032 */         dto1.setFunctionid("A1901");
/* 1033 */         dto1.setSyncStatus("I");
/* 1034 */         dto1.setSystemid("003");
/* 1035 */         dto1.setFromdata("0");
/* 1036 */         dto1.setEae024("0");
/* 1037 */         YgBS ygbs = new YgBS();
/* 1038 */         ygbs.shenbao(dto1);
/*      */ 
/*      */         
/* 1041 */         Thread.sleep(2000L);
/*      */ 
/*      */         
/* 1044 */         YgDTO dto2 = new YgDTO();
/* 1045 */         dto2.setAaa121("A1902");
/* 1046 */         dto2.setAac001(aac001.toString());
/* 1047 */         dto2.setFunctionid("A1902");
/* 1048 */         dto2.setSyncStatus("I");
/* 1049 */         dto2.setSystemid("003");
/* 1050 */         dto2.setFromdata("0");
/* 1051 */         dto2.setEae024("0");
/* 1052 */         YgBS ygbs2 = new YgBS();
/* 1053 */         ygbs2.shouli(dto2);
/*      */       } 
/*      */     } 
/* 1056 */     if (li_ac31.size() > 0) {
/* 1057 */       sess.createSQLQuery("alter sequence SQ_AAZ205 increment by " + li_ac31.size()).executeUpdate();
/* 1058 */       Long aaz205 = Long.valueOf(HBUtil.getSequence("SQ_AAZ205"));
/* 1059 */       sess.createSQLQuery("alter sequence SQ_AAZ205 increment by 1").executeUpdate();
/* 1060 */       for (int i = 0; i < li_ac31.size(); i++) {
/* 1061 */         ((Ac31)li_ac31.get(i)).setAaz205(Long.valueOf(aaz205.longValue() - i));
/* 1062 */         sess.save(li_ac31.get(i));
/*      */       } 
/*      */     } 
/* 1065 */     return null;
/*      */   }
/*      */   public List<Ac31> getPeopertyDTO1(Long aac001, PeopertyDTO dto, Long aaz308) throws AppException {
/* 1068 */     HBSession sess = HBUtil.getHBSession();
/* 1069 */     List<Ac31> li = new ArrayList<Ac31>();
/* 1070 */     Query query_ac01 = sess
/* 1071 */       .createQuery("from Ac01 a where a.aac001=:aac001");
/* 1072 */     query_ac01.setLong("aac001", aac001.longValue());
/* 1073 */     List<Ac01> ac01Lst = query_ac01.list();
/*      */     
/* 1075 */     Ac01 ac01 = new Ac01();
/* 1076 */     if (ac01Lst.size() > 0) {
/* 1077 */       CopyIgnoreProperty.copy(ac01, dto);
/*      */     } else {
/* 1079 */       throw new AppException("鍩烘湰淇℃伅鏈櫥璁?);
/*      */     } 
/* 1081 */     if (dto.getEac147() != null) {
/* 1082 */       Ac31 ac31 = new Ac31();
/* 1083 */       ac31.setAaz308(aaz308);
/* 1084 */       ac31.setAae122("EAC147");
/* 1085 */       ac31.setAae123("");
/* 1086 */       ac31.setAae124(dto.getEac147());
/* 1087 */       li.add(ac31);
/*      */     } 
/* 1089 */     if (dto.getAab301() != null) {
/* 1090 */       Ac31 ac31 = new Ac31();
/* 1091 */       ac31.setAaz308(aaz308);
/* 1092 */       ac31.setAae122("AAB301");
/* 1093 */       ac31.setAae123("");
/* 1094 */       ac31.setAae124(dto.getAab301());
/* 1095 */       li.add(ac31);
/*      */     } 
/* 1097 */     if (dto.getEab009() != null) {
/* 1098 */       Ac31 ac31 = new Ac31();
/* 1099 */       ac31.setAaz308(aaz308);
/* 1100 */       ac31.setAae122("EAB009");
/* 1101 */       ac31.setAae123("");
/* 1102 */       ac31.setAae124(dto.getEab009());
/* 1103 */       li.add(ac31);
/*      */     } 
/* 1105 */     if (dto.getEaa082() != null) {
/* 1106 */       Ac31 ac31 = new Ac31();
/* 1107 */       ac31.setAaz308(aaz308);
/* 1108 */       ac31.setAae122("EAA082");
/* 1109 */       ac31.setAae123("");
/* 1110 */       ac31.setAae124(dto.getEaa082());
/* 1111 */       li.add(ac31);
/*      */     } 
/* 1113 */     if (dto.getEaa083() != null) {
/* 1114 */       Ac31 ac31 = new Ac31();
/* 1115 */       ac31.setAaz308(aaz308);
/* 1116 */       ac31.setAae122("EAA083");
/* 1117 */       ac31.setAae123("");
/* 1118 */       ac31.setAae124(dto.getEaa083());
/* 1119 */       li.add(ac31);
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
/* 1134 */     return li;
/*      */   }
/*      */   
/*      */   public Long checkPersonInfo(String aae135, String aac003) throws AppException {
/* 1138 */     Query query = HBUtil.getHBSession().createQuery(
/* 1139 */         "from Ac01 a where a.aae135=:aae135 and a.aac003=:aac003");
/* 1140 */     query.setString("aae135", aae135);
/* 1141 */     query.setString("aac003", aac003);
/* 1142 */     List<Ac01> ac01Lst = query.list();
/* 1143 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 1144 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*      */     }
/* 1146 */     return Long.valueOf(0L);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\LandlessInsureEventBS2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
