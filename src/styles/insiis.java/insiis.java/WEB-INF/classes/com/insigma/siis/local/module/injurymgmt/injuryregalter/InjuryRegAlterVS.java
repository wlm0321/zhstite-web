/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.injuryregalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountMgmtBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegAlterBS;
/*     */ import com.insigma.siis.local.business.injury.bs.TimeDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.module.injurymgmt.injuryregalter.InjuryRegAlterFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ public class InjuryRegAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CompanyInfoDTO loadCompanyInfo(Long aaz001) throws AppException {
/*  48 */     CompanyInfoDTO companyInfoDTO = new CompanyInfoDTO();
/*  49 */     companyInfoDTO.setAaz001(aaz001);
/*     */     
/*  51 */     InjuryRegAlterBS injuryRegAlterBS = new InjuryRegAlterBS();
/*  52 */     return injuryRegAlterBS.findCompanyCode(companyInfoDTO);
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
/*     */   public void checkAlreadyConfirm(Long aaz127) throws AppException {
/*  64 */     InjuryRegAlterBS injuryRegAlterBS = new InjuryRegAlterBS();
/*  65 */     injuryRegAlterBS.checkAlreadyConfirm(aaz127);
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
/*     */   public boolean loadInjuryTimeFlag() throws AppException {
/*  81 */     return SysOpRightCommonBS.checkIsHoldTheRight("300001");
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
/*     */   public void checkInjuryDate(Long aac001, Long aaz001, String alc020, String alc020y, String alc020m, String alc020s) throws AppException {
/*  95 */     Long injury_date = DateUtil.strDateToNum(alc020);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 101 */     personnelCollectBS.checkPersonInsureStateByAppointOrgAndDate(aac001, "30", aaz001, injury_date);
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
/*     */   public void save(InjuryRegAlterFormDTO injuryRegAlterFormDTO) throws AppException {
/* 117 */     Long aaz002 = BusinessLogBS.initializeBusLog("L10010", "2");
/*     */     
/* 119 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "LC31");
/*     */ 
/*     */     
/* 122 */     SysCal syscal = new SysCal();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 129 */     PeopleInsuranceDTO insurePara = new PeopleInsuranceDTO();
/* 130 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 131 */     insurePara = personnelCollectBS.getPersonInsureInfo(injuryRegAlterFormDTO.getAac001(), "30");
/* 132 */     if (insurePara.getAaz159() == null) {
/* 133 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲伐浼や繚闄╋紒");
/*     */     }
/*     */     
/* 136 */     InjuryRegAlterBS injuryRegAlterBS = new InjuryRegAlterBS();
/*     */ 
/*     */     
/* 139 */     List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/* 140 */     List<ArchivesAlterDetailDTO> list = null;
/*     */ 
/*     */     
/* 143 */     Lc31 lc31_old = (Lc31)injuryRegAlterBS.loadEntity(injuryRegAlterFormDTO.getAaz127());
/* 144 */     Lc31 lc31_new = new Lc31();
/*     */     
/* 146 */     BeanUtil.propertyCopy(lc31_old, lc31_new);
/* 147 */     BeanUtil.propertyCopy(injuryRegAlterFormDTO, lc31_new);
/* 148 */     if (injuryRegAlterFormDTO.getAlc020() != null && !injuryRegAlterFormDTO.getAlc020().equals("")) {
/* 149 */       String alc020c = injuryRegAlterFormDTO.getAlc020().toString().substring(0, 10);
/* 150 */       Date alc020b = DateUtil.parseDateTime(String.valueOf(alc020c) + " " + injuryRegAlterFormDTO.getAlc020y() + ":" + injuryRegAlterFormDTO.getAlc020m() + ":" + injuryRegAlterFormDTO.getAlc020s());
/* 151 */       lc31_new.setAlc020(alc020b);
/*     */     } 
/* 153 */     if (injuryRegAlterFormDTO.getAlc026s() != null && !injuryRegAlterFormDTO.getAlc026s().equals("")) {
/* 154 */       lc31_new.setAlc026(DateUtil.parseDate(injuryRegAlterFormDTO.getAlc026s()));
/*     */     }
/* 156 */     if (injuryRegAlterFormDTO.getAlc019() != null && !injuryRegAlterFormDTO.getAlc019().equals("")) {
/* 157 */       Date alc019b = DateUtil.parseDateTime(String.valueOf(injuryRegAlterFormDTO.getAlc019().toString().substring(0, 10)) + " " + injuryRegAlterFormDTO.getAlc019y() + ":" + injuryRegAlterFormDTO.getAlc019m() + ":" + injuryRegAlterFormDTO.getAlc019s());
/* 158 */       lc31_new.setAlc019(alc019b);
/*     */     } 
/* 160 */     if (injuryRegAlterFormDTO.getAlc031s() != null && !injuryRegAlterFormDTO.getAlc031s().equals("")) {
/* 161 */       lc31_new.setAlc031(DateUtil.parseDate(injuryRegAlterFormDTO.getAlc031s()));
/*     */     }
/* 163 */     if (injuryRegAlterFormDTO.getAlc034s() != null && !injuryRegAlterFormDTO.getAlc034s().equals("")) {
/* 164 */       lc31_new.setAlc034(DateUtil.parseDate(injuryRegAlterFormDTO.getAlc034s()));
/*     */     }
/* 166 */     if (injuryRegAlterFormDTO.getElc013s() != null && !injuryRegAlterFormDTO.getElc013s().equals("")) {
/* 167 */       lc31_new.setElc013(DateUtil.parseDate(injuryRegAlterFormDTO.getElc013s()));
/*     */     }
/* 169 */     if (injuryRegAlterFormDTO.getAlc040() != null && !injuryRegAlterFormDTO.getAlc040().equals("")) {
/* 170 */       String alc040c = injuryRegAlterFormDTO.getAlc040().toString().substring(0, 10);
/* 171 */       Date alc040b = DateUtil.parseDateTime(String.valueOf(alc040c) + " " + injuryRegAlterFormDTO.getAlc040y() + ":" + injuryRegAlterFormDTO.getAlc040m() + ":" + injuryRegAlterFormDTO.getAlc040s());
/* 172 */       lc31_new.setAlc040(alc040b);
/*     */     } 
/*     */ 
/*     */     
/* 176 */     list = ArchivesAlterBS.propertyCompare(lc31_old, lc31_new, "LC31");
/*     */     
/* 178 */     for (ArchivesAlterDetailDTO dto : list) {
/* 179 */       if (dto.getEae015().equals("ALC019")) {
/* 180 */         dto.setEae017(DateUtil.formatDateTime(lc31_old.getAlc019()));
/* 181 */         dto.setEae018(DateUtil.formatDateTime(lc31_new.getAlc019()));
/*     */       } 
/* 183 */       if (dto.getEae015().equals("ALC020")) {
/* 184 */         dto.setEae017(DateUtil.formatDateTime(lc31_old.getAlc020()));
/* 185 */         dto.setEae018(DateUtil.formatDateTime(lc31_new.getAlc020()));
/*     */       } 
/* 187 */       if (dto.getEae015().equals("ALC040")) {
/* 188 */         dto.setEae017(DateUtil.formatDateTime(lc31_old.getAlc040()));
/* 189 */         dto.setEae018(DateUtil.formatDateTime(lc31_new.getAlc040()));
/*     */       } 
/*     */     } 
/*     */     
/* 193 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/* 194 */     PerBankAccountDTO personaccount = new PerBankAccountDTO();
/* 195 */     List<PerBankAccountDTO> list_acount = bs.search(injuryRegAlterFormDTO.getAac001());
/* 196 */     for (PerBankAccountDTO dto : list_acount) {
/* 197 */       if (dto.getAae100().equals("1") && dto.getAaa082().equals("230")) {
/* 198 */         BeanUtil.propertyCopy(dto, personaccount);
/*     */       }
/*     */     } 
/*     */     
/* 202 */     boolean flag = true;
/* 203 */     if ((!injuryRegAlterFormDTO.getAae008gr().equals(personaccount.getAae008()) || 
/* 204 */       !injuryRegAlterFormDTO.getAae009gr().equals(personaccount.getAae009()) || 
/* 205 */       !injuryRegAlterFormDTO.getAae010gr().equals(personaccount.getAae010())) && 
/* 206 */       injuryRegAlterFormDTO.getAae010gr() != null && !injuryRegAlterFormDTO.getAae010gr().equals("")) {
/* 207 */       flag = false;
/*     */       
/* 209 */       PerBankAccountDTO acoount_new = new PerBankAccountDTO();
/* 210 */       acoount_new.setAaz304(Long.valueOf(0L));
/* 211 */       acoount_new.setAac001(injuryRegAlterFormDTO.getAac001());
/* 212 */       acoount_new.setAaa082("230");
/* 213 */       acoount_new.setAae008(injuryRegAlterFormDTO.getAae008gr());
/* 214 */       acoount_new.setAae009(injuryRegAlterFormDTO.getAae009gr());
/* 215 */       acoount_new.setAae010(injuryRegAlterFormDTO.getAae010gr());
/* 216 */       acoount_new.setAae100("1");
/* 217 */       acoount_new.setAae036(HBUtil.getSysdate());
/* 218 */       bs.save(acoount_new);
/*     */       
/* 220 */       if (personaccount.getAaz304() != null && personaccount.getAaz304().longValue() != 0L) {
/* 221 */         personaccount.setAae100("0");
/* 222 */         personaccount.setAae036(HBUtil.getSysdate());
/* 223 */         bs.save(personaccount);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 230 */     items.addAll(list);
/* 231 */     if (flag && items.isEmpty()) {
/* 232 */       throw new AppException("娌℃湁淇敼锛屼笉闇€瑕佷繚瀛橈紒");
/*     */     }
/*     */     
/* 235 */     for (ArchivesAlterDetailDTO dto : items) {
/* 236 */       dto.setAaz308(aaz308);
/*     */     }
/*     */     
/* 239 */     injuryRegAlterBS.setValidFlag(injuryRegAlterFormDTO.getAaz127());
/*     */     
/* 241 */     ArchivesAlterDTO archivesAlterDTO = new ArchivesAlterDTO();
/* 242 */     archivesAlterDTO.setAaz308(aaz308);
/* 243 */     archivesAlterDTO.setAaz002(aaz002);
/* 244 */     archivesAlterDTO.setAae002(syscal.getPjym());
/* 245 */     archivesAlterDTO.setAac001(injuryRegAlterFormDTO.getAac001());
/* 246 */     archivesAlterDTO.setAaz159(insurePara.getAaz159());
/*     */     
/* 248 */     injuryRegAlterBS.setArchivesAlterDTO(archivesAlterDTO);
/* 249 */     injuryRegAlterBS.setItems(items);
/*     */     
/* 251 */     injuryRegAlterBS.save();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 269 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 277 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */   
/*     */   public TimeDTO selectTime(Long aaz127, Long aac001) {
/* 281 */     TimeDTO TDto = new TimeDTO();
/* 282 */     TDto.setAac001(aac001);
/* 283 */     TDto.setAaz127(aaz127);
/* 284 */     InjuryRegAlterBS injuryRegAlterBS = new InjuryRegAlterBS();
/* 285 */     return injuryRegAlterBS.selectTime(TDto);
/*     */   }
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getPersonAccount(Long aac001) throws AppException {
/* 290 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/* 291 */     PerBankAccountDTO personaccount = new PerBankAccountDTO();
/* 292 */     List<PerBankAccountDTO> list = bs.search(aac001);
/* 293 */     for (PerBankAccountDTO dto : list) {
/* 294 */       if (dto.getAae100().equals("1") && dto.getAaa082().equals("230")) {
/* 295 */         BeanUtil.propertyCopy(dto, personaccount);
/*     */       }
/*     */     } 
/* 298 */     return personaccount;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\injuryregalter\InjuryRegAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
