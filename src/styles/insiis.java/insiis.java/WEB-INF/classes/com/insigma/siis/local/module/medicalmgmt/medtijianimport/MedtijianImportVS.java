/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijianimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianImportBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijianimport.MedtijianImportDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijianimport.MedtijianImportinfoDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ public class MedtijianImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<MedtijianImportinfoDTO> checkmedinfo(Long eke054, String info) throws AppException {
/* 20 */     List<MedtijianImportinfoDTO> items = new ArrayList<MedtijianImportinfoDTO>();
/* 21 */     JSONArray jList = JSONArray.fromObject(info);
/* 22 */     for (int i = 0; i < jList.size(); i++) {
/* 23 */       JSONObject jObj = jList.getJSONObject(i);
/* 24 */       MedtijianImportinfoDTO dto = new MedtijianImportinfoDTO();
/*    */       
/* 26 */       if (jObj.containsKey("abc100")) {
/* 27 */         dto.setAbc100(Long.valueOf(jObj.getLong("abc100")));
/*    */       }
/* 29 */       if (jObj.containsKey("aac003")) {
/* 30 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 32 */       if (jObj.containsKey("aae135")) {
/* 33 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 35 */       if (jObj.containsKey("eke083")) {
/* 36 */         dto.setEke083(Double.valueOf(jObj.getDouble("eke083")));
/*    */       }
/* 38 */       if (jObj.containsKey("aae013")) {
/* 39 */         dto.setAae013(jObj.getString("aae013"));
/*    */       }
/* 41 */       items.add(dto);
/*    */     } 
/*    */     
/* 44 */     MedtijianImportBS bs = new MedtijianImportBS();
/* 45 */     return bs.checkmedinfo(eke054, items);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(MedtijianImportDTO bsdto) throws AppException {
/* 50 */     Long aaz002 = new Long(0L);
/*    */     try {
/* 52 */       aaz002 = BusinessLogBS.initializeBusLog("K10080", "2");
/*    */     }
/* 54 */     catch (Exception e) {
/* 55 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/*    */     
/* 58 */     MedtijianImportBS bs = new MedtijianImportBS();
/* 59 */     List<MedtijianImportinfoDTO> items = new ArrayList<MedtijianImportinfoDTO>();
/* 60 */     JSONArray jList = JSONArray.fromObject(bsdto.getSaveData());
/* 61 */     for (int i = 0; i < jList.size(); i++) {
/* 62 */       JSONObject jObj = jList.getJSONObject(i);
/* 63 */       MedtijianImportinfoDTO dto = new MedtijianImportinfoDTO();
/* 64 */       if (jObj.containsKey("aac003")) {
/* 65 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 67 */       if (jObj.containsKey("aae135")) {
/* 68 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/* 70 */       if (jObj.containsKey("eke083")) {
/* 71 */         dto.setEke083(Double.valueOf(jObj.getDouble("eke083")));
/*    */       }
/* 73 */       if (jObj.containsKey("aae013")) {
/* 74 */         dto.setAae013(jObj.getString("aae013"));
/*    */       }
/* 76 */       items.add(dto);
/*    */     } 
/* 78 */     bsdto.setItems(items);
/* 79 */     bsdto.setAaz002(aaz002);
/* 80 */     bs.save(bsdto);
/*    */     
/* 82 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijianimport\MedtijianImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
