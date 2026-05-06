/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medaccountadjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountAdjustEventBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.UnitsMedadjustApplyEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.accoutmgmt.medaccountadjust.UnitsMedadjustApplyDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class UnitsMedadjustApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data) throws AppException {
/*  41 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  42 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  43 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  44 */     StringBuffer error = new StringBuffer();
/*  45 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  46 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  47 */     for (int i = 0; i < ac01List.size(); i++) {
/*  48 */       Long aac001; String eac001; BatchInsureAndTerminateDTO dto; JSONObject jObj = ac01List.getJSONObject(i);
/*  49 */       boolean checked = jObj.getBoolean("check");
/*  50 */       if (checked)
/*  51 */       { aac001 = null;
/*  52 */         String aac003 = null;
/*  53 */         eac001 = null;
/*  54 */         dto = new BatchInsureAndTerminateDTO();
/*  55 */         if (jObj.containsKey("aac003")) {
/*  56 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/*  58 */           error.append("濮撳悕涓嶈兘涓虹┖");
/*  59 */           dto.setCheck(Boolean.valueOf(false));
/*  60 */           dto.setError(error.toString());
/*  61 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  64 */         if (jObj.containsKey("aae135")) {
/*  65 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/*  67 */           error.append("韬唤璇佷笉鑳戒负绌?);
/*  68 */           dto.setCheck(Boolean.valueOf(false));
/*  69 */           dto.setError(error.toString());
/*  70 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  73 */         if (jObj.containsKey("ezd001")) {
/*  74 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         } else {
/*  76 */           error.append("璐︽埛鏍囧織涓嶈兘涓虹┖");
/*  77 */           dto.setCheck(Boolean.valueOf(false));
/*  78 */           dto.setError(error.toString());
/*  79 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  82 */         if (jObj.containsKey("aae023")) {
/*  83 */           dto.setAae023(jObj.getString("aae023"));
/*     */         } else {
/*  85 */           error.append("璋冩暣閲戦涓嶈兘涓虹┖");
/*  86 */           dto.setCheck(Boolean.valueOf(false));
/*  87 */           dto.setError(error.toString());
/*  88 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/*  92 */         dto.setCheck(Boolean.valueOf(true));
/*  93 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/*  94 */         if (aae135.equalsIgnoreCase("Error")) {
/*  95 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/*  96 */           dto.setCheck(Boolean.valueOf(false));
/*  97 */           dto.setError(error.toString());
/*  98 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 101 */         dto.setAae135(aae135);
/*     */         
/* 103 */         List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/* 104 */         if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/* 105 */           dto.setCheck(Boolean.valueOf(false));
/* 106 */           dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 107 */           batchList.add(dto); continue;
/*     */         } 
/* 109 */         if (ac01Lst.size() > 1) {
/* 110 */           dto.setCheck(Boolean.valueOf(false));
/* 111 */           dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯 ");
/* 112 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 115 */         aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/* 116 */         aac003 = ((Ac01)ac01Lst.get(0)).getAac003();
/* 117 */         eac001 = ((Ac01)ac01Lst.get(0)).getEac001();
/* 118 */         if (!aac003.equals(dto.getAac003())) {
/* 119 */           dto.setCheck(Boolean.valueOf(false));
/* 120 */           dto.setError("浜哄憳韬唤璇佺浉鍚屼絾濮撳悕涓嶅悓 ");
/* 121 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/*     */         
/* 126 */         if (aac001 != null)
/* 127 */         { List<Ac20DTO> ac20Lst = bs.medadjustCheck(aac001, "20", dto.getEzd001());
/* 128 */           if (ac20Lst == null || ac20Lst.isEmpty())
/* 129 */           { dto.setCheck(Boolean.valueOf(false));
/* 130 */             dto.setError("璇ヤ汉鍛樻病鏈夊弬鍔犺繃鍖讳繚" + CodeManager.getValueByCode("EZD001", dto.getEzd001()));
/* 131 */             batchList.add(dto); }
/*     */           else
/* 133 */           { if (ac20Lst.size() == 1) {
/* 134 */               if (((Ac20DTO)ac20Lst.get(0)).getAac031().equalsIgnoreCase("1")) {
/* 135 */                 dto.setText("鍦ㄥ崟浣? + ((Ac20DTO)ac20Lst.get(0)).getAab001() + "鍦ㄧ即璐?);
/*     */               } else {
/* 137 */                 dto.setText("鍦ㄥ崟浣? + ((Ac20DTO)ac20Lst.get(0)).getAab001() + "涓柇");
/*     */               } 
/* 139 */             } else if (ac20Lst.size() > 1) {
/* 140 */               int flag1 = 0;
/* 141 */               String aab001 = null;
/* 142 */               for (int s = 0; s < ac20Lst.size(); s++) {
/* 143 */                 if (((Ac20DTO)ac20Lst.get(s)).getAac031().equalsIgnoreCase("1")) {
/* 144 */                   flag1 = 1;
/* 145 */                   aab001 = ((Ac20DTO)ac20Lst.get(s)).getAab001();
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 149 */               if (flag1 == 1) {
/* 150 */                 dto.setText("鍦ㄥ崟浣? + aab001 + "鍦ㄧ即璐?);
/*     */               } else {
/* 152 */                 dto.setText("鍦ㄥ崟浣? + ((Ac20DTO)ac20Lst.get(0)).getAab001() + "涓柇");
/*     */               } 
/*     */             } 
/*     */             
/* 156 */             dto.setAac001(aac001);
/* 157 */             dto.setEac001(eac001);
/* 158 */             dto.setCheck(Boolean.valueOf(true));
/* 159 */             batchList.add(dto); }  continue; }  } else { continue; }  dto.setAac001(aac001); dto.setEac001(eac001); dto.setCheck(Boolean.valueOf(true)); batchList.add(dto);
/*     */     } 
/*     */     
/* 162 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void UnitsAccountSave(UnitsMedadjustApplyDTO savedto) throws AppException {
/* 168 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 169 */     logDto.setAaa121("A90113");
/* 170 */     Long aaz002 = null;
/*     */     try {
/* 172 */       aaz002 = BusinessLogBS.initializeBusLog("A90113", "1");
/* 173 */     } catch (Exception e) {
/* 174 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 176 */     savedto.setAaz002(aaz002);
/* 177 */     UnitsMedadjustApplyEventBS bs = new UnitsMedadjustApplyEventBS();
/* 178 */     bs.save(savedto);
/* 179 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 189 */     HBSession session = HBUtil.getHBSession();
/* 190 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 191 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 192 */     List<Aa50> list_aa50 = query_aa50.list();
/* 193 */     OldAccountAdjustEventBS bs = new OldAccountAdjustEventBS();
/* 194 */     for (int i = 0; i < list_aa50.size(); i++) {
/*     */       
/* 196 */       Aa50 aa50 = list_aa50.get(i);
/* 197 */       if ("ACA1".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/* 199 */         bs.load(aa50.getAaz308());
/* 200 */         bs.audit();
/*     */       } 
/*     */     } 
/* 203 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medaccountadjust\UnitsMedadjustApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
