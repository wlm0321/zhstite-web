/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretire;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.insuredmgmt.alertretire.MedicalAccountDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedicalAccountsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<MedicalAccountDTO> checkPersonBatchInsureInfo(String ab02Data) throws AppException {
/* 23 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 24 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 25 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 26 */     List<MedicalAccountDTO> batchList = new ArrayList<MedicalAccountDTO>();
/* 27 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/* 28 */     for (int i = 0; i < ab02List.size(); i++) {
/* 29 */       JSONObject jObj = ab02List.getJSONObject(i);
/* 30 */       boolean checked = jObj.getBoolean("check");
/* 31 */       if (checked) {
/* 32 */         MedicalAccountDTO dto = new MedicalAccountDTO();
/* 33 */         StringBuffer error = new StringBuffer();
/* 34 */         if (jObj.containsKey("aac003"))
/* 35 */         { dto.setAac003(jObj.getString("aac003"));
/*    */ 
/*    */ 
/*    */           
/* 39 */           dto.setAae135(jObj.getString("aae135"));
/* 40 */           dto.setAae001(Long.valueOf(jObj.getLong("aae001")));
/*    */           
/* 42 */           dto.setEkb028(Double.valueOf(0.0D));
/* 43 */           dto.setEke132(Double.valueOf(0.0D));
/*    */           
/* 45 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 46 */           if (aae135.equalsIgnoreCase("Error"))
/* 47 */           { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 48 */             dto.setError(error.toString());
/* 49 */             batchList.add(dto); }
/*    */           else
/*    */           
/* 52 */           { dto.setAae135(aae135);
/*    */ 
/*    */             
/* 55 */             List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 56 */             if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 57 */             { dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 58 */               batchList.add(dto);
/*    */                }
/*    */             
/*    */             else
/*    */             
/* 63 */             { List<MedicalAccountDTO> list = bs.getMedicalAccountS(dto.getAae135(), dto.getAae001());
/* 64 */               if (list != null && !list.isEmpty()) {
/* 65 */                 dto.setEkb028(((MedicalAccountDTO)list.get(0)).getEkb028());
/* 66 */                 dto.setEke132(((MedicalAccountDTO)list.get(0)).getEke132());
/*    */               } 
/*    */               
/* 69 */               dto.setError(error.toString());
/* 70 */               batchList.add(dto); }  }  } else { break; }
/*    */       
/*    */       } 
/* 73 */     }  return batchList;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretire\MedicalAccountsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
