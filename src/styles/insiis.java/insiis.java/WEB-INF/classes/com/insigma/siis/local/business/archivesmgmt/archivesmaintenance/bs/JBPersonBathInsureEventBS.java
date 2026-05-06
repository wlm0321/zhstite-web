/*      */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.BSSupport;
/*      */ import com.insigma.odin.framework.comm.CodeManager;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*      */ import com.insigma.siis.local.business.accountmanage.bs.AC01DTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonBatchInsureDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CheckInsureBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*      */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*      */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ 
/*      */ public class JBPersonBathInsureEventBS
/*      */   extends BSSupport
/*      */ {
/*      */   private List<Ac05> ac05List;
/*      */   private List<Ac24> ac24List;
/*      */   private List<Ac17> ac17List;
/*      */   
/*      */   public void audit() throws AppException {
/*   48 */     HBSession session = HBUtil.getHBSession();
/*   49 */     Long aaz159 = ((Ac05)this.ac05List.get(0)).getAaz159();
/*   50 */     String eac086_new = ((Ac24)this.ac24List.get(0)).getAae124();
/*   51 */     Query query_ac02 = session.createQuery("from Ac02 a where a.aaz159=:aaz159");
/*   52 */     query_ac02.setLong("aaz159", aaz159.longValue());
/*   53 */     Ac02 ac02 = query_ac02.list().get(0);
/*   54 */     ac02.setEaz132("2");
/*   55 */     ac02.setEac086(eac086_new);
/*   56 */     ac02.setAaz308(((Ac05)this.ac05List.get(0)).getAaz308());
/*   57 */     session.update(ac02);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit1() throws AppException {
/*   66 */     HBSession session = HBUtil.getHBSession();
/*   67 */     Ac17 ac17 = this.ac17List.get(0);
/*   68 */     Ac01 ac01 = new Ac01();
/*   69 */     CopyEventBeanExtends.copy(ac17, ac01);
/*   70 */     session.save(ac01);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void audit2(String akc021) throws AppException {
/*   79 */     HBSession session = HBUtil.getHBSession();
/*   80 */     Ac17 ac17 = this.ac17List.get(0);
/*   81 */     Ac01 ac01 = new Ac01();
/*   82 */     CopyEventBeanExtends.copy(ac17, ac01);
/*   83 */     session.save(ac01);
/*   84 */     if (akc021 != null) {
/*   85 */       Ac10 ac10 = new Ac10();
/*   86 */       ac10.setAac155("AKC021");
/*   87 */       ac10.setAac156(akc021);
/*   88 */       ac10.setAac001(ac17.getAac001());
/*   89 */       ac10.setAaz305(Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/*   90 */       session.save(ac10);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void load1(Long aaz308) throws AppException {
/*  100 */     Query query_ac17 = HBUtil.getHBSession().createQuery(
/*  101 */         "from Ac17 a where a.aaz308=:aaz308");
/*  102 */     query_ac17.setLong("aaz308", aaz308.longValue());
/*  103 */     this.ac17List = query_ac17.list();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void load(Long aaz308) throws AppException {
/*  112 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/*  113 */         "from Ac05 a where a.aaz308=:aaz308");
/*  114 */     query_ac05.setLong("aaz308", aaz308.longValue());
/*  115 */     this.ac05List = query_ac05.list();
/*  116 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/*  117 */         "from Ac24 a where a.aaz308=:aaz308");
/*  118 */     query_ac24.setLong("aaz308", aaz308.longValue());
/*  119 */     this.ac24List = query_ac24.list();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object save(PersonBatchInsureDTO dto) throws AppException {
/*  129 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/*  130 */     UnitsPublicBS payBs = new UnitsPublicBS();
/*  131 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  132 */     CheckInsureBS checkbs = new CheckInsureBS();
/*  133 */     InsuranceRelation insurance = new InsuranceRelation();
/*  134 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*      */     
/*  136 */     HBSession sess = HBUtil.getHBSession();
/*  137 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  138 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  139 */     eventDto.setAaz002(dto.getAaz002());
/*  140 */     List<AC01DTO> ac01Lst = dto.getAc01List();
/*  141 */     for (int i = 0; i < ac01Lst.size(); i++) {
/*  142 */       String aac013 = ((AC01DTO)dto.getAc01List().get(i)).getAac013();
/*  143 */       String aae135 = ((AC01DTO)dto.getAc01List().get(i)).getAae135();
/*  144 */       List<Ac01> ac01InfoList = bs.findAc01(aae135);
/*  145 */       if (ac01InfoList == null) {
/*  146 */         eventDto.setAaz309("AC17");
/*  147 */         Long aaz308_ac17 = null;
/*      */         try {
/*  149 */           aaz308_ac17 = BusinessLogBS.initializeBusEvent(eventDto);
/*  150 */         } catch (Exception e) {
/*  151 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */         } 
/*  153 */         Ac17 ac17 = new Ac17();
/*  154 */         ac17.setAac003(((AC01DTO)ac01Lst.get(i)).getAac003());
/*  155 */         ac17.setAae135(((AC01DTO)ac01Lst.get(i)).getAae135());
/*  156 */         Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  157 */         ac17.setAaa084("1");
/*  158 */         ac17.setAac001(aac001);
/*  159 */         ac17.setAaz308(aaz308_ac17);
/*  160 */         ac17.setAaa029("1");
/*  161 */         ac17.setAac009(((AC01DTO)ac01Lst.get(i)).getAac009());
/*  162 */         ac17.setAac005("01");
/*  163 */         String sysdate = DateUtil.sysDateToNum().toString().substring(6, 8);
/*  164 */         ac17.setAac007(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime() + sysdate));
/*  165 */         ac17.setEac001(HBUtil.getSequence("SQ_AAC001"));
/*  166 */         ac17.setAac004(String.valueOf(idCardManageBS.getSexFromIdCard(((AC01DTO)ac01Lst.get(i)).getAae135())));
/*  167 */         String time = idCardManageBS.getBirthdayFromIdCard(((AC01DTO)ac01Lst.get(i)).getAae135());
/*  168 */         String time2 = String.valueOf(time.substring(0, 4)) + time.substring(5, 7) + time.substring(8, 10);
/*  169 */         ac17.setAac006(Long.valueOf(time2));
/*  170 */         ac17.setAac012(dto.getAac012());
/*  171 */         ac17.setAae147("1");
/*  172 */         ac17.setAac028("1");
/*  173 */         sess.save(ac17);
/*      */         
/*  175 */         List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  176 */         List<AB02DTO> ab02Lst = dto.getAb02List();
/*  177 */         InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*  178 */         for (int j = 0; j < ab02Lst.size(); j++) {
/*  179 */           String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/*  180 */           String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/*  181 */           if (aae140.equals("50")) {
/*  182 */             if (aaz289.equals("5001")) {
/*  183 */               if (aac013.equals("2")) {
/*  184 */                 Ac02DTO ac02dto = new Ac02DTO();
/*  185 */                 ac02dto.setAae140("50");
/*  186 */                 ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  187 */                 ac02dto.setAac001(aac001);
/*  188 */                 ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  189 */                 list.add(ac02dto);
/*  190 */                 relationdto.setAc02(list);
/*  191 */                 eventDto.setAaz309("AC21");
/*  192 */                 Long aaz308 = null;
/*      */                 try {
/*  194 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  195 */                 } catch (Exception e) {
/*  196 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  198 */                 Ac21 ac21 = new Ac21();
/*  199 */                 ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  200 */                 ac21.setAac001(aac001);
/*  201 */                 ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  202 */                 ac21.setAac050(dto.getAac050());
/*  203 */                 ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  204 */                 ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  205 */                 ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  206 */                 ac21.setAic001(Long.valueOf(0L));
/*  207 */                 ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  208 */                 ac21.setEac086("0");
/*  209 */                 ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*  210 */                 Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  211 */                 ac21.setAaz159(aaz159);
/*  212 */                 ac21.setAaz308(aaz308);
/*  213 */                 ac21.setAae036(HBUtil.getSysdate());
/*  214 */                 ac21.setAae011(name);
/*  215 */                 ac21.setEac070(dto.getEac070());
/*  216 */                 if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  217 */                   throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                 }
/*  219 */                 sess.save(ac21);
/*      */                 
/*  221 */                 eventDto.setAaz309("AC22");
/*  222 */                 Long aaz308_ac22 = null;
/*      */                 try {
/*  224 */                   aaz308_ac22 = 
/*  225 */                     BusinessLogBS.initializeBusEvent(eventDto);
/*  226 */                 } catch (Exception e) {
/*  227 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  229 */                 Ac22 ac22 = new Ac22();
/*  230 */                 ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  231 */                 ac22.setAaz001(dto.getAaz001());
/*  232 */                 ac22.setAac001(aac001);
/*  233 */                 ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  234 */                 ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  235 */                 ac22.setEac066(dto.getEac066());
/*  236 */                 ac22.setAac050(dto.getAac050());
/*  237 */                 ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  238 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  239 */                 ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  240 */                 ac22.setAae030(Long.valueOf(dto.getAae030()));
/*  241 */                 Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  242 */                 if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  243 */                   ac22.setAic020(aic020);
/*  244 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  245 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  246 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  247 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                 } 
/*  249 */                 ac22.setAaz308(aaz308_ac22);
/*  250 */                 ac22.setAaz159(aaz159);
/*  251 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  252 */                 ac22.setAae036(HBUtil.getSysdate());
/*  253 */                 ac22.setAae011(name);
/*  254 */                 sess.save(ac22);
/*      */               } 
/*  256 */             } else if (aaz289.equals("5002") && 
/*  257 */               aac013.equals("3")) {
/*  258 */               Ac02DTO ac02dto = new Ac02DTO();
/*  259 */               ac02dto.setAae140("50");
/*  260 */               ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  261 */               ac02dto.setAac001(aac001);
/*  262 */               ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  263 */               list.add(ac02dto);
/*  264 */               relationdto.setAc02(list);
/*  265 */               eventDto.setAaz309("AC21");
/*  266 */               Long aaz308 = null;
/*      */               try {
/*  268 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  269 */               } catch (Exception e) {
/*  270 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  272 */               Ac21 ac21 = new Ac21();
/*  273 */               ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  274 */               ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  275 */               ac21.setAac001(aac001);
/*  276 */               ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  277 */               ac21.setAac050(dto.getAac050());
/*  278 */               ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  279 */               ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  280 */               ac21.setAic001(Long.valueOf(0L));
/*  281 */               ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  282 */               ac21.setEac086("0");
/*  283 */               ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*  284 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  285 */               ac21.setAaz159(aaz159);
/*  286 */               ac21.setAaz308(aaz308);
/*  287 */               ac21.setAae036(HBUtil.getSysdate());
/*  288 */               ac21.setAae011(name);
/*  289 */               ac21.setEac070(dto.getEac070());
/*  290 */               if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  291 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  293 */               sess.save(ac21);
/*      */               
/*  295 */               eventDto.setAaz309("AC22");
/*  296 */               Long aaz308_ac22 = null;
/*      */               try {
/*  298 */                 aaz308_ac22 = 
/*  299 */                   BusinessLogBS.initializeBusEvent(eventDto);
/*  300 */               } catch (Exception e) {
/*  301 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  303 */               Ac22 ac22 = new Ac22();
/*  304 */               ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  305 */               ac22.setAaz001(dto.getAaz001());
/*  306 */               ac22.setAac001(aac001);
/*  307 */               ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  308 */               ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  309 */               ac22.setEac066(dto.getEac066());
/*  310 */               ac22.setAac050(dto.getAac050());
/*  311 */               ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  312 */               ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  313 */               ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  314 */               ac22.setAae030(Long.valueOf(dto.getAae030()));
/*  315 */               Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  316 */               if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  317 */                 ac22.setAic020(aic020);
/*  318 */               } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  319 */                 ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  320 */               } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  321 */                 ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */               } 
/*  323 */               ac22.setAaz308(aaz308_ac22);
/*  324 */               ac22.setAaz159(aaz159);
/*  325 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  326 */               ac22.setAae036(HBUtil.getSysdate());
/*  327 */               ac22.setAae011(name);
/*  328 */               sess.save(ac22);
/*      */             }
/*      */           
/*      */           }
/*  332 */           else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("22")) {
/*  333 */             if (dto.getEac066().equals("30")) {
/*  334 */               Ac02DTO ac02dto = new Ac02DTO();
/*  335 */               ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  336 */               ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  337 */               ac02dto.setAac001(aac001);
/*  338 */               ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  339 */               list.add(ac02dto);
/*  340 */               relationdto.setAc02(list);
/*  341 */               eventDto.setAaz309("AC21");
/*  342 */               Long aaz308 = null;
/*      */               try {
/*  344 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  345 */               } catch (Exception e) {
/*  346 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  348 */               Ac21 ac21 = new Ac21();
/*  349 */               ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  350 */               ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  351 */               ac21.setAac001(aac001);
/*  352 */               ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  353 */               ac21.setAac050(dto.getAac050());
/*  354 */               ac21.setAic001(Long.valueOf(0L));
/*  355 */               if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  356 */                 ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  357 */                 ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  358 */                 ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  359 */                 ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */               } else {
/*  361 */                 ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  362 */                 ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  363 */                 ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  364 */                 ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */               } 
/*  366 */               ac21.setEac086("0");
/*  367 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  368 */               ac21.setAaz159(aaz159);
/*  369 */               ac21.setAaz308(aaz308);
/*  370 */               ac21.setAae036(HBUtil.getSysdate());
/*  371 */               ac21.setAae011(name);
/*  372 */               ac21.setEac070(dto.getEac070());
/*  373 */               if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  374 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  376 */               sess.save(ac21);
/*      */               
/*  378 */               eventDto.setAaz309("AC22");
/*  379 */               Long aaz308_ac22 = null;
/*      */               try {
/*  381 */                 aaz308_ac22 = 
/*  382 */                   BusinessLogBS.initializeBusEvent(eventDto);
/*  383 */               } catch (Exception e) {
/*  384 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  386 */               Ac22 ac22 = new Ac22();
/*  387 */               ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  388 */               ac22.setAaz001(dto.getAaz001());
/*  389 */               ac22.setAac001(aac001);
/*  390 */               ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  391 */               ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  392 */               ac22.setEac066(dto.getEac066());
/*  393 */               ac22.setAac050(dto.getAac050());
/*  394 */               ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  395 */               ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  396 */               ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  397 */               if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  398 */                 ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */               } else {
/*  400 */                 ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */               } 
/*      */               
/*  403 */               Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  404 */               if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  405 */                 ac22.setAic020(aic020);
/*  406 */               } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  407 */                 ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  408 */               } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  409 */                 ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */               } 
/*  411 */               ac22.setAaz308(aaz308_ac22);
/*  412 */               ac22.setAaz159(aaz159);
/*  413 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  414 */               ac22.setAae036(HBUtil.getSysdate());
/*  415 */               ac22.setAae011(name);
/*  416 */               sess.save(ac22);
/*      */             } 
/*      */           } else {
/*  419 */             Ac02DTO ac02dto = new Ac02DTO();
/*  420 */             ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  421 */             ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  422 */             ac02dto.setAac001(aac001);
/*  423 */             ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  424 */             list.add(ac02dto);
/*  425 */             relationdto.setAc02(list);
/*  426 */             eventDto.setAaz309("AC21");
/*  427 */             Long aaz308 = null;
/*      */             try {
/*  429 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  430 */             } catch (Exception e) {
/*  431 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  433 */             Ac21 ac21 = new Ac21();
/*  434 */             ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  435 */             ac21.setAac001(aac001);
/*  436 */             ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  437 */             ac21.setAac050(dto.getAac050());
/*  438 */             ac21.setAic001(Long.valueOf(0L));
/*  439 */             if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  440 */               ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  441 */               ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  442 */               ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  443 */               ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  444 */               ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */             } else {
/*  446 */               ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  447 */               ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  448 */               ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  449 */               ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  450 */               ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */             } 
/*  452 */             ac21.setEac086("0");
/*  453 */             Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  454 */             ac21.setAaz159(aaz159);
/*  455 */             ac21.setAaz308(aaz308);
/*  456 */             ac21.setAae036(HBUtil.getSysdate());
/*  457 */             ac21.setAae011(name);
/*  458 */             if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  459 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */             }
/*  461 */             ac21.setEac070(dto.getEac070());
/*  462 */             sess.save(ac21);
/*      */             
/*  464 */             eventDto.setAaz309("AC22");
/*  465 */             Long aaz308_ac22 = null;
/*      */             try {
/*  467 */               aaz308_ac22 = 
/*  468 */                 BusinessLogBS.initializeBusEvent(eventDto);
/*  469 */             } catch (Exception e) {
/*  470 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/*  472 */             Ac22 ac22 = new Ac22();
/*  473 */             ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  474 */             ac22.setAaz001(dto.getAaz001());
/*  475 */             ac22.setAac001(aac001);
/*  476 */             ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  477 */             ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  478 */             ac22.setEac066(dto.getEac066());
/*  479 */             ac22.setAac050(dto.getAac050());
/*  480 */             ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  481 */             ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  482 */             ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  483 */             if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  484 */               ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */             } else {
/*  486 */               ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */             } 
/*      */             
/*  489 */             Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  490 */             if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  491 */               ac22.setAic020(aic020);
/*  492 */             } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  493 */               ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  494 */             } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  495 */               ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */             } 
/*  497 */             ac22.setAaz308(aaz308_ac22);
/*  498 */             ac22.setAaz159(aaz159);
/*  499 */             ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  500 */             ac22.setAae036(HBUtil.getSysdate());
/*  501 */             ac22.setAae011(name);
/*  502 */             sess.save(ac22);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/*  507 */         insurance.Relation(relationdto, dto.getEac066());
/*      */       }
/*      */       else {
/*      */         
/*  511 */         InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/*  512 */         List<AB02DTO> ab02Lst = dto.getAb02List();
/*      */         
/*  514 */         for (int j = 0; j < dto.getAb02List().size(); j++) {
/*  515 */           List<Ac02> ac02InfoList = bs.findAc02(((Ac01)ac01InfoList.get(0)).getAac001(), ((AB02DTO)dto.getAb02List().get(j)).getAae140());
/*  516 */           List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  517 */           List<Ac20DTO> list1 = new ArrayList<Ac20DTO>();
/*  518 */           if (ac02InfoList == null) {
/*  519 */             String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/*  520 */             String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/*  521 */             if (aae140.equals("50")) {
/*  522 */               if (aaz289.equals("5001")) {
/*  523 */                 if (aac013.equals("2")) {
/*  524 */                   Ac02DTO ac02dto = new Ac02DTO();
/*  525 */                   ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  526 */                   ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  527 */                   ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  528 */                   ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  529 */                   list.add(ac02dto);
/*  530 */                   relationdto.setAc02(list);
/*      */                   
/*  532 */                   eventDto.setAaz309("AC21");
/*  533 */                   Long aaz308 = null;
/*      */                   try {
/*  535 */                     aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  536 */                   } catch (Exception e) {
/*  537 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/*  539 */                   Ac21 ac21 = new Ac21();
/*  540 */                   ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  541 */                   ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  542 */                   ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  543 */                   ac21.setAac050(dto.getAac050());
/*  544 */                   ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  545 */                   ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  546 */                   ac21.setAic001(Long.valueOf(0L));
/*  547 */                   ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  548 */                   ac21.setEac086("0");
/*  549 */                   ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*  550 */                   Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  551 */                   ac21.setAaz159(aaz159);
/*  552 */                   ac21.setAaz308(aaz308);
/*  553 */                   ac21.setAae036(HBUtil.getSysdate());
/*  554 */                   ac21.setAae011(name);
/*  555 */                   if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  556 */                     throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                   }
/*  558 */                   ac21.setEac070(dto.getEac070());
/*  559 */                   sess.save(ac21);
/*      */                   
/*  561 */                   eventDto.setAaz309("AC22");
/*  562 */                   Long aaz308_ac22 = null;
/*      */                   try {
/*  564 */                     aaz308_ac22 = 
/*  565 */                       BusinessLogBS.initializeBusEvent(eventDto);
/*  566 */                   } catch (Exception e) {
/*  567 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/*  569 */                   Ac22 ac22 = new Ac22();
/*  570 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  571 */                   ac22.setAaz001(dto.getAaz001());
/*  572 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  573 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  574 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  575 */                   ac22.setEac066(dto.getEac066());
/*  576 */                   ac22.setAac050(dto.getAac050());
/*  577 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  578 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  579 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  580 */                   ac22.setAae030(Long.valueOf(dto.getAae030()));
/*  581 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  582 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  583 */                     ac22.setAic020(aic020);
/*  584 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  585 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  586 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  587 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/*  589 */                   ac22.setAaz308(aaz308_ac22);
/*  590 */                   ac22.setAaz159(aaz159);
/*  591 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  592 */                   ac22.setAae036(HBUtil.getSysdate());
/*  593 */                   ac22.setAae011(name);
/*  594 */                   sess.save(ac22);
/*      */                 } 
/*  596 */               } else if (aaz289.equals("5002") && 
/*  597 */                 aac013.equals("3")) {
/*  598 */                 Ac02DTO ac02dto = new Ac02DTO();
/*  599 */                 ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  600 */                 ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  601 */                 ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  602 */                 ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  603 */                 list.add(ac02dto);
/*  604 */                 relationdto.setAc02(list);
/*      */                 
/*  606 */                 eventDto.setAaz309("AC21");
/*  607 */                 Long aaz308 = null;
/*      */                 try {
/*  609 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  610 */                 } catch (Exception e) {
/*  611 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  613 */                 Ac21 ac21 = new Ac21();
/*  614 */                 ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  615 */                 ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  616 */                 ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  617 */                 ac21.setAac050(dto.getAac050());
/*  618 */                 ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  619 */                 ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  620 */                 ac21.setAic001(Long.valueOf(0L));
/*  621 */                 ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  622 */                 ac21.setEac086("0");
/*  623 */                 ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*  624 */                 Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  625 */                 ac21.setAaz159(aaz159);
/*  626 */                 ac21.setAaz308(aaz308);
/*  627 */                 ac21.setAae036(HBUtil.getSysdate());
/*  628 */                 ac21.setAae011(name);
/*  629 */                 if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  630 */                   throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                 }
/*  632 */                 ac21.setEac070(dto.getEac070());
/*  633 */                 sess.save(ac21);
/*      */                 
/*  635 */                 eventDto.setAaz309("AC22");
/*  636 */                 Long aaz308_ac22 = null;
/*      */                 try {
/*  638 */                   aaz308_ac22 = 
/*  639 */                     BusinessLogBS.initializeBusEvent(eventDto);
/*  640 */                 } catch (Exception e) {
/*  641 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  643 */                 Ac22 ac22 = new Ac22();
/*  644 */                 ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  645 */                 ac22.setAaz001(dto.getAaz001());
/*  646 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  647 */                 ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  648 */                 ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  649 */                 ac22.setEac066(dto.getEac066());
/*  650 */                 ac22.setAac050(dto.getAac050());
/*  651 */                 ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  652 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  653 */                 ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  654 */                 ac22.setAae030(Long.valueOf(dto.getAae030()));
/*  655 */                 Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  656 */                 if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  657 */                   ac22.setAic020(aic020);
/*  658 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  659 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  660 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  661 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                 } 
/*  663 */                 ac22.setAaz308(aaz308_ac22);
/*  664 */                 ac22.setAaz159(aaz159);
/*  665 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  666 */                 ac22.setAae036(HBUtil.getSysdate());
/*  667 */                 ac22.setAae011(name);
/*  668 */                 sess.save(ac22);
/*      */               }
/*      */             
/*      */             }
/*  672 */             else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("22")) {
/*  673 */               if (dto.getEac066().equals("30")) {
/*  674 */                 Ac02DTO ac02dto = new Ac02DTO();
/*  675 */                 ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  676 */                 ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  677 */                 ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  678 */                 ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  679 */                 list.add(ac02dto);
/*  680 */                 relationdto.setAc02(list);
/*      */                 
/*  682 */                 eventDto.setAaz309("AC21");
/*  683 */                 Long aaz308 = null;
/*      */                 try {
/*  685 */                   aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  686 */                 } catch (Exception e) {
/*  687 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  689 */                 Ac21 ac21 = new Ac21();
/*  690 */                 ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  691 */                 ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  692 */                 ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  693 */                 ac21.setAac050(dto.getAac050());
/*  694 */                 if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  695 */                   ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  696 */                   ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  697 */                   ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  698 */                   ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                 } else {
/*  700 */                   ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  701 */                   ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  702 */                   ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  703 */                   ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                 } 
/*      */                 
/*  706 */                 ac21.setAic001(Long.valueOf(0L));
/*  707 */                 ac21.setEac086("0");
/*  708 */                 Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  709 */                 ac21.setAaz159(aaz159);
/*  710 */                 ac21.setAaz308(aaz308);
/*  711 */                 ac21.setAae036(HBUtil.getSysdate());
/*  712 */                 ac21.setAae011(name);
/*  713 */                 if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  714 */                   throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                 }
/*  716 */                 ac21.setEac070(dto.getEac070());
/*  717 */                 sess.save(ac21);
/*      */                 
/*  719 */                 eventDto.setAaz309("AC22");
/*  720 */                 Long aaz308_ac22 = null;
/*      */                 try {
/*  722 */                   aaz308_ac22 = 
/*  723 */                     BusinessLogBS.initializeBusEvent(eventDto);
/*  724 */                 } catch (Exception e) {
/*  725 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*  727 */                 Ac22 ac22 = new Ac22();
/*  728 */                 ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  729 */                 ac22.setAaz001(dto.getAaz001());
/*  730 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  731 */                 ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  732 */                 ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  733 */                 ac22.setEac066(dto.getEac066());
/*  734 */                 ac22.setAac050(dto.getAac050());
/*  735 */                 ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  736 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  737 */                 ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  738 */                 if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  739 */                   ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                 } else {
/*  741 */                   ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                 } 
/*  743 */                 Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  744 */                 if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  745 */                   ac22.setAic020(aic020);
/*  746 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  747 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  748 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  749 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                 } 
/*  751 */                 ac22.setAaz308(aaz308_ac22);
/*  752 */                 ac22.setAaz159(aaz159);
/*  753 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  754 */                 ac22.setAae036(HBUtil.getSysdate());
/*  755 */                 ac22.setAae011(name);
/*  756 */                 sess.save(ac22);
/*      */               } 
/*      */             } else {
/*      */               
/*  760 */               Ac02DTO ac02dto = new Ac02DTO();
/*  761 */               ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  762 */               ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  763 */               ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  764 */               ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  765 */               list.add(ac02dto);
/*  766 */               relationdto.setAc02(list);
/*      */               
/*  768 */               eventDto.setAaz309("AC21");
/*  769 */               Long aaz308 = null;
/*      */               try {
/*  771 */                 aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  772 */               } catch (Exception e) {
/*  773 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  775 */               Ac21 ac21 = new Ac21();
/*  776 */               ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  777 */               ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  778 */               ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  779 */               ac21.setAac050(dto.getAac050());
/*  780 */               if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  781 */                 ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  782 */                 ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  783 */                 ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*  784 */                 ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */               } else {
/*  786 */                 ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  787 */                 ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  788 */                 ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  789 */                 ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */               } 
/*      */               
/*  792 */               ac21.setAic001(Long.valueOf(0L));
/*  793 */               ac21.setEac086("0");
/*  794 */               Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  795 */               ac21.setAaz159(aaz159);
/*  796 */               ac21.setAaz308(aaz308);
/*  797 */               ac21.setAae036(HBUtil.getSysdate());
/*  798 */               ac21.setAae011(name);
/*  799 */               if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  800 */                 throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */               }
/*  802 */               ac21.setEac070(dto.getEac070());
/*  803 */               sess.save(ac21);
/*      */               
/*  805 */               eventDto.setAaz309("AC22");
/*  806 */               Long aaz308_ac22 = null;
/*      */               try {
/*  808 */                 aaz308_ac22 = 
/*  809 */                   BusinessLogBS.initializeBusEvent(eventDto);
/*  810 */               } catch (Exception e) {
/*  811 */                 throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */               } 
/*  813 */               Ac22 ac22 = new Ac22();
/*  814 */               ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  815 */               ac22.setAaz001(dto.getAaz001());
/*  816 */               ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  817 */               ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  818 */               ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  819 */               ac22.setEac066(dto.getEac066());
/*  820 */               ac22.setAac050(dto.getAac050());
/*  821 */               ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  822 */               ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  823 */               ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  824 */               if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/*  825 */                 ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */               } else {
/*  827 */                 ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */               } 
/*  829 */               Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  830 */               if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  831 */                 ac22.setAic020(aic020);
/*  832 */               } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  833 */                 ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  834 */               } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  835 */                 ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */               } 
/*  837 */               ac22.setAaz308(aaz308_ac22);
/*  838 */               ac22.setAaz159(aaz159);
/*  839 */               ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  840 */               ac22.setAae036(HBUtil.getSysdate());
/*  841 */               ac22.setAae011(name);
/*  842 */               sess.save(ac22);
/*      */             }
/*      */           
/*      */           }
/*      */           else {
/*      */             
/*  848 */             Long lasttime = payBs.findlasttime(((Ac02)ac02InfoList.get(0)).getAac001(), ((AB02DTO)ab02Lst.get(j)).getAae140());
/*  849 */             if (lasttime == null || lasttime.longValue() == 0L || lasttime.toString().equals("")) {
/*  850 */               Long aaz159_old = ((Ac02)ac02InfoList.get(0)).getAaz159();
/*  851 */               int flag = checkbs.checkPersonInsure(((AB02DTO)ab02Lst.get(j)).getAae140(), ((Ac02)ac02InfoList.get(0)).getAac001(), dto.getAaz001(), dto.getEac066(), ((AB02DTO)ab02Lst.get(j)).getEac086());
/*  852 */               String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/*  853 */               String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/*  854 */               if (flag == 2) {
/*  855 */                 if (aae140.equals("50")) {
/*  856 */                   if (aaz289.equals("5001")) {
/*  857 */                     if (aac013.equals("2")) {
/*  858 */                       Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/*  859 */                       List<Ac02> acLst = bs.findAc02(aac001, aae140);
/*  860 */                       Ac02DTO ac02dto = new Ac02DTO();
/*  861 */                       ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  862 */                       ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  863 */                       ac02dto.setAac001(aac001);
/*  864 */                       if (acLst == null || acLst.isEmpty()) {
/*  865 */                         ac02dto.setAic001(Long.valueOf(0L));
/*      */                       } else {
/*  867 */                         ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                       } 
/*  869 */                       ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  870 */                       list.add(ac02dto);
/*  871 */                       relationdto.setAc02(list);
/*  872 */                       eventDto.setAaz309("AC21");
/*  873 */                       Long aaz308 = null;
/*      */                       try {
/*  875 */                         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  876 */                       } catch (Exception e) {
/*  877 */                         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                       } 
/*  879 */                       Ac21 ac21 = new Ac21();
/*  880 */                       ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  881 */                       ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  882 */                       ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  883 */                       ac21.setAac050(dto.getAac050());
/*  884 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  885 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  886 */                       if (acLst == null || acLst.isEmpty()) {
/*  887 */                         ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  888 */                         ac21.setAic001(Long.valueOf(0L));
/*      */                       } else {
/*  890 */                         ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/*  891 */                         ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                       } 
/*  893 */                       ac21.setEac086("0");
/*  894 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*  895 */                       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  896 */                       ac21.setAaz159(aaz159);
/*  897 */                       ac21.setAaz308(aaz308);
/*  898 */                       ac21.setAae036(HBUtil.getSysdate());
/*  899 */                       ac21.setAae011(name);
/*  900 */                       if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  901 */                         throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                       }
/*  903 */                       ac21.setEac070(dto.getEac070());
/*  904 */                       sess.save(ac21);
/*      */                       
/*  906 */                       eventDto.setAaz309("AC22");
/*  907 */                       Long aaz308_ac22 = null;
/*      */                       try {
/*  909 */                         aaz308_ac22 = 
/*  910 */                           BusinessLogBS.initializeBusEvent(eventDto);
/*  911 */                       } catch (Exception e) {
/*  912 */                         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                       } 
/*  914 */                       Ac22 ac22 = new Ac22();
/*  915 */                       ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  916 */                       ac22.setAaz001(dto.getAaz001());
/*  917 */                       ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  918 */                       ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  919 */                       ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/*  920 */                       ac22.setEac066(dto.getEac066());
/*  921 */                       ac22.setAac050(dto.getAac050());
/*  922 */                       ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/*  923 */                       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/*  924 */                       ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/*  925 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/*  926 */                       Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/*  927 */                       if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/*  928 */                         ac22.setAic020(aic020);
/*  929 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/*  930 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/*  931 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/*  932 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                       } 
/*  934 */                       ac22.setAaz308(aaz308_ac22);
/*  935 */                       ac22.setAaz159(aaz159);
/*  936 */                       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  937 */                       ac22.setAae036(HBUtil.getSysdate());
/*  938 */                       ac22.setAae011(name);
/*  939 */                       sess.save(ac22);
/*      */                     } 
/*  941 */                   } else if (aaz289.equals("5002") && 
/*  942 */                     aac013.equals("3")) {
/*  943 */                     Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/*  944 */                     List<Ac02> acLst = bs.findAc02(aac001, aae140);
/*  945 */                     Ac02DTO ac02dto = new Ac02DTO();
/*  946 */                     ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  947 */                     ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  948 */                     ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  949 */                     if (acLst == null || acLst.isEmpty()) {
/*  950 */                       ac02dto.setAic001(Long.valueOf(0L));
/*      */                     } else {
/*  952 */                       ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                     } 
/*  954 */                     ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/*  955 */                     list.add(ac02dto);
/*  956 */                     relationdto.setAc02(list);
/*  957 */                     eventDto.setAaz309("AC21");
/*  958 */                     Long aaz308 = null;
/*      */                     try {
/*  960 */                       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  961 */                     } catch (Exception e) {
/*  962 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/*  964 */                     Ac21 ac21 = new Ac21();
/*  965 */                     ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/*  966 */                     ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/*  967 */                     ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/*  968 */                     ac21.setAac050(dto.getAac050());
/*  969 */                     ac21.setAae030(Long.valueOf(dto.getAae030()));
/*  970 */                     ac21.setAab050(Long.valueOf(dto.getAae030()));
/*  971 */                     if (acLst == null || acLst.isEmpty()) {
/*  972 */                       ac21.setAac033(Long.valueOf(dto.getAae030()));
/*  973 */                       ac21.setAic001(Long.valueOf(0L));
/*      */                     } else {
/*  975 */                       ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/*  976 */                       ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                     } 
/*  978 */                     ac21.setEac086("0");
/*  979 */                     ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*  980 */                     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  981 */                     ac21.setAaz159(aaz159);
/*  982 */                     ac21.setAaz308(aaz308);
/*  983 */                     ac21.setAae036(HBUtil.getSysdate());
/*  984 */                     ac21.setAae011(name);
/*  985 */                     if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/*  986 */                       throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                     }
/*  988 */                     ac21.setEac070(dto.getEac070());
/*  989 */                     sess.save(ac21);
/*      */                     
/*  991 */                     eventDto.setAaz309("AC22");
/*  992 */                     Long aaz308_ac22 = null;
/*      */                     try {
/*  994 */                       aaz308_ac22 = 
/*  995 */                         BusinessLogBS.initializeBusEvent(eventDto);
/*  996 */                     } catch (Exception e) {
/*  997 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/*  999 */                     Ac22 ac22 = new Ac22();
/* 1000 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1001 */                     ac22.setAaz001(dto.getAaz001());
/* 1002 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1003 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1004 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1005 */                     ac22.setEac066(dto.getEac066());
/* 1006 */                     ac22.setAac050(dto.getAac050());
/* 1007 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1008 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1009 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1010 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 1011 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1012 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1013 */                       ac22.setAic020(aic020);
/* 1014 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1015 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1016 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1017 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 1019 */                     ac22.setAaz308(aaz308_ac22);
/* 1020 */                     ac22.setAaz159(aaz159);
/* 1021 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1022 */                     ac22.setAae036(HBUtil.getSysdate());
/* 1023 */                     ac22.setAae011(name);
/* 1024 */                     sess.save(ac22);
/*      */                   }
/*      */                 
/*      */                 }
/* 1028 */                 else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("22")) {
/* 1029 */                   Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/* 1030 */                   List<Ac02> acLst = bs.findAc02(aac001, aae140);
/* 1031 */                   if (dto.getEac066().equals("30")) {
/* 1032 */                     Ac02DTO ac02dto = new Ac02DTO();
/* 1033 */                     ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1034 */                     ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1035 */                     ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1036 */                     if (acLst == null || acLst.isEmpty()) {
/* 1037 */                       ac02dto.setAic001(Long.valueOf(0L));
/*      */                     } else {
/* 1039 */                       ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                     } 
/* 1041 */                     ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1042 */                     list.add(ac02dto);
/* 1043 */                     relationdto.setAc02(list);
/* 1044 */                     eventDto.setAaz309("AC21");
/* 1045 */                     Long aaz308 = null;
/*      */                     try {
/* 1047 */                       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1048 */                     } catch (Exception e) {
/* 1049 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1051 */                     Ac21 ac21 = new Ac21();
/* 1052 */                     ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1053 */                     ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1054 */                     ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1055 */                     ac21.setAac050(dto.getAac050());
/* 1056 */                     if (acLst == null || acLst.isEmpty()) {
/* 1057 */                       if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1058 */                         ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1059 */                         ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1060 */                         ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1061 */                         ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                       } else {
/* 1063 */                         ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1064 */                         ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1065 */                         ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 1066 */                         ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                       } 
/* 1068 */                       ac21.setAic001(Long.valueOf(0L));
/*      */                     } else {
/* 1070 */                       ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 1071 */                       ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/* 1072 */                       if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1073 */                         ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1074 */                         ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1075 */                         ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                       } else {
/* 1077 */                         ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1078 */                         ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1079 */                         ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                       } 
/*      */                     } 
/* 1082 */                     ac21.setEac086("0");
/* 1083 */                     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1084 */                     ac21.setAaz159(aaz159);
/* 1085 */                     ac21.setAaz308(aaz308);
/* 1086 */                     ac21.setAae036(HBUtil.getSysdate());
/* 1087 */                     ac21.setAae011(name);
/* 1088 */                     if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1089 */                       throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                     }
/* 1091 */                     ac21.setEac070(dto.getEac070());
/* 1092 */                     sess.save(ac21);
/*      */                     
/* 1094 */                     eventDto.setAaz309("AC22");
/* 1095 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 1097 */                       aaz308_ac22 = 
/* 1098 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 1099 */                     } catch (Exception e) {
/* 1100 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1102 */                     Ac22 ac22 = new Ac22();
/* 1103 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1104 */                     ac22.setAaz001(dto.getAaz001());
/* 1105 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1106 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1107 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1108 */                     ac22.setEac066(dto.getEac066());
/* 1109 */                     ac22.setAac050(dto.getAac050());
/* 1110 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1111 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1112 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1113 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1114 */                       ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                     } else {
/* 1116 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                     } 
/* 1118 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1119 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1120 */                       ac22.setAic020(aic020);
/* 1121 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1122 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1123 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1124 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 1126 */                     ac22.setAaz308(aaz308_ac22);
/* 1127 */                     ac22.setAaz159(aaz159);
/* 1128 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1129 */                     ac22.setAae036(HBUtil.getSysdate());
/* 1130 */                     ac22.setAae011(name);
/* 1131 */                     sess.save(ac22);
/*      */                   } 
/*      */                 } else {
/* 1134 */                   Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/* 1135 */                   List<Ac02> acLst = bs.findAc02(aac001, aae140);
/* 1136 */                   Ac02DTO ac02dto = new Ac02DTO();
/* 1137 */                   ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1138 */                   ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1139 */                   ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1140 */                   if (acLst == null || acLst.isEmpty()) {
/* 1141 */                     ac02dto.setAic001(Long.valueOf(0L));
/*      */                   } else {
/* 1143 */                     ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                   } 
/* 1145 */                   ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1146 */                   list.add(ac02dto);
/* 1147 */                   relationdto.setAc02(list);
/* 1148 */                   eventDto.setAaz309("AC21");
/* 1149 */                   Long aaz308 = null;
/*      */                   try {
/* 1151 */                     aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1152 */                   } catch (Exception e) {
/* 1153 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1155 */                   Ac21 ac21 = new Ac21();
/* 1156 */                   ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1157 */                   ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1158 */                   ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1159 */                   ac21.setAac050(dto.getAac050());
/*      */                   
/* 1161 */                   if (acLst == null || acLst.isEmpty()) {
/* 1162 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1163 */                       ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1164 */                       ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1165 */                       ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1166 */                       ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                     } else {
/* 1168 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1169 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1170 */                       ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 1171 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                     } 
/* 1173 */                     ac21.setAic001(Long.valueOf(0L));
/*      */                   } else {
/* 1175 */                     ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 1176 */                     ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/* 1177 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1178 */                       ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1179 */                       ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1180 */                       ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                     } else {
/* 1182 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1183 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1184 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                     } 
/*      */                   } 
/* 1187 */                   ac21.setEac086("0");
/* 1188 */                   Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1189 */                   ac21.setAaz159(aaz159);
/* 1190 */                   ac21.setAaz308(aaz308);
/* 1191 */                   ac21.setAae036(HBUtil.getSysdate());
/* 1192 */                   ac21.setAae011(name);
/* 1193 */                   if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1194 */                     throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                   }
/* 1196 */                   ac21.setEac070(dto.getEac070());
/* 1197 */                   sess.save(ac21);
/*      */                   
/* 1199 */                   eventDto.setAaz309("AC22");
/* 1200 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 1202 */                     aaz308_ac22 = 
/* 1203 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 1204 */                   } catch (Exception e) {
/* 1205 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1207 */                   Ac22 ac22 = new Ac22();
/* 1208 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1209 */                   ac22.setAaz001(dto.getAaz001());
/* 1210 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1211 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1212 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1213 */                   ac22.setEac066(dto.getEac066());
/* 1214 */                   ac22.setAac050(dto.getAac050());
/* 1215 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1216 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1217 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1218 */                   if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1219 */                     ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                   } else {
/* 1221 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                   } 
/* 1223 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1224 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1225 */                     ac22.setAic020(aic020);
/* 1226 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1227 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1228 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1229 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/* 1231 */                   ac22.setAaz308(aaz308_ac22);
/* 1232 */                   ac22.setAaz159(aaz159);
/* 1233 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1234 */                   ac22.setAae036(HBUtil.getSysdate());
/* 1235 */                   ac22.setAae011(name);
/* 1236 */                   sess.save(ac22);
/*      */                 
/*      */                 }
/*      */ 
/*      */               
/*      */               }
/* 1242 */               else if (flag == 1) {
/* 1243 */                 if (aae140.equals("50")) {
/* 1244 */                   if (aaz289.equals("5001")) {
/* 1245 */                     if (aac013.equals("2")) {
/* 1246 */                       Ac20DTO ac20dto = new Ac20DTO();
/* 1247 */                       ac20dto.setAaz159(aaz159_old);
/* 1248 */                       ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1249 */                       ac20dto.setAaz001(dto.getAaz001());
/* 1250 */                       ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1251 */                       ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1252 */                       ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1253 */                       ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1254 */                       ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1255 */                       ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1256 */                       ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 1257 */                       list1.add(ac20dto);
/* 1258 */                       relationdto.setAc20(list1);
/*      */                       
/* 1260 */                       eventDto.setAaz309("AC22");
/* 1261 */                       Long aaz308_ac22 = null;
/*      */                       try {
/* 1263 */                         aaz308_ac22 = 
/* 1264 */                           BusinessLogBS.initializeBusEvent(eventDto);
/* 1265 */                       } catch (Exception e) {
/* 1266 */                         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                       } 
/* 1268 */                       Ac22 ac22 = new Ac22();
/* 1269 */                       ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1270 */                       ac22.setAaz001(dto.getAaz001());
/* 1271 */                       ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1272 */                       ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1273 */                       ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1274 */                       ac22.setEac066(dto.getEac066());
/* 1275 */                       ac22.setAac050(dto.getAac050());
/* 1276 */                       ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1277 */                       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1278 */                       ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1279 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 1280 */                       Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1281 */                       if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1282 */                         ac22.setAic020(aic020);
/* 1283 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1284 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1285 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1286 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                       } 
/* 1288 */                       ac22.setAaz308(aaz308_ac22);
/* 1289 */                       ac22.setAaz159(aaz159_old);
/* 1290 */                       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1291 */                       ac22.setAae036(HBUtil.getSysdate());
/* 1292 */                       ac22.setAae011(name);
/* 1293 */                       sess.save(ac22);
/*      */                       
/* 1295 */                       if (dto.getEac070().equals("2")) {
/* 1296 */                         Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 1297 */                         ac02_1.setEac070(dto.getEac070());
/* 1298 */                         sess.update(ac02_1);
/*      */                       } 
/*      */                     } 
/* 1301 */                   } else if (aaz289.equals("5002") && 
/* 1302 */                     aac013.equals("3")) {
/* 1303 */                     Ac20DTO ac20dto = new Ac20DTO();
/* 1304 */                     ac20dto.setAaz159(aaz159_old);
/* 1305 */                     ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1306 */                     ac20dto.setAaz001(dto.getAaz001());
/* 1307 */                     ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1308 */                     ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1309 */                     ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1310 */                     ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1311 */                     ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1312 */                     ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1313 */                     ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 1314 */                     list1.add(ac20dto);
/* 1315 */                     relationdto.setAc20(list1);
/*      */                     
/* 1317 */                     eventDto.setAaz309("AC22");
/* 1318 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 1320 */                       aaz308_ac22 = 
/* 1321 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 1322 */                     } catch (Exception e) {
/* 1323 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1325 */                     Ac22 ac22 = new Ac22();
/* 1326 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1327 */                     ac22.setAaz001(dto.getAaz001());
/* 1328 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1329 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1330 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1331 */                     ac22.setEac066(dto.getEac066());
/* 1332 */                     ac22.setAac050(dto.getAac050());
/* 1333 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1334 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1335 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1336 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 1337 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1338 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1339 */                       ac22.setAic020(aic020);
/* 1340 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1341 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1342 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1343 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 1345 */                     ac22.setAaz308(aaz308_ac22);
/* 1346 */                     ac22.setAaz159(aaz159_old);
/* 1347 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1348 */                     ac22.setAae036(HBUtil.getSysdate());
/* 1349 */                     ac22.setAae011(name);
/* 1350 */                     sess.save(ac22);
/*      */                     
/* 1352 */                     if (dto.getEac070().equals("2")) {
/* 1353 */                       Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 1354 */                       ac02_1.setEac070(dto.getEac070());
/* 1355 */                       sess.update(ac02_1);
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/* 1361 */                 else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("22")) {
/* 1362 */                   if (dto.getEac066().equals("30")) {
/* 1363 */                     Ac20DTO ac20dto = new Ac20DTO();
/* 1364 */                     ac20dto.setAaz159(aaz159_old);
/* 1365 */                     ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1366 */                     ac20dto.setAaz001(dto.getAaz001());
/* 1367 */                     ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1368 */                     ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1369 */                     ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1370 */                     ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1371 */                     ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1372 */                     ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1373 */                     ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 1374 */                     list1.add(ac20dto);
/* 1375 */                     relationdto.setAc20(list1);
/*      */                     
/* 1377 */                     eventDto.setAaz309("AC22");
/* 1378 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 1380 */                       aaz308_ac22 = 
/* 1381 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 1382 */                     } catch (Exception e) {
/* 1383 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1385 */                     Ac22 ac22 = new Ac22();
/* 1386 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1387 */                     ac22.setAaz001(dto.getAaz001());
/* 1388 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1389 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1390 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1391 */                     ac22.setEac066(dto.getEac066());
/* 1392 */                     ac22.setAac050(dto.getAac050());
/* 1393 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1394 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1395 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1396 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1397 */                       ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                     } else {
/* 1399 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                     } 
/* 1401 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1402 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1403 */                       ac22.setAic020(aic020);
/* 1404 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1405 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1406 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1407 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 1409 */                     ac22.setAaz308(aaz308_ac22);
/* 1410 */                     ac22.setAaz159(aaz159_old);
/* 1411 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1412 */                     ac22.setAae036(HBUtil.getSysdate());
/* 1413 */                     ac22.setAae011(name);
/* 1414 */                     sess.save(ac22);
/*      */                     
/* 1416 */                     if (dto.getEac070().equals("2")) {
/* 1417 */                       Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 1418 */                       ac02_1.setEac070(dto.getEac070());
/* 1419 */                       sess.update(ac02_1);
/*      */                     } 
/*      */                   } 
/*      */                 } else {
/* 1423 */                   Ac20DTO ac20dto = new Ac20DTO();
/* 1424 */                   ac20dto.setAaz159(aaz159_old);
/* 1425 */                   ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1426 */                   ac20dto.setAaz001(dto.getAaz001());
/* 1427 */                   ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1428 */                   ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1429 */                   ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1430 */                   ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1431 */                   ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1432 */                   ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1433 */                   ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 1434 */                   list1.add(ac20dto);
/* 1435 */                   relationdto.setAc20(list1);
/*      */                   
/* 1437 */                   eventDto.setAaz309("AC22");
/* 1438 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 1440 */                     aaz308_ac22 = 
/* 1441 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 1442 */                   } catch (Exception e) {
/* 1443 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1445 */                   Ac22 ac22 = new Ac22();
/* 1446 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1447 */                   ac22.setAaz001(dto.getAaz001());
/* 1448 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1449 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1450 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1451 */                   ac22.setEac066(dto.getEac066());
/* 1452 */                   ac22.setAac050(dto.getAac050());
/* 1453 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1454 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1455 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1456 */                   if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1457 */                     ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                   } else {
/* 1459 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                   } 
/* 1461 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1462 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1463 */                     ac22.setAic020(aic020);
/* 1464 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1465 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1466 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1467 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/* 1469 */                   ac22.setAaz308(aaz308_ac22);
/* 1470 */                   ac22.setAaz159(aaz159_old);
/* 1471 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1472 */                   ac22.setAae036(HBUtil.getSysdate());
/* 1473 */                   ac22.setAae011(name);
/* 1474 */                   sess.save(ac22);
/*      */                   
/* 1476 */                   if (dto.getEac070().equals("2")) {
/* 1477 */                     Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 1478 */                     ac02_1.setEac070(dto.getEac070());
/* 1479 */                     sess.update(ac02_1);
/*      */                   }
/*      */                 
/*      */                 }
/*      */               
/*      */               }
/* 1485 */               else if (flag == 3) {
/*      */                 
/* 1487 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 1488 */                 ac20dto.setAaz159(aaz159_old);
/* 1489 */                 ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1490 */                 ac20dto.setAaz001(dto.getAaz001());
/* 1491 */                 ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1492 */                 ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1493 */                 ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1494 */                 ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1495 */                 ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1496 */                 ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1497 */                 ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 1498 */                 list1.add(ac20dto);
/* 1499 */                 relationdto.setAc20(list1);
/* 1500 */                 eventDto.setAaz309("AC05");
/* 1501 */                 Long aaz3082 = null;
/*      */                 try {
/* 1503 */                   aaz3082 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1504 */                 } catch (Exception e) {
/* 1505 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*      */ 
/*      */                 
/* 1509 */                 Ac24 ac24 = new Ac24();
/* 1510 */                 ac24.setAaz162(
/* 1511 */                     Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 1512 */                 ac24.setAaz308(aaz3082);
/* 1513 */                 ac24.setEae001("AC02");
/* 1514 */                 ac24.setAae122("EAC086");
/* 1515 */                 ac24.setAae123(bs.findEac086_old(aaz159_old));
/* 1516 */                 ac24.setAae124(((AB02DTO)dto.getAb02List().get(j)).getEac086());
/* 1517 */                 ac24.setAae121("鏄惁寤鸿处");
/* 1518 */                 sess.save(ac24);
/*      */                 
/* 1520 */                 Ac05 ac05 = new Ac05();
/* 1521 */                 ac05.setAaz308(aaz3082);
/* 1522 */                 ac05.setAae035(Long.valueOf(dto.getAae030()));
/* 1523 */                 ac05.setAae160(dto.getAae160());
/* 1524 */                 ac05.setAac050("12");
/* 1525 */                 ac05.setAaz159(aaz159_old);
/* 1526 */                 ac05.setAae036(HBUtil.getSysdate());
/* 1527 */                 ac05.setAae011(name);
/* 1528 */                 sess.save(ac05);
/*      */ 
/*      */                 
/* 1531 */                 eventDto.setAaz309("AC22");
/* 1532 */                 Long aaz308_ac22 = null;
/*      */                 try {
/* 1534 */                   aaz308_ac22 = 
/* 1535 */                     BusinessLogBS.initializeBusEvent(eventDto);
/* 1536 */                 } catch (Exception e) {
/* 1537 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/* 1539 */                 Ac22 ac22 = new Ac22();
/* 1540 */                 ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1541 */                 ac22.setAaz001(dto.getAaz001());
/* 1542 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1543 */                 ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1544 */                 ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1545 */                 ac22.setEac066(dto.getEac066());
/* 1546 */                 ac22.setAac050(dto.getAac050());
/* 1547 */                 ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1548 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1549 */                 ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1550 */                 if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1551 */                   ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                 } else {
/* 1553 */                   ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                 } 
/* 1555 */                 Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1556 */                 if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1557 */                   ac22.setAic020(aic020);
/* 1558 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1559 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1560 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1561 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                 } 
/* 1563 */                 ac22.setAaz308(aaz308_ac22);
/* 1564 */                 ac22.setAaz159(aaz159_old);
/* 1565 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1566 */                 ac22.setAae036(HBUtil.getSysdate());
/* 1567 */                 ac22.setAae011(name);
/* 1568 */                 sess.save(ac22);
/*      */                 
/* 1570 */                 if (dto.getEac070().equals("2")) {
/* 1571 */                   Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 1572 */                   ac02_1.setEac070(dto.getEac070());
/* 1573 */                   sess.update(ac02_1);
/*      */                 }
/*      */               
/*      */               } 
/* 1577 */             } else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1578 */               if (((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue() > lasttime.longValue()) {
/* 1579 */                 Long aaz159_old = ((Ac02)ac02InfoList.get(0)).getAaz159();
/* 1580 */                 int flag = checkbs.checkPersonInsure(((AB02DTO)ab02Lst.get(j)).getAae140(), ((Ac02)ac02InfoList.get(0)).getAac001(), dto.getAaz001(), dto.getEac066(), ((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1581 */                 String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/* 1582 */                 if (flag == 2) {
/* 1583 */                   Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/* 1584 */                   List<Ac02> acLst = bs.findAc02(aac001, aae140);
/* 1585 */                   Ac02DTO ac02dto = new Ac02DTO();
/* 1586 */                   ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1587 */                   ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1588 */                   ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1589 */                   if (acLst == null || acLst.isEmpty()) {
/* 1590 */                     ac02dto.setAic001(Long.valueOf(0L));
/*      */                   } else {
/* 1592 */                     ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                   } 
/* 1594 */                   ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1595 */                   list.add(ac02dto);
/* 1596 */                   relationdto.setAc02(list);
/* 1597 */                   eventDto.setAaz309("AC21");
/* 1598 */                   Long aaz308 = null;
/*      */                   try {
/* 1600 */                     aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1601 */                   } catch (Exception e) {
/* 1602 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1604 */                   Ac21 ac21 = new Ac21();
/* 1605 */                   ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1606 */                   ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1607 */                   ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1608 */                   ac21.setAac050(dto.getAac050());
/* 1609 */                   if (acLst == null || acLst.isEmpty()) {
/* 1610 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1611 */                       ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1612 */                       ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1613 */                       ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1614 */                       ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                     } else {
/* 1616 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1617 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1618 */                       ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 1619 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                     } 
/* 1621 */                     ac21.setAic001(Long.valueOf(0L));
/*      */                   } else {
/* 1623 */                     ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 1624 */                     ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/* 1625 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1626 */                       ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1627 */                       ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1628 */                       ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                     } else {
/* 1630 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1631 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1632 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                     } 
/*      */                   } 
/* 1635 */                   ac21.setAic001(Long.valueOf(0L));
/* 1636 */                   ac21.setEac086("0");
/* 1637 */                   Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1638 */                   ac21.setAaz159(aaz159);
/* 1639 */                   ac21.setAaz308(aaz308);
/* 1640 */                   ac21.setAae036(HBUtil.getSysdate());
/* 1641 */                   ac21.setAae011(name);
/* 1642 */                   if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1643 */                     throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                   }
/* 1645 */                   ac21.setEac070(dto.getEac070());
/* 1646 */                   sess.save(ac21);
/*      */                   
/* 1648 */                   eventDto.setAaz309("AC22");
/* 1649 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 1651 */                     aaz308_ac22 = 
/* 1652 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 1653 */                   } catch (Exception e) {
/* 1654 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1656 */                   Ac22 ac22 = new Ac22();
/* 1657 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1658 */                   ac22.setAaz001(dto.getAaz001());
/* 1659 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1660 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1661 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1662 */                   ac22.setEac066(dto.getEac066());
/* 1663 */                   ac22.setAac050(dto.getAac050());
/* 1664 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1665 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1666 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1667 */                   if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1668 */                     ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                   } else {
/* 1670 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                   } 
/* 1672 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1673 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1674 */                     ac22.setAic020(aic020);
/* 1675 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1676 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1677 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1678 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/* 1680 */                   ac22.setAaz308(aaz308_ac22);
/* 1681 */                   ac22.setAaz159(aaz159);
/* 1682 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1683 */                   ac22.setAae036(HBUtil.getSysdate());
/* 1684 */                   ac22.setAae011(name);
/* 1685 */                   sess.save(ac22);
/* 1686 */                 } else if (flag == 1) {
/* 1687 */                   Ac20DTO ac20dto = new Ac20DTO();
/* 1688 */                   ac20dto.setAaz159(aaz159_old);
/* 1689 */                   ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1690 */                   ac20dto.setAaz001(dto.getAaz001());
/* 1691 */                   ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1692 */                   ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1693 */                   ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1694 */                   ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1695 */                   ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1696 */                   ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1697 */                   ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 1698 */                   list1.add(ac20dto);
/* 1699 */                   relationdto.setAc20(list1);
/*      */                   
/* 1701 */                   eventDto.setAaz309("AC22");
/* 1702 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 1704 */                     aaz308_ac22 = 
/* 1705 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 1706 */                   } catch (Exception e) {
/* 1707 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 1709 */                   Ac22 ac22 = new Ac22();
/* 1710 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1711 */                   ac22.setAaz001(dto.getAaz001());
/* 1712 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1713 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1714 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1715 */                   ac22.setEac066(dto.getEac066());
/* 1716 */                   ac22.setAac050(dto.getAac050());
/* 1717 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1718 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1719 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1720 */                   if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1721 */                     ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                   } else {
/* 1723 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                   } 
/* 1725 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1726 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1727 */                     ac22.setAic020(aic020);
/* 1728 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1729 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1730 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1731 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/* 1733 */                   ac22.setAaz308(aaz308_ac22);
/* 1734 */                   ac22.setAaz159(aaz159_old);
/* 1735 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1736 */                   ac22.setAae036(HBUtil.getSysdate());
/* 1737 */                   ac22.setAae011(name);
/* 1738 */                   sess.save(ac22);
/*      */                   
/* 1740 */                   if (dto.getEac070().equals("2")) {
/* 1741 */                     Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 1742 */                     ac02_1.setEac070(dto.getEac070());
/* 1743 */                     sess.update(ac02_1);
/*      */                   } 
/*      */                 } 
/*      */               } else {
/*      */                 
/* 1748 */                 throw new AppException("濮撳悕锛? + ((Ac01)ac01InfoList.get(0)).getAac003() + "锛岃韩浠借瘉鍙凤細" + ((Ac01)ac01InfoList.get(0)).getAae135() + "璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", ((AB02DTO)ab02Lst.get(j)).getAae140()) + "杩欎釜闄╃鍙備繚鏃堕棿" + ((AC01DTO)ac01Lst.get(i)).getAlerttime() + "灏忎簬鏈€鍚庝竴娆＄即璐规椂闂? + lasttime);
/*      */               }
/*      */             
/* 1751 */             } else if (Long.valueOf(dto.getAae030()).longValue() > lasttime.longValue()) {
/* 1752 */               Long aaz159_old = ((Ac02)ac02InfoList.get(0)).getAaz159();
/* 1753 */               int flag = checkbs.checkPersonInsure(((AB02DTO)ab02Lst.get(j)).getAae140(), ((Ac02)ac02InfoList.get(0)).getAac001(), dto.getAaz001(), dto.getEac066(), ((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1754 */               String aae140 = ((AB02DTO)ab02Lst.get(j)).getAae140();
/* 1755 */               String aaz289 = ((AB02DTO)ab02Lst.get(j)).getAaz289();
/* 1756 */               if (flag == 2) {
/* 1757 */                 Long aac001 = ((Ac01)ac01InfoList.get(0)).getAac001();
/* 1758 */                 List<Ac02> acLst = bs.findAc02(aac001, aae140);
/* 1759 */                 if (aae140.equals("50")) {
/* 1760 */                   if (aaz289.equals("5001")) {
/* 1761 */                     if (aac013.equals("2")) {
/* 1762 */                       Ac02DTO ac02dto = new Ac02DTO();
/* 1763 */                       ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1764 */                       ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1765 */                       ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1766 */                       if (acLst == null || acLst.isEmpty()) {
/* 1767 */                         ac02dto.setAic001(Long.valueOf(0L));
/*      */                       } else {
/* 1769 */                         ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                       } 
/* 1771 */                       ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1772 */                       list.add(ac02dto);
/* 1773 */                       relationdto.setAc02(list);
/* 1774 */                       eventDto.setAaz309("AC21");
/* 1775 */                       Long aaz308 = null;
/*      */                       try {
/* 1777 */                         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1778 */                       } catch (Exception e) {
/* 1779 */                         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                       } 
/* 1781 */                       Ac21 ac21 = new Ac21();
/* 1782 */                       ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1783 */                       ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1784 */                       ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1785 */                       ac21.setAac050(dto.getAac050());
/* 1786 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1787 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1788 */                       if (acLst == null || acLst.isEmpty()) {
/* 1789 */                         ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 1790 */                         ac21.setAic001(Long.valueOf(0L));
/*      */                       } else {
/* 1792 */                         ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 1793 */                         ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                       } 
/* 1795 */                       ac21.setEac086("0");
/* 1796 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/* 1797 */                       Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1798 */                       ac21.setAaz159(aaz159);
/* 1799 */                       ac21.setAaz308(aaz308);
/* 1800 */                       ac21.setAae036(HBUtil.getSysdate());
/* 1801 */                       ac21.setAae011(name);
/* 1802 */                       if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1803 */                         throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                       }
/* 1805 */                       ac21.setEac070(dto.getEac070());
/* 1806 */                       sess.save(ac21);
/*      */                       
/* 1808 */                       eventDto.setAaz309("AC22");
/* 1809 */                       Long aaz308_ac22 = null;
/*      */                       try {
/* 1811 */                         aaz308_ac22 = 
/* 1812 */                           BusinessLogBS.initializeBusEvent(eventDto);
/* 1813 */                       } catch (Exception e) {
/* 1814 */                         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                       } 
/* 1816 */                       Ac22 ac22 = new Ac22();
/* 1817 */                       ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1818 */                       ac22.setAaz001(dto.getAaz001());
/* 1819 */                       ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1820 */                       ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1821 */                       ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1822 */                       ac22.setEac066(dto.getEac066());
/* 1823 */                       ac22.setAac050(dto.getAac050());
/* 1824 */                       ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1825 */                       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1826 */                       ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1827 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 1828 */                       Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1829 */                       if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1830 */                         ac22.setAic020(aic020);
/* 1831 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1832 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1833 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1834 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                       } 
/* 1836 */                       ac22.setAaz308(aaz308_ac22);
/* 1837 */                       ac22.setAaz159(aaz159);
/* 1838 */                       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1839 */                       ac22.setAae036(HBUtil.getSysdate());
/* 1840 */                       ac22.setAae011(name);
/* 1841 */                       sess.save(ac22);
/*      */                     } 
/* 1843 */                   } else if (aaz289.equals("5002") && 
/* 1844 */                     aac013.equals("3")) {
/* 1845 */                     Ac02DTO ac02dto = new Ac02DTO();
/* 1846 */                     ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1847 */                     ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1848 */                     ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1849 */                     if (acLst == null || acLst.isEmpty()) {
/* 1850 */                       ac02dto.setAic001(Long.valueOf(0L));
/*      */                     } else {
/* 1852 */                       ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                     } 
/* 1854 */                     ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1855 */                     list.add(ac02dto);
/* 1856 */                     relationdto.setAc02(list);
/* 1857 */                     eventDto.setAaz309("AC21");
/* 1858 */                     Long aaz308 = null;
/*      */                     try {
/* 1860 */                       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1861 */                     } catch (Exception e) {
/* 1862 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1864 */                     Ac21 ac21 = new Ac21();
/* 1865 */                     ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1866 */                     ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1867 */                     ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1868 */                     ac21.setAac050(dto.getAac050());
/* 1869 */                     ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1870 */                     ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1871 */                     if (acLst == null || acLst.isEmpty()) {
/* 1872 */                       ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 1873 */                       ac21.setAic001(Long.valueOf(0L));
/*      */                     } else {
/* 1875 */                       ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 1876 */                       ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                     } 
/* 1878 */                     ac21.setEac086("0");
/* 1879 */                     ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/* 1880 */                     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1881 */                     ac21.setAaz159(aaz159);
/* 1882 */                     ac21.setAaz308(aaz308);
/* 1883 */                     ac21.setAae036(HBUtil.getSysdate());
/* 1884 */                     ac21.setAae011(name);
/* 1885 */                     if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1886 */                       throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                     }
/* 1888 */                     ac21.setEac070(dto.getEac070());
/* 1889 */                     sess.save(ac21);
/*      */                     
/* 1891 */                     eventDto.setAaz309("AC22");
/* 1892 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 1894 */                       aaz308_ac22 = 
/* 1895 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 1896 */                     } catch (Exception e) {
/* 1897 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1899 */                     Ac22 ac22 = new Ac22();
/* 1900 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1901 */                     ac22.setAaz001(dto.getAaz001());
/* 1902 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1903 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1904 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 1905 */                     ac22.setEac066(dto.getEac066());
/* 1906 */                     ac22.setAac050(dto.getAac050());
/* 1907 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 1908 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 1909 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 1910 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 1911 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 1912 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 1913 */                       ac22.setAic020(aic020);
/* 1914 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 1915 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 1916 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 1917 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 1919 */                     ac22.setAaz308(aaz308_ac22);
/* 1920 */                     ac22.setAaz159(aaz159);
/* 1921 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 1922 */                     ac22.setAae036(HBUtil.getSysdate());
/* 1923 */                     ac22.setAae011(name);
/* 1924 */                     sess.save(ac22);
/*      */                   }
/*      */                 
/*      */                 }
/* 1928 */                 else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("22")) {
/* 1929 */                   if (dto.getEac066().equals("30")) {
/* 1930 */                     Ac02DTO ac02dto = new Ac02DTO();
/* 1931 */                     ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1932 */                     ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1933 */                     ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1934 */                     if (acLst == null || acLst.isEmpty()) {
/* 1935 */                       ac02dto.setAic001(Long.valueOf(0L));
/*      */                     } else {
/* 1937 */                       ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                     } 
/* 1939 */                     ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 1940 */                     list.add(ac02dto);
/* 1941 */                     relationdto.setAc02(list);
/* 1942 */                     eventDto.setAaz309("AC21");
/* 1943 */                     Long aaz308 = null;
/*      */                     try {
/* 1945 */                       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 1946 */                     } catch (Exception e) {
/* 1947 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 1949 */                     Ac21 ac21 = new Ac21();
/* 1950 */                     ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 1951 */                     ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 1952 */                     ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 1953 */                     ac21.setAac050(dto.getAac050());
/* 1954 */                     if (acLst == null || acLst.isEmpty()) {
/* 1955 */                       if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1956 */                         ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1957 */                         ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1958 */                         ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1959 */                         ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                       } else {
/* 1961 */                         ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1962 */                         ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1963 */                         ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 1964 */                         ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                       } 
/* 1966 */                       ac21.setAic001(Long.valueOf(0L));
/*      */                     } else {
/* 1968 */                       ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 1969 */                       ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/* 1970 */                       if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 1971 */                         ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1972 */                         ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 1973 */                         ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                       } else {
/* 1975 */                         ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 1976 */                         ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 1977 */                         ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                       } 
/*      */                     } 
/* 1980 */                     ac21.setAic001(Long.valueOf(0L));
/* 1981 */                     ac21.setEac086("0");
/* 1982 */                     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 1983 */                     ac21.setAaz159(aaz159);
/* 1984 */                     ac21.setAaz308(aaz308);
/* 1985 */                     ac21.setAae036(HBUtil.getSysdate());
/* 1986 */                     ac21.setAae011(name);
/* 1987 */                     if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 1988 */                       throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                     }
/* 1990 */                     ac21.setEac070(dto.getEac070());
/* 1991 */                     sess.save(ac21);
/*      */                     
/* 1993 */                     eventDto.setAaz309("AC22");
/* 1994 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 1996 */                       aaz308_ac22 = 
/* 1997 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 1998 */                     } catch (Exception e) {
/* 1999 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 2001 */                     Ac22 ac22 = new Ac22();
/* 2002 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2003 */                     ac22.setAaz001(dto.getAaz001());
/* 2004 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2005 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2006 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2007 */                     ac22.setEac066(dto.getEac066());
/* 2008 */                     ac22.setAac050(dto.getAac050());
/* 2009 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2010 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2011 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2012 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2013 */                       ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                     } else {
/* 2015 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                     } 
/* 2017 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2018 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2019 */                       ac22.setAic020(aic020);
/* 2020 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2021 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2022 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2023 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 2025 */                     ac22.setAaz308(aaz308_ac22);
/* 2026 */                     ac22.setAaz159(aaz159);
/* 2027 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2028 */                     ac22.setAae036(HBUtil.getSysdate());
/* 2029 */                     ac22.setAae011(name);
/* 2030 */                     sess.save(ac22);
/*      */                   } 
/*      */                 } else {
/* 2033 */                   Ac02DTO ac02dto = new Ac02DTO();
/* 2034 */                   ac02dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2035 */                   ac02dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2036 */                   ac02dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2037 */                   if (acLst == null || acLst.isEmpty()) {
/* 2038 */                     ac02dto.setAic001(Long.valueOf(0L));
/*      */                   } else {
/* 2040 */                     ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*      */                   } 
/* 2042 */                   ac02dto.setEac086(((AB02DTO)ab02Lst.get(j)).getEac086());
/* 2043 */                   list.add(ac02dto);
/* 2044 */                   relationdto.setAc02(list);
/* 2045 */                   eventDto.setAaz309("AC21");
/* 2046 */                   Long aaz308 = null;
/*      */                   try {
/* 2048 */                     aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 2049 */                   } catch (Exception e) {
/* 2050 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 2052 */                   Ac21 ac21 = new Ac21();
/* 2053 */                   ac21.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2054 */                   ac21.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2055 */                   ac21.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2056 */                   ac21.setAac050(dto.getAac050());
/* 2057 */                   if (acLst == null || acLst.isEmpty()) {
/* 2058 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2059 */                       ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 2060 */                       ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 2061 */                       ac21.setAac033(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 2062 */                       ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                     } else {
/* 2064 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 2065 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 2066 */                       ac21.setAac033(Long.valueOf(dto.getAae030()));
/* 2067 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                     } 
/* 2069 */                     ac21.setAic001(Long.valueOf(0L));
/*      */                   } else {
/* 2071 */                     ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 2072 */                     ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/* 2073 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2074 */                       ac21.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 2075 */                       ac21.setAab050(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/* 2076 */                       ac21.setAae206(((AC01DTO)ac01Lst.get(i)).getAlerttime());
/*      */                     } else {
/* 2078 */                       ac21.setAae030(Long.valueOf(dto.getAae030()));
/* 2079 */                       ac21.setAab050(Long.valueOf(dto.getAae030()));
/* 2080 */                       ac21.setAae206(Long.valueOf(dto.getAae030().substring(0, 6)));
/*      */                     } 
/*      */                   } 
/* 2083 */                   ac21.setAic001(Long.valueOf(0L));
/* 2084 */                   ac21.setEac086("0");
/* 2085 */                   Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 2086 */                   ac21.setAaz159(aaz159);
/* 2087 */                   ac21.setAaz308(aaz308);
/* 2088 */                   ac21.setAae036(HBUtil.getSysdate());
/* 2089 */                   ac21.setAae011(name);
/* 2090 */                   if (Long.valueOf(dto.getAae030()).longValue() > DateUtil.sysDateToNum().longValue()) {
/* 2091 */                     throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*      */                   }
/* 2093 */                   ac21.setEac070(dto.getEac070());
/* 2094 */                   sess.save(ac21);
/*      */                   
/* 2096 */                   eventDto.setAaz309("AC22");
/* 2097 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 2099 */                     aaz308_ac22 = 
/* 2100 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 2101 */                   } catch (Exception e) {
/* 2102 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 2104 */                   Ac22 ac22 = new Ac22();
/* 2105 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2106 */                   ac22.setAaz001(dto.getAaz001());
/* 2107 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2108 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2109 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2110 */                   ac22.setEac066(dto.getEac066());
/* 2111 */                   ac22.setAac050(dto.getAac050());
/* 2112 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2113 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2114 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2115 */                   if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2116 */                     ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                   } else {
/* 2118 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                   } 
/* 2120 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2121 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2122 */                     ac22.setAic020(aic020);
/* 2123 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2124 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2125 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2126 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/* 2128 */                   ac22.setAaz308(aaz308_ac22);
/* 2129 */                   ac22.setAaz159(aaz159);
/* 2130 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2131 */                   ac22.setAae036(HBUtil.getSysdate());
/* 2132 */                   ac22.setAae011(name);
/* 2133 */                   sess.save(ac22);
/*      */                 
/*      */                 }
/*      */               
/*      */               }
/* 2138 */               else if (flag == 1) {
/* 2139 */                 if (aae140.equals("50")) {
/* 2140 */                   if (aaz289.equals("5001")) {
/* 2141 */                     if (aac013.equals("2")) {
/* 2142 */                       Ac20DTO ac20dto = new Ac20DTO();
/* 2143 */                       ac20dto.setAaz159(aaz159_old);
/* 2144 */                       ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2145 */                       ac20dto.setAaz001(dto.getAaz001());
/* 2146 */                       ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2147 */                       ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2148 */                       ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2149 */                       ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2150 */                       ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2151 */                       ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2152 */                       ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 2153 */                       list1.add(ac20dto);
/* 2154 */                       relationdto.setAc20(list1);
/*      */                       
/* 2156 */                       eventDto.setAaz309("AC22");
/* 2157 */                       Long aaz308_ac22 = null;
/*      */                       try {
/* 2159 */                         aaz308_ac22 = 
/* 2160 */                           BusinessLogBS.initializeBusEvent(eventDto);
/* 2161 */                       } catch (Exception e) {
/* 2162 */                         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                       } 
/* 2164 */                       Ac22 ac22 = new Ac22();
/* 2165 */                       ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2166 */                       ac22.setAaz001(dto.getAaz001());
/* 2167 */                       ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2168 */                       ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2169 */                       ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2170 */                       ac22.setEac066(dto.getEac066());
/* 2171 */                       ac22.setAac050(dto.getAac050());
/* 2172 */                       ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2173 */                       ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2174 */                       ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2175 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 2176 */                       Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2177 */                       if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2178 */                         ac22.setAic020(aic020);
/* 2179 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2180 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2181 */                       } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2182 */                         ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                       } 
/* 2184 */                       ac22.setAaz308(aaz308_ac22);
/* 2185 */                       ac22.setAaz159(aaz159_old);
/* 2186 */                       ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2187 */                       ac22.setAae036(HBUtil.getSysdate());
/* 2188 */                       ac22.setAae011(name);
/* 2189 */                       sess.save(ac22);
/*      */                       
/* 2191 */                       if (dto.getEac070().equals("2")) {
/* 2192 */                         Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 2193 */                         ac02_1.setEac070(dto.getEac070());
/* 2194 */                         sess.update(ac02_1);
/*      */                       } 
/*      */                     } 
/* 2197 */                   } else if (aaz289.equals("5002") && 
/* 2198 */                     aac013.equals("3")) {
/* 2199 */                     Ac20DTO ac20dto = new Ac20DTO();
/* 2200 */                     ac20dto.setAaz159(aaz159_old);
/* 2201 */                     ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2202 */                     ac20dto.setAaz001(dto.getAaz001());
/* 2203 */                     ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2204 */                     ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2205 */                     ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2206 */                     ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2207 */                     ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2208 */                     ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2209 */                     ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 2210 */                     list1.add(ac20dto);
/* 2211 */                     relationdto.setAc20(list1);
/*      */                     
/* 2213 */                     eventDto.setAaz309("AC22");
/* 2214 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 2216 */                       aaz308_ac22 = 
/* 2217 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 2218 */                     } catch (Exception e) {
/* 2219 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 2221 */                     Ac22 ac22 = new Ac22();
/* 2222 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2223 */                     ac22.setAaz001(dto.getAaz001());
/* 2224 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2225 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2226 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2227 */                     ac22.setEac066(dto.getEac066());
/* 2228 */                     ac22.setAac050(dto.getAac050());
/* 2229 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2230 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2231 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2232 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/* 2233 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2234 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2235 */                       ac22.setAic020(aic020);
/* 2236 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2237 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2238 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2239 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 2241 */                     ac22.setAaz308(aaz308_ac22);
/* 2242 */                     ac22.setAaz159(aaz159_old);
/* 2243 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2244 */                     ac22.setAae036(HBUtil.getSysdate());
/* 2245 */                     ac22.setAae011(name);
/* 2246 */                     sess.save(ac22);
/*      */                     
/* 2248 */                     if (dto.getEac070().equals("2")) {
/* 2249 */                       Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 2250 */                       ac02_1.setEac070(dto.getEac070());
/* 2251 */                       sess.update(ac02_1);
/*      */                     }
/*      */                   
/*      */                   }
/*      */                 
/* 2256 */                 } else if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("22")) {
/* 2257 */                   if (dto.getEac066().equals("30")) {
/* 2258 */                     Ac20DTO ac20dto = new Ac20DTO();
/* 2259 */                     ac20dto.setAaz159(aaz159_old);
/* 2260 */                     ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2261 */                     ac20dto.setAaz001(dto.getAaz001());
/* 2262 */                     ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2263 */                     ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2264 */                     ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2265 */                     ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2266 */                     ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2267 */                     ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2268 */                     ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 2269 */                     list1.add(ac20dto);
/* 2270 */                     relationdto.setAc20(list1);
/*      */                     
/* 2272 */                     eventDto.setAaz309("AC22");
/* 2273 */                     Long aaz308_ac22 = null;
/*      */                     try {
/* 2275 */                       aaz308_ac22 = 
/* 2276 */                         BusinessLogBS.initializeBusEvent(eventDto);
/* 2277 */                     } catch (Exception e) {
/* 2278 */                       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                     } 
/* 2280 */                     Ac22 ac22 = new Ac22();
/* 2281 */                     ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2282 */                     ac22.setAaz001(dto.getAaz001());
/* 2283 */                     ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2284 */                     ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2285 */                     ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2286 */                     ac22.setEac066(dto.getEac066());
/* 2287 */                     ac22.setAac050(dto.getAac050());
/* 2288 */                     ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2289 */                     ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2290 */                     ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2291 */                     if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2292 */                       ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                     } else {
/* 2294 */                       ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                     } 
/* 2296 */                     Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2297 */                     if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2298 */                       ac22.setAic020(aic020);
/* 2299 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2300 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2301 */                     } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2302 */                       ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                     } 
/* 2304 */                     ac22.setAaz308(aaz308_ac22);
/* 2305 */                     ac22.setAaz159(aaz159_old);
/* 2306 */                     ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2307 */                     ac22.setAae036(HBUtil.getSysdate());
/* 2308 */                     ac22.setAae011(name);
/* 2309 */                     sess.save(ac22);
/*      */                     
/* 2311 */                     if (dto.getEac070().equals("2")) {
/* 2312 */                       Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 2313 */                       ac02_1.setEac070(dto.getEac070());
/* 2314 */                       sess.update(ac02_1);
/*      */                     } 
/*      */                   } 
/*      */                 } else {
/* 2318 */                   Ac20DTO ac20dto = new Ac20DTO();
/* 2319 */                   ac20dto.setAaz159(aaz159_old);
/* 2320 */                   ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2321 */                   ac20dto.setAaz001(dto.getAaz001());
/* 2322 */                   ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2323 */                   ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2324 */                   ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2325 */                   ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2326 */                   ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2327 */                   ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2328 */                   ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 2329 */                   list1.add(ac20dto);
/* 2330 */                   relationdto.setAc20(list1);
/*      */                   
/* 2332 */                   eventDto.setAaz309("AC22");
/* 2333 */                   Long aaz308_ac22 = null;
/*      */                   try {
/* 2335 */                     aaz308_ac22 = 
/* 2336 */                       BusinessLogBS.initializeBusEvent(eventDto);
/* 2337 */                   } catch (Exception e) {
/* 2338 */                     throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                   } 
/* 2340 */                   Ac22 ac22 = new Ac22();
/* 2341 */                   ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2342 */                   ac22.setAaz001(dto.getAaz001());
/* 2343 */                   ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2344 */                   ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2345 */                   ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2346 */                   ac22.setEac066(dto.getEac066());
/* 2347 */                   ac22.setAac050(dto.getAac050());
/* 2348 */                   ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2349 */                   ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2350 */                   ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2351 */                   if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2352 */                     ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                   } else {
/* 2354 */                     ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                   } 
/* 2356 */                   Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2357 */                   if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2358 */                     ac22.setAic020(aic020);
/* 2359 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2360 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2361 */                   } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2362 */                     ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                   } 
/* 2364 */                   ac22.setAaz308(aaz308_ac22);
/* 2365 */                   ac22.setAaz159(aaz159_old);
/* 2366 */                   ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2367 */                   ac22.setAae036(HBUtil.getSysdate());
/* 2368 */                   ac22.setAae011(name);
/* 2369 */                   sess.save(ac22);
/*      */                   
/* 2371 */                   if (dto.getEac070().equals("2")) {
/* 2372 */                     Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 2373 */                     ac02_1.setEac070(dto.getEac070());
/* 2374 */                     sess.update(ac02_1);
/*      */                   
/*      */                   }
/*      */                 
/*      */                 }
/*      */               
/*      */               }
/* 2381 */               else if (flag == 3) {
/* 2382 */                 Ac20DTO ac20dto = new Ac20DTO();
/* 2383 */                 ac20dto.setAaz159(aaz159_old);
/* 2384 */                 ac20dto.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2385 */                 ac20dto.setAaz001(dto.getAaz001());
/* 2386 */                 ac20dto.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2387 */                 ac20dto.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2388 */                 ac20dto.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2389 */                 ac20dto.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2390 */                 ac20dto.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2391 */                 ac20dto.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2392 */                 ac20dto.setAic020(Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue()));
/* 2393 */                 list1.add(ac20dto);
/* 2394 */                 relationdto.setAc20(list1);
/* 2395 */                 eventDto.setAaz309("AC05");
/* 2396 */                 Long aaz3082 = null;
/*      */                 try {
/* 2398 */                   aaz3082 = BusinessLogBS.initializeBusEvent(eventDto);
/* 2399 */                 } catch (Exception e) {
/* 2400 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/*      */ 
/*      */                 
/* 2404 */                 Ac24 ac24 = new Ac24();
/* 2405 */                 ac24.setAaz162(
/* 2406 */                     Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 2407 */                 ac24.setAaz308(aaz3082);
/* 2408 */                 ac24.setEae001("AC02");
/* 2409 */                 ac24.setAae122("EAC086");
/* 2410 */                 ac24.setAae123(bs.findEac086_old(aaz159_old));
/* 2411 */                 ac24.setAae124(((AB02DTO)dto.getAb02List().get(j)).getEac086());
/* 2412 */                 ac24.setAae121("鏄惁寤鸿处");
/* 2413 */                 sess.save(ac24);
/*      */                 
/* 2415 */                 Ac05 ac05 = new Ac05();
/* 2416 */                 ac05.setAaz308(aaz3082);
/* 2417 */                 ac05.setAae035(Long.valueOf(dto.getAae030()));
/* 2418 */                 ac05.setAae160(dto.getAae160());
/* 2419 */                 ac05.setAac050("12");
/* 2420 */                 ac05.setAaz159(aaz159_old);
/* 2421 */                 ac05.setAae036(HBUtil.getSysdate());
/* 2422 */                 ac05.setAae011(name);
/* 2423 */                 sess.save(ac05);
/*      */ 
/*      */                 
/* 2426 */                 eventDto.setAaz309("AC22");
/* 2427 */                 Long aaz308_ac22 = null;
/*      */                 try {
/* 2429 */                   aaz308_ac22 = 
/* 2430 */                     BusinessLogBS.initializeBusEvent(eventDto);
/* 2431 */                 } catch (Exception e) {
/* 2432 */                   throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */                 } 
/* 2434 */                 Ac22 ac22 = new Ac22();
/* 2435 */                 ac22.setAaa027(((AB02DTO)ab02Lst.get(j)).getAaa027());
/* 2436 */                 ac22.setAaz001(dto.getAaz001());
/* 2437 */                 ac22.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2438 */                 ac22.setAae140(((AB02DTO)ab02Lst.get(j)).getAae140());
/* 2439 */                 ac22.setEzd001(((AB02DTO)ab02Lst.get(j)).getEzd001());
/* 2440 */                 ac22.setEac066(dto.getEac066());
/* 2441 */                 ac22.setAac050(dto.getAac050());
/* 2442 */                 ac22.setAac013(((AC01DTO)ac01Lst.get(i)).getAac013());
/* 2443 */                 ac22.setAaz289(Long.valueOf(((AB02DTO)ab02Lst.get(j)).getAaz289()));
/* 2444 */                 ac22.setAab033(((AB02DTO)ab02Lst.get(j)).getAab033());
/* 2445 */                 if (((AB02DTO)ab02Lst.get(j)).getAae140().equals("10") || ((AB02DTO)ab02Lst.get(j)).getAae140().equals("11")) {
/* 2446 */                   ac22.setAae030(Long.valueOf(((AC01DTO)ac01Lst.get(i)).getAlerttime().longValue()));
/*      */                 } else {
/* 2448 */                   ac22.setAae030(Long.valueOf(dto.getAae030()));
/*      */                 } 
/* 2450 */                 Double aic020 = Double.valueOf(((AC01DTO)ac01Lst.get(i)).getAic020().doubleValue());
/* 2451 */                 if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() < aic020.doubleValue() && aic020.doubleValue() < ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue()) {
/* 2452 */                   ac22.setAic020(aic020);
/* 2453 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() > aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_lower().doubleValue() == aic020.doubleValue()) {
/* 2454 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_lower());
/* 2455 */                 } else if (((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() < aic020.doubleValue() || ((AB02DTO)dto.getAb02List().get(j)).getAae180_upper().doubleValue() == aic020.doubleValue()) {
/* 2456 */                   ac22.setAic020(((AB02DTO)dto.getAb02List().get(j)).getAae180_upper());
/*      */                 } 
/* 2458 */                 ac22.setAaz308(aaz308_ac22);
/* 2459 */                 ac22.setAaz159(aaz159_old);
/* 2460 */                 ac22.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 2461 */                 ac22.setAae036(HBUtil.getSysdate());
/* 2462 */                 ac22.setAae011(name);
/* 2463 */                 sess.save(ac22);
/*      */                 
/* 2465 */                 if (dto.getEac070().equals("2")) {
/* 2466 */                   Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 2467 */                   ac02_1.setEac070(dto.getEac070());
/* 2468 */                   sess.update(ac02_1);
/*      */                 } 
/*      */               } 
/*      */             } else {
/* 2472 */               throw new AppException("濮撳悕锛? + ((Ac01)ac01InfoList.get(0)).getAac003() + "锛岃韩浠借瘉鍙凤細" + ((Ac01)ac01InfoList.get(0)).getAae135() + "璇ヤ汉鍛? + CodeManager.getValueByCode("AAE140", ((AB02DTO)ab02Lst.get(j)).getAae140()) + "杩欎釜闄╃鍙備繚鏃堕棿" + dto.getAae030() + "灏忎簬鏈€鍚庝竴娆＄即璐规椂闂? + lasttime);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/* 2479 */         if (relationdto.getAc20() != null) {
/* 2480 */           insurance.Relation(relationdto, dto.getEac066());
/*      */           
/* 2482 */           PeopertyDTO dto_old = sxAlter.getPeopertyDTO(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2483 */           int s = 1;
/* 2484 */           for (int k = 0; k < relationdto.getAc20().size(); k++) {
/* 2485 */             if (((AB02DTO)dto.getAb02List().get(k)).getAae140().equals("22")) {
/* 2486 */               s = 0;
/*      */               break;
/*      */             } 
/*      */           } 
/* 2490 */           if (s == 0 && (
/* 2491 */             dto_old.getEac075() == null || dto_old.getEac075().equals("0"))) {
/* 2492 */             s = 3;
/*      */           }
/*      */ 
/*      */ 
/*      */           
/* 2497 */           if (!dto.getAac012().equals(dto_old.getAac012()) || s == 3) {
/* 2498 */             eventDto.setAaz309("AC30");
/* 2499 */             Long aaz308_ac30 = null;
/*      */             try {
/* 2501 */               aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 2502 */             } catch (Exception e) {
/* 2503 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*      */             } 
/* 2505 */             Ac30 ac30 = new Ac30();
/* 2506 */             ac30.setAaz308(aaz308_ac30);
/* 2507 */             ac30.setAac001(((Ac01)ac01InfoList.get(0)).getAac001());
/* 2508 */             ac30.setAae035(Long.valueOf(dto.getAae030()));
/* 2509 */             ac30.setAae160(dto.getAae160());
/* 2510 */             ac30.setAae036(HBUtil.getSysdate());
/* 2511 */             ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 2512 */             sess.save(ac30);
/*      */             
/* 2514 */             if (!dto.getAac012().equals(dto_old.getAac012())) {
/* 2515 */               Ac31 ac31 = new Ac31();
/* 2516 */               ac31.setAaz308(aaz308_ac30);
/* 2517 */               ac31.setAae122("AAC012");
/* 2518 */               ac31.setAae123(dto_old.getAac012());
/* 2519 */               ac31.setAae124(dto.getAac012());
/* 2520 */               ac31.setAae121("涓汉韬唤");
/* 2521 */               ac31.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 2522 */               sess.save(ac31);
/*      */             } 
/* 2524 */             if (s == 3) {
/* 2525 */               Ac31 ac31_2 = new Ac31();
/* 2526 */               ac31_2.setAaz308(aaz308_ac30);
/* 2527 */               ac31_2.setAae122("AAC012");
/* 2528 */               ac31_2.setAae123(dto_old.getEac075());
/* 2529 */               ac31_2.setAae124("1");
/* 2530 */               ac31_2.setAae121("鍏姟鍛樻爣蹇?);
/* 2531 */               ac31_2.setAaz205(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 2532 */               sess.save(ac31_2);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 2539 */     return null;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\JBPersonBathInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
