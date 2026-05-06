/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicareDzHzBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.viewyearpersonmodify.MediCareSaveDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class MedicareDzHzVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data) throws AppException {
/*  32 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  33 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  34 */     SysCal syscal = new SysCal();
/*  35 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  36 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  37 */     for (int i = 0; i < ac01List.size(); i++) {
/*  38 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  39 */       boolean checked = jObj.getBoolean("check");
/*  40 */       if (checked) {
/*  41 */         Long aac001 = null;
/*  42 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/*  43 */         if (jObj.containsKey("aac003"))
/*  44 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/*  48 */           if (jObj.containsKey("aae135"))
/*  49 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/*  53 */             if (jObj.containsKey("aae022"))
/*  54 */             { dto.setAae022(jObj.getString("aae022"));
/*     */ 
/*     */ 
/*     */               
/*  58 */               if (jObj.containsKey("aae035"))
/*  59 */               { dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  65 */                 dto.setCheck(Boolean.valueOf(true));
/*  66 */                 StringBuffer error = new StringBuffer();
/*  67 */                 if (dto.getAae035().longValue() > syscal.getOpym().longValue())
/*  68 */                 { error.append("鍒掑叆鏃堕棿澶т簬涓氬姟鏈?");
/*  69 */                   dto.setCheck(Boolean.valueOf(false));
/*  70 */                   dto.setError(error.toString());
/*  71 */                   batchList.add(dto);
/*     */                    }
/*     */                 
/*     */                 else
/*     */                 
/*  76 */                 { String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/*  77 */                   if (aae135.equalsIgnoreCase("Error"))
/*  78 */                   { error.append("韬唤璇佹牸寮忎笉瀵?");
/*  79 */                     dto.setCheck(Boolean.valueOf(false));
/*  80 */                     dto.setError(error.toString());
/*  81 */                     batchList.add(dto); }
/*     */                   else
/*     */                   
/*  84 */                   { dto.setAae135(aae135);
/*     */                     
/*  86 */                     List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/*  87 */                     if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0)
/*  88 */                     { dto.setCheck(Boolean.valueOf(false));
/*  89 */                       dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/*  90 */                       batchList.add(dto);
/*     */                        }
/*     */                     
/*  93 */                     else if (ac01Lst.size() > 1)
/*  94 */                     { dto.setCheck(Boolean.valueOf(false));
/*  95 */                       dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/*  96 */                       batchList.add(dto);
/*     */                       
/*     */                        }
/*     */                     
/* 100 */                     else if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003()))
/* 101 */                     { dto.setCheck(Boolean.valueOf(false));
/* 102 */                       dto.setError("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/* 103 */                       batchList.add(dto); }
/*     */                     else
/*     */                     
/* 106 */                     { aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/* 107 */                       Query query = HBUtil.getHBSession().createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='20'");
/* 108 */                       query.setLong("aac001", aac001.longValue());
/* 109 */                       List<Ac02> ac02Lst = query.list();
/* 110 */                       if (ac02Lst == null || ac02Lst.isEmpty())
/* 111 */                       { dto.setCheck(Boolean.valueOf(false));
/* 112 */                         dto.setError("璇ヤ汉娌℃湁鍖讳繚闄╃锛?);
/* 113 */                         batchList.add(dto);
/*     */                          }
/*     */                       
/*     */                       else
/*     */                       
/*     */                       { 
/* 119 */                         dto.setAac001(aac001);
/* 120 */                         dto.setCheck(Boolean.valueOf(true));
/* 121 */                         batchList.add(dto); }  }  }  }  } else { break; }  } else { break; }  } else { break; }  } else { break; }
/*     */       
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
/*     */   public Long MediCaresave(MediCareSaveDTO savedto) throws AppException {
/* 142 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 143 */     logDto.setAaa121("A90114");
/* 144 */     Long aaz002 = null;
/*     */     try {
/* 146 */       aaz002 = BusinessLogBS.initializeBusLog("A90114", "1");
/* 147 */     } catch (Exception e) {
/* 148 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 150 */     savedto.setAaz002(aaz002);
/* 151 */     MedicareDzHzBS bs = new MedicareDzHzBS();
/* 152 */     bs.save(savedto);
/* 153 */     AuditManager.addAudit(aaz002);
/* 154 */     return aaz002;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\viewyearpersonmodify\MedicareDzHzVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
