/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitArchiveDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AdjustEventDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustCalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitProjectDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.GridItemDataDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.OldBenfitconfirmDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.HibernateException;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OldBenfitconfirmDTO> basicVerify(Long aac001) throws AppException {
/*  57 */     OldBenfitconfirmBS bs = new OldBenfitconfirmBS();
/*  58 */     return bs.basicVerify(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankAccountInfoDTO getBankAccountInfo(Long aaz001, String eae003) throws AppException {
/*  77 */     if (eae003.equals("10"))
/*  78 */       return BankAccountInfoBS.getBankAccountInfo(aaz001, "210"); 
/*  79 */     if (eae003.equals("11"))
/*  80 */       return BankAccountInfoBS.getBankAccountInfo(aaz001, "211"); 
/*  81 */     if (eae003.equals("30")) {
/*  82 */       return BankAccountInfoBS.getBankAccountInfo(aaz001, "230");
/*     */     }
/*  84 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitAdjustDTO retrievePayInfo(Long aac001, String param1) throws HibernateException, AppException {
/*  95 */     return (new BenefitAdjustBS()).retrievePayInfo(aac001, param1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitAdjustDTO retrieveProjectItems(Long aac001, String eae003) throws AppException {
/* 105 */     String newEae003 = eae003;
/* 106 */     if (newEae003.equals("90")) {
/* 107 */       newEae003 = "92";
/* 108 */     } else if (newEae003.equals("91")) {
/* 109 */       newEae003 = "92";
/* 110 */     } else if (newEae003.equals("93")) {
/* 111 */       newEae003 = "92";
/*     */     } 
/* 113 */     BenefitAdjustDTO benefitAdjustDTO = (new BenefitAdjustBS()).retrieveProjectItems(aac001, eae003);
/* 114 */     if (!newEae003.equals("92")) {
/*     */ 
/*     */       
/* 117 */       PeopleInsuranceDTO p = (new PersonnelCollectBS()).getPersonInsureInfo(aac001, newEae003);
/* 118 */       if (p != null && !p.equals("") && p.getAac008() != null && p.getAac008().equals("4")) {
/* 119 */         if (!SysOpRightCommonBS.checkIsHoldTheRight("100002")) {
/*     */           
/* 121 */           benefitAdjustDTO.setFlag(Boolean.valueOf(true));
/*     */         } else {
/* 123 */           benefitAdjustDTO.setFlag(Boolean.valueOf(false));
/*     */         } 
/*     */       } else {
/* 126 */         benefitAdjustDTO.setFlag(Boolean.valueOf(false));
/*     */       } 
/*     */     } 
/*     */     
/* 130 */     return benefitAdjustDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OnceBenefitItemDTO> retrieveItemInfo(Long aac001, List<BenefitAdjustCalDTO> grid) throws AppException {
/* 141 */     List<OnceBenefitItemDTO> items = new ArrayList<OnceBenefitItemDTO>();
/* 142 */     for (int i = 0; i < grid.size(); i++) {
/* 143 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 144 */       onceBenefitItemDTO.setAaa036(((BenefitAdjustCalDTO)grid.get(i)).getAaa036());
/* 145 */       onceBenefitItemDTO.setAae019(((BenefitAdjustCalDTO)grid.get(i)).getAae019());
/* 146 */       onceBenefitItemDTO.setAae041(((BenefitAdjustCalDTO)grid.get(i)).getAae041());
/* 147 */       onceBenefitItemDTO.setAae042(((BenefitAdjustCalDTO)grid.get(i)).getAae042());
/* 148 */       items.add(onceBenefitItemDTO);
/*     */     } 
/* 150 */     return (new BenefitAdjustBS()).retrieveItemInfo(aac001, items);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitProjectDTO> addProj(String eae003) throws AppException {
/* 159 */     return (new BenefitAdjustBS()).addProj(eae003);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitAdjustDTO benefitAdjustDTO) throws AppException {
/* 168 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10012", "2");
/* 169 */     Long aaz308 = Long.valueOf(0L);
/* 170 */     if (benefitAdjustDTO.getEae013().equals("1")) {
/* 171 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC78");
/*     */     }
/*     */     
/* 174 */     String eae003 = benefitAdjustDTO.getEae003();
/* 175 */     Long aaz001 = Long.valueOf("0");
/* 176 */     Long aaz159 = Long.valueOf("0");
/*     */     
/*     */     try {
/* 179 */       FixBenefitArchiveDTO fba = BenefitPayBS.getFixBenefitArchive(benefitAdjustDTO.getAac001(), eae003);
/* 180 */       aaz001 = fba.getAaz001();
/* 181 */       aaz159 = fba.getAaz159();
/* 182 */     } catch (AppException ae) {
/* 183 */       String aae140 = "";
/*     */       
/* 185 */       if (eae003.equals("91")) {
/* 186 */         aae140 = "10";
/* 187 */       } else if (eae003.equals("92")) {
/* 188 */         aae140 = "11";
/* 189 */       } else if (eae003.equals("93")) {
/* 190 */         aae140 = "30";
/*     */       } else {
/* 192 */         aae140 = eae003;
/*     */       } 
/* 194 */       PeopleInsuranceDTO p = (new PersonnelCollectBS()).getPersonInsureInfo(benefitAdjustDTO.getAac001(), aae140);
/* 195 */       if (p != null && !p.equals("")) {
/* 196 */         if (((Ac20ac25)p.getAc20List().get(0)).getAaz001() != null && !((Ac20ac25)p.getAc20List().get(0)).getAaz001().equals("")) {
/* 197 */           aaz001 = ((Ac20ac25)p.getAc20List().get(0)).getAaz001();
/*     */         } else {
/* 199 */           throw new AppException("璇ヤ汉鍛樺崟浣嶄笉瀛樺湪");
/*     */         } 
/* 201 */         if (p.getAaz159() != null && !p.getAaz159().equals("")) {
/* 202 */           aaz159 = p.getAaz159();
/*     */         } else {
/* 204 */           throw new AppException("璇ヤ汉鍛樺弬淇濆叧绯籌D涓嶅瓨鍦?);
/*     */         } 
/*     */       } 
/*     */     } 
/* 208 */     SysCal sysCal = new SysCal();
/*     */ 
/*     */     
/* 211 */     Long aaz308_Event = BusinessLogBS.initializeBusEvent(aaz002, "ACD5");
/*     */     
/* 213 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 214 */     Double eac046 = Double.valueOf(0.0D);
/* 215 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 217 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 218 */     String jsonstr = benefitAdjustDTO.getGridItemData();
/* 219 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*     */     
/* 221 */     List<FixBenefitAdjustItemDTO> items = new ArrayList<FixBenefitAdjustItemDTO>();
/*     */     
/* 223 */     List<GridItemDataDTO> gridItemDataLst = new ArrayList<GridItemDataDTO>();
/* 224 */     Long aae041 = Long.valueOf(0L);
/* 225 */     Long ym = Long.valueOf(0L);
/* 226 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 227 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*     */       
/* 229 */       if (jObj.containsKey("flag") && jObj.getString("flag").equals("true")) {
/* 230 */         FixBenefitAdjustItemDTO fixBenefitAdjustItemDTO = new FixBenefitAdjustItemDTO();
/* 231 */         GridItemDataDTO gridItemDataDTO = new GridItemDataDTO();
/* 232 */         fixBenefitAdjustItemDTO.setAaa036(jObj.getString("aaa036"));
/* 233 */         fixBenefitAdjustItemDTO.setEae019(Double.valueOf(jObj.getString("eae019")));
/* 234 */         fixBenefitAdjustItemDTO.setAae019(Double.valueOf(jObj.getString("aae019")));
/* 235 */         if (jObj.getString("aae041").indexOf("-") != -1) {
/* 236 */           aae041 = Long.valueOf(String.valueOf(jObj.getString("aae041").substring(0, 4)) + jObj.getString("aae041").substring(5, 7));
/* 237 */           fixBenefitAdjustItemDTO.setAae041(aae041);
/*     */         } else {
/* 239 */           aae041 = Long.valueOf(jObj.getString("aae041"));
/* 240 */           fixBenefitAdjustItemDTO.setAae041(aae041);
/*     */         } 
/*     */         
/* 243 */         if (jObj.containsKey("aae042")) {
/* 244 */           if (jObj.getString("aae042").indexOf("-") != -1) {
/* 245 */             Long aae042 = Long.valueOf(String.valueOf(jObj.getString("aae042").substring(0, 4)) + jObj.getString("aae042").substring(5, 7));
/* 246 */             fixBenefitAdjustItemDTO.setAae042(aae042);
/* 247 */           } else if (jObj.getString("aae042") == null || jObj.getString("aae042").equals("")) {
/* 248 */             fixBenefitAdjustItemDTO.setAae042(null);
/*     */           } else {
/* 250 */             fixBenefitAdjustItemDTO.setAae042(Long.valueOf(jObj.getString("aae042")));
/*     */           } 
/*     */         } else {
/* 253 */           fixBenefitAdjustItemDTO.setAae042(null);
/*     */         } 
/* 255 */         if (benefitAdjustDTO.getEae013().equals("1")) {
/*     */           
/* 257 */           Aa17 aa17 = (Aa17)HBUtil.getHBSession().load(Aa17.class, jObj.getString("aaa036"));
/* 258 */           String eae004 = aa17.getEae004();
/* 259 */           if (eae004.equals("0")) {
/* 260 */             fixBenefitAdjustItemDTO.setAaz308(aaz308);
/* 261 */             items.add(fixBenefitAdjustItemDTO);
/*     */           } 
/*     */         } 
/* 264 */         OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 265 */         BeanUtil.propertyCopy(fixBenefitAdjustItemDTO, onceBenefitItemDTO);
/* 266 */         onceBenefitItemDTO.setAaz308(aaz308_once);
/* 267 */         onceBenefitItemDTO.setAaa037(jObj.getString("aaa037"));
/* 268 */         onceBenefitItemDTO.setEac062(Long.valueOf(jObj.getString("eac062")));
/* 269 */         Double eac063 = Double.valueOf(jObj.getString("eac063"));
/* 270 */         eac046 = Double.valueOf(eac063.doubleValue() + eac046.doubleValue());
/* 271 */         onceBenefitItemDTO.setEac063(eac063);
/* 272 */         BeanUtil.propertyCopy(onceBenefitItemDTO, gridItemDataDTO);
/* 273 */         onceBenefitList.add(onceBenefitItemDTO);
/* 274 */         gridItemDataDTO.setAaz308(aaz308_Event);
/* 275 */         gridItemDataLst.add(gridItemDataDTO);
/*     */         
/* 277 */         if (ym.longValue() == 0L) {
/* 278 */           ym = aae041;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 283 */     AdjustEventDTO adjustEventDTO = new AdjustEventDTO();
/* 284 */     BeanUtil.propertyCopy(benefitAdjustDTO, adjustEventDTO);
/* 285 */     adjustEventDTO.setAaz308(aaz308_Event);
/* 286 */     adjustEventDTO.setAaz001(aaz001);
/* 287 */     adjustEventDTO.setAaz002(aaz002);
/* 288 */     adjustEventDTO.setAaz159(aaz159);
/* 289 */     adjustEventDTO.setAae002(sysCal.getPyym());
/* 290 */     adjustEventDTO.setEac046(eac046);
/* 291 */     BenefitAdjustBS benefitAdjustBS = new BenefitAdjustBS();
/* 292 */     benefitAdjustBS.setGridItemDataDTO(gridItemDataLst);
/* 293 */     benefitAdjustBS.setAdjustEventDTO(adjustEventDTO);
/* 294 */     benefitAdjustBS.save();
/*     */ 
/*     */     
/* 297 */     if (benefitAdjustDTO.getEae013().equals("1")) {
/* 298 */       FixBenefitAdjustDTO fixBenefitAdjustDTO = new FixBenefitAdjustDTO();
/* 299 */       fixBenefitAdjustDTO.setAac001(benefitAdjustDTO.getAac001());
/* 300 */       fixBenefitAdjustDTO.setAaz308(aaz308);
/* 301 */       fixBenefitAdjustDTO.setAaz159(aaz159);
/* 302 */       fixBenefitAdjustDTO.setAae002(sysCal.getPyym());
/* 303 */       fixBenefitAdjustDTO.setEae003(eae003);
/* 304 */       fixBenefitAdjustDTO.setAae041(ym);
/* 305 */       fixBenefitAdjustDTO.setAae013(benefitAdjustDTO.getAae013());
/* 306 */       fixBenefitAdjustDTO.setAaz001(aaz001);
/* 307 */       fixBenefitAdjustDTO.setAaz002(aaz002);
/* 308 */       FixBenefitAdjustEventBS fixBenefitAdjustEventBS = new FixBenefitAdjustEventBS();
/* 309 */       fixBenefitAdjustEventBS.setFixBenefitAdjustDTO(fixBenefitAdjustDTO);
/* 310 */       fixBenefitAdjustEventBS.setItems(items);
/* 311 */       fixBenefitAdjustEventBS.save();
/*     */     } 
/* 313 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 315 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 316 */     BeanUtil.propertyCopy(benefitAdjustDTO, onceBenefitDTO);
/* 317 */     onceBenefitDTO.setAaz002(aaz002);
/* 318 */     onceBenefitDTO.setAaz001(aaz001);
/* 319 */     onceBenefitDTO.setEae003(eae003);
/* 320 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 321 */     onceBenefitDTO.setEac046(eac046);
/* 322 */     onceBenefitDTO.setAae002(sysCal.getPyym());
/* 323 */     onceBenefitDTO.setAaz159(aaz159);
/* 324 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 325 */     onceBenefitEventBS.save();
/* 326 */     AuditManager.addAudit(aaz002);
/*     */     
/* 328 */     if (benefitAdjustDTO.getAae013().endsWith("print")) {
/* 329 */       PrintManager.addBillPrint("YW02010025", "", "YWRZID " + aaz002, true, 1);
/*     */     }
/*     */     
/* 332 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 339 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 369 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitadjust\BenefitAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
