/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medicalinsurancePaymentImport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.medicalinsurancePaymentImportBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medicalinsurancePaymentImport.medicalinsurancePaymentImportDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medicalinsurancePaymentImport.medicalinsurancePaymentImportinfoDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class medicalinsurancePaymentImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<medicalinsurancePaymentImportinfoDTO> checkmedcainfo(String info) throws AppException {
/* 19 */     List<medicalinsurancePaymentImportinfoDTO> items = new ArrayList<medicalinsurancePaymentImportinfoDTO>();
/* 20 */     JSONArray jList = JSONArray.fromObject(info);
/* 21 */     for (int i = 0; i < jList.size(); i++) {
/* 22 */       JSONObject jObj = jList.getJSONObject(i);
/* 23 */       medicalinsurancePaymentImportinfoDTO dto = new medicalinsurancePaymentImportinfoDTO();
/*    */       
/* 25 */       if (jObj.containsKey("aaz107")) {
/* 26 */         dto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*    */       }
/* 28 */       if (jObj.containsKey("aae044")) {
/* 29 */         dto.setAae044(jObj.getString("aae044"));
/*    */       }
/* 31 */       if (jObj.containsKey("ekb020")) {
/* 32 */         dto.setEkb020(Double.valueOf(jObj.getDouble("ekb020")));
/*    */       }
/* 34 */       if (jObj.containsKey("akb071")) {
/* 35 */         dto.setAkb071(Double.valueOf(jObj.getDouble("akb071")));
/*    */       }
/* 37 */       if (jObj.containsKey("akb070")) {
/* 38 */         dto.setAkb070(Double.valueOf(jObj.getDouble("akb070")));
/*    */       }
/* 40 */       if (jObj.containsKey("ekb027")) {
/* 41 */         dto.setEkb027(Double.valueOf(jObj.getDouble("ekb027")));
/*    */       }
/* 43 */       if (jObj.containsKey("aae002")) {
/* 44 */         dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/*    */       }
/* 46 */       if (jObj.containsKey("aae013")) {
/* 47 */         dto.setAae013(jObj.getString("aae013"));
/*    */       }
/* 49 */       items.add(dto);
/*    */     } 
/*    */     
/* 52 */     medicalinsurancePaymentImportBS bs = new medicalinsurancePaymentImportBS();
/* 53 */     return bs.checkmedcainfo(items);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(medicalinsurancePaymentImportDTO info) throws AppException {
/* 59 */     medicalinsurancePaymentImportBS bs = new medicalinsurancePaymentImportBS();
/* 60 */     List<medicalinsurancePaymentImportinfoDTO> items = new ArrayList<medicalinsurancePaymentImportinfoDTO>();
/* 61 */     JSONArray jList = JSONArray.fromObject(info.getSaveData());
/* 62 */     for (int i = 0; i < jList.size(); i++) {
/* 63 */       JSONObject jObj = jList.getJSONObject(i);
/* 64 */       medicalinsurancePaymentImportinfoDTO dto = new medicalinsurancePaymentImportinfoDTO();
/* 65 */       if (jObj.containsKey("aaz107")) {
/* 66 */         dto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*    */       }
/* 68 */       if (jObj.containsKey("aae044")) {
/* 69 */         dto.setAae044(jObj.getString("aae044"));
/*    */       }
/* 71 */       if (jObj.containsKey("aae002")) {
/* 72 */         dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/*    */       }
/* 74 */       if (jObj.containsKey("ekb020")) {
/* 75 */         dto.setEkb020(Double.valueOf(jObj.getDouble("ekb020")));
/*    */       }
/* 77 */       if (jObj.containsKey("akb071")) {
/* 78 */         dto.setAkb071(Double.valueOf(jObj.getDouble("akb071")));
/*    */       }
/* 80 */       if (jObj.containsKey("akb070")) {
/* 81 */         dto.setAkb070(Double.valueOf(jObj.getDouble("akb070")));
/*    */       }
/* 83 */       if (jObj.containsKey("ekb027")) {
/* 84 */         dto.setEkb027(Double.valueOf(jObj.getDouble("ekb027")));
/*    */       }
/* 86 */       if (jObj.containsKey("aae013")) {
/* 87 */         dto.setAae013(jObj.getString("aae013"));
/*    */       }
/* 89 */       items.add(dto);
/*    */     } 
/* 91 */     info.setItems(items);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 99 */     bs.save(info);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medicalinsurancePaymentImport\medicalinsurancePaymentImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
