/*      */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.CollectRuleDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac56;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CheckInsureBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.entity.Aa50;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.ICN10;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insuresynthesize.TakeLandDTO;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*      */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.List;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Hibernate;
/*      */ import org.hibernate.Query;
/*      */ import org.hibernate.SQLQuery;
/*      */ import org.hibernate.type.Type;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class JBnewpeopleBS
/*      */   extends BSSupport
/*      */ {
/*      */   public Object save(TakeLandDTO dto) throws AppException {
/*   64 */     HBSession sess = HBUtil.getHBSession();
/*   65 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*   66 */     SysCal syscal = new SysCal();
/*   67 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*   68 */     eventDto.setAaz002(dto.getAaz002());
/*   69 */     List<AC01DTO> ac01List = dto.getAc01List();
/*   70 */     List<AB02DTO> ab02List = dto.getAb02List();
/*   71 */     List<AB02DTO> list3Lst = dto.getList3List();
/*   72 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*   73 */     List<Ac20DTO> list1 = new ArrayList<Ac20DTO>();
/*   74 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*   75 */     InsuranceRelation insurance = new InsuranceRelation();
/*      */     
/*   77 */     if (ac01List == null || ac01List.isEmpty()) {
/*   78 */       for (int i = 0; i < list3Lst.size(); i++) {
/*      */         
/*   80 */         int flag = 0;
/*      */         
/*   82 */         HBSession session = HBUtil.getHBSession();
/*   83 */         Query query = session.createQuery("from Ac02 where aac001=:aac001 and aae140=:aae140 and aac008='1' ");
/*   84 */         query.setLong("aac001", dto.getAac001().longValue());
/*   85 */         query.setString("aae140", ((AB02DTO)list3Lst.get(i)).getAae140());
/*   86 */         List<Ac02> ac02List = query.list();
/*   87 */         if (ac02List != null && !ac02List.isEmpty()) {
/*   88 */           flag = 1;
/*      */         }
/*      */ 
/*      */         
/*   92 */         if (flag == 0) {
/*   93 */           Ac02DTO ac02dto = new Ac02DTO();
/*   94 */           ac02dto.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*   95 */           ac02dto.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*   96 */           ac02dto.setAac001(dto.getAac001());
/*   97 */           ac02dto.setAic001(Long.valueOf(0L));
/*   98 */           ac02dto.setEac086(((AB02DTO)list3Lst.get(i)).getEac086());
/*   99 */           list.add(ac02dto);
/*  100 */           relationdto.setAc02(list);
/*      */ 
/*      */           
/*  103 */           eventDto.setAaz309("AC21");
/*  104 */           Long aaz308 = null;
/*      */           try {
/*  106 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  107 */           } catch (Exception e) {
/*  108 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  110 */           Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  111 */           Ac21 ac21 = new Ac21();
/*  112 */           ac21.setAaz159(aaz159);
/*  113 */           ac21.setAaz308(aaz308);
/*  114 */           ac21.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  115 */           ac21.setAac001(dto.getAac001());
/*  116 */           ac21.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  117 */           ac21.setAac050(dto.getAac050());
/*  118 */           ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  119 */           ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  120 */           ac21.setAic001(Long.valueOf(0L));
/*  121 */           ac21.setAac033(Long.valueOf(Long.valueOf(dto.getAae035().longValue()).longValue() * 100L + 1L));
/*  122 */           ac21.setEac086(((AB02DTO)list3Lst.get(i)).getEac086());
/*  123 */           ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  124 */           ac21.setAae036(HBUtil.getSysdate());
/*  125 */           ac21.setAae011(name);
/*  126 */           ac21.setAae002(syscal.getOpym());
/*  127 */           if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  128 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */           }
/*  130 */           sess.save(ac21);
/*      */ 
/*      */           
/*  133 */           eventDto.setAaz309("AC22");
/*  134 */           Long aaz308_ac22 = null;
/*      */           try {
/*  136 */             aaz308_ac22 = 
/*  137 */               BusinessLogBS.initializeBusEvent(eventDto);
/*  138 */           } catch (Exception e) {
/*  139 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  141 */           Ac22 ac22 = new Ac22();
/*  142 */           ac22.setAaz308(aaz308_ac22);
/*  143 */           ac22.setAaz159(aaz159);
/*  144 */           ac22.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  145 */           ac22.setAaz001(dto.getAaz001_1());
/*  146 */           ac22.setAac001(dto.getAac001());
/*  147 */           ac22.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  148 */           ac22.setEzd001(((AB02DTO)list3Lst.get(i)).getEzd001());
/*  149 */           ac22.setEac066(dto.getEac066_1());
/*  150 */           ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  151 */           ac22.setAac050(dto.getAac050());
/*  152 */           ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(i)).getAaz289()));
/*  153 */           ac22.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/*  154 */           ac22.setAic020(((AB02DTO)list3Lst.get(i)).getAic020());
/*  155 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  156 */           ac22.setAae036(HBUtil.getSysdate());
/*  157 */           ac22.setAae011(name);
/*  158 */           ac22.setAac013(dto.gethkxz());
/*  159 */           ac22.setAae002(syscal.getOpym());
/*  160 */           ac22.setEaz132("1");
/*  161 */           sess.save(ac22);
/*      */           
/*  163 */           if (((AB02DTO)list3Lst.get(i)).getAae140().equalsIgnoreCase("12")) {
/*  164 */             Ac56 ac56 = new Ac56();
/*  165 */             ac56.setAaz002(dto.getAaz002());
/*  166 */             ac56.setAaz308(aaz308_ac22);
/*      */             
/*  168 */             ac56.setAae002(syscal.getOpym());
/*  169 */             ac56.setAae011(name);
/*  170 */             ac56.setAae036(HBUtil.getSysdate());
/*  171 */             ac56.setFlag("0");
/*  172 */             sess.save(ac56);
/*      */           } 
/*  174 */         } else if (flag == 1) {
/*  175 */           Ac20DTO ac20dto = new Ac20DTO();
/*  176 */           ac20dto.setAaz159(((AB02DTO)list3Lst.get(i)).getAaz159());
/*  177 */           ac20dto.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  178 */           ac20dto.setAaz001(dto.getAaz001_1());
/*  179 */           ac20dto.setAac001(dto.getAac001());
/*  180 */           ac20dto.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  181 */           ac20dto.setEzd001(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  182 */           ac20dto.setAac013(((AB02DTO)list3Lst.get(i)).getAac013());
/*  183 */           ac20dto.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(i)).getAaz289()));
/*  184 */           ac20dto.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/*  185 */           ac20dto.setAic020(Double.valueOf(String.valueOf(0)));
/*  186 */           list1.add(ac20dto);
/*  187 */           relationdto.setAc20(list1);
/*      */ 
/*      */           
/*  190 */           eventDto.setAaz309("AC22");
/*  191 */           Long aaz308_ac22 = null;
/*      */           try {
/*  193 */             aaz308_ac22 = 
/*  194 */               BusinessLogBS.initializeBusEvent(eventDto);
/*  195 */           } catch (Exception e) {
/*  196 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */           } 
/*  198 */           Ac22 ac22 = new Ac22();
/*  199 */           ac22.setAaz308(aaz308_ac22);
/*  200 */           ac22.setAaz159(((AB02DTO)list3Lst.get(i)).getAaz159());
/*      */ 
/*      */           
/*  203 */           if (getHighgradeCount(dto.getAac001()) > 0) {
/*  204 */             ac22.setAaz159(Long.valueOf(HBUtil.getSequence("SQ_AAZ159")));
/*      */           }
/*      */ 
/*      */           
/*  208 */           ac22.setAaa027(((AB02DTO)list3Lst.get(i)).getAaa027());
/*  209 */           ac22.setAaz001(dto.getAaz001_1());
/*  210 */           ac22.setAac001(dto.getAac001());
/*  211 */           ac22.setAae140(((AB02DTO)list3Lst.get(i)).getAae140());
/*  212 */           ac22.setEzd001(((AB02DTO)list3Lst.get(i)).getEzd001());
/*  213 */           ac22.setEac066(dto.getEac066());
/*  214 */           ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  215 */           ac22.setAac050(dto.getAac050());
/*  216 */           ac22.setAaz289(Long.valueOf(((AB02DTO)list3Lst.get(i)).getAaz289()));
/*  217 */           ac22.setAab033(((AB02DTO)list3Lst.get(i)).getAab033());
/*  218 */           ac22.setAic020(Double.valueOf(0.0D));
/*  219 */           ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  220 */           ac22.setAae036(HBUtil.getSysdate());
/*  221 */           ac22.setAae011(name);
/*  222 */           ac22.setAac013(dto.gethkxz());
/*  223 */           sess.save(ac22);
/*      */           
/*  225 */           if (((AB02DTO)list3Lst.get(i)).getAae140().equalsIgnoreCase("12")) {
/*  226 */             Ac56 ac56 = new Ac56();
/*  227 */             ac56.setAaz002(dto.getAaz002());
/*  228 */             ac56.setAaz308(aaz308_ac22);
/*  229 */             ac56.setAae002(syscal.getOpym());
/*  230 */             ac56.setAae011(name);
/*  231 */             ac56.setAae036(HBUtil.getSysdate());
/*  232 */             ac56.setFlag("0");
/*  233 */             sess.save(ac56);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  238 */       insurance.Relation(relationdto, dto.getEac066_1());
/*      */ 
/*      */ 
/*      */       
/*  242 */       eventDto.setAaz309("AC30");
/*  243 */       Long aaz308_ac30 = null;
/*      */       try {
/*  245 */         aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  246 */       } catch (Exception e) {
/*  247 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */       } 
/*  249 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/*  250 */       PeopertyDTO dto_old = sxbs.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/*  251 */       Ac30 ac30 = new Ac30();
/*  252 */       ac30.setAaz308(aaz308_ac30);
/*  253 */       ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/*  254 */       ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  255 */       ac30.setAae160(dto.getAae160());
/*  256 */       ac30.setAae036(HBUtil.getSysdate());
/*  257 */       ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  258 */       sess.save(ac30);
/*  259 */       if (dto_old.getAac013() == null || !dto_old.getAac013().equals(dto.gethkxz())) {
/*  260 */         Ac31 ac31 = new Ac31();
/*  261 */         ac31.setAae122("AAC013");
/*  262 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  263 */         ac31.setAae123(dto_old.getAac013());
/*  264 */         ac31.setAae124(dto.gethkxz());
/*  265 */         ac31.setAaz308(aaz308_ac30);
/*  266 */         sess.save(ac31);
/*      */       } 
/*  268 */       if (dto_old.getEac148() == null || !dto_old.getEac148().equals(dto.getEac148())) {
/*  269 */         Ac31 ac31 = new Ac31();
/*  270 */         ac31.setAae122("EAC148");
/*  271 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  272 */         ac31.setAae123(dto_old.getEac148());
/*  273 */         ac31.setAae124(dto.getEac148());
/*  274 */         ac31.setAaz308(aaz308_ac30);
/*  275 */         sess.save(ac31);
/*      */       } 
/*  277 */       if (dto_old.getAab301() == null || !dto_old.getAab301().equals(dto.getAab301())) {
/*  278 */         Ac31 ac31 = new Ac31();
/*  279 */         ac31.setAae122("AAB301");
/*  280 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  281 */         ac31.setAae123(dto_old.getAab301());
/*  282 */         ac31.setAae124(dto.getAab301());
/*  283 */         ac31.setAaz308(aaz308_ac30);
/*  284 */         sess.save(ac31);
/*      */       } 
/*  286 */       if (dto_old.getEab030() == null || !dto_old.getEab030().equals(dto.getEab030())) {
/*  287 */         Ac31 ac31 = new Ac31();
/*  288 */         ac31.setAae122("EAB030");
/*  289 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  290 */         ac31.setAae123(dto_old.getEab030());
/*  291 */         ac31.setAae124(dto.getEab030());
/*  292 */         ac31.setAaz308(aaz308_ac30);
/*  293 */         sess.save(ac31);
/*      */       } 
/*  295 */       if (dto_old.getEab009() == null || !dto_old.getEab009().equals(dto.getEab009())) {
/*  296 */         Ac31 ac31 = new Ac31();
/*  297 */         ac31.setAae122("EAB009");
/*  298 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  299 */         ac31.setAae123(dto_old.getEab009());
/*  300 */         ac31.setAae124(dto.getEab009());
/*  301 */         ac31.setAaz308(aaz308_ac30);
/*  302 */         sess.save(ac31);
/*      */       } 
/*  304 */       if (dto.getAae006() != null && dto.getAae006() != "" && (
/*  305 */         dto_old.getAae006() == null || !dto_old.getAae006().equals(dto.getAae006()))) {
/*  306 */         Ac31 ac31 = new Ac31();
/*  307 */         ac31.setAae122("AAE006");
/*  308 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  309 */         ac31.setAae123(dto_old.getAae006());
/*  310 */         ac31.setAae124(dto.getAae006());
/*  311 */         ac31.setAaz308(aaz308_ac30);
/*  312 */         sess.save(ac31);
/*      */       } 
/*  314 */       if (dto.getEac101() != null && dto.getEac101() != "" && (
/*  315 */         dto_old.getEac101() == null || !dto_old.getEac101().equals(dto.getEac101()))) {
/*  316 */         Ac31 ac31 = new Ac31();
/*  317 */         ac31.setAae122("EAC101");
/*  318 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  319 */         ac31.setAae123(dto_old.getEac101());
/*  320 */         ac31.setAae124(dto.getEac101());
/*  321 */         ac31.setAaz308(aaz308_ac30);
/*  322 */         sess.save(ac31);
/*      */       } 
/*  324 */       if (dto.getEac068() != null && dto.getEac068() != "" && (
/*  325 */         dto_old.getEac068() == null || !dto_old.getEac068().equals(dto.getEac068()))) {
/*  326 */         Ac31 ac31 = new Ac31();
/*  327 */         ac31.setAae122("EAC068");
/*  328 */         ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  329 */         ac31.setAae123(dto_old.getEac068());
/*  330 */         ac31.setAae124(dto.getEac068());
/*  331 */         ac31.setAaz308(aaz308_ac30);
/*  332 */         sess.save(ac31);
/*      */       } 
/*      */     } else {
/*      */       
/*  336 */       ShuXingAlterBS bs = new ShuXingAlterBS();
/*  337 */       IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  338 */       JSONArray jAc01 = JSONArray.fromObject(dto.getAc01Data());
/*  339 */       for (int i = 0; i < jAc01.size(); i++) {
/*  340 */         boolean checked; JSONObject jo = jAc01.getJSONObject(i);
/*      */         
/*  342 */         if (jo.containsKey("check")) {
/*  343 */           checked = jo.getBoolean("check");
/*      */         } else {
/*  345 */           checked = false;
/*      */         } 
/*  347 */         if (checked) {
/*  348 */           String aae135 = ((AC01DTO)dto.getAc01List().get(i)).getAae135();
/*  349 */           String aac003 = ((AC01DTO)dto.getAc01List().get(i)).getAac003();
/*  350 */           List<Ac01> ac01InfoList = bs.findAc01(aae135);
/*  351 */           if (ac01InfoList == null) {
/*  352 */             eventDto.setAaz309("AC17");
/*  353 */             Long aaz308_ac17 = null;
/*      */             try {
/*  355 */               aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  356 */             } catch (Exception e) {
/*  357 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  359 */             Ac17 ac17 = new Ac17();
/*  360 */             ac17.setAac003(aac003);
/*  361 */             ac17.setAae135(aae135);
/*  362 */             Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  363 */             ac17.setEac001(HBUtil.getSequence("SQ_EAC001"));
/*  364 */             ac17.setAaa084("1");
/*  365 */             ac17.setAac001(aac001);
/*  366 */             ac17.setAaz308(aaz308_ac17);
/*  367 */             ac17.setAac007(DateUtil.sysDateToNum());
/*  368 */             ac17.setAaa029("1");
/*  369 */             ac17.setAac005("01");
/*  370 */             ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((AC01DTO)ac01List.get(i)).getAae135())));
/*  371 */             String time = idCardManageBS.getBirthdayFromIdCard(((AC01DTO)ac01List.get(i)).getAae135());
/*  372 */             String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  373 */             ac17.setAac006(Long.valueOf(time2));
/*      */             
/*  375 */             ac17.setAae147("1");
/*  376 */             ac17.setAac028("0");
/*  377 */             ac17.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/*  378 */             ac17.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*  379 */             ac17.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/*  380 */             ac17.setAae005(((AC01DTO)ac01List.get(i)).getAae005());
/*  381 */             ac17.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*  382 */             ac17.setEac068(jo.getString("eac068"));
/*  383 */             if (!jo.getString("aac009").equals("") && jo.getString("aac009") != null) {
/*  384 */               ac17.setAac009(jo.getString("aac009"));
/*      */             } else {
/*  386 */               ac17.setAac009("11");
/*      */             } 
/*      */             
/*  389 */             if (!((AC01DTO)ac01List.get(i)).getEac101().equals("") && ((AC01DTO)ac01List.get(i)).getEac101() != null) {
/*  390 */               ac17.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/*      */             }
/*  392 */             if (!((AC01DTO)ac01List.get(i)).getAae006().equals("") && ((AC01DTO)ac01List.get(i)).getAae006() != null) {
/*  393 */               ac17.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*      */             }
/*  395 */             sess.save(ac17);
/*      */ 
/*      */ 
/*      */             
/*  399 */             for (int j = 0; j < 2; j++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  415 */               Ac02DTO ac02dto = new Ac02DTO();
/*  416 */               if (j == 0)
/*  417 */               { ac02dto.setAae140("12"); }
/*  418 */               else { ac02dto.setAae140("17"); }
/*  419 */                ac02dto.setAaa027("330400");
/*  420 */               ac02dto.setAac001(aac001);
/*  421 */               ac02dto.setAic001(Long.valueOf(0L));
/*  422 */               ac02dto.setEac086("1");
/*  423 */               list.add(ac02dto);
/*  424 */               relationdto.setAc02(list);
/*      */ 
/*      */               
/*  427 */               eventDto.setAaz309("AC21");
/*  428 */               Long aaz308 = null;
/*      */               try {
/*  430 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  431 */               } catch (Exception e) {
/*  432 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  434 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  435 */               Ac21 ac21 = new Ac21();
/*  436 */               ac21.setAaz159(aaz159);
/*  437 */               ac21.setAaz308(aaz308);
/*  438 */               ac21.setAaa027("330400");
/*  439 */               ac21.setAac001(aac001);
/*  440 */               if (j == 0)
/*  441 */               { ac21.setAae140("12"); }
/*  442 */               else { ac21.setAae140("17"); }
/*      */               
/*  444 */               ac21.setAac050(dto.getAac050());
/*  445 */               ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  446 */               ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  447 */               ac21.setAic001(Long.valueOf(0L));
/*  448 */               ac21.setAac033(Long.valueOf(Long.valueOf(dto.getAae035().longValue()).longValue() * 100L + 1L));
/*  449 */               ac21.setEac086("1");
/*  450 */               ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  451 */               ac21.setAae036(HBUtil.getSysdate());
/*  452 */               ac21.setAae011(name);
/*  453 */               if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  454 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  456 */               ac21.setAae002(syscal.getOpym());
/*  457 */               sess.save(ac21);
/*      */ 
/*      */               
/*  460 */               eventDto.setAaz309("AC22");
/*  461 */               Long aaz308_ac22 = null;
/*      */               try {
/*  463 */                 aaz308_ac22 = 
/*  464 */                   BusinessLogBS.initializeBusEvent(eventDto);
/*  465 */               } catch (Exception e) {
/*  466 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*      */               
/*  469 */               Ac22 ac22 = new Ac22();
/*  470 */               ac22.setAaz308(aaz308_ac22);
/*  471 */               ac22.setAaz159(aaz159);
/*  472 */               ac22.setAaa027("330400");
/*  473 */               UnitsPublicBS BS = new UnitsPublicBS();
/*      */               
/*  475 */               ac22.setAaz001(BS.getUnitsId(jo.getString("aab001")));
/*  476 */               ac22.setAac001(aac001);
/*  477 */               if (j == 0)
/*  478 */               { ac22.setAae140("12"); }
/*  479 */               else { ac22.setAae140("17"); }
/*  480 */                ac22.setEzd001("00");
/*  481 */               ac22.setEac066(dto.getEac066_1());
/*  482 */               ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  483 */               ac22.setAac050(dto.getAac050());
/*  484 */               if (jo.getString("aaz289").equals("1201") && j != 1) {
/*  485 */                 ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*  486 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(jo.getString("aaz289")), syscal.getOpym());
/*  487 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*      */               
/*  490 */               if (jo.getString("aaz289").equals("1202") && j != 1) {
/*  491 */                 ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*  492 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(jo.getString("aaz289")), syscal.getOpym());
/*  493 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*  495 */               if (jo.getString("aaz289").equals("1203") && j != 1) {
/*  496 */                 ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*  497 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(jo.getString("aaz289")), syscal.getOpym());
/*  498 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*  500 */               if (jo.getString("aaz289").equals("1204") && j != 1) {
/*  501 */                 ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*  502 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(jo.getString("aaz289")), syscal.getOpym());
/*  503 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*  505 */               if (jo.getString("aaz289").equals("1201") && j == 1 && jo.getString("aac009").equals("11")) {
/*  506 */                 ac22.setAaz289(Long.valueOf(1701L));
/*  507 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1701L), syscal.getOpym());
/*  508 */                 ac22.setAic020(ruledto.getAae180_lower());
/*  509 */               } else if (jo.getString("aaz289").equals("1201") && j == 1 && jo.getString("aac009").equals("21")) {
/*  510 */                 ac22.setAaz289(Long.valueOf(1701L));
/*  511 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1701L), syscal.getOpym());
/*  512 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*      */               
/*  515 */               if (jo.getString("aaz289").equals("1202") && j == 1 && jo.getString("aac013").equals("2")) {
/*  516 */                 ac22.setAaz289(Long.valueOf(1702L));
/*  517 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1702L), syscal.getOpym());
/*  518 */                 ac22.setAic020(ruledto.getAae180_lower());
/*  519 */               } else if (jo.getString("aaz289").equals("1202") && j == 1 && jo.getString("aac013").equals("3")) {
/*  520 */                 ac22.setAaz289(Long.valueOf(1701L));
/*  521 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1701L), syscal.getOpym());
/*  522 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*  524 */               if (jo.getString("aaz289").equals("1203") && j == 1 && jo.getString("aac013").equals("2")) {
/*  525 */                 ac22.setAaz289(Long.valueOf(1703L));
/*  526 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1703L), syscal.getOpym());
/*  527 */                 ac22.setAic020(ruledto.getAae180_lower());
/*  528 */               } else if (jo.getString("aaz289").equals("1202") && j == 1 && jo.getString("aac013").equals("3")) {
/*  529 */                 ac22.setAaz289(Long.valueOf(1701L));
/*  530 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1701L), syscal.getOpym());
/*  531 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*  533 */               if (jo.getString("aaz289").equals("1204") && j == 1 && jo.getString("aac013").equals("2")) {
/*  534 */                 ac22.setAaz289(Long.valueOf(1704L));
/*  535 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1704L), syscal.getOpym());
/*  536 */                 ac22.setAic020(ruledto.getAae180_lower());
/*  537 */               } else if (jo.getString("aaz289").equals("1204") && j == 1 && jo.getString("aac013").equals("3")) {
/*  538 */                 ac22.setAaz289(Long.valueOf(1704L));
/*  539 */                 CollectRuleDTO ruledto = BS.getAic020ByPayBaseControl(Long.valueOf(1704L), syscal.getOpym());
/*  540 */                 ac22.setAic020(ruledto.getAae180_lower());
/*      */               } 
/*      */ 
/*      */ 
/*      */               
/*  545 */               if (j == 0)
/*  546 */               { ac22.setAab033("1"); }
/*  547 */               else { ac22.setAab033("7"); }
/*      */               
/*  549 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  550 */               ac22.setAae036(HBUtil.getSysdate());
/*  551 */               ac22.setAae011(name);
/*  552 */               ac22.setAac013(dto.gethkxz());
/*  553 */               ac22.setAae002(syscal.getOpym());
/*  554 */               sess.save(ac22);
/*      */               
/*  556 */               if (j == 1) {
/*  557 */                 Ac56 ac56 = new Ac56();
/*  558 */                 ac56.setAaz002(dto.getAaz002());
/*  559 */                 ac56.setAaz308(aaz308_ac22);
/*      */                 
/*  561 */                 ac56.setAae002(syscal.getOpym());
/*  562 */                 ac56.setAae011(name);
/*  563 */                 ac56.setAae036(HBUtil.getSysdate());
/*  564 */                 ac56.setFlag("0");
/*  565 */                 sess.save(ac56);
/*      */                 
/*  567 */                 eventDto.setAaz309("AC30");
/*  568 */                 Long long_ = null;
/*      */                 try {
/*  570 */                   long_ = BusinessLogBS.initializeBusEvent(eventDto);
/*  571 */                 } catch (Exception e) {
/*  572 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  574 */                 ShuXingAlterBS shuXingAlterBS = new ShuXingAlterBS();
/*  575 */                 PeopertyDTO dto_old = shuXingAlterBS.getPeopertyDTO1(Long.valueOf(dto.getAac001().longValue()));
/*  576 */                 Ac30 ac301 = new Ac30();
/*  577 */                 ac301.setAaz308(long_);
/*  578 */                 ac301.setAac001(Long.valueOf(dto.getAac001().longValue()));
/*  579 */                 ac301.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  580 */                 ac301.setAae160(dto.getAae160());
/*  581 */                 ac301.setAae036(HBUtil.getSysdate());
/*  582 */                 ac301.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  583 */                 sess.save(ac301);
/*  584 */                 if (dto_old.getAac013() == null || !dto_old.getAac013().equals(dto.gethkxz())) {
/*  585 */                   Ac31 ac311 = new Ac31();
/*  586 */                   ac311.setAae122("AAC013");
/*  587 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  588 */                   ac311.setAae123(dto_old.getAac013());
/*  589 */                   ac311.setAae124(dto.gethkxz());
/*  590 */                   ac311.setAaz308(long_);
/*  591 */                   sess.save(ac311);
/*      */                 } 
/*  593 */                 if (dto_old.getEac148() == null || !dto_old.getEac148().equals(dto.getEac148())) {
/*  594 */                   Ac31 ac311 = new Ac31();
/*  595 */                   ac311.setAae122("EAC148");
/*  596 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  597 */                   ac311.setAae123(dto_old.getEac148());
/*  598 */                   ac311.setAae124(dto.getEac148());
/*  599 */                   ac311.setAaz308(long_);
/*  600 */                   sess.save(ac311);
/*      */                 } 
/*  602 */                 if (dto_old.getAab301() == null || !dto_old.getAab301().equals(dto.getAab301())) {
/*  603 */                   Ac31 ac311 = new Ac31();
/*  604 */                   ac311.setAae122("AAB301");
/*  605 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  606 */                   ac311.setAae123(dto_old.getAab301());
/*  607 */                   ac311.setAae124(dto.getAab301());
/*  608 */                   ac311.setAaz308(long_);
/*  609 */                   sess.save(ac311);
/*      */                 } 
/*  611 */                 if (dto_old.getEab030() == null || !dto_old.getEab030().equals(dto.getEab030())) {
/*  612 */                   Ac31 ac311 = new Ac31();
/*  613 */                   ac311.setAae122("EAB030");
/*  614 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  615 */                   ac311.setAae123(dto_old.getEab030());
/*  616 */                   ac311.setAae124(dto.getEab030());
/*  617 */                   ac311.setAaz308(long_);
/*  618 */                   sess.save(ac311);
/*      */                 } 
/*  620 */                 if (dto_old.getEab009() == null || !dto_old.getEab009().equals(dto.getEab009())) {
/*  621 */                   Ac31 ac311 = new Ac31();
/*  622 */                   ac311.setAae122("EAB009");
/*  623 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  624 */                   ac311.setAae123(dto_old.getEab009());
/*  625 */                   ac311.setAae124(dto.getEab009());
/*  626 */                   ac311.setAaz308(long_);
/*  627 */                   sess.save(ac311);
/*      */                 } 
/*  629 */                 if (dto.getAae006() != null && dto.getAae006() != "" && (
/*  630 */                   dto_old.getAae006() == null || !dto_old.getAae006().equals(dto.getAae006()))) {
/*  631 */                   Ac31 ac311 = new Ac31();
/*  632 */                   ac311.setAae122("AAE006");
/*  633 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  634 */                   ac311.setAae123(dto_old.getAae006());
/*  635 */                   ac311.setAae124(dto.getAae006());
/*  636 */                   ac311.setAaz308(long_);
/*  637 */                   sess.save(ac311);
/*      */                 } 
/*  639 */                 if (dto.getEac101() != null && dto.getEac101() != "" && (
/*  640 */                   dto_old.getEac101() == null || !dto_old.getEac101().equals(dto.getEac101()))) {
/*  641 */                   Ac31 ac311 = new Ac31();
/*  642 */                   ac311.setAae122("EAC101");
/*  643 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  644 */                   ac311.setAae123(dto_old.getEac101());
/*  645 */                   ac311.setAae124(dto.getEac101());
/*  646 */                   ac311.setAaz308(long_);
/*  647 */                   sess.save(ac311);
/*      */                 } 
/*  649 */                 if (dto.getEac068() != null && dto.getEac068() != "" && (
/*  650 */                   dto_old.getEac068() == null || !dto_old.getEac068().equals(dto.getEac068()))) {
/*  651 */                   Ac31 ac311 = new Ac31();
/*  652 */                   ac311.setAae122("EAC068");
/*  653 */                   ac311.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  654 */                   ac311.setAae123(dto_old.getEac068());
/*  655 */                   ac311.setAae124(dto.getEac068());
/*  656 */                   ac311.setAaz308(long_);
/*  657 */                   sess.save(ac311);
/*      */                 } 
/*      */               } 
/*      */             } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  719 */             insurance.Relation(relationdto, dto.getEac066_1());
/*      */             
/*  721 */             eventDto.setAaz309("AC30");
/*  722 */             Long aaz308_ac30 = null;
/*      */             try {
/*  724 */               aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  725 */             } catch (Exception e) {
/*  726 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  728 */             Ac30 ac30 = new Ac30();
/*  729 */             ac30.setAaz308(aaz308_ac30);
/*  730 */             ac30.setAac001(aac001);
/*  731 */             ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  732 */             ac30.setAae160(dto.getAae160());
/*  733 */             ac30.setAae036(HBUtil.getSysdate());
/*  734 */             ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  735 */             sess.save(ac30);
/*  736 */             Ac31 ac31 = new Ac31();
/*  737 */             ac31.setAae122("EAC148");
/*  738 */             ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/*  739 */             ac31.setAae124(dto.getEac148());
/*  740 */             ac31.setAaz308(aaz308_ac30);
/*  741 */             sess.save(ac31);
/*      */           
/*      */           }
/*      */           else {
/*      */             
/*  746 */             CheckInsureBS checkbs = new CheckInsureBS();
/*  747 */             boolean flag0 = checkbs.checkInsure(((Ac01)ac01InfoList.get(0)).getAac001());
/*  748 */             if (flag0) {
/*  749 */               for (int j = 0; j < 2; j++) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*  765 */                 Ac02DTO ac02dto = new Ac02DTO();
/*  766 */                 if (j == 0)
/*  767 */                 { ac02dto.setAae140("12"); }
/*  768 */                 else { ac02dto.setAae140("17"); }
/*  769 */                  ac02dto.setAaa027("330400");
/*  770 */                 ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  771 */                 ac02dto.setAic001(Long.valueOf(0L));
/*  772 */                 ac02dto.setEac086("1");
/*  773 */                 list.add(ac02dto);
/*  774 */                 relationdto.setAc02(list);
/*      */ 
/*      */                 
/*  777 */                 eventDto.setAaz309("AC21");
/*  778 */                 Long aaz308 = null;
/*      */                 try {
/*  780 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  781 */                 } catch (Exception e) {
/*  782 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  784 */                 Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  785 */                 Ac21 ac21 = new Ac21();
/*  786 */                 ac21.setAaz159(aaz159);
/*  787 */                 ac21.setAaz308(aaz308);
/*  788 */                 ac21.setAaa027("330400");
/*  789 */                 ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  790 */                 if (j == 0)
/*  791 */                 { ac21.setAae140("12"); }
/*  792 */                 else { ac21.setAae140("17"); }
/*      */                 
/*  794 */                 ac21.setAac050(dto.getAac050());
/*  795 */                 ac21.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  796 */                 ac21.setAab050(Long.valueOf(dto.getAae035().longValue()));
/*  797 */                 ac21.setAic001(Long.valueOf(0L));
/*  798 */                 ac21.setAac033(Long.valueOf(dto.getAae035().longValue()));
/*  799 */                 ac21.setEac086("1");
/*  800 */                 ac21.setAae206(Long.valueOf(dto.getAae035().toString().substring(0, 6)));
/*  801 */                 ac21.setAae036(HBUtil.getSysdate());
/*  802 */                 ac21.setAae011(name);
/*  803 */                 if (Long.valueOf(dto.getAae035().longValue()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  804 */                   throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                 }
/*  806 */                 ac21.setAae002(syscal.getOpym());
/*  807 */                 ac21.setEaz132("1");
/*  808 */                 sess.save(ac21);
/*      */ 
/*      */                 
/*  811 */                 eventDto.setAaz309("AC22");
/*  812 */                 Long aaz308_ac22 = null;
/*      */                 try {
/*  814 */                   aaz308_ac22 = 
/*  815 */                     BusinessLogBS.initializeBusEvent(eventDto);
/*  816 */                 } catch (Exception e) {
/*  817 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  819 */                 Ac22 ac22 = new Ac22();
/*  820 */                 ac22.setAaz308(aaz308_ac22);
/*  821 */                 ac22.setAaz159(aaz159);
/*  822 */                 ac22.setAaa027("330400");
/*  823 */                 UnitsPublicBS BS = new UnitsPublicBS();
/*  824 */                 ac22.setAaz001(BS.getUnitsId(jo.getString("aab001")));
/*  825 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  826 */                 if (j == 0)
/*  827 */                 { ac22.setAae140("12"); }
/*  828 */                 else { ac22.setAae140("17"); }
/*  829 */                  ac22.setEzd001("00");
/*  830 */                 ac22.setEac066(dto.getEac066_1());
/*  831 */                 ac22.setAae030(Long.valueOf(dto.getAae035().longValue()));
/*  832 */                 ac22.setAac050(dto.getAac050());
/*  833 */                 if (jo.getString("aaz289").equals("1201") && j != 1) {
/*  834 */                   ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*      */                 }
/*      */                 
/*  837 */                 if (jo.getString("aaz289").equals("1202") && j != 1) {
/*  838 */                   ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*      */                 }
/*  840 */                 if (jo.getString("aaz289").equals("1203") && j != 1) {
/*  841 */                   ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*      */                 }
/*  843 */                 if (jo.getString("aaz289").equals("1204") && j != 1) {
/*  844 */                   ac22.setAaz289(Long.valueOf(jo.getString("aaz289")));
/*      */                 }
/*  846 */                 if (jo.getString("aaz289").equals("1201") && j == 1 && jo.getString("aac013").equals("2")) {
/*  847 */                   ac22.setAaz289(Long.valueOf(1701L));
/*  848 */                 } else if (jo.getString("aaz289").equals("1201") && j == 1 && jo.getString("aac013").equals("3")) {
/*  849 */                   ac22.setAaz289(Long.valueOf(1701L));
/*      */                 } 
/*      */                 
/*  852 */                 if (jo.getString("aaz289").equals("1202") && j == 1 && jo.getString("aac013").equals("2")) {
/*  853 */                   ac22.setAaz289(Long.valueOf(1702L));
/*  854 */                 } else if (jo.getString("aaz289").equals("1202") && j == 1 && jo.getString("aac013").equals("3")) {
/*  855 */                   ac22.setAaz289(Long.valueOf(1701L));
/*      */                 } 
/*  857 */                 if (jo.getString("aaz289").equals("1203") && j == 1 && jo.getString("aac013").equals("2")) {
/*  858 */                   ac22.setAaz289(Long.valueOf(1703L));
/*  859 */                 } else if (jo.getString("aaz289").equals("1202") && j == 1 && jo.getString("aac013").equals("3")) {
/*  860 */                   ac22.setAaz289(Long.valueOf(1701L));
/*      */                 } 
/*  862 */                 if (jo.getString("aaz289").equals("1204") && j == 1 && jo.getString("aac013").equals("2")) {
/*  863 */                   ac22.setAaz289(Long.valueOf(1703L));
/*  864 */                 } else if (jo.getString("aaz289").equals("1204") && j == 1 && jo.getString("aac013").equals("3")) {
/*  865 */                   ac22.setAaz289(Long.valueOf(1704L));
/*      */                 } 
/*      */ 
/*      */ 
/*      */                 
/*  870 */                 if (j == 0)
/*  871 */                 { ac22.setAab033("1"); }
/*  872 */                 else { ac22.setAab033("7"); }
/*  873 */                  ac22.setAic020(Double.valueOf(0.0D));
/*  874 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  875 */                 ac22.setAae036(HBUtil.getSysdate());
/*  876 */                 ac22.setAae011(name);
/*  877 */                 ac22.setAac013(jo.getString("aac013"));
/*  878 */                 ac22.setAae002(syscal.getOpym());
/*  879 */                 sess.save(ac22);
/*      */                 
/*  881 */                 if (j == 1) {
/*  882 */                   Ac56 ac56 = new Ac56();
/*  883 */                   ac56.setAaz002(dto.getAaz002());
/*  884 */                   ac56.setAaz308(aaz308_ac22);
/*      */                   
/*  886 */                   ac56.setAae002(syscal.getOpym());
/*  887 */                   ac56.setAae011(name);
/*  888 */                   ac56.setAae036(HBUtil.getSysdate());
/*  889 */                   ac56.setFlag("0");
/*  890 */                   sess.save(ac56);
/*      */                 } 
/*      */               } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  951 */               insurance.Relation(relationdto, dto.getEac066_1());
/*  952 */               PeopertyDTO ssdto = new PeopertyDTO();
/*  953 */               ssdto.setEac148(dto.getEac148());
/*  954 */               ssdto.setAae006(((AC01DTO)ac01List.get(i)).getAae006());
/*  955 */               ssdto.setEac101(((AC01DTO)ac01List.get(i)).getEac101());
/*  956 */               ssdto.setAac009(((AC01DTO)ac01List.get(i)).getAac009());
/*  957 */               ssdto.setAab301(((AC01DTO)ac01List.get(i)).getAab301());
/*  958 */               ssdto.setEab030(((AC01DTO)ac01List.get(i)).getEab030());
/*  959 */               ssdto.setEab009(((AC01DTO)ac01List.get(i)).getEab009());
/*  960 */               ssdto.setAac013(((AC01DTO)ac01List.get(i)).getAac013());
/*  961 */               ssdto.setEac068(((AC01DTO)ac01List.get(i)).getEac068());
/*  962 */               eventDto.setAaz309("AC30");
/*  963 */               Long aaz308_ac30 = null;
/*      */               try {
/*  965 */                 aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/*  966 */               } catch (Exception e) {
/*  967 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  969 */               Long aaz308_final = aaz308_ac30;
/*  970 */               ShuXingAlterBS shuXingAlterBS = new ShuXingAlterBS();
/*  971 */               PeopertyDTO dto_old = shuXingAlterBS.getPeopertyDTO1(((Ac01)ac01InfoList.get(0)).getAac001());
/*  972 */               List<Ac31> ac31Lst = null;
/*      */               try {
/*  974 */                 ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, ssdto, Ac31.class, (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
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
/*  990 */               catch (Exception e) {
/*  991 */                 throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*      */               } 
/*  993 */               Ac30 ac30 = new Ac30();
/*  994 */               ac30.setAaz308(aaz308_ac30);
/*  995 */               ac30.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  996 */               ac30.setAae035(Long.valueOf(dto.getAae035().longValue()));
/*  997 */               ac30.setAae160(dto.getAae160());
/*  998 */               ac30.setAae036(HBUtil.getSysdate());
/*  999 */               ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1000 */               sess.save(ac30);
/*      */               
/* 1002 */               for (int k = 0; k < ac31Lst.size(); k++) {
/* 1003 */                 Ac31 ac31 = ac31Lst.get(k);
/* 1004 */                 if (ac31.getAaz205() != null)
/*      */                 {
/*      */                   
/* 1007 */                   sess.save(ac31);
/*      */                 }
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/* 1014 */       sess.flush();
/*      */       
/* 1016 */       ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 1017 */       PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/* 1018 */       Query query = sess.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 1019 */       query.setLong("aaz002", dto.getAaz002().longValue());
/* 1020 */       List<Aa50> listAa50 = query.list();
/* 1021 */       for (int l = 0; l < listAa50.size(); l++) {
/* 1022 */         Aa50 aa50 = listAa50.get(l);
/* 1023 */         if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 1024 */           eventbs.load1(aa50.getAaz308());
/* 1025 */           eventbs.audit1();
/*      */         } 
/*      */       } 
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1545 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<FindJBPeopleDTO> queryJBMaster(FindJBPeopleDTO qemDTO) throws AppException {
/* 1556 */     String sql = new String();
/*      */ 
/*      */     
/* 1559 */     Long aaz002_s = Long.valueOf(0L);
/* 1560 */     HBSession sess = HBUtil.getHBSession();
/* 1561 */     if (!qemDTO.getaae036_str().equals("")) {
/* 1562 */       sql = String.valueOf(sql) + " and to_char(c.aae036,'yyyymmdd')>=" + 
/* 1563 */         DateUtil.strDateToNum(qemDTO.getaae036_str()).toString();
/*      */     }
/* 1565 */     if (!qemDTO.getaae036_end().equals("")) {
/* 1566 */       sql = String.valueOf(sql) + " and to_char(c.aae036,'yyyymmdd')<=" + 
/* 1567 */         DateUtil.strDateToNum(qemDTO.getaae036_end()).toString();
/*      */     }
/* 1569 */     sql = "from Ac56 a,Operationaudit o,SbdsUserlog s,Ac22 c,Ac01 d where s.functionid='6fa274bfb85e7ce540b9b6eaa408526e' and eae024='0' and a.aaz308=c.aaz308  and c.aac001=d.aac001 and o.opseno=s.opseno and a.flag='0' and o.seno=a.aaz002 and o.seno=a.aaz002" + sql;
/*      */     
/* 1571 */     List<?> queryList = sess.createQuery(sql).list();
/* 1572 */     if (queryList.isEmpty()) {
/* 1573 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*      */     }
/* 1575 */     List<FindJBPeopleDTO> dtolst = new ArrayList<FindJBPeopleDTO>();
/*      */     
/* 1577 */     for (int i = 0; i < queryList.size(); i++) {
/* 1578 */       FindJBPeopleDTO emDTO = new FindJBPeopleDTO();
/* 1579 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/* 1580 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/* 1581 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/* 1582 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/* 1583 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1589 */       dtolst.add(emDTO);
/*      */     } 
/* 1591 */     return dtolst;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<FindJBPeopleDTO> getJBdjcx(Long aac001) throws AppException {
/* 1596 */     HBSession sess = HBUtil.getHBSession();
/* 1597 */     String sql = new String();
/* 1598 */     List<FindJBPeopleDTO> dtoLst = new ArrayList<FindJBPeopleDTO>();
/* 1599 */     sql = "from Ac56 a,Operationaudit o,SbdsUserlog s,Ac22 c,Ac01 d where s.functionid='6fa274bfb85e7ce540b9b6eaa408526e' and eae024='0' and a.aaz308=c.aaz308  and c.aac001=d.aac001 and o.opseno=s.opseno and a.flag='0' and o.seno=a.aaz002 and o.seno=a.aaz002 and d.aac001= " + aac001;
/* 1600 */     List<?> queryList = sess.createQuery(sql).list();
/* 1601 */     if (queryList != null && !queryList.isEmpty()) {
/* 1602 */       for (int i = 0; i < queryList.size(); i++) {
/* 1603 */         FindJBPeopleDTO dto = new FindJBPeopleDTO();
/* 1604 */         CopyIgnoreProperty.copy(queryList.get(i), dto);
/* 1605 */         dtoLst.add(dto);
/*      */       } 
/*      */     }
/*      */     
/* 1609 */     return dtoLst;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getHighgrade(Long aac001) throws AppException {
/* 1620 */     HBSession session = HBUtil.getHBSession();
/* 1621 */     String hql = "from ICN10 where aac001 = ?";
/* 1622 */     Query query = session.createQuery(hql);
/* 1623 */     query.setLong(0, aac001.longValue());
/* 1624 */     List<ICN10> ICN10List = query.list();
/* 1625 */     if (ICN10List.size() > 0) {
/*      */       
/* 1627 */       ((ICN10)ICN10List.get(0)).setDcbj("2");
/* 1628 */       ((ICN10)ICN10List.get(0)).setBlbj("2");
/* 1629 */       ((ICN10)ICN10List.get(0)).setAae036h(new Date());
/* 1630 */       session.save(ICN10List.get(0));
/* 1631 */       return 1;
/*      */     } 
/* 1633 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getHighgradeCount(Long aac001) throws AppException {
/* 1638 */     HBSession session = HBUtil.getHBSession();
/* 1639 */     String hql = "from ICN10 where aac001 = ?";
/* 1640 */     Query query = session.createQuery(hql);
/* 1641 */     query.setLong(0, aac001.longValue());
/* 1642 */     List<ICN10> ICN10List = query.list();
/* 1643 */     if (ICN10List.size() > 0)
/*      */     {
/* 1645 */       return 1;
/*      */     }
/* 1647 */     return 0;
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
/*      */   public String getPersonType(Long aac001) throws AppException {
/* 1660 */     HBSession session = HBUtil.getHBSession();
/* 1661 */     String hql = "from Ac01 where aac001 = ?";
/* 1662 */     Query query = session.createQuery(hql);
/* 1663 */     query.setLong(0, aac001.longValue());
/* 1664 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/* 1665 */     hql = "select bac150 from bc15 where aac147 = :aac147";
/* 1666 */     SQLQuery sQLQuery = session.createSQLQuery(hql).addScalar("bac150", (Type)Hibernate.STRING);
/* 1667 */     sQLQuery.setString("aac147", ac01.getAae135());
/* 1668 */     List<String> strs = sQLQuery.list();
/* 1669 */     if (strs.size() == 0) {
/* 1670 */       return null;
/*      */     }
/* 1672 */     return strs.get(0);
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
/*      */   public Ac20DTO transferAc02(Ac20DTO dto, String type) throws AppException {
/* 1684 */     if (type == null)
/* 1685 */       return dto; 
/* 1686 */     if (type.equals("E")) {
/* 1687 */       dto.setAac031("2");
/* 1688 */       return dto;
/* 1689 */     }  if (type.equals("G")) {
/* 1690 */       dto.setAac031("1");
/* 1691 */       generateCurrentYearAc43(dto);
/* 1692 */       return dto;
/* 1693 */     }  if (type.equals("H")) {
/* 1694 */       dto.setAac031("2");
/* 1695 */       return dto;
/*      */     } 
/* 1697 */     return dto;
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
/*      */   private void generateCurrentYearAc43(Ac20DTO dto) throws AppException {
/* 1712 */     HBSession session = HBUtil.getHBSession();
/* 1713 */     SysCal syscal = new SysCal();
/*      */     
/* 1715 */     Ac43 ac43 = new Ac43();
/* 1716 */     ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 1717 */     ac43.setEaz058(Long.valueOf(0L));
/* 1718 */     ac43.setEaz035(Long.valueOf(0L));
/* 1719 */     ac43.setAaa027("330400");
/* 1720 */     ac43.setAae002(syscal.getOpym());
/* 1721 */     ac43.setAae003(syscal.getOpym());
/* 1722 */     ac43.setAaa115("1");
/* 1723 */     ac43.setAab033("1");
/* 1724 */     ac43.setAac001(dto.getAac001());
/* 1725 */     ac43.setAaz001(dto.getAaz001());
/* 1726 */     ac43.setAae140(dto.getAae140());
/* 1727 */     ac43.setEac002("0");
/* 1728 */     ac43.setEac003(Long.valueOf(12L));
/* 1729 */     ac43.setAic020(Double.valueOf(dto.getAic020().doubleValue()));
/* 1730 */     ac43.setAae020(Double.valueOf(0.0D));
/* 1731 */     ac43.setAae021(Double.valueOf(0.0D));
/* 1732 */     ac43.setAae022(dto.getAic020());
/* 1733 */     ac43.setAae023(dto.getAic020());
/* 1734 */     ac43.setAae024(Double.valueOf(0.0D));
/* 1735 */     ac43.setAae025(Double.valueOf(0.0D));
/* 1736 */     ac43.setAae026(Double.valueOf(0.0D));
/* 1737 */     ac43.setAae027(Double.valueOf(0.0D));
/* 1738 */     ac43.setAae028(Double.valueOf(0.0D));
/* 1739 */     ac43.setAae029(Double.valueOf(0.0D));
/* 1740 */     ac43.setAae058(dto.getAic020());
/* 1741 */     ac43.setEac066(dto.getEac066());
/* 1742 */     ac43.setAac013(null);
/* 1743 */     ac43.setAaz157(dto.getAaz157());
/* 1744 */     ac43.setAaz159(dto.getAaz159());
/* 1745 */     ac43.setAaz289(dto.getAaz289());
/* 1746 */     ac43.setAae017("0");
/* 1747 */     ac43.setEzd001("00");
/* 1748 */     ac43.setAaz308(dto.getAaz308());
/* 1749 */     ac43.setAae078("0");
/* 1750 */     ac43.setAae300(null);
/* 1751 */     ac43.setAaa121("HG01");
/* 1752 */     ac43.setEaz137(null);
/* 1753 */     session.save(ac43);
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\JBnewpeopleBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
