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
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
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
/*      */ public class LandlessInsureEventBS
/*      */   extends BSSupport
/*      */ {
/*      */   public Object save(InsureTakeLandDTO dto) throws Exception {
/*   51 */     HBSession sess = HBUtil.getHBSession();
/*   52 */     SysCal syscal = new SysCal();
/*   53 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*   54 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*   55 */     eventDto.setAaz002(dto.getAaz002());
/*   56 */     List<AB02DTO> list1 = dto.getList1Data();
/*   57 */     List<BatchInsureAndTerminateDTO> list2 = dto.getList2Data();
/*   58 */     List<BatchInsureAndTerminateDTO> list3 = dto.getList3Data();
/*   59 */     List<Ac02DTO> ac02list = new ArrayList<Ac02DTO>();
/*   60 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*   61 */     InsuranceRelation insurance = new InsuranceRelation();
/*   62 */     if ((list2 == null || list2.isEmpty()) && (list3 == null || list3.isEmpty())) {
/*   63 */       for (int i = 0; i < list1.size(); i++) {
/*   64 */         Long aaz159; Double aic020 = Double.valueOf("0");
/*      */ 
/*      */         
/*   67 */         if (((AB02DTO)list1.get(i)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(i)).getAae180_upper().doubleValue() != 0.0D && (
/*   68 */           (AB02DTO)list1.get(i)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(i)).getAae180_upper().doubleValue()) {
/*   69 */           aic020 = ((AB02DTO)list1.get(i)).getAae180_lower();
/*      */         }
/*      */ 
/*      */         
/*   73 */         Ac02DTO ac02dto = new Ac02DTO();
/*   74 */         ac02dto.setAae140(((AB02DTO)list1.get(i)).getAae140());
/*   75 */         ac02dto.setAaa027(((AB02DTO)list1.get(i)).getAaa027());
/*   76 */         ac02dto.setAac001(dto.getAac001());
/*   77 */         ac02dto.setAic001(Long.valueOf(0L));
/*   78 */         ac02dto.setEac086(((AB02DTO)list1.get(i)).getEac086());
/*   79 */         ac02list.add(ac02dto);
/*   80 */         relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */         
/*   84 */         Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*   85 */         query.setLong("aac001", dto.getAac001().longValue());
/*   86 */         query.setString("aae140", ((AB02DTO)list1.get(i)).getAae140());
/*   87 */         List<Ac02> list_ac02 = query.list();
/*   88 */         if (list_ac02.size() > 0) {
/*   89 */           aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */         } else {
/*   91 */           eventDto.setAaz309("AC21");
/*   92 */           Long aaz308 = null;
/*      */           try {
/*   94 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*   95 */           } catch (Exception e) {
/*   96 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*   98 */           aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*   99 */           Ac21 ac21 = new Ac21();
/*  100 */           ac21.setAaz159(aaz159);
/*  101 */           ac21.setAaz308(aaz308);
/*  102 */           ac21.setAaa027(((AB02DTO)list1.get(i)).getAaa027());
/*  103 */           ac21.setAac001(dto.getAac001());
/*  104 */           ac21.setAae140(((AB02DTO)list1.get(i)).getAae140());
/*  105 */           ac21.setAac050(dto.getAac050());
/*  106 */           ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  107 */           ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  108 */           ac21.setAic001(Long.valueOf(0L));
/*  109 */           ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  110 */           ac21.setEac086(((AB02DTO)list1.get(i)).getEac086());
/*  111 */           ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  112 */           ac21.setAae036(HBUtil.getSysdate());
/*  113 */           ac21.setAae011(name);
/*  114 */           ac21.setEac070(dto.getEac070());
/*  115 */           if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  116 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */           }
/*  118 */           sess.save(ac21);
/*      */         } 
/*      */ 
/*      */         
/*  122 */         eventDto.setAaz309("AC22");
/*  123 */         Long aaz308_ac22 = null;
/*      */         try {
/*  125 */           aaz308_ac22 = 
/*  126 */             BusinessLogBS.initializeBusEvent(eventDto);
/*  127 */         } catch (Exception e) {
/*  128 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */         } 
/*  130 */         Ac22 ac22 = new Ac22();
/*  131 */         ac22.setAaz308(aaz308_ac22);
/*  132 */         ac22.setAaz159(aaz159);
/*  133 */         ac22.setAaa027(((AB02DTO)list1.get(i)).getAaa027());
/*  134 */         ac22.setAaz001(dto.getAaz001_1());
/*  135 */         ac22.setAac001(dto.getAac001());
/*  136 */         ac22.setAae140(((AB02DTO)list1.get(i)).getAae140());
/*  137 */         ac22.setEzd001(((AB02DTO)list1.get(i)).getEzd001());
/*  138 */         ac22.setEac066(dto.getEac066());
/*  139 */         ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  140 */         ac22.setAac050(dto.getAac050());
/*  141 */         ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(i)).getAaz289()));
/*  142 */         ac22.setAab033(((AB02DTO)list1.get(i)).getAab033());
/*  143 */         ac22.setAic020(aic020);
/*  144 */         ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  145 */         ac22.setAae036(HBUtil.getSysdate());
/*  146 */         ac22.setAae011(name);
/*  147 */         sess.save(ac22);
/*      */       } 
/*      */       
/*  150 */       insurance.Relation(relationdto, dto.getEac066());
/*  151 */       PeopertyDTO ssdto = new PeopertyDTO();
/*  152 */       ssdto.setAab301(dto.getAab301());
/*  153 */       ssdto.setEab009(dto.getEab009());
/*  154 */       ssdto.setEab030(dto.getEab030());
/*  155 */       ssdto.setAac012(dto.getAac012());
/*  156 */       ssdto.setEac200(dto.getEac200());
/*  157 */       ssdto.setEac147(dto.getEac147());
/*  158 */       ssdto.setEaa082(dto.getEaa082().toString());
/*  159 */       ssdto.setEaa083(dto.getEaa083().toString());
/*  160 */       eventDto.setAaz309("AC30");
/*  161 */       Long aaz308_ac30 = null;
/*      */       try {
/*  163 */         aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  164 */       } catch (Exception e) {
/*  165 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */       } 
/*  167 */       Long aaz308_final = aaz308_ac30;
/*  168 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  169 */       PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/*  170 */       List<Ac31> ac31Lst = null;
/*      */       try {
/*  172 */         ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/*  173 */             ssdto, Ac31.class, 
/*  174 */             (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       }
/*  192 */       catch (Exception e) {
/*  193 */         throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */       } 
/*  195 */       Ac30 ac30 = new Ac30();
/*  196 */       ac30.setAaz308(aaz308_ac30);
/*  197 */       ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/*  198 */       ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  199 */       ac30.setAae160(dto.getAae160());
/*  200 */       ac30.setAae036(HBUtil.getSysdate());
/*  201 */       ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  202 */       sess.save(ac30);
/*      */       
/*  204 */       for (int j = 0; j < ac31Lst.size(); j++) {
/*  205 */         Ac31 ac31 = ac31Lst.get(j);
/*  206 */         if (ac31.getAaz205() != null)
/*      */         {
/*      */           
/*  209 */           sess.save(ac31);
/*      */         }
/*      */       } 
/*  212 */       YgDTO dto1 = new YgDTO();
/*  213 */       dto1.setAaa121("A1901");
/*  214 */       dto1.setAac001(dto.getAac001().toString());
/*  215 */       dto1.setFunctionid("A1901");
/*  216 */       dto1.setSyncStatus("I");
/*  217 */       dto1.setSystemid("003");
/*  218 */       dto1.setFromdata("0");
/*  219 */       dto1.setEae024("0");
/*  220 */       YgBS ygbs = new YgBS();
/*  221 */       ygbs.shenbao(dto1);
/*      */ 
/*      */       
/*  224 */       Thread.sleep(2000L);
/*      */ 
/*      */       
/*  227 */       YgDTO dto2 = new YgDTO();
/*  228 */       dto2.setAaa121("A1902");
/*  229 */       dto2.setAac001(dto.getAac001().toString());
/*  230 */       dto2.setFunctionid("A1902");
/*  231 */       dto2.setSyncStatus("I");
/*  232 */       dto2.setSystemid("003");
/*  233 */       dto2.setFromdata("0");
/*  234 */       dto2.setEae024("0");
/*  235 */       YgBS ygbs2 = new YgBS();
/*  236 */       ygbs2.shouli(dto2);
/*  237 */     } else if (list2 != null && !list2.isEmpty() && (list3 == null || list3.isEmpty())) {
/*  238 */       IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  239 */       for (int i = 0; i < list2.size(); i++) {
/*  240 */         String aae135 = ((BatchInsureAndTerminateDTO)list2.get(i)).getAae135();
/*  241 */         String aac003 = ((BatchInsureAndTerminateDTO)list2.get(i)).getAac003();
/*  242 */         System.out.println(String.valueOf(aae135) + "--" + aac003);
/*  243 */         Long aac001 = checkPersonInfo(aae135, aac003);
/*  244 */         if (aac001 == null || aac001.toString().equals("") || aac001.longValue() == 0L) {
/*  245 */           eventDto.setAaz309("AC17");
/*  246 */           Long aaz308_ac17 = null;
/*      */           try {
/*  248 */             aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  249 */           } catch (Exception e) {
/*  250 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  252 */           Ac17 ac17 = new Ac17();
/*  253 */           ac17.setAac003(aac003);
/*  254 */           ac17.setAae135(aae135);
/*  255 */           aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  256 */           ((BatchInsureAndTerminateDTO)list2.get(i)).setAac001(aac001);
/*  257 */           ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  258 */           ac17.setAaa084("1");
/*  259 */           ac17.setAac001(aac001);
/*  260 */           ac17.setAaz308(aaz308_ac17);
/*  261 */           ac17.setAac007(Long.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa082() + "01"));
/*      */           
/*  263 */           ac17.setAaa029("1");
/*  264 */           ac17.setAab301(((BatchInsureAndTerminateDTO)list2.get(i)).getAab301());
/*  265 */           ac17.setEab009(((BatchInsureAndTerminateDTO)list2.get(i)).getEab009());
/*  266 */           ac17.setEab030(((BatchInsureAndTerminateDTO)list2.get(i)).getEab030());
/*  267 */           if (((BatchInsureAndTerminateDTO)list2.get(i)).getAac009() == null || ((BatchInsureAndTerminateDTO)list2.get(i)).getAac009().equals("")) {
/*  268 */             ac17.setAac009("11");
/*      */           } else {
/*  270 */             ac17.setAac009(((BatchInsureAndTerminateDTO)list2.get(i)).getAac009());
/*      */           } 
/*  272 */           if (((BatchInsureAndTerminateDTO)list2.get(i)).getEac101() != null && !((BatchInsureAndTerminateDTO)list2.get(i)).getEac101().equals("")) {
/*  273 */             ac17.setEac101(((BatchInsureAndTerminateDTO)list2.get(i)).getEac101());
/*      */           }
/*  275 */           if (((BatchInsureAndTerminateDTO)list2.get(i)).getAae006() != null && !((BatchInsureAndTerminateDTO)list2.get(i)).getAae006().equals("")) {
/*  276 */             ac17.setAae006(((BatchInsureAndTerminateDTO)list2.get(i)).getAae006());
/*      */           }
/*  278 */           ac17.setAac005("01");
/*  279 */           ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((BatchInsureAndTerminateDTO)list2.get(i)).getAae135())));
/*  280 */           String time = idCardManageBS.getBirthdayFromIdCard(((BatchInsureAndTerminateDTO)list2.get(i)).getAae135());
/*  281 */           String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  282 */           ac17.setAac006(Long.valueOf(time2));
/*  283 */           ac17.setAac012(dto.getAac012());
/*  284 */           ac17.setAae147("1");
/*  285 */           ac17.setAac028("1");
/*  286 */           sess.save(ac17);
/*      */           
/*  288 */           for (int j = 0; j < list1.size(); j++) {
/*  289 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  290 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  291 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  292 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  296 */             Ac02DTO ac02dto = new Ac02DTO();
/*  297 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  298 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  299 */             ac02dto.setAac001(aac001);
/*  300 */             ac02dto.setAic001(Long.valueOf(0L));
/*  301 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  302 */             ac02list.add(ac02dto);
/*  303 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  309 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  310 */             query.setLong("aac001", ((BatchInsureAndTerminateDTO)list2.get(i)).getAac001().longValue());
/*  311 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  312 */             List<Ac02> list_ac02 = query.list();
/*  313 */             if (list_ac02.size() > 0) {
/*  314 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  316 */               eventDto.setAaz309("AC21");
/*  317 */               Long aaz308 = null;
/*      */               try {
/*  319 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  320 */               } catch (Exception e) {
/*  321 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  323 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  324 */               Ac21 ac21 = new Ac21();
/*  325 */               ac21.setAaz159(aaz159);
/*  326 */               ac21.setAaz308(aaz308);
/*  327 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  328 */               ac21.setAac001(aac001);
/*  329 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  330 */               ac21.setAac050(dto.getAac050());
/*  331 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  332 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  333 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  334 */               ac21.setAic001(Long.valueOf(0L));
/*  335 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  336 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  337 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  338 */               ac21.setAae036(HBUtil.getSysdate());
/*  339 */               ac21.setAae011(name);
/*  340 */               ac21.setEac070(dto.getEac070());
/*  341 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  342 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  344 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  349 */             eventDto.setAaz309("AC22");
/*  350 */             Long aaz308_ac22 = null;
/*      */             try {
/*  352 */               aaz308_ac22 = 
/*  353 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  354 */             } catch (Exception e) {
/*  355 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  357 */             Ac22 ac22 = new Ac22();
/*  358 */             ac22.setAaz308(aaz308_ac22);
/*  359 */             ac22.setAaz159(aaz159);
/*  360 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  361 */             ac22.setAaz001(dto.getAaz001_1());
/*  362 */             ac22.setAac001(aac001);
/*  363 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  364 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  365 */             ac22.setEac066(dto.getEac066());
/*  366 */             ac22.setAac050(dto.getAac050());
/*  367 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  368 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  369 */             ac22.setAic020(aic020);
/*  370 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  371 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  372 */             ac22.setAae036(HBUtil.getSysdate());
/*  373 */             ac22.setAae011(name);
/*  374 */             sess.save(ac22);
/*      */           } 
/*  376 */           insurance.Relation(relationdto, dto.getEac066());
/*  377 */           eventDto.setAaz309("AC30");
/*  378 */           Long aaz308_ac30 = null;
/*      */           try {
/*  380 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  381 */           } catch (Exception e) {
/*  382 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  384 */           Ac30 ac30 = new Ac30();
/*  385 */           ac30.setAaz308(aaz308_ac30);
/*  386 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  387 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  388 */           ac30.setAae160(dto.getAae160());
/*  389 */           ac30.setAae036(HBUtil.getSysdate());
/*  390 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  391 */           sess.save(ac30);
/*  392 */           Ac31 ac31 = new Ac31();
/*  393 */           ac31.setAae122("Eaa082");
/*  394 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  395 */           ac31.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa082()));
/*  396 */           ac31.setAaz308(aaz308_ac30);
/*  397 */           sess.save(ac31);
/*  398 */           Ac31 ac31_1 = new Ac31();
/*  399 */           ac31_1.setAae122("Eaa083");
/*  400 */           ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  401 */           ac31_1.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa083()));
/*  402 */           ac31_1.setAaz308(aaz308_ac30);
/*  403 */           sess.save(ac31_1);
/*  404 */           Ac31 ac31_2 = new Ac31();
/*  405 */           ac31_2.setAae122("EAC200");
/*  406 */           ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  407 */           ac31_2.setAae124(dto.getEac200());
/*  408 */           ac31_2.setAaz308(aaz308_ac30);
/*  409 */           sess.save(ac31_2);
/*  410 */           Ac31 ac31_3 = new Ac31();
/*  411 */           ac31_3.setAae122("EAC147");
/*  412 */           ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  413 */           ac31_3.setAae124(dto.getEac147());
/*  414 */           ac31_3.setAaz308(aaz308_ac30);
/*  415 */           sess.save(ac31_3);
/*      */         } else {
/*  417 */           PeopertyDTO ssdto = new PeopertyDTO();
/*  418 */           for (int j = 0; j < list1.size(); j++) {
/*  419 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  420 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  421 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  422 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  426 */             Ac02DTO ac02dto = new Ac02DTO();
/*  427 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  428 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  429 */             ac02dto.setAac001(aac001);
/*  430 */             ac02dto.setAic001(Long.valueOf(0L));
/*  431 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  432 */             ac02list.add(ac02dto);
/*  433 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  438 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  439 */             query.setLong("aac001", aac001.longValue());
/*      */             
/*  441 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  442 */             List<Ac02> list_ac02 = query.list();
/*  443 */             if (list_ac02.size() > 0) {
/*  444 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  446 */               eventDto.setAaz309("AC21");
/*  447 */               Long aaz308 = null;
/*      */               try {
/*  449 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  450 */               } catch (Exception e) {
/*  451 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  453 */               Ac21 ac21 = new Ac21();
/*  454 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  455 */               ac21.setAaz159(aaz159);
/*  456 */               ac21.setAaz308(aaz308);
/*  457 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  458 */               ac21.setAac001(aac001);
/*  459 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  460 */               ac21.setAac050(dto.getAac050());
/*  461 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  462 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  463 */               ac21.setAic001(Long.valueOf(0L));
/*  464 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  465 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  466 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  467 */               ac21.setAae036(HBUtil.getSysdate());
/*  468 */               ac21.setAae011(name);
/*  469 */               ac21.setEac070(dto.getEac070());
/*  470 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  471 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  473 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  478 */             eventDto.setAaz309("AC22");
/*  479 */             Long aaz308_ac22 = null;
/*      */             try {
/*  481 */               aaz308_ac22 = 
/*  482 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  483 */             } catch (Exception e) {
/*  484 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  486 */             Ac22 ac22 = new Ac22();
/*  487 */             ac22.setAaz308(aaz308_ac22);
/*  488 */             ac22.setAaz159(aaz159);
/*  489 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  490 */             ac22.setAaz001(dto.getAaz001_1());
/*  491 */             ac22.setAac001(aac001);
/*  492 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  493 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  494 */             ac22.setEac066(dto.getEac066());
/*  495 */             ac22.setAac050(dto.getAac050());
/*  496 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  497 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  498 */             ac22.setAic020(aic020);
/*  499 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  500 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  501 */             ac22.setAae036(HBUtil.getSysdate());
/*  502 */             ac22.setAae011(name);
/*  503 */             sess.save(ac22);
/*      */             
/*  505 */             ssdto.setAab301(((BatchInsureAndTerminateDTO)list2.get(i)).getAab301());
/*  506 */             ssdto.setEab009(((BatchInsureAndTerminateDTO)list2.get(i)).getEab009());
/*  507 */             ssdto.setEab030(((BatchInsureAndTerminateDTO)list2.get(i)).getEab030());
/*  508 */             ssdto.setEac101(((BatchInsureAndTerminateDTO)list2.get(i)).getEac101());
/*  509 */             ssdto.setEaa082(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa082()));
/*  510 */             ssdto.setEaa083(String.valueOf(((BatchInsureAndTerminateDTO)list2.get(i)).getEaa083()));
/*      */           } 
/*  512 */           insurance.Relation(relationdto, dto.getEac066());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  554 */           ssdto.setAac012(dto.getAac012());
/*  555 */           ssdto.setEac200(dto.getEac200());
/*  556 */           ssdto.setEac147(dto.getEac147());
/*      */           
/*  558 */           eventDto.setAaz309("AC30");
/*  559 */           Long aaz308_ac30 = null;
/*      */           try {
/*  561 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  562 */           } catch (Exception e) {
/*  563 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  565 */           Long aaz308_final = aaz308_ac30;
/*  566 */           ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  567 */           PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(aac001.longValue()));
/*  568 */           List<Ac31> ac31Lst = null;
/*      */           try {
/*  570 */             ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/*  571 */                 ssdto, Ac31.class, 
/*  572 */                 (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           }
/*  590 */           catch (Exception e) {
/*  591 */             throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */           } 
/*  593 */           Ac30 ac30 = new Ac30();
/*  594 */           ac30.setAaz308(aaz308_ac30);
/*  595 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  596 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  597 */           ac30.setAae160(dto.getAae160());
/*  598 */           ac30.setAae036(HBUtil.getSysdate());
/*  599 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  600 */           sess.save(ac30);
/*      */           
/*  602 */           for (int k = 0; k < ac31Lst.size(); k++) {
/*  603 */             Ac31 ac31 = ac31Lst.get(k);
/*  604 */             if (ac31.getAaz205() != null)
/*      */             {
/*      */               
/*  607 */               sess.save(ac31);
/*      */             }
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  618 */         YgDTO dto1 = new YgDTO();
/*  619 */         dto1.setAaa121("A1901");
/*  620 */         dto1.setAac001(aac001.toString());
/*  621 */         dto1.setFunctionid("A1901");
/*  622 */         dto1.setSyncStatus("I");
/*  623 */         dto1.setSystemid("003");
/*  624 */         dto1.setFromdata("0");
/*  625 */         dto1.setEae024("0");
/*  626 */         YgBS ygbs = new YgBS();
/*  627 */         ygbs.shenbao(dto1);
/*      */ 
/*      */         
/*  630 */         Thread.sleep(2000L);
/*      */ 
/*      */         
/*  633 */         YgDTO dto2 = new YgDTO();
/*  634 */         dto2.setAaa121("A1902");
/*  635 */         dto2.setAac001(aac001.toString());
/*  636 */         dto2.setFunctionid("A1902");
/*  637 */         dto2.setSyncStatus("I");
/*  638 */         dto2.setSystemid("003");
/*  639 */         dto2.setFromdata("0");
/*  640 */         dto2.setEae024("0");
/*  641 */         YgBS ygbs2 = new YgBS();
/*  642 */         ygbs2.shouli(dto2);
/*      */       }
/*      */     
/*  645 */     } else if (list3 != null && !list3.isEmpty() && (list2 == null || list2.isEmpty())) {
/*  646 */       IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  647 */       for (int i = 0; i < list3.size(); i++) {
/*  648 */         String aae135 = ((BatchInsureAndTerminateDTO)list3.get(i)).getAae135();
/*  649 */         String aac003 = ((BatchInsureAndTerminateDTO)list3.get(i)).getAac003();
/*  650 */         Long aac001 = checkPersonInfo(aae135, aac003);
/*  651 */         if (aac001 == null || aac001.toString().equals("") || aac001.longValue() == 0L) {
/*  652 */           eventDto.setAaz309("AC17");
/*  653 */           Long aaz308_ac17 = null;
/*      */           try {
/*  655 */             aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  656 */           } catch (Exception e) {
/*  657 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  659 */           Ac17 ac17 = new Ac17();
/*  660 */           ac17.setAac003(aac003);
/*  661 */           ac17.setAae135(aae135);
/*  662 */           aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  663 */           ((BatchInsureAndTerminateDTO)list3.get(i)).setAac001(aac001);
/*  664 */           ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  665 */           ac17.setAaa084("1");
/*  666 */           ac17.setAac001(aac001);
/*  667 */           ac17.setAaz308(aaz308_ac17);
/*  668 */           ac17.setAac007(Long.valueOf(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()) + "01"));
/*  669 */           System.out.println(Long.valueOf(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()) + "01"));
/*  670 */           ac17.setAaa029("1");
/*  671 */           ac17.setAab301(((BatchInsureAndTerminateDTO)list3.get(i)).getAab301());
/*  672 */           ac17.setEab009(((BatchInsureAndTerminateDTO)list3.get(i)).getEab009());
/*  673 */           ac17.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*  674 */           if (((BatchInsureAndTerminateDTO)list3.get(i)).getAac009() == null || ((BatchInsureAndTerminateDTO)list3.get(i)).getAac009().equals("")) {
/*  675 */             ac17.setAac009("11");
/*      */           } else {
/*  677 */             ac17.setAac009(((BatchInsureAndTerminateDTO)list3.get(i)).getAac009());
/*      */           } 
/*  679 */           if (((BatchInsureAndTerminateDTO)list3.get(i)).getEac101() != null && !((BatchInsureAndTerminateDTO)list3.get(i)).getEac101().equals("")) {
/*  680 */             ac17.setEac101(((BatchInsureAndTerminateDTO)list3.get(i)).getEac101());
/*      */           }
/*  682 */           if (((BatchInsureAndTerminateDTO)list3.get(i)).getAae006() != null && !((BatchInsureAndTerminateDTO)list3.get(i)).getAae006().equals("")) {
/*  683 */             ac17.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*      */           }
/*  685 */           ac17.setAac005("01");
/*  686 */           ac17.setAac004(((BatchInsureAndTerminateDTO)list3.get(i)).getAac004());
/*  687 */           String time = idCardManageBS.getBirthdayFromIdCard(((BatchInsureAndTerminateDTO)list3.get(i)).getAae135());
/*  688 */           String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  689 */           ac17.setAac006(Long.valueOf(time2));
/*  690 */           ac17.setAac012(dto.getAac012());
/*  691 */           ac17.setAae147("1");
/*  692 */           ac17.setAac028("1");
/*  693 */           sess.save(ac17);
/*      */           
/*  695 */           for (int j = 0; j < list1.size(); j++) {
/*  696 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  697 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  698 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  699 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  703 */             Ac02DTO ac02dto = new Ac02DTO();
/*  704 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  705 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  706 */             ac02dto.setAac001(aac001);
/*  707 */             ac02dto.setAic001(Long.valueOf(0L));
/*  708 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  709 */             ac02list.add(ac02dto);
/*  710 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  715 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  716 */             query.setLong("aac001", ((BatchInsureAndTerminateDTO)list3.get(i)).getAac001().longValue());
/*  717 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  718 */             List<Ac02> list_ac02 = query.list();
/*  719 */             if (list_ac02.size() > 0) {
/*  720 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  722 */               eventDto.setAaz309("AC21");
/*  723 */               Long aaz308 = null;
/*      */               try {
/*  725 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  726 */               } catch (Exception e) {
/*  727 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  729 */               Ac21 ac21 = new Ac21();
/*  730 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  731 */               ac21.setAaz159(aaz159);
/*  732 */               ac21.setAaz308(aaz308);
/*  733 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  734 */               ac21.setAac001(aac001);
/*  735 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  736 */               ac21.setAac050(dto.getAac050());
/*  737 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  738 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  739 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  740 */               ac21.setAic001(Long.valueOf(0L));
/*  741 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  742 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  743 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  744 */               ac21.setAae036(HBUtil.getSysdate());
/*  745 */               ac21.setAae011(name);
/*  746 */               ac21.setEac070(dto.getEac070());
/*  747 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  748 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  750 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  755 */             eventDto.setAaz309("AC22");
/*  756 */             Long aaz308_ac22 = null;
/*      */             try {
/*  758 */               aaz308_ac22 = 
/*  759 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  760 */             } catch (Exception e) {
/*  761 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  763 */             Ac22 ac22 = new Ac22();
/*  764 */             ac22.setAaz308(aaz308_ac22);
/*  765 */             ac22.setAaz159(aaz159);
/*  766 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  767 */             ac22.setAaz001(dto.getAaz001_1());
/*  768 */             ac22.setAac001(aac001);
/*  769 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  770 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  771 */             ac22.setEac066(dto.getEac066());
/*  772 */             ac22.setAac050(dto.getAac050());
/*  773 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  774 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  775 */             ac22.setAic020(aic020);
/*  776 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  777 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  778 */             ac22.setAae036(HBUtil.getSysdate());
/*  779 */             ac22.setAae011(name);
/*  780 */             sess.save(ac22);
/*      */ 
/*      */             
/*  783 */             eventDto.setAaz309("IC14");
/*  784 */             Long aaz308_Ic14 = null;
/*      */             try {
/*  786 */               aaz308_Ic14 = 
/*  787 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  788 */             } catch (Exception e) {
/*  789 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  791 */             Ic14 ic14 = new Ic14();
/*  792 */             ic14.setAaz308(aaz308_Ic14);
/*  793 */             ic14.setAaz002(dto.getAaz002());
/*  794 */             ic14.setAae002(syscal.getPyym());
/*  795 */             ic14.setAac001(aac001);
/*  796 */             ic14.setAaz159(aaz159);
/*  797 */             ic14.setAaz001(dto.getAaz001_1());
/*  798 */             ic14.setEae030(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/*  799 */             ic14.setEae031(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/*  800 */             ic14.setEic019(((BatchInsureAndTerminateDTO)list3.get(i)).getEic019());
/*  801 */             ic14.setEic020(((BatchInsureAndTerminateDTO)list3.get(i)).getEic022());
/*  802 */             ic14.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  803 */             ic14.setEab009(((BatchInsureAndTerminateDTO)list3.get(i)).getEab009());
/*  804 */             ic14.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*  805 */             ic14.setAae007(((BatchInsureAndTerminateDTO)list3.get(i)).getAae007());
/*  806 */             ic14.setAae005(((BatchInsureAndTerminateDTO)list3.get(i)).getAae005());
/*  807 */             ic14.setAic165(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getJfje().doubleValue()));
/*  808 */             ic14.setAac054(((BatchInsureAndTerminateDTO)list3.get(i)).getJfsj());
/*  809 */             ic14.setAic162(((BatchInsureAndTerminateDTO)list3.get(i)).getAic162());
/*  810 */             ic14.setEic009(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getFfje().doubleValue()));
/*  811 */             if (((BatchInsureAndTerminateDTO)list3.get(i)).getEac063() == null || ((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().equals("")) {
/*  812 */               ic14.setEac063(Double.valueOf(0.0D));
/*      */             } else {
/*  814 */               ic14.setEac063(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().doubleValue()));
/*      */             } 
/*  816 */             ic14.setAae008(((BatchInsureAndTerminateDTO)list3.get(i)).getAae008());
/*  817 */             ic14.setAae010(((BatchInsureAndTerminateDTO)list3.get(i)).getAae010());
/*  818 */             if (ic14.getAaz289().longValue() >= 1300L && ic14.getAaz289().longValue() <= 1399L) {
/*  819 */               sess.save(ic14);
/*      */             }
/*      */           } 
/*  822 */           insurance.Relation(relationdto, dto.getEac066());
/*  823 */           eventDto.setAaz309("AC30");
/*  824 */           Long aaz308_ac30 = null;
/*      */           try {
/*  826 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  827 */           } catch (Exception e) {
/*  828 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  830 */           Ac30 ac30 = new Ac30();
/*  831 */           ac30.setAaz308(aaz308_ac30);
/*  832 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  833 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  834 */           ac30.setAae160(dto.getAae160());
/*  835 */           ac30.setAae036(HBUtil.getSysdate());
/*  836 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  837 */           sess.save(ac30);
/*  838 */           Ac31 ac31 = new Ac31();
/*  839 */           ac31.setAae122("Eaa082");
/*  840 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  841 */           ac31.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/*  842 */           ac31.setAaz308(aaz308_ac30);
/*  843 */           sess.save(ac31);
/*  844 */           Ac31 ac31_1 = new Ac31();
/*  845 */           ac31_1.setAae122("Eaa083");
/*  846 */           ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  847 */           ac31_1.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/*  848 */           ac31_1.setAaz308(aaz308_ac30);
/*  849 */           sess.save(ac31_1);
/*  850 */           Ac31 ac31_2 = new Ac31();
/*  851 */           ac31_2.setAae122("EAC200");
/*  852 */           ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  853 */           ac31_2.setAae124(dto.getEac200());
/*  854 */           ac31_2.setAaz308(aaz308_ac30);
/*  855 */           sess.save(ac31_2);
/*  856 */           Ac31 ac31_3 = new Ac31();
/*  857 */           ac31_3.setAae122("EAC147");
/*  858 */           ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  859 */           ac31_3.setAae124(dto.getEac147());
/*  860 */           ac31_3.setAaz308(aaz308_ac30);
/*  861 */           sess.save(ac31_3);
/*      */         } else {
/*  863 */           for (int j = 0; j < list1.size(); j++) {
/*  864 */             Long aaz159; Double aic020 = Double.valueOf("0");
/*  865 */             if (((AB02DTO)list1.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue() != 0.0D && (
/*  866 */               (AB02DTO)list1.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)list1.get(j)).getAae180_upper().doubleValue()) {
/*  867 */               aic020 = ((AB02DTO)list1.get(j)).getAae180_lower();
/*      */             }
/*      */ 
/*      */             
/*  871 */             Ac02DTO ac02dto = new Ac02DTO();
/*  872 */             ac02dto.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  873 */             ac02dto.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  874 */             ac02dto.setAac001(aac001);
/*  875 */             ac02dto.setAic001(Long.valueOf(0L));
/*  876 */             ac02dto.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  877 */             ac02list.add(ac02dto);
/*  878 */             relationdto.setAc02(ac02list);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  885 */             Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  886 */             query.setLong("aac001", aac001.longValue());
/*  887 */             query.setString("aae140", ((AB02DTO)list1.get(j)).getAae140());
/*  888 */             List<Ac02> list_ac02 = query.list();
/*  889 */             if (list_ac02.size() > 0) {
/*  890 */               aaz159 = ((Ac02)list_ac02.get(0)).getAaz159();
/*      */             } else {
/*  892 */               eventDto.setAaz309("AC21");
/*  893 */               Long aaz308 = null;
/*      */               try {
/*  895 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  896 */               } catch (Exception e) {
/*  897 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  899 */               aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  900 */               Ac21 ac21 = new Ac21();
/*  901 */               ac21.setAaz159(aaz159);
/*  902 */               ac21.setAaz308(aaz308);
/*  903 */               ac21.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  904 */               ac21.setAac001(aac001);
/*  905 */               ac21.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  906 */               ac21.setAac050(dto.getAac050());
/*  907 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  908 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  909 */               ac21.setAic001(Long.valueOf(0L));
/*  910 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  911 */               ac21.setEac086(((AB02DTO)list1.get(j)).getEac086());
/*  912 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  913 */               ac21.setAae036(HBUtil.getSysdate());
/*  914 */               ac21.setAae011(name);
/*  915 */               ac21.setEac070(dto.getEac070());
/*  916 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  917 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  919 */               sess.save(ac21);
/*      */             } 
/*      */ 
/*      */ 
/*      */             
/*  924 */             eventDto.setAaz309("AC22");
/*  925 */             Long aaz308_ac22 = null;
/*      */             try {
/*  927 */               aaz308_ac22 = 
/*  928 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  929 */             } catch (Exception e) {
/*  930 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  932 */             Ac22 ac22 = new Ac22();
/*  933 */             ac22.setAaz308(aaz308_ac22);
/*  934 */             ac22.setAaz159(aaz159);
/*  935 */             ac22.setAaa027(((AB02DTO)list1.get(j)).getAaa027());
/*  936 */             ac22.setAaz001(dto.getAaz001_1());
/*  937 */             ac22.setAac001(aac001);
/*  938 */             ac22.setAae140(((AB02DTO)list1.get(j)).getAae140());
/*  939 */             ac22.setEzd001(((AB02DTO)list1.get(j)).getEzd001());
/*  940 */             ac22.setEac066(dto.getEac066());
/*  941 */             ac22.setAac050(dto.getAac050());
/*  942 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  943 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  944 */             ac22.setAic020(aic020);
/*  945 */             ac22.setAab033(((AB02DTO)list1.get(j)).getAab033());
/*  946 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  947 */             ac22.setAae036(HBUtil.getSysdate());
/*  948 */             ac22.setAae011(name);
/*  949 */             sess.save(ac22);
/*      */ 
/*      */             
/*  952 */             eventDto.setAaz309("IC14");
/*  953 */             Long aaz308_Ic14 = null;
/*      */             try {
/*  955 */               aaz308_Ic14 = 
/*  956 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  957 */             } catch (Exception e) {
/*  958 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  960 */             Ic14 ic14 = new Ic14();
/*  961 */             ic14.setAaz308(aaz308_Ic14);
/*  962 */             ic14.setAaz002(dto.getAaz002());
/*  963 */             ic14.setAae002(syscal.getPyym());
/*  964 */             ic14.setAac001(aac001);
/*  965 */             ic14.setAaz159(aaz159);
/*  966 */             ic14.setAaz001(dto.getAaz001_1());
/*  967 */             ic14.setEae030(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/*  968 */             ic14.setEae031(Long.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/*  969 */             ic14.setEic019(((BatchInsureAndTerminateDTO)list3.get(i)).getEic019());
/*  970 */             ic14.setEic020(((BatchInsureAndTerminateDTO)list3.get(i)).getEic022());
/*  971 */             ic14.setAaz289(Long.valueOf(((AB02DTO)list1.get(j)).getAaz289()));
/*  972 */             ic14.setEab009(((BatchInsureAndTerminateDTO)list3.get(i)).getEab009());
/*  973 */             ic14.setAae006(((BatchInsureAndTerminateDTO)list3.get(i)).getAae006());
/*  974 */             ic14.setAae007(((BatchInsureAndTerminateDTO)list3.get(i)).getAae007());
/*  975 */             ic14.setAae005(((BatchInsureAndTerminateDTO)list3.get(i)).getAae005());
/*  976 */             ic14.setAic165(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getJfje().doubleValue()));
/*  977 */             ic14.setAac054(((BatchInsureAndTerminateDTO)list3.get(i)).getJfsj());
/*  978 */             ic14.setAic162(((BatchInsureAndTerminateDTO)list3.get(i)).getAic162());
/*  979 */             ic14.setEic009(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getFfje().doubleValue()));
/*  980 */             if (((BatchInsureAndTerminateDTO)list3.get(i)).getEac063() == null || ((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().equals("")) {
/*  981 */               ic14.setEac063(Double.valueOf(0.0D));
/*      */             } else {
/*  983 */               ic14.setEac063(Double.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getEac063().doubleValue()));
/*      */             } 
/*  985 */             ic14.setAae008(((BatchInsureAndTerminateDTO)list3.get(i)).getAae008());
/*  986 */             ic14.setAae010(((BatchInsureAndTerminateDTO)list3.get(i)).getAae010());
/*  987 */             if (ic14.getAaz289().longValue() >= 1300L && ic14.getAaz289().longValue() <= 1399L) {
/*  988 */               sess.save(ic14);
/*      */             }
/*      */           } 
/*      */           
/*  992 */           insurance.Relation(relationdto, dto.getEac066());
/*  993 */           eventDto.setAaz309("AC30");
/*  994 */           Long aaz308_ac30 = null;
/*      */           try {
/*  996 */             aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  997 */           } catch (Exception e) {
/*  998 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/* 1000 */           Ac30 ac30 = new Ac30();
/* 1001 */           ac30.setAaz308(aaz308_ac30);
/* 1002 */           ac30.setAac001(Long.valueOf(aac001.longValue()));
/* 1003 */           ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 1004 */           ac30.setAae160(dto.getAae160());
/* 1005 */           ac30.setAae036(HBUtil.getSysdate());
/* 1006 */           ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1007 */           sess.save(ac30);
/* 1008 */           Ac31 ac31 = new Ac31();
/* 1009 */           ac31.setAae122("Eaa082");
/* 1010 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1011 */           ac31.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae030()));
/* 1012 */           ac31.setAaz308(aaz308_ac30);
/* 1013 */           sess.save(ac31);
/* 1014 */           Ac31 ac31_1 = new Ac31();
/* 1015 */           ac31_1.setAae122("Eaa083");
/* 1016 */           ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1017 */           ac31_1.setAae124(String.valueOf(((BatchInsureAndTerminateDTO)list3.get(i)).getAae031()));
/* 1018 */           ac31_1.setAaz308(aaz308_ac30);
/* 1019 */           sess.save(ac31_1);
/* 1020 */           Ac31 ac31_2 = new Ac31();
/* 1021 */           ac31_2.setAae122("EAC200");
/* 1022 */           ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1023 */           ac31_2.setAae124(dto.getEac200());
/* 1024 */           ac31_2.setAaz308(aaz308_ac30);
/* 1025 */           sess.save(ac31_2);
/* 1026 */           Ac31 ac31_3 = new Ac31();
/* 1027 */           ac31_3.setAae122("EAC147");
/* 1028 */           ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1029 */           ac31_3.setAae124(dto.getEac147());
/* 1030 */           ac31_3.setAaz308(aaz308_ac30);
/* 1031 */           sess.save(ac31_3);
/*      */         } 
/*      */         
/* 1034 */         YgDTO dto1 = new YgDTO();
/* 1035 */         dto1.setAaa121("A1901");
/* 1036 */         dto1.setAac001(aac001.toString());
/* 1037 */         dto1.setFunctionid("A1901");
/* 1038 */         dto1.setSyncStatus("I");
/* 1039 */         dto1.setSystemid("003");
/* 1040 */         dto1.setFromdata("0");
/* 1041 */         dto1.setEae024("0");
/* 1042 */         YgBS ygbs = new YgBS();
/* 1043 */         ygbs.shenbao(dto1);
/*      */ 
/*      */         
/* 1046 */         Thread.sleep(2000L);
/*      */ 
/*      */         
/* 1049 */         YgDTO dto2 = new YgDTO();
/* 1050 */         dto2.setAaa121("A1902");
/* 1051 */         dto2.setAac001(aac001.toString());
/* 1052 */         dto2.setFunctionid("A1902");
/* 1053 */         dto2.setSyncStatus("I");
/* 1054 */         dto2.setSystemid("003");
/* 1055 */         dto2.setFromdata("0");
/* 1056 */         dto2.setEae024("0");
/* 1057 */         YgBS ygbs2 = new YgBS();
/* 1058 */         ygbs2.shouli(dto2);
/*      */       } 
/*      */     } 
/* 1061 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Long checkPersonInfo(String aae135, String aac003) throws AppException {
/* 1066 */     Query query = HBUtil.getHBSession().createQuery(
/* 1067 */         "from Ac01 a where a.aae135=:aae135 and a.aac003=:aac003");
/* 1068 */     query.setString("aae135", aae135);
/* 1069 */     query.setString("aac003", aac003);
/* 1070 */     List<Ac01> ac01Lst = query.list();
/* 1071 */     if (ac01Lst != null && !ac01Lst.isEmpty()) {
/* 1072 */       return ((Ac01)ac01Lst.get(0)).getAac001();
/*      */     }
/* 1074 */     return Long.valueOf(0L);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\LandlessInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
