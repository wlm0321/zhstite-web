/*     */ package WEB.com.insigma.siis.local.module.fundcollection.medicarefundback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.MedicareFundBackDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.module.fundcollection.medicareback.MedicareBackDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class MedicareFundBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<MedicareBackDTO> checkPersonBatchInsureInfo(String ac01Data, String aaa121, Double aaa122, Double aaa123, Double aic020, Long aae002) throws AppException {
/*  40 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  41 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  42 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     PersonnelCollectBS pcbs = new PersonnelCollectBS();
/*  45 */     List<MedicareBackDTO> batchList = new ArrayList<MedicareBackDTO>();
/*  46 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  47 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  48 */     for (int i = 0; i < ac01List.size(); i++) {
/*  49 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  50 */       boolean checked = jObj.getBoolean("check");
/*  51 */       if (checked) {
/*  52 */         Long aac001 = null;
/*  53 */         Long aac006 = null;
/*  54 */         String aac004 = null;
/*  55 */         MedicareBackDTO dto = new MedicareBackDTO();
/*  56 */         StringBuffer error = new StringBuffer();
/*  57 */         if (jObj.containsKey("aac003")) {
/*  58 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/*  60 */           error.append("濮撳悕涓嶈兘涓虹┖ ");
/*  61 */           dto.setCheck(false);
/*  62 */           dto.setError(error.toString());
/*  63 */           batchList.add(dto);
/*     */           i++;
/*     */         } 
/*  66 */         if (jObj.containsKey("aae135")) {
/*  67 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/*  69 */           error.append("濮撳悕涓嶈兘涓虹┖ ");
/*  70 */           dto.setCheck(false);
/*  71 */           dto.setError(error.toString());
/*  72 */           batchList.add(dto);
/*     */           
/*     */           i++;
/*     */         } 
/*  76 */         dto.setCheck(true);
/*     */         
/*  78 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/*  79 */         if (aae135.equalsIgnoreCase("Error")) {
/*  80 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/*  81 */           dto.setCheck(false);
/*  82 */           dto.setError(error.toString());
/*  83 */           batchList.add(dto);
/*     */         } else {
/*     */           
/*  86 */           dto.setAae135(aae135);
/*     */ 
/*     */           
/*  89 */           List<Ac01> ac01Lst = personPublicBS
/*  90 */             .findcheckPersonInfoByIdCard(dto.getAae135());
/*  91 */           if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0)
/*  92 */           { dto.setCheck(false);
/*  93 */             dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/*  94 */             batchList.add(dto); }
/*     */           
/*  96 */           else if (ac01Lst.size() > 1)
/*  97 */           { dto.setCheck(false);
/*  98 */             dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/*  99 */             batchList.add(dto);
/*     */              }
/*     */           
/* 102 */           else if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003()))
/* 103 */           { dto.setCheck(false);
/* 104 */             dto.setError("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + 
/* 105 */                 "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/* 106 */             batchList.add(dto); }
/*     */           else
/*     */           
/* 109 */           { aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/* 110 */             aac006 = ((Ac01)ac01Lst.get(0)).getAac006();
/* 111 */             aac004 = ((Ac01)ac01Lst.get(0)).getAac004();
/* 112 */             dto.setAac001(aac001);
/*     */ 
/*     */             
/* 115 */             dto.setAic002(Long.valueOf(jObj.getLong("aic002")));
/* 116 */             dto.setAic003(Long.valueOf(jObj.getLong("aic003")));
/* 117 */             dto.setAic004(Long.valueOf(jObj.getLong("aic004")));
/* 118 */             dto.setCheckid(i);
/* 119 */             dto.setSno(sno);
/* 120 */             dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 121 */             batchList.add(dto); } 
/*     */         } 
/*     */       } 
/* 124 */     }  return batchList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(MedicareFundBackDTO dto) throws AppException {
/* 151 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20118", "1");
/* 152 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Aala");
/* 153 */     Aa1aBS.save6Obj(dto, aaz002, aaz308, "save");
/* 154 */     AuditManager.addAudit(aaz002);
/* 155 */     return aaz002;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 158 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, aaz002));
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
/*     */     try {
/* 177 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 178 */     } catch (Exception e) {
/* 179 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\medicarefundback\MedicareFundBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
