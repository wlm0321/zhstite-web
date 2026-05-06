/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CheckInsureBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.TakeLandDTO;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class InsureTakeLandEventBS
/*      */   extends BSSupport
/*      */ {
/*      */   public Object save(TakeLandDTO dto) throws AppException {
/*   44 */     HBSession sess = HBUtil.getHBSession();
/*   45 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*   46 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*   47 */     eventDto.setAaz002(dto.getAaz002());
/*   48 */     List<AC01DTO> ac01List = dto.getAc01List();
/*   49 */     List<AB02DTO> ab02List = dto.getAb02List();
/*   50 */     List<AB02DTO> list3Lst = dto.getList3List();
/*   51 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*   52 */     List<Ac20DTO> list1 = new ArrayList<Ac20DTO>();
/*   53 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*   54 */     InsuranceRelation insurance = new InsuranceRelation();
/*   55 */     if (dto.getAaa121().equals("A20067")) {
/*   56 */       if (ac01List == null || ac01List.isEmpty()) {
/*   57 */         for (int i = 0; i < ab02List.size(); i++) {
/*   58 */           Double aic020 = Double.valueOf("0");
/*   59 */           if (((AB02DTO)ab02List.get(i)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)ab02List.get(i)).getAae180_upper().doubleValue() != 0.0D) {
/*   60 */             if (((AB02DTO)ab02List.get(i)).getAae180_lower().doubleValue() == ((AB02DTO)ab02List.get(i)).getAae180_upper().doubleValue()) {
/*   61 */               aic020 = ((AB02DTO)ab02List.get(i)).getAae180_lower();
/*      */             }
/*   63 */             else if (((AB02DTO)ab02List.get(i)).getAae180_lower().doubleValue() > Double.valueOf(dto.getAic020_zj()).doubleValue()) {
/*   64 */               aic020 = ((AB02DTO)ab02List.get(i)).getAae180_lower();
/*   65 */             } else if (Double.valueOf(dto.getAic020_zj()).doubleValue() > ((AB02DTO)ab02List.get(i)).getAae180_lower().doubleValue() && ((AB02DTO)ab02List.get(i)).getAae180_upper().doubleValue() > Double.valueOf(dto.getAic020_zj()).doubleValue()) {
/*   66 */               aic020 = Double.valueOf(dto.getAic020_zj());
/*   67 */             } else if (Double.valueOf(dto.getAic020_zj()).doubleValue() > ((AB02DTO)ab02List.get(i)).getAae180_upper().doubleValue()) {
/*   68 */               aic020 = ((AB02DTO)ab02List.get(i)).getAae180_upper();
/*      */             } 
/*      */           }
/*      */ 
/*      */           
/*   73 */           if (((AB02DTO)ab02List.get(i)).getFlag1() == 2) {
/*   74 */             Ac02DTO ac02dto = new Ac02DTO();
/*   75 */             ac02dto.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*   76 */             ac02dto.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*   77 */             ac02dto.setAac001(dto.getAac001());
/*   78 */             ac02dto.setAic001(Long.valueOf(0L));
/*   79 */             ac02dto.setEac086(((AB02DTO)ab02List.get(i)).getEac086());
/*   80 */             list.add(ac02dto);
/*   81 */             relationdto.setAc02(list);
/*      */             
/*   83 */             eventDto.setAaz309("AC21");
/*   84 */             Long aaz308 = null;
/*      */             try {
/*   86 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*   87 */             } catch (Exception e) {
/*   88 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*   90 */             Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*   91 */             Ac21 ac21 = new Ac21();
/*   92 */             ac21.setAaz159(aaz159);
/*   93 */             ac21.setAaz308(aaz308);
/*   94 */             ac21.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*   95 */             ac21.setAac001(dto.getAac001());
/*   96 */             ac21.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*   97 */             ac21.setAac050(dto.getAac050());
/*   98 */             ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*   99 */             ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  100 */             ac21.setAic001(Long.valueOf(0L));
/*  101 */             ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  102 */             ac21.setEac086(((AB02DTO)ab02List.get(i)).getEac086());
/*  103 */             ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  104 */             ac21.setAae036(HBUtil.getSysdate());
/*  105 */             ac21.setAae011(name);
/*  106 */             if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  107 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */             }
/*  109 */             sess.save(ac21);
/*      */ 
/*      */             
/*  112 */             eventDto.setAaz309("AC22");
/*  113 */             Long aaz308_ac22 = null;
/*      */             try {
/*  115 */               aaz308_ac22 = 
/*  116 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  117 */             } catch (Exception e) {
/*  118 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  120 */             Ac22 ac22 = new Ac22();
/*  121 */             ac22.setAaz308(aaz308_ac22);
/*  122 */             ac22.setAaz159(aaz159);
/*  123 */             ac22.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*  124 */             ac22.setAaz001(dto.getAaz001_1());
/*  125 */             ac22.setAac001(dto.getAac001());
/*  126 */             ac22.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*  127 */             ac22.setEzd001(((AB02DTO)ab02List.get(i)).getEzd001());
/*  128 */             ac22.setEac066(dto.getEac066());
/*  129 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  130 */             ac22.setAac050(dto.getAac050());
/*  131 */             ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/*  132 */             ac22.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/*  133 */             ac22.setAic020(aic020);
/*  134 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  135 */             ac22.setAae036(HBUtil.getSysdate());
/*  136 */             ac22.setAae011(name);
/*  137 */             sess.save(ac22);
/*  138 */           } else if (((AB02DTO)ab02List.get(i)).getFlag1() == 1) {
/*  139 */             Ac20DTO ac20dto = new Ac20DTO();
/*  140 */             ac20dto.setAaz159(((AB02DTO)ab02List.get(i)).getAaz159());
/*  141 */             ac20dto.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*  142 */             ac20dto.setAaz001(dto.getAaz001_1());
/*  143 */             ac20dto.setAac001(dto.getAac001());
/*  144 */             ac20dto.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*  145 */             ac20dto.setEzd001(((AB02DTO)ab02List.get(i)).getAaa027());
/*  146 */             ac20dto.setAac013(((AB02DTO)ab02List.get(i)).getAac013());
/*  147 */             ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/*  148 */             ac20dto.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/*  149 */             ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/*  150 */             list1.add(ac20dto);
/*  151 */             relationdto.setAc20(list1);
/*      */ 
/*      */             
/*  154 */             eventDto.setAaz309("AC22");
/*  155 */             Long aaz308_ac22 = null;
/*      */             try {
/*  157 */               aaz308_ac22 = 
/*  158 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  159 */             } catch (Exception e) {
/*  160 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  162 */             Ac22 ac22 = new Ac22();
/*  163 */             ac22.setAaz308(aaz308_ac22);
/*  164 */             ac22.setAaz159(((AB02DTO)ab02List.get(i)).getAaz159());
/*  165 */             ac22.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*  166 */             ac22.setAaz001(dto.getAaz001_1());
/*  167 */             ac22.setAac001(dto.getAac001());
/*  168 */             ac22.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*  169 */             ac22.setEzd001(((AB02DTO)ab02List.get(i)).getEzd001());
/*  170 */             ac22.setEac066(dto.getEac066());
/*  171 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  172 */             ac22.setAac050(dto.getAac050());
/*  173 */             ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/*  174 */             ac22.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/*  175 */             ac22.setAic020(aic020);
/*  176 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  177 */             ac22.setAae036(HBUtil.getSysdate());
/*  178 */             ac22.setAae011(name);
/*  179 */             sess.save(ac22);
/*      */           } 
/*      */         } 
/*      */         
/*  183 */         insurance.Relation(relationdto, dto.getEac066());
/*  184 */         PeopertyDTO ssdto = new PeopertyDTO();
/*  185 */         ssdto.setAab301(dto.getAab301());
/*  186 */         ssdto.setEab009(dto.getEab009());
/*  187 */         ssdto.setEab030(dto.getEab030());
/*  188 */         ssdto.setAac012(dto.getAac012());
/*  189 */         ssdto.setEac200(dto.getEac200());
/*  190 */         ssdto.setEac147(dto.getEac147());
/*  191 */         ssdto.setEaa082(dto.getEaa082());
/*  192 */         ssdto.setEaa083(dto.getEaa083());
/*  193 */         eventDto.setAaz309("AC30");
/*  194 */         Long aaz308_ac30 = null;
/*      */         try {
/*  196 */           aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  197 */         } catch (Exception e) {
/*  198 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */         } 
/*  200 */         Long aaz308_final = aaz308_ac30;
/*  201 */         ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  202 */         PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/*  203 */         List<Ac31> ac31Lst = null;
/*      */         try {
/*  205 */           ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/*  206 */               ssdto, Ac31.class, 
/*  207 */               (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         }
/*  225 */         catch (Exception e) {
/*  226 */           throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */         } 
/*  228 */         Ac30 ac30 = new Ac30();
/*  229 */         ac30.setAaz308(aaz308_ac30);
/*  230 */         ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/*  231 */         ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  232 */         ac30.setAae160(dto.getAae160());
/*  233 */         ac30.setAae036(HBUtil.getSysdate());
/*  234 */         ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  235 */         sess.save(ac30);
/*      */         
/*  237 */         for (int j = 0; j < ac31Lst.size(); j++) {
/*  238 */           Ac31 ac31 = ac31Lst.get(j);
/*  239 */           if (ac31.getAaz205() != null)
/*      */           {
/*      */             
/*  242 */             sess.save(ac31);
/*      */           }
/*      */         } 
/*      */       } else {
/*  246 */         ShuXingAlterBS bs = new ShuXingAlterBS();
/*  247 */         IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  248 */         for (int i = 0; i < ac01List.size(); i++) {
/*  249 */           String aae135 = ((AC01DTO)dto.getAc01List().get(i)).getAae135();
/*  250 */           String aac003 = ((AC01DTO)dto.getAc01List().get(i)).getAac003();
/*  251 */           List<Ac01> ac01InfoList = bs.findAc01(aae135);
/*  252 */           if (ac01InfoList == null) {
/*  253 */             eventDto.setAaz309("AC17");
/*  254 */             Long aaz308_ac17 = null;
/*      */             try {
/*  256 */               aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  257 */             } catch (Exception e) {
/*  258 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  260 */             Ac17 ac17 = new Ac17();
/*  261 */             ac17.setAac003(aac003);
/*  262 */             ac17.setAae135(aae135);
/*  263 */             Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  264 */             ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  265 */             ac17.setAaa084("1");
/*  266 */             ac17.setAac001(aac001);
/*  267 */             ac17.setAaz308(aaz308_ac17);
/*  268 */             ac17.setAac007(((AC01DTO)ac01List.get(i)).getAac007());
/*  269 */             ac17.setAaa029("1");
/*  270 */             ac17.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/*  271 */             ac17.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*  272 */             ac17.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/*  273 */             if (!((AC01DTO)ac01List.get(i)).getAac009().equals("") && ((AC01DTO)ac01List.get(i)).getAac009() != null) {
/*  274 */               ac17.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/*      */             } else {
/*  276 */               ac17.setAac009("11");
/*      */             } 
/*  278 */             if (!((AC01DTO)ac01List.get(i)).getEac101().equals("") && ((AC01DTO)ac01List.get(i)).getEac101() != null) {
/*  279 */               ac17.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/*      */             }
/*  281 */             if (!((AC01DTO)ac01List.get(i)).getAae006().equals("") && ((AC01DTO)ac01List.get(i)).getAae006() != null) {
/*  282 */               ac17.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*      */             }
/*      */             
/*  285 */             ac17.setAac005("01");
/*  286 */             ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((AC01DTO)ac01List.get(i)).getAae135())));
/*  287 */             String time = idCardManageBS.getBirthdayFromIdCard(((AC01DTO)ac01List.get(i)).getAae135());
/*  288 */             String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  289 */             ac17.setAac006(Long.valueOf(time2));
/*      */             
/*  291 */             ac17.setAac012(dto.getAac012());
/*  292 */             ac17.setAae147("1");
/*  293 */             ac17.setAac028("1");
/*  294 */             sess.save(ac17);
/*      */ 
/*      */ 
/*      */             
/*  298 */             for (int j = 0; j < ab02List.size(); j++) {
/*  299 */               Double aic020 = Double.valueOf("0");
/*  300 */               if (((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue() != 0.0D) {
/*  301 */                 if (((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue()) {
/*  302 */                   aic020 = ((AB02DTO)ab02List.get(j)).getAae180_lower();
/*      */                 }
/*  304 */                 else if (((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() > Double.valueOf(dto.getAic020_zj()).doubleValue()) {
/*  305 */                   aic020 = ((AB02DTO)ab02List.get(j)).getAae180_lower();
/*  306 */                 } else if (Double.valueOf(dto.getAic020_zj()).doubleValue() > ((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() && ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue() > Double.valueOf(dto.getAic020_zj()).doubleValue()) {
/*  307 */                   aic020 = Double.valueOf(dto.getAic020_zj());
/*  308 */                 } else if (Double.valueOf(dto.getAic020_zj()).doubleValue() > ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue()) {
/*  309 */                   aic020 = ((AB02DTO)ab02List.get(j)).getAae180_upper();
/*      */                 } 
/*      */               }
/*      */               
/*  313 */               Ac02DTO ac02dto = new Ac02DTO();
/*  314 */               ac02dto.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  315 */               ac02dto.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  316 */               ac02dto.setAac001(aac001);
/*  317 */               ac02dto.setAic001(Long.valueOf(0L));
/*  318 */               ac02dto.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/*  319 */               list.add(ac02dto);
/*  320 */               relationdto.setAc02(list);
/*      */               
/*  322 */               eventDto.setAaz309("AC21");
/*  323 */               Long aaz308 = null;
/*      */               try {
/*  325 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  326 */               } catch (Exception e) {
/*  327 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  329 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  330 */               Ac21 ac21 = new Ac21();
/*  331 */               ac21.setAaz159(aaz159);
/*  332 */               ac21.setAaz308(aaz308);
/*  333 */               ac21.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  334 */               ac21.setAac001(aac001);
/*  335 */               ac21.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  336 */               ac21.setAac050(dto.getAac050());
/*  337 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  338 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  339 */               ac21.setAic001(Long.valueOf(0L));
/*  340 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  341 */               ac21.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/*  342 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  343 */               ac21.setAae036(HBUtil.getSysdate());
/*  344 */               ac21.setAae011(name);
/*  345 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  346 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  348 */               sess.save(ac21);
/*      */ 
/*      */               
/*  351 */               eventDto.setAaz309("AC22");
/*  352 */               Long aaz308_ac22 = null;
/*      */               try {
/*  354 */                 aaz308_ac22 = 
/*  355 */                   BusinessLogBS.initializeBusEvent(eventDto);
/*  356 */               } catch (Exception e) {
/*  357 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  359 */               Ac22 ac22 = new Ac22();
/*  360 */               ac22.setAaz308(aaz308_ac22);
/*  361 */               ac22.setAaz159(aaz159);
/*  362 */               ac22.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  363 */               ac22.setAaz001(dto.getAaz001_1());
/*  364 */               ac22.setAac001(aac001);
/*  365 */               ac22.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  366 */               ac22.setEzd001(((AB02DTO)ab02List.get(j)).getEzd001());
/*  367 */               ac22.setEac066(dto.getEac066());
/*  368 */               ac22.setAac050(dto.getAac050());
/*  369 */               ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  370 */               ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/*  371 */               ac22.setAic020(aic020);
/*  372 */               ac22.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/*  373 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  374 */               ac22.setAae036(HBUtil.getSysdate());
/*  375 */               ac22.setAae011(name);
/*  376 */               sess.save(ac22);
/*      */             } 
/*  378 */             insurance.Relation(relationdto, dto.getEac066());
/*  379 */             eventDto.setAaz309("AC30");
/*  380 */             Long aaz308_ac30 = null;
/*      */             try {
/*  382 */               aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  383 */             } catch (Exception e) {
/*  384 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  386 */             Ac30 ac30 = new Ac30();
/*  387 */             ac30.setAaz308(aaz308_ac30);
/*  388 */             ac30.setAac001(Long.valueOf(aac001.longValue()));
/*  389 */             ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  390 */             ac30.setAae160(dto.getAae160());
/*  391 */             ac30.setAae036(HBUtil.getSysdate());
/*  392 */             ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  393 */             sess.save(ac30);
/*  394 */             Ac31 ac31 = new Ac31();
/*  395 */             ac31.setAae122("Eaa082");
/*  396 */             ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  397 */             ac31.setAae124(String.valueOf(((AC01DTO)dto.getAc01List().get(i)).getEaa082()));
/*  398 */             ac31.setAaz308(aaz308_ac30);
/*  399 */             sess.save(ac31);
/*  400 */             Ac31 ac31_1 = new Ac31();
/*  401 */             ac31_1.setAae122("Eaa083");
/*  402 */             ac31_1.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  403 */             ac31_1.setAae124(String.valueOf(((AC01DTO)dto.getAc01List().get(i)).getEaa083()));
/*  404 */             ac31_1.setAaz308(aaz308_ac30);
/*  405 */             sess.save(ac31_1);
/*  406 */             Ac31 ac31_2 = new Ac31();
/*  407 */             ac31_2.setAae122("EAC200");
/*  408 */             ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  409 */             ac31_2.setAae124(dto.getEac200());
/*  410 */             ac31_2.setAaz308(aaz308_ac30);
/*  411 */             sess.save(ac31_2);
/*  412 */             Ac31 ac31_3 = new Ac31();
/*  413 */             ac31_3.setAae122("EAC147");
/*  414 */             ac31_3.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  415 */             ac31_3.setAae124(dto.getEac147());
/*  416 */             ac31_3.setAaz308(aaz308_ac30);
/*  417 */             sess.save(ac31_3);
/*      */ 
/*      */ 
/*      */ 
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
/*      */           else {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  445 */             CheckInsureBS checkbs = new CheckInsureBS();
/*  446 */             for (int j = 0; j < ab02List.size(); j++) {
/*  447 */               Double aic020 = Double.valueOf("0");
/*  448 */               if (((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() != 0.0D && ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue() != 0.0D) {
/*  449 */                 if (((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() == ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue()) {
/*  450 */                   aic020 = ((AB02DTO)ab02List.get(j)).getAae180_lower();
/*      */                 }
/*  452 */                 else if (((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() > Double.valueOf(dto.getAic020_zj()).doubleValue()) {
/*  453 */                   aic020 = ((AB02DTO)ab02List.get(j)).getAae180_lower();
/*  454 */                 } else if (Double.valueOf(dto.getAic020_zj()).doubleValue() > ((AB02DTO)ab02List.get(j)).getAae180_lower().doubleValue() && ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue() > Double.valueOf(dto.getAic020_zj()).doubleValue()) {
/*  455 */                   aic020 = Double.valueOf(dto.getAic020_zj());
/*  456 */                 } else if (Double.valueOf(dto.getAic020_zj()).doubleValue() > ((AB02DTO)ab02List.get(j)).getAae180_upper().doubleValue()) {
/*  457 */                   aic020 = ((AB02DTO)ab02List.get(j)).getAae180_upper();
/*      */                 } 
/*      */               }
/*      */               
/*  461 */               int flag1 = checkbs.checkBZDPersonInsure(((AB02DTO)ab02List.get(j)).getAae140(), ((Ac01)ac01InfoList.get(0)).getAac001(), ((AB02DTO)ab02List.get(j)).getAaz289(), ((AB02DTO)ab02List.get(j)).getEzd001());
/*  462 */               if (flag1 == 2) {
/*  463 */                 Ac02DTO ac02dto = new Ac02DTO();
/*  464 */                 ac02dto.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  465 */                 ac02dto.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  466 */                 ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  467 */                 ac02dto.setAic001(Long.valueOf(0L));
/*  468 */                 ac02dto.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/*  469 */                 list.add(ac02dto);
/*  470 */                 relationdto.setAc02(list);
/*      */ 
/*      */ 
/*      */                 
/*  474 */                 eventDto.setAaz309("AC21");
/*  475 */                 Long aaz308 = null;
/*      */                 try {
/*  477 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  478 */                 } catch (Exception e) {
/*  479 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  481 */                 Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  482 */                 Ac21 ac21 = new Ac21();
/*  483 */                 ac21.setAaz159(aaz159);
/*  484 */                 ac21.setAaz308(aaz308);
/*  485 */                 ac21.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  486 */                 ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  487 */                 ac21.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  488 */                 ac21.setAac050(dto.getAac050());
/*  489 */                 ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  490 */                 ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  491 */                 ac21.setAic001(Long.valueOf(0L));
/*  492 */                 ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  493 */                 ac21.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/*  494 */                 ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  495 */                 ac21.setAae036(HBUtil.getSysdate());
/*  496 */                 ac21.setAae011(name);
/*  497 */                 if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  498 */                   throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                 }
/*  500 */                 sess.save(ac21);
/*      */ 
/*      */                 
/*  503 */                 eventDto.setAaz309("AC22");
/*  504 */                 Long aaz308_ac22 = null;
/*      */                 try {
/*  506 */                   aaz308_ac22 = 
/*  507 */                     BusinessLogBS.initializeBusEvent(eventDto);
/*  508 */                 } catch (Exception e) {
/*  509 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  511 */                 Ac22 ac22 = new Ac22();
/*  512 */                 ac22.setAaz308(aaz308_ac22);
/*  513 */                 ac22.setAaz159(aaz159);
/*  514 */                 ac22.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  515 */                 ac22.setAaz001(dto.getAaz001_1());
/*  516 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  517 */                 ac22.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  518 */                 ac22.setEzd001(((AB02DTO)ab02List.get(j)).getEzd001());
/*  519 */                 ac22.setEac066(dto.getEac066());
/*  520 */                 ac22.setAac050(dto.getAac050());
/*  521 */                 ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  522 */                 ac22.setAic020(aic020);
/*  523 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/*  524 */                 ac22.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/*  525 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  526 */                 ac22.setAae036(HBUtil.getSysdate());
/*  527 */                 ac22.setAae011(name);
/*  528 */                 sess.save(ac22);
/*  529 */               } else if (flag1 == 1) {
/*  530 */                 Ac20DTO ac20dto = new Ac20DTO();
/*  531 */                 ac20dto.setAaz159(((AB02DTO)ab02List.get(j)).getAaz159());
/*  532 */                 ac20dto.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  533 */                 ac20dto.setAaz001(dto.getAaz001_1());
/*  534 */                 ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  535 */                 ac20dto.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  536 */                 ac20dto.setEzd001(((AB02DTO)ab02List.get(j)).getAaa027());
/*  537 */                 ac20dto.setAac013(((AB02DTO)ab02List.get(j)).getAac013());
/*  538 */                 ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/*  539 */                 ac20dto.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/*  540 */                 ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/*  541 */                 list1.add(ac20dto);
/*  542 */                 relationdto.setAc20(list1);
/*      */                 
/*  544 */                 eventDto.setAaz309("AC22");
/*  545 */                 Long aaz308_ac22 = null;
/*      */                 try {
/*  547 */                   aaz308_ac22 = 
/*  548 */                     BusinessLogBS.initializeBusEvent(eventDto);
/*  549 */                 } catch (Exception e) {
/*  550 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  552 */                 Ac22 ac22 = new Ac22();
/*  553 */                 ac22.setAaz308(aaz308_ac22);
/*  554 */                 ac22.setAaz159(((AB02DTO)ab02List.get(j)).getAaz159());
/*  555 */                 ac22.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/*  556 */                 ac22.setAaz001(dto.getAaz001_1());
/*  557 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  558 */                 ac22.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/*  559 */                 ac22.setEzd001(((AB02DTO)ab02List.get(j)).getEzd001());
/*  560 */                 ac22.setEac066(dto.getEac066());
/*  561 */                 ac22.setAac050(dto.getAac050());
/*  562 */                 ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  563 */                 ac22.setAic020(aic020);
/*  564 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/*  565 */                 ac22.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/*  566 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  567 */                 ac22.setAae036(HBUtil.getSysdate());
/*  568 */                 ac22.setAae011(name);
/*  569 */                 sess.save(ac22);
/*      */               } 
/*  571 */               insurance.Relation(relationdto, dto.getEac066());
/*  572 */               PeopertyDTO ssdto = new PeopertyDTO();
/*  573 */               ssdto.setAac012(dto.getAac012());
/*  574 */               ssdto.setEac200(dto.getEac200());
/*  575 */               ssdto.setEac147(dto.getEac147());
/*  576 */               ssdto.setEaa082(String.valueOf(((AC01DTO)ac01List.get(i)).getEaa082()));
/*  577 */               ssdto.setEaa083(String.valueOf(((AC01DTO)ac01List.get(i)).getEaa083()));
/*  578 */               ssdto.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*  579 */               ssdto.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/*  580 */               ssdto.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/*  581 */               ssdto.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/*  582 */               ssdto.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/*  583 */               ssdto.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*      */               
/*  585 */               eventDto.setAaz309("AC30");
/*  586 */               Long aaz308_ac30 = null;
/*      */               try {
/*  588 */                 aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  589 */               } catch (Exception e) {
/*  590 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  592 */               Long aaz308_final = aaz308_ac30;
/*  593 */               ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  594 */               PeopertyDTO dto_old = sxbs.getPeopertyDTO1(((Ac01)ac01InfoList.get(0)).getAac001());
/*  595 */               List<Ac31> ac31Lst = null;
/*      */               try {
/*  597 */                 ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/*  598 */                     ssdto, Ac31.class, 
/*  599 */                     (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               }
/*  617 */               catch (Exception e) {
/*  618 */                 throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */               } 
/*  620 */               Ac30 ac30 = new Ac30();
/*  621 */               ac30.setAaz308(aaz308_ac30);
/*  622 */               ac30.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  623 */               ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  624 */               ac30.setAae160(dto.getAae160());
/*  625 */               ac30.setAae036(HBUtil.getSysdate());
/*  626 */               ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  627 */               sess.save(ac30);
/*      */               
/*  629 */               for (int l = 0; l < ac31Lst.size(); l++) {
/*  630 */                 Ac31 ac31 = ac31Lst.get(l);
/*  631 */                 if (ac31.getAaz205() != null)
/*      */                 {
/*      */                   
/*  634 */                   sess.save(ac31);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*  641 */     } else if (dto.getAaa121().equals("A20069")) {
/*  642 */       if (ac01List == null || ac01List.isEmpty()) {
/*  643 */         for (int i = 0; i < list3Lst.size(); i++) {
/*  644 */           if (((AB02DTO)list3Lst.get(i)).getFlag1() == 2) {
/*  645 */             Ac02DTO ac02dto = new Ac02DTO();
/*  646 */             ac02dto.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  647 */             ac02dto.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  648 */             ac02dto.setAac001(dto.getAac001());
/*  649 */             ac02dto.setAic001(Long.valueOf(0L));
/*  650 */             ac02dto.setEac086(((AB02DTO)list3Lst.get(i)).getEac086());
/*  651 */             list.add(ac02dto);
/*  652 */             relationdto.setAc02(list);
/*      */ 
/*      */             
/*  655 */             eventDto.setAaz309("AC21");
/*  656 */             Long aaz308 = null;
/*      */             try {
/*  658 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  659 */             } catch (Exception e) {
/*  660 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  662 */             Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  663 */             Ac21 ac21 = new Ac21();
/*  664 */             ac21.setAaz159(aaz159);
/*  665 */             ac21.setAaz308(aaz308);
/*  666 */             ac21.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  667 */             ac21.setAac001(dto.getAac001());
/*  668 */             ac21.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  669 */             ac21.setAac050(dto.getAac050());
/*  670 */             ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  671 */             ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  672 */             ac21.setAic001(Long.valueOf(0L));
/*  673 */             ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  674 */             ac21.setEac086(((AB02DTO)list3Lst.get(i)).getEac086());
/*  675 */             ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  676 */             ac21.setAae036(HBUtil.getSysdate());
/*  677 */             ac21.setAae011(name);
/*  678 */             if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  679 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */             }
/*  681 */             sess.save(ac21);
/*      */ 
/*      */             
/*  684 */             eventDto.setAaz309("AC22");
/*  685 */             Long aaz308_ac22 = null;
/*      */             try {
/*  687 */               aaz308_ac22 = 
/*  688 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  689 */             } catch (Exception e) {
/*  690 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  692 */             Ac22 ac22 = new Ac22();
/*  693 */             ac22.setAaz308(aaz308_ac22);
/*  694 */             ac22.setAaz159(aaz159);
/*  695 */             ac22.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  696 */             ac22.setAaz001(dto.getAaz001_1());
/*  697 */             ac22.setAac001(dto.getAac001());
/*  698 */             ac22.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  699 */             ac22.setEzd001(((AB02DTO)list3Lst.get(i)).getEzd001());
/*  700 */             ac22.setEac066(dto.getEac066_1());
/*  701 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  702 */             ac22.setAac050(dto.getAac050());
/*  703 */             ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(i)).getAaz289()));
/*  704 */             ac22.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/*  705 */             ac22.setAic020(((AB02DTO)list3Lst.get(i)).getAic020());
/*  706 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  707 */             ac22.setAae036(HBUtil.getSysdate());
/*  708 */             ac22.setAae011(name);
/*  709 */             sess.save(ac22);
/*  710 */           } else if (((AB02DTO)list3Lst.get(i)).getFlag1() == 1) {
/*  711 */             Ac20DTO ac20dto = new Ac20DTO();
/*  712 */             ac20dto.setAaz159(((AB02DTO)list3Lst.get(i)).getAaz159());
/*  713 */             ac20dto.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  714 */             ac20dto.setAaz001(dto.getAaz001_1());
/*  715 */             ac20dto.setAac001(dto.getAac001());
/*  716 */             ac20dto.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  717 */             ac20dto.setEzd001(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  718 */             ac20dto.setAac013(((AB02DTO)list3Lst.get(i)).getAac013());
/*  719 */             ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/*  720 */             ac20dto.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/*  721 */             ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/*  722 */             list1.add(ac20dto);
/*  723 */             relationdto.setAc20(list1);
/*      */ 
/*      */             
/*  726 */             eventDto.setAaz309("AC22");
/*  727 */             Long aaz308_ac22 = null;
/*      */             try {
/*  729 */               aaz308_ac22 = 
/*  730 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  731 */             } catch (Exception e) {
/*  732 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  734 */             Ac22 ac22 = new Ac22();
/*  735 */             ac22.setAaz308(aaz308_ac22);
/*  736 */             ac22.setAaz159(((AB02DTO)ab02List.get(i)).getAaz159());
/*  737 */             ac22.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*  738 */             ac22.setAaz001(dto.getAaz001_1());
/*  739 */             ac22.setAac001(dto.getAac001());
/*  740 */             ac22.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*  741 */             ac22.setEzd001(((AB02DTO)ab02List.get(i)).getEzd001());
/*  742 */             ac22.setEac066(dto.getEac066());
/*  743 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  744 */             ac22.setAac050(dto.getAac050());
/*  745 */             ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/*  746 */             ac22.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/*  747 */             ac22.setAic020(Double.valueOf(0.0D));
/*  748 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  749 */             ac22.setAae036(HBUtil.getSysdate());
/*  750 */             ac22.setAae011(name);
/*  751 */             sess.save(ac22);
/*      */           } 
/*      */         } 
/*  754 */         insurance.Relation(relationdto, dto.getEac066_1());
/*      */ 
/*      */ 
/*      */         
/*  758 */         eventDto.setAaz309("AC30");
/*  759 */         Long aaz308_ac30 = null;
/*      */         try {
/*  761 */           aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  762 */         } catch (Exception e) {
/*  763 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */         } 
/*  765 */         ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  766 */         PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/*  767 */         Ac30 ac30 = new Ac30();
/*  768 */         ac30.setAaz308(aaz308_ac30);
/*  769 */         ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/*  770 */         ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  771 */         ac30.setAae160(dto.getAae160());
/*  772 */         ac30.setAae036(HBUtil.getSysdate());
/*  773 */         ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  774 */         sess.save(ac30);
/*  775 */         if (dto_old.getAac013() == null || !dto_old.getAac013().equals(dto.getAac013_1())) {
/*  776 */           Ac31 ac31 = new Ac31();
/*  777 */           ac31.setAae122("AAC013");
/*  778 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  779 */           ac31.setAae123(dto_old.getAac013());
/*  780 */           ac31.setAae124(dto.getAac013_1());
/*  781 */           ac31.setAaz308(aaz308_ac30);
/*  782 */           sess.save(ac31);
/*      */         } 
/*  784 */         if (dto_old.getEac148() == null || !dto_old.getEac148().equals(dto.getEac148())) {
/*  785 */           Ac31 ac31 = new Ac31();
/*  786 */           ac31.setAae122("EAC148");
/*  787 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  788 */           ac31.setAae123(dto_old.getEac148());
/*  789 */           ac31.setAae124(dto.getEac148());
/*  790 */           ac31.setAaz308(aaz308_ac30);
/*  791 */           sess.save(ac31);
/*      */         } 
/*  793 */         if (dto_old.getAab301() == null || !dto_old.getAab301().equals(dto.getAab301())) {
/*  794 */           Ac31 ac31 = new Ac31();
/*  795 */           ac31.setAae122("AAB301");
/*  796 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  797 */           ac31.setAae123(dto_old.getAab301());
/*  798 */           ac31.setAae124(dto.getAab301());
/*  799 */           ac31.setAaz308(aaz308_ac30);
/*  800 */           sess.save(ac31);
/*      */         } 
/*  802 */         if (dto_old.getEab030() == null || !dto_old.getEab030().equals(dto.getEab030())) {
/*  803 */           Ac31 ac31 = new Ac31();
/*  804 */           ac31.setAae122("EAB030");
/*  805 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  806 */           ac31.setAae123(dto_old.getEab030());
/*  807 */           ac31.setAae124(dto.getEab030());
/*  808 */           ac31.setAaz308(aaz308_ac30);
/*  809 */           sess.save(ac31);
/*      */         } 
/*  811 */         if (dto_old.getEab009() == null || !dto_old.getEab009().equals(dto.getEab009())) {
/*  812 */           Ac31 ac31 = new Ac31();
/*  813 */           ac31.setAae122("EAB009");
/*  814 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  815 */           ac31.setAae123(dto_old.getEab009());
/*  816 */           ac31.setAae124(dto.getEab009());
/*  817 */           ac31.setAaz308(aaz308_ac30);
/*  818 */           sess.save(ac31);
/*      */         } 
/*      */       } else {
/*      */         
/*  822 */         ShuXingAlterBS bs = new ShuXingAlterBS();
/*  823 */         IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  824 */         for (int i = 0; i < ac01List.size(); i++) {
/*  825 */           String aae135 = ((AC01DTO)dto.getAc01List().get(i)).getAae135();
/*  826 */           String aac003 = ((AC01DTO)dto.getAc01List().get(i)).getAac003();
/*  827 */           List<Ac01> ac01InfoList = bs.findAc01(aae135);
/*  828 */           if (ac01InfoList == null) {
/*  829 */             eventDto.setAaz309("AC17");
/*  830 */             Long aaz308_ac17 = null;
/*      */             try {
/*  832 */               aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  833 */             } catch (Exception e) {
/*  834 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  836 */             Ac17 ac17 = new Ac17();
/*  837 */             ac17.setAac003(aac003);
/*  838 */             ac17.setAae135(aae135);
/*  839 */             Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  840 */             ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  841 */             ac17.setAaa084("1");
/*  842 */             ac17.setAac001(aac001);
/*  843 */             ac17.setAaz308(aaz308_ac17);
/*  844 */             ac17.setAac007(((AC01DTO)ac01List.get(i)).getAac007());
/*  845 */             ac17.setAaa029("1");
/*  846 */             ac17.setAac005("01");
/*  847 */             ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((AC01DTO)ac01List.get(i)).getAae135())));
/*  848 */             String time = idCardManageBS.getBirthdayFromIdCard(((AC01DTO)ac01List.get(i)).getAae135());
/*  849 */             String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  850 */             ac17.setAac006(Long.valueOf(time2));
/*  851 */             ac17.setAae147("1");
/*  852 */             ac17.setAac028("1");
/*  853 */             ac17.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/*  854 */             ac17.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*  855 */             ac17.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/*  856 */             if (!((AC01DTO)ac01List.get(i)).getAac009().equals("") && ((AC01DTO)ac01List.get(i)).getAac009() != null) {
/*  857 */               ac17.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/*      */             } else {
/*  859 */               ac17.setAac009("11");
/*      */             } 
/*  861 */             if (!((AC01DTO)ac01List.get(i)).getEac101().equals("") && ((AC01DTO)ac01List.get(i)).getEac101() != null) {
/*  862 */               ac17.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/*      */             }
/*  864 */             if (!((AC01DTO)ac01List.get(i)).getAae006().equals("") && ((AC01DTO)ac01List.get(i)).getAae006() != null) {
/*  865 */               ac17.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*      */             }
/*  867 */             sess.save(ac17);
/*      */ 
/*      */ 
/*      */             
/*  871 */             for (int j = 0; j < list3Lst.size(); j++) {
/*      */               
/*  873 */               Ac02DTO ac02dto = new Ac02DTO();
/*  874 */               ac02dto.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/*  875 */               ac02dto.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/*  876 */               ac02dto.setAac001(aac001);
/*  877 */               ac02dto.setAic001(Long.valueOf(0L));
/*  878 */               ac02dto.setEac086(((AB02DTO)ab02List.get(i)).getEac086());
/*  879 */               list.add(ac02dto);
/*  880 */               relationdto.setAc02(list);
/*      */               
/*  882 */               eventDto.setAaz309("AC21");
/*  883 */               Long aaz308 = null;
/*      */               try {
/*  885 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  886 */               } catch (Exception e) {
/*  887 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  889 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  890 */               Ac21 ac21 = new Ac21();
/*  891 */               ac21.setAaz159(aaz159);
/*  892 */               ac21.setAaz308(aaz308);
/*  893 */               ac21.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/*  894 */               ac21.setAac001(aac001);
/*  895 */               ac21.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/*  896 */               ac21.setAac050(dto.getAac050());
/*  897 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  898 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  899 */               ac21.setAic001(Long.valueOf(0L));
/*  900 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  901 */               ac21.setEac086(((AB02DTO)list3Lst.get(j)).getEac086());
/*  902 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  903 */               ac21.setAae036(HBUtil.getSysdate());
/*  904 */               ac21.setAae011(name);
/*  905 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  906 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  908 */               sess.save(ac21);
/*      */ 
/*      */               
/*  911 */               eventDto.setAaz309("AC22");
/*  912 */               Long aaz308_ac22 = null;
/*      */               try {
/*  914 */                 aaz308_ac22 = 
/*  915 */                   BusinessLogBS.initializeBusEvent(eventDto);
/*  916 */               } catch (Exception e) {
/*  917 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  919 */               Ac22 ac22 = new Ac22();
/*  920 */               ac22.setAaz308(aaz308_ac22);
/*  921 */               ac22.setAaz159(aaz159);
/*  922 */               ac22.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/*  923 */               ac22.setAaz001(dto.getAaz001_1());
/*  924 */               ac22.setAac001(aac001);
/*  925 */               ac22.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/*  926 */               ac22.setEzd001(((AB02DTO)list3Lst.get(j)).getEzd001());
/*  927 */               ac22.setEac066(dto.getEac066_1());
/*  928 */               ac22.setAac050(dto.getAac050());
/*  929 */               ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  930 */               ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(j)).getAaz289()));
/*  931 */               ac22.setAic020(((AB02DTO)list3Lst.get(j)).getAic020());
/*  932 */               ac22.setAab033(((AB02DTO)list3Lst.get(j)).getAab033());
/*  933 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  934 */               ac22.setAae036(HBUtil.getSysdate());
/*  935 */               ac22.setAae011(name);
/*  936 */               sess.save(ac22);
/*      */             } 
/*  938 */             insurance.Relation(relationdto, dto.getEac066_1());
/*      */             
/*  940 */             eventDto.setAaz309("AC30");
/*  941 */             Long aaz308_ac30 = null;
/*      */             try {
/*  943 */               aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  944 */             } catch (Exception e) {
/*  945 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  947 */             Ac30 ac30 = new Ac30();
/*  948 */             ac30.setAaz308(aaz308_ac30);
/*  949 */             ac30.setAac001(aac001);
/*  950 */             ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  951 */             ac30.setAae160(dto.getAae160());
/*  952 */             ac30.setAae036(HBUtil.getSysdate());
/*  953 */             ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  954 */             sess.save(ac30);
/*  955 */             Ac31 ac31 = new Ac31();
/*  956 */             ac31.setAae122("EAC148");
/*  957 */             ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  958 */             ac31.setAae124(dto.getEac148());
/*  959 */             ac31.setAaz308(aaz308_ac30);
/*  960 */             sess.save(ac31);
/*      */           }
/*      */           else {
/*      */             
/*  964 */             CheckInsureBS checkbs = new CheckInsureBS();
/*  965 */             boolean flag0 = checkbs.checkInsure(((Ac01)ac01InfoList.get(0)).getAac001());
/*  966 */             if (flag0) {
/*  967 */               for (int j = 0; j < list3Lst.size(); j++) {
/*  968 */                 int flag1 = checkbs.checkBZDPersonInsure(((AB02DTO)list3Lst.get(j)).getAae140(), ((Ac01)ac01InfoList.get(0)).getAac001(), ((AB02DTO)list3Lst.get(j)).getAaz289(), ((AB02DTO)list3Lst.get(j)).getEzd001());
/*  969 */                 if (flag1 == 2) {
/*  970 */                   Ac02DTO ac02dto = new Ac02DTO();
/*  971 */                   ac02dto.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/*  972 */                   ac02dto.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/*  973 */                   ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  974 */                   ac02dto.setAic001(Long.valueOf(0L));
/*  975 */                   ac02dto.setEac086(((AB02DTO)list3Lst.get(j)).getEac086());
/*  976 */                   list.add(ac02dto);
/*  977 */                   relationdto.setAc02(list);
/*      */ 
/*      */ 
/*      */                   
/*  981 */                   eventDto.setAaz309("AC21");
/*  982 */                   Long aaz308 = null;
/*      */                   try {
/*  984 */                     aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  985 */                   } catch (Exception e) {
/*  986 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/*  988 */                   Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  989 */                   Ac21 ac21 = new Ac21();
/*  990 */                   ac21.setAaz159(aaz159);
/*  991 */                   ac21.setAaz308(aaz308);
/*  992 */                   ac21.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/*  993 */                   ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  994 */                   ac21.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/*  995 */                   ac21.setAac050(dto.getAac050());
/*  996 */                   ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  997 */                   ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  998 */                   ac21.setAic001(Long.valueOf(0L));
/*  999 */                   ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 1000 */                   ac21.setEac086(((AB02DTO)list3Lst.get(j)).getEac086());
/* 1001 */                   ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 1002 */                   ac21.setAae036(HBUtil.getSysdate());
/* 1003 */                   ac21.setAae011(name);
/* 1004 */                   if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1005 */                     throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                   }
/* 1007 */                   sess.save(ac21);
/*      */ 
/*      */                   
/* 1010 */                   eventDto.setAaz309("AC22");
/* 1011 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 1013 */                     aaz308_ac22 = 
/* 1014 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 1015 */                   } catch (Exception e) {
/* 1016 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1018 */                   Ac22 ac22 = new Ac22();
/* 1019 */                   ac22.setAaz308(aaz308_ac22);
/* 1020 */                   ac22.setAaz159(aaz159);
/* 1021 */                   ac22.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/* 1022 */                   ac22.setAaz001(dto.getAaz001_1());
/* 1023 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1024 */                   ac22.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/* 1025 */                   ac22.setEzd001(((AB02DTO)list3Lst.get(j)).getEzd001());
/* 1026 */                   ac22.setEac066(dto.getEac066_1());
/* 1027 */                   ac22.setAac050(dto.getAac050());
/* 1028 */                   ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1029 */                   ac22.setAic020(((AB02DTO)list3Lst.get(j)).getAic020());
/* 1030 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(j)).getAaz289()));
/* 1031 */                   ac22.setAab033(((AB02DTO)list3Lst.get(j)).getAab033());
/* 1032 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1033 */                   ac22.setAae036(HBUtil.getSysdate());
/* 1034 */                   ac22.setAae011(name);
/* 1035 */                   sess.save(ac22);
/* 1036 */                 } else if (flag1 == 1) {
/* 1037 */                   Ac20DTO ac20dto = new Ac20DTO();
/* 1038 */                   ac20dto.setAaz159(((AB02DTO)list3Lst.get(j)).getAaz159());
/* 1039 */                   ac20dto.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/* 1040 */                   ac20dto.setAaz001(dto.getAaz001_1());
/* 1041 */                   ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1042 */                   ac20dto.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/* 1043 */                   ac20dto.setEzd001(((AB02DTO)list3Lst.get(j)).getAaa027());
/* 1044 */                   ac20dto.setAac013(((AB02DTO)list3Lst.get(j)).getAac013());
/* 1045 */                   ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/* 1046 */                   ac20dto.setAab033(((AB02DTO)list3Lst.get(j)).getAab033());
/* 1047 */                   ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/* 1048 */                   list1.add(ac20dto);
/* 1049 */                   relationdto.setAc20(list1);
/*      */                   
/* 1051 */                   eventDto.setAaz309("AC22");
/* 1052 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 1054 */                     aaz308_ac22 = 
/* 1055 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 1056 */                   } catch (Exception e) {
/* 1057 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1059 */                   Ac22 ac22 = new Ac22();
/* 1060 */                   ac22.setAaz308(aaz308_ac22);
/* 1061 */                   ac22.setAaz159(((AB02DTO)list3Lst.get(j)).getAaz159());
/* 1062 */                   ac22.setAaa027(((AB02DTO)list3Lst.get(j)).getAaa027());
/* 1063 */                   ac22.setAaz001(dto.getAaz001_1());
/* 1064 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1065 */                   ac22.setAae140(((AB02DTO)list3Lst.get(j)).getAae140());
/* 1066 */                   ac22.setEzd001(((AB02DTO)list3Lst.get(j)).getEzd001());
/* 1067 */                   ac22.setEac066(dto.getEac066());
/* 1068 */                   ac22.setAac050(dto.getAac050());
/* 1069 */                   ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1070 */                   ac22.setAic020(Double.valueOf(0.0D));
/* 1071 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/* 1072 */                   ac22.setAab033(((AB02DTO)list3Lst.get(j)).getAab033());
/* 1073 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1074 */                   ac22.setAae036(HBUtil.getSysdate());
/* 1075 */                   ac22.setAae011(name);
/* 1076 */                   sess.save(ac22);
/*      */                 } 
/*      */               } 
/*      */               
/* 1080 */               insurance.Relation(relationdto, dto.getEac066_1());
/* 1081 */               PeopertyDTO ssdto = new PeopertyDTO();
/* 1082 */               ssdto.setAac013(dto.getAac013());
/* 1083 */               ssdto.setEac148(dto.getEac148());
/* 1084 */               ssdto.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/* 1085 */               ssdto.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/* 1086 */               ssdto.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/* 1087 */               ssdto.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/* 1088 */               ssdto.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/* 1089 */               ssdto.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*      */               
/* 1091 */               eventDto.setAaz309("AC30");
/* 1092 */               Long aaz308_ac30 = null;
/*      */               try {
/* 1094 */                 aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1095 */               } catch (Exception e) {
/* 1096 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/* 1098 */               Long aaz308_final = aaz308_ac30;
/* 1099 */               ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 1100 */               PeopertyDTO dto_old = sxbs.getPeopertyDTO1(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1101 */               List<Ac31> ac31Lst = null;
/*      */               try {
/* 1103 */                 ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/* 1104 */                     ssdto, Ac31.class, 
/* 1105 */                     (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*      */               }
/* 1123 */               catch (Exception e) {
/* 1124 */                 throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */               } 
/* 1126 */               Ac30 ac30 = new Ac30();
/* 1127 */               ac30.setAaz308(aaz308_ac30);
/* 1128 */               ac30.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1129 */               ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 1130 */               ac30.setAae160(dto.getAae160());
/* 1131 */               ac30.setAae036(HBUtil.getSysdate());
/* 1132 */               ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1133 */               sess.save(ac30);
/*      */               
/* 1135 */               for (int l = 0; l < ac31Lst.size(); l++) {
/* 1136 */                 Ac31 ac31 = ac31Lst.get(l);
/* 1137 */                 if (ac31.getAaz205() != null)
/*      */                 {
/*      */                   
/* 1140 */                   sess.save(ac31);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 1147 */     } else if (dto.getAaa121().equals("A20109")) {
/* 1148 */       if (ac01List == null || ac01List.isEmpty()) {
/* 1149 */         for (int i = 0; i < ab02List.size(); i++) {
/* 1150 */           if (((AB02DTO)ab02List.get(i)).getFlag1() == 2) {
/* 1151 */             Ac02DTO ac02dto = new Ac02DTO();
/* 1152 */             ac02dto.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/* 1153 */             ac02dto.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/* 1154 */             ac02dto.setAac001(dto.getAac001());
/* 1155 */             ac02dto.setAic001(Long.valueOf(0L));
/* 1156 */             ac02dto.setEac086(((AB02DTO)ab02List.get(i)).getEac086());
/* 1157 */             list.add(ac02dto);
/* 1158 */             relationdto.setAc02(list);
/*      */ 
/*      */ 
/*      */             
/* 1162 */             eventDto.setAaz309("AC21");
/* 1163 */             Long aaz308 = null;
/*      */             try {
/* 1165 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1166 */             } catch (Exception e) {
/* 1167 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 1169 */             Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1170 */             Ac21 ac21 = new Ac21();
/* 1171 */             ac21.setAaz159(aaz159);
/* 1172 */             ac21.setAaz308(aaz308);
/* 1173 */             ac21.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/* 1174 */             ac21.setAac001(dto.getAac001());
/* 1175 */             ac21.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/* 1176 */             ac21.setAac050(dto.getAac050());
/* 1177 */             ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1178 */             ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 1179 */             ac21.setAic001(Long.valueOf(0L));
/* 1180 */             ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 1181 */             ac21.setEac086(((AB02DTO)ab02List.get(i)).getEac086());
/* 1182 */             ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 1183 */             ac21.setAae036(HBUtil.getSysdate());
/* 1184 */             ac21.setAae011(name);
/* 1185 */             if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1186 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */             }
/* 1188 */             sess.save(ac21);
/*      */ 
/*      */             
/* 1191 */             eventDto.setAaz309("AC22");
/* 1192 */             Long aaz308_ac22 = null;
/*      */             try {
/* 1194 */               aaz308_ac22 = 
/* 1195 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 1196 */             } catch (Exception e) {
/* 1197 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 1199 */             Ac22 ac22 = new Ac22();
/* 1200 */             ac22.setAaz308(aaz308_ac22);
/* 1201 */             ac22.setAaz159(aaz159);
/* 1202 */             ac22.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/* 1203 */             ac22.setAaz001(dto.getAaz001_1());
/* 1204 */             ac22.setAac001(dto.getAac001());
/* 1205 */             ac22.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/* 1206 */             ac22.setEzd001(((AB02DTO)ab02List.get(i)).getEzd001());
/* 1207 */             ac22.setEac066(dto.getEac066_2());
/* 1208 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1209 */             ac22.setAac050(dto.getAac050());
/* 1210 */             ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/* 1211 */             ac22.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/* 1212 */             ac22.setAic020(Double.valueOf(0.0D));
/* 1213 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1214 */             ac22.setAae036(HBUtil.getSysdate());
/* 1215 */             ac22.setAae011(name);
/* 1216 */             sess.save(ac22);
/* 1217 */           } else if (((AB02DTO)ab02List.get(i)).getFlag1() == 1) {
/* 1218 */             Ac20DTO ac20dto = new Ac20DTO();
/* 1219 */             ac20dto.setAaz159(((AB02DTO)ab02List.get(i)).getAaz159());
/* 1220 */             ac20dto.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/* 1221 */             ac20dto.setAaz001(dto.getAaz001_1());
/* 1222 */             ac20dto.setAac001(dto.getAac001());
/* 1223 */             ac20dto.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/* 1224 */             ac20dto.setEzd001(((AB02DTO)ab02List.get(i)).getAaa027());
/* 1225 */             ac20dto.setAac013(((AB02DTO)ab02List.get(i)).getAac013());
/* 1226 */             ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/* 1227 */             ac20dto.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/* 1228 */             ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/* 1229 */             list1.add(ac20dto);
/* 1230 */             relationdto.setAc20(list1);
/*      */ 
/*      */             
/* 1233 */             eventDto.setAaz309("AC22");
/* 1234 */             Long aaz308_ac22 = null;
/*      */             try {
/* 1236 */               aaz308_ac22 = 
/* 1237 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 1238 */             } catch (Exception e) {
/* 1239 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 1241 */             Ac22 ac22 = new Ac22();
/* 1242 */             ac22.setAaz308(aaz308_ac22);
/* 1243 */             ac22.setAaz159(((AB02DTO)ab02List.get(i)).getAaz159());
/* 1244 */             ac22.setAaa027(((AB02DTO)ab02List.get(i)).getAaa027());
/* 1245 */             ac22.setAaz001(dto.getAaz001_1());
/* 1246 */             ac22.setAac001(dto.getAac001());
/* 1247 */             ac22.setAae140(((AB02DTO)ab02List.get(i)).getAae140());
/* 1248 */             ac22.setEzd001(((AB02DTO)ab02List.get(i)).getEzd001());
/* 1249 */             ac22.setEac066(dto.getEac066());
/* 1250 */             ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1251 */             ac22.setAac050(dto.getAac050());
/* 1252 */             ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(i)).getAaz289()));
/* 1253 */             ac22.setAab033(((AB02DTO)ab02List.get(i)).getAab033());
/* 1254 */             ac22.setAic020(Double.valueOf(0.0D));
/* 1255 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1256 */             ac22.setAae036(HBUtil.getSysdate());
/* 1257 */             ac22.setAae011(name);
/* 1258 */             sess.save(ac22);
/*      */           } 
/*      */         } 
/* 1261 */         insurance.Relation(relationdto, dto.getEac066_2());
/* 1262 */         eventDto.setAaz309("AC30");
/* 1263 */         Long aaz308_ac30 = null;
/*      */         try {
/* 1265 */           aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1266 */         } catch (Exception e) {
/* 1267 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */         } 
/* 1269 */         ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 1270 */         PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/* 1271 */         Ac30 ac30 = new Ac30();
/* 1272 */         ac30.setAaz308(aaz308_ac30);
/* 1273 */         ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 1274 */         ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 1275 */         ac30.setAae160(dto.getAae160());
/* 1276 */         ac30.setAae036(HBUtil.getSysdate());
/* 1277 */         ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1278 */         sess.save(ac30);
/* 1279 */         if (dto_old.getAac013() == null || !dto_old.getAac013().equals(dto.getAac013_2())) {
/* 1280 */           Ac31 ac31 = new Ac31();
/* 1281 */           ac31.setAae122("AAC013");
/* 1282 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1283 */           ac31.setAae123(dto_old.getAac013());
/* 1284 */           ac31.setAae124(dto.getAac013_2());
/* 1285 */           ac31.setAaz308(aaz308_ac30);
/* 1286 */           sess.save(ac31);
/*      */         } 
/* 1288 */         if (dto_old.getEac125() == null || !dto_old.getEac125().equals(dto.getEac125())) {
/* 1289 */           Ac31 ac31 = new Ac31();
/* 1290 */           ac31.setAae122("EAC125");
/* 1291 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1292 */           ac31.setAae123(dto_old.getEac125());
/* 1293 */           ac31.setAae124(dto.getEac125());
/* 1294 */           ac31.setAaz308(aaz308_ac30);
/* 1295 */           sess.save(ac31);
/*      */         } 
/* 1297 */         if (dto_old.getAab301() == null || !dto_old.getAab301().equals(dto.getAab301())) {
/* 1298 */           Ac31 ac31 = new Ac31();
/* 1299 */           ac31.setAae122("AAB301");
/* 1300 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1301 */           ac31.setAae123(dto_old.getAab301());
/* 1302 */           ac31.setAae124(dto.getAab301());
/* 1303 */           ac31.setAaz308(aaz308_ac30);
/* 1304 */           sess.save(ac31);
/*      */         } 
/* 1306 */         if (dto_old.getEab030() == null || !dto_old.getEab030().equals(dto.getEab030())) {
/* 1307 */           Ac31 ac31 = new Ac31();
/* 1308 */           ac31.setAae122("EAB030");
/* 1309 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1310 */           ac31.setAae123(dto_old.getEab030());
/* 1311 */           ac31.setAae124(dto.getEab030());
/* 1312 */           ac31.setAaz308(aaz308_ac30);
/* 1313 */           sess.save(ac31);
/*      */         } 
/* 1315 */         if (dto_old.getEab009() == null || !dto_old.getEab009().equals(dto.getEab009())) {
/* 1316 */           Ac31 ac31 = new Ac31();
/* 1317 */           ac31.setAae122("EAB009");
/* 1318 */           ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1319 */           ac31.setAae123(dto_old.getEab009());
/* 1320 */           ac31.setAae124(dto.getEab009());
/* 1321 */           ac31.setAaz308(aaz308_ac30);
/* 1322 */           sess.save(ac31);
/*      */         } 
/*      */       } else {
/* 1325 */         ShuXingAlterBS bs = new ShuXingAlterBS();
/* 1326 */         IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 1327 */         for (int i = 0; i < ac01List.size(); i++) {
/* 1328 */           String aae135 = ((AC01DTO)dto.getAc01List().get(i)).getAae135();
/* 1329 */           String aac003 = ((AC01DTO)dto.getAc01List().get(i)).getAac003();
/* 1330 */           List<Ac01> ac01InfoList = bs.findAc01(aae135);
/* 1331 */           if (ac01InfoList == null) {
/* 1332 */             eventDto.setAaz309("AC17");
/* 1333 */             Long aaz308_ac17 = null;
/*      */             try {
/* 1335 */               aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1336 */             } catch (Exception e) {
/* 1337 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 1339 */             Ac17 ac17 = new Ac17();
/* 1340 */             ac17.setAac003(aac003);
/* 1341 */             ac17.setAae135(aae135);
/* 1342 */             Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/* 1343 */             ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/* 1344 */             ac17.setAaa084("1");
/* 1345 */             ac17.setAac001(aac001);
/* 1346 */             ac17.setAaz308(aaz308_ac17);
/* 1347 */             ac17.setAac007(((AC01DTO)ac01List.get(i)).getAac007());
/* 1348 */             ac17.setAaa029("1");
/* 1349 */             ac17.setAac005("01");
/* 1350 */             ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((AC01DTO)ac01List.get(i)).getAae135())));
/* 1351 */             String time = idCardManageBS.getBirthdayFromIdCard(((AC01DTO)ac01List.get(i)).getAae135());
/* 1352 */             String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/* 1353 */             ac17.setAac006(Long.valueOf(time2));
/* 1354 */             ac17.setAac012(dto.getAac012());
/* 1355 */             ac17.setAae147("1");
/* 1356 */             ac17.setAac028("1");
/* 1357 */             ac17.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/* 1358 */             ac17.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/* 1359 */             ac17.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/* 1360 */             if (!((AC01DTO)ac01List.get(i)).getAac009().equals("") && ((AC01DTO)ac01List.get(i)).getAac009() != null) {
/* 1361 */               ac17.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/*      */             } else {
/* 1363 */               ac17.setAac009("11");
/*      */             } 
/* 1365 */             if (!((AC01DTO)ac01List.get(i)).getEac101().equals("") && ((AC01DTO)ac01List.get(i)).getEac101() != null) {
/* 1366 */               ac17.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/*      */             }
/* 1368 */             if (!((AC01DTO)ac01List.get(i)).getAae006().equals("") && ((AC01DTO)ac01List.get(i)).getAae006() != null) {
/* 1369 */               ac17.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*      */             }
/* 1371 */             sess.save(ac17);
/*      */             
/* 1373 */             for (int j = 0; j < ab02List.size(); j++) {
/* 1374 */               Ac02DTO ac02dto = new Ac02DTO();
/* 1375 */               ac02dto.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1376 */               ac02dto.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1377 */               ac02dto.setAac001(aac001);
/* 1378 */               ac02dto.setAic001(Long.valueOf(0L));
/* 1379 */               ac02dto.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/* 1380 */               list.add(ac02dto);
/* 1381 */               relationdto.setAc02(list);
/*      */ 
/*      */               
/* 1384 */               eventDto.setAaz309("AC21");
/* 1385 */               Long aaz308 = null;
/*      */               try {
/* 1387 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1388 */               } catch (Exception e) {
/* 1389 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/* 1391 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1392 */               Ac21 ac21 = new Ac21();
/* 1393 */               ac21.setAaz159(aaz159);
/* 1394 */               ac21.setAaz308(aaz308);
/* 1395 */               ac21.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1396 */               ac21.setAac001(aac001);
/* 1397 */               ac21.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1398 */               ac21.setAac050(dto.getAac050());
/* 1399 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1400 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 1401 */               ac21.setAic001(Long.valueOf(0L));
/* 1402 */               ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 1403 */               ac21.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/* 1404 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 1405 */               ac21.setAae036(HBUtil.getSysdate());
/* 1406 */               ac21.setAae011(name);
/* 1407 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1408 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/* 1410 */               sess.save(ac21);
/*      */ 
/*      */               
/* 1413 */               eventDto.setAaz309("AC22");
/* 1414 */               Long aaz308_ac22 = null;
/*      */               try {
/* 1416 */                 aaz308_ac22 = 
/* 1417 */                   BusinessLogBS.initializeBusEvent(eventDto);
/* 1418 */               } catch (Exception e) {
/* 1419 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/* 1421 */               Ac22 ac22 = new Ac22();
/* 1422 */               ac22.setAaz308(aaz308_ac22);
/* 1423 */               ac22.setAaz159(aaz159);
/* 1424 */               ac22.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1425 */               ac22.setAaz001(dto.getAaz001_1());
/* 1426 */               ac22.setAac001(aac001);
/* 1427 */               ac22.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1428 */               ac22.setEzd001(((AB02DTO)ab02List.get(j)).getEzd001());
/* 1429 */               ac22.setEac066(dto.getEac066_2());
/* 1430 */               ac22.setAac050(dto.getAac050());
/* 1431 */               ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1432 */               ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/* 1433 */               ac22.setAic020(Double.valueOf(0.0D));
/* 1434 */               ac22.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/* 1435 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1436 */               ac22.setAae036(HBUtil.getSysdate());
/* 1437 */               ac22.setAae011(name);
/* 1438 */               sess.save(ac22);
/*      */             } 
/* 1440 */             insurance.Relation(relationdto, dto.getEac066_2());
/*      */             
/* 1442 */             eventDto.setAaz309("AC30");
/* 1443 */             Long aaz308_ac30 = null;
/*      */             try {
/* 1445 */               aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1446 */             } catch (Exception e) {
/* 1447 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 1449 */             Ac30 ac30 = new Ac30();
/* 1450 */             ac30.setAaz308(aaz308_ac30);
/* 1451 */             ac30.setAac001(aac001);
/* 1452 */             ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 1453 */             ac30.setAae160(dto.getAae160());
/* 1454 */             ac30.setAae036(HBUtil.getSysdate());
/* 1455 */             ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1456 */             sess.save(ac30);
/* 1457 */             Ac31 ac31 = new Ac31();
/* 1458 */             ac31.setAae122("EAC125");
/* 1459 */             ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 1460 */             ac31.setAae124(dto.getEac125());
/* 1461 */             ac31.setAaz308(aaz308_ac30);
/* 1462 */             sess.save(ac31);
/*      */           }
/*      */           else {
/*      */             
/* 1466 */             CheckInsureBS checkbs = new CheckInsureBS();
/* 1467 */             for (int j = 0; j < ab02List.size(); j++) {
/* 1468 */               int flag1 = checkbs.checkBZDPersonInsure(((AB02DTO)ab02List.get(j)).getAae140(), ((Ac01)ac01InfoList.get(0)).getAac001(), ((AB02DTO)ab02List.get(j)).getAaz289(), ((AB02DTO)ab02List.get(j)).getEzd001());
/* 1469 */               if (flag1 == 2) {
/*      */ 
/*      */                 
/* 1472 */                 Ac02DTO ac02dto = new Ac02DTO();
/* 1473 */                 ac02dto.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1474 */                 ac02dto.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1475 */                 ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1476 */                 ac02dto.setAic001(Long.valueOf(0L));
/* 1477 */                 ac02dto.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/* 1478 */                 list.add(ac02dto);
/* 1479 */                 relationdto.setAc02(list);
/*      */ 
/*      */                 
/* 1482 */                 eventDto.setAaz309("AC21");
/* 1483 */                 Long aaz308 = null;
/*      */                 try {
/* 1485 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1486 */                 } catch (Exception e) {
/* 1487 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/* 1489 */                 Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1490 */                 Ac21 ac21 = new Ac21();
/* 1491 */                 ac21.setAaz159(aaz159);
/* 1492 */                 ac21.setAaz308(aaz308);
/* 1493 */                 ac21.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1494 */                 ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1495 */                 ac21.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1496 */                 ac21.setAac050(dto.getAac050());
/* 1497 */                 ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1498 */                 ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/* 1499 */                 ac21.setAic001(Long.valueOf(0L));
/* 1500 */                 ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/* 1501 */                 ac21.setEac086(((AB02DTO)ab02List.get(j)).getEac086());
/* 1502 */                 ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/* 1503 */                 ac21.setAae036(HBUtil.getSysdate());
/* 1504 */                 ac21.setAae011(name);
/* 1505 */                 if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1506 */                   throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                 }
/* 1508 */                 sess.save(ac21);
/*      */ 
/*      */                 
/* 1511 */                 eventDto.setAaz309("AC22");
/* 1512 */                 Long aaz308_ac22 = null;
/*      */                 try {
/* 1514 */                   aaz308_ac22 = 
/* 1515 */                     BusinessLogBS.initializeBusEvent(eventDto);
/* 1516 */                 } catch (Exception e) {
/* 1517 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/* 1519 */                 Ac22 ac22 = new Ac22();
/* 1520 */                 ac22.setAaz308(aaz308_ac22);
/* 1521 */                 ac22.setAaz159(aaz159);
/* 1522 */                 ac22.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1523 */                 ac22.setAaz001(dto.getAaz001_1());
/* 1524 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1525 */                 ac22.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1526 */                 ac22.setEzd001(((AB02DTO)ab02List.get(j)).getEzd001());
/* 1527 */                 ac22.setEac066(dto.getEac066_2());
/* 1528 */                 ac22.setAac050(dto.getAac050());
/* 1529 */                 ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1530 */                 ac22.setAic020(Double.valueOf(0.0D));
/* 1531 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/* 1532 */                 ac22.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/* 1533 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1534 */                 ac22.setAae036(HBUtil.getSysdate());
/* 1535 */                 ac22.setAae011(name);
/* 1536 */                 sess.save(ac22);
/* 1537 */               } else if (flag1 == 1) {
/* 1538 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 1539 */                 ac20dto.setAaz159(((AB02DTO)ab02List.get(j)).getAaz159());
/* 1540 */                 ac20dto.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1541 */                 ac20dto.setAaz001(dto.getAaz001_1());
/* 1542 */                 ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1543 */                 ac20dto.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1544 */                 ac20dto.setEzd001(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1545 */                 ac20dto.setAac013(((AB02DTO)ab02List.get(j)).getAac013());
/* 1546 */                 ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/* 1547 */                 ac20dto.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/* 1548 */                 ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/* 1549 */                 list1.add(ac20dto);
/* 1550 */                 relationdto.setAc20(list1);
/*      */ 
/*      */                 
/* 1553 */                 eventDto.setAaz309("AC22");
/* 1554 */                 Long aaz308_ac22 = null;
/*      */                 try {
/* 1556 */                   aaz308_ac22 = 
/* 1557 */                     BusinessLogBS.initializeBusEvent(eventDto);
/* 1558 */                 } catch (Exception e) {
/* 1559 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/* 1561 */                 Ac22 ac22 = new Ac22();
/* 1562 */                 ac22.setAaz308(aaz308_ac22);
/* 1563 */                 ac22.setAaz159(((AB02DTO)ab02List.get(j)).getAaz159());
/* 1564 */                 ac22.setAaa027(((AB02DTO)ab02List.get(j)).getAaa027());
/* 1565 */                 ac22.setAaz001(dto.getAaz001_1());
/* 1566 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1567 */                 ac22.setAae140(((AB02DTO)ab02List.get(j)).getAae140());
/* 1568 */                 ac22.setEzd001(((AB02DTO)ab02List.get(j)).getEzd001());
/* 1569 */                 ac22.setEac066(dto.getEac066_2());
/* 1570 */                 ac22.setAac050(dto.getAac050());
/* 1571 */                 ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/* 1572 */                 ac22.setAic020(Double.valueOf(0.0D));
/* 1573 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02List.get(j)).getAaz289()));
/* 1574 */                 ac22.setAab033(((AB02DTO)ab02List.get(j)).getAab033());
/* 1575 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1576 */                 ac22.setAae036(HBUtil.getSysdate());
/* 1577 */                 ac22.setAae011(name);
/* 1578 */                 sess.save(ac22);
/*      */               } 
/*      */             } 
/*      */             
/* 1582 */             insurance.Relation(relationdto, dto.getEac066_2());
/* 1583 */             PeopertyDTO ssdto = new PeopertyDTO();
/* 1584 */             ssdto.setAac013(dto.getAac013());
/* 1585 */             ssdto.setEac125(dto.getEac125());
/* 1586 */             ssdto.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/* 1587 */             ssdto.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/* 1588 */             ssdto.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/* 1589 */             ssdto.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/* 1590 */             ssdto.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/* 1591 */             ssdto.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*      */             
/* 1593 */             eventDto.setAaz309("AC30");
/* 1594 */             Long aaz308_ac30 = null;
/*      */             try {
/* 1596 */               aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1597 */             } catch (Exception e) {
/* 1598 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 1600 */             Long aaz308_final = aaz308_ac30;
/* 1601 */             ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 1602 */             PeopertyDTO dto_old = sxbs.getPeopertyDTO1(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1603 */             List<Ac31> ac31Lst = null;
/*      */             try {
/* 1605 */               ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/* 1606 */                   ssdto, Ac31.class, 
/* 1607 */                   (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             }
/* 1625 */             catch (Exception e) {
/* 1626 */               throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */             } 
/* 1628 */             Ac30 ac30 = new Ac30();
/* 1629 */             ac30.setAaz308(aaz308_ac30);
/* 1630 */             ac30.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1631 */             ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/* 1632 */             ac30.setAae160(dto.getAae160());
/* 1633 */             ac30.setAae036(HBUtil.getSysdate());
/* 1634 */             ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1635 */             sess.save(ac30);
/*      */             
/* 1637 */             for (int l = 0; l < ac31Lst.size(); l++) {
/* 1638 */               Ac31 ac31 = ac31Lst.get(l);
/* 1639 */               if (ac31.getAaz205() != null)
/*      */               {
/*      */                 
/* 1642 */                 sess.save(ac31);
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/* 1649 */     return null;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\InsureTakeLandEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
