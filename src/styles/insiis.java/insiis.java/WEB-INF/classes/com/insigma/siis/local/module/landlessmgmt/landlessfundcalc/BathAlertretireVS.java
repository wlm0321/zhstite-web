/*     */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlessfundcalc;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.BathAlertretireEventBS;
/*     */ import com.insigma.siis.local.module.landlessmgmt.landlessfundcalc.BathAlertretireDTO;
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
/*     */ public class BathAlertretireVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data) throws AppException {
/*  39 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  40 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  41 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  42 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  43 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  44 */     for (int i = 0; i < ac01List.size(); i++) {
/*  45 */       Long aac001; BatchInsureAndTerminateDTO dto; JSONObject jObj = ac01List.getJSONObject(i);
/*  46 */       boolean checked = jObj.getBoolean("check");
/*  47 */       if (checked)
/*  48 */       { aac001 = null;
/*  49 */         String aac003 = null;
/*  50 */         dto = new BatchInsureAndTerminateDTO();
/*  51 */         if (jObj.containsKey("aac003"))
/*  52 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/*  56 */           if (jObj.containsKey("aae135"))
/*  57 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  62 */             dto.setCheck(Boolean.valueOf(true));
/*  63 */             StringBuffer error = new StringBuffer();
/*  64 */             String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/*  65 */             if (aae135.equalsIgnoreCase("Error")) {
/*  66 */               error.append("韬唤璇佹牸寮忎笉瀵?");
/*  67 */               dto.setCheck(Boolean.valueOf(false));
/*  68 */               dto.setError(error.toString());
/*  69 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*  72 */             dto.setAae135(aae135);
/*     */             
/*  74 */             List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/*  75 */             if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/*  76 */               dto.setCheck(Boolean.valueOf(false));
/*  77 */               dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/*  78 */               batchList.add(dto); continue;
/*     */             } 
/*  80 */             if (ac01Lst.size() > 1) {
/*  81 */               dto.setCheck(Boolean.valueOf(false));
/*  82 */               dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯 ");
/*  83 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*  86 */             aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/*  87 */             aac003 = ((Ac01)ac01Lst.get(0)).getAac003();
/*  88 */             if (!aac003.equals(dto.getAac003())) {
/*  89 */               dto.setCheck(Boolean.valueOf(false));
/*  90 */               dto.setError("浜哄憳韬唤璇佺浉鍚屼絾濮撳悕涓嶅悓 ");
/*  91 */               batchList.add(dto);
/*     */               
/*     */               continue;
/*     */             } 
/*     */             
/*  96 */             if (aac001 != null)
/*  97 */             { RetireInfoDTO ridto = bs.getInsureInfo(aac001, "13");
/*  98 */               if (ridto == null || ridto.getAaz159() == null || ridto.getAaz159().longValue() == 0L)
/*  99 */               { error.append("璇ヤ汉鏈弬鍔犺寰佸湴鎴栬€呬笉鏄甯哥殑鍦ㄨ亴鍙備繚");
/* 100 */                 dto.setCheck(Boolean.valueOf(false));
/* 101 */                 dto.setError(error.toString());
/* 102 */                 dto.setAac001(aac001);
/* 103 */                 batchList.add(dto); }
/*     */               else
/*     */               
/* 106 */               { dto.setEac001(ridto.getEac001());
/* 107 */                 dto.setAab001(ridto.getAab001());
/* 108 */                 dto.setAab004(ridto.getAab004());
/* 109 */                 dto.setAaz159(ridto.getAaz159());
/*     */ 
/*     */                 
/* 112 */                 dto.setAac001(aac001);
/* 113 */                 dto.setCheck(Boolean.valueOf(true));
/* 114 */                 batchList.add(dto); }  continue; }  } else { break; }  } else { break; }  } else { continue; }  dto.setAac001(aac001); dto.setCheck(Boolean.valueOf(true)); batchList.add(dto);
/*     */     } 
/*     */     
/* 117 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void bathsave(BathAlertretireDTO dto) throws AppException {
/* 123 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 124 */     logDto.setAaa121("A20084");
/* 125 */     Long aaz002 = null;
/*     */     try {
/* 127 */       aaz002 = BusinessLogBS.initializeBusLog("A20084", "1");
/* 128 */     } catch (Exception e) {
/* 129 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 131 */     dto.setAaz002(aaz002);
/* 132 */     BathAlertretireEventBS bs = new BathAlertretireEventBS();
/* 133 */     bs.save(dto);
/* 134 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 149 */     HBSession session = HBUtil.getHBSession();
/* 150 */     BathAlertretireEventBS eventbs = new BathAlertretireEventBS();
/* 151 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 152 */     query.setLong("aaz002", aaz002.longValue());
/* 153 */     List<Aa50> listAa50 = query.list();
/* 154 */     if (listAa50.size() <= 0) {
/* 155 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 157 */     for (int i = 0; i < listAa50.size(); i++) {
/* 158 */       Aa50 aa50 = listAa50.get(i);
/* 159 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 160 */         eventbs.load(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 163 */     eventbs.audit();
/* 164 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlessfundcalc\BathAlertretireVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
