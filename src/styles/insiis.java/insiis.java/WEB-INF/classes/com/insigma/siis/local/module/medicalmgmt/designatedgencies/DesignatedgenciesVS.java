/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.designatedgencies;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.designatedgencies.DesignatedagenciesBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.designatedgencies.DesignatedagenciesDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.designatedgencies.DesignatedagenciesinfoDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DesignatedgenciesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<DesignatedagenciesinfoDTO> checkmedcainfo(String info) throws AppException {
/* 19 */     List<DesignatedagenciesinfoDTO> items = new ArrayList<DesignatedagenciesinfoDTO>();
/* 20 */     JSONArray jList = JSONArray.fromObject(info);
/* 21 */     for (int i = 0; i < jList.size(); i++) {
/* 22 */       JSONObject jObj = jList.getJSONObject(i);
/* 23 */       DesignatedagenciesinfoDTO dto = new DesignatedagenciesinfoDTO();
/*    */       
/* 25 */       if (jObj.containsKey("aaz107")) {
/* 26 */         dto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*    */       }
/* 28 */       if (jObj.containsKey("aae044")) {
/* 29 */         dto.setAae044(jObj.getString("aae044").trim());
/*    */       }
/* 31 */       if (jObj.containsKey("akb029")) {
/* 32 */         dto.setAkb029(jObj.getString("akb029").trim());
/*    */       }
/* 34 */       if (jObj.containsKey("akb030")) {
/* 35 */         dto.setAkb030(jObj.getString("akb030").trim());
/*    */       }
/* 37 */       if (jObj.containsKey("ekf004")) {
/* 38 */         dto.setEkf004(jObj.getString("ekf004").trim());
/*    */       }
/* 40 */       if (jObj.containsKey("akb031")) {
/* 41 */         dto.setAkb031(jObj.getString("akb031").trim());
/*    */       }
/* 43 */       items.add(dto);
/*    */     } 
/*    */     
/* 46 */     DesignatedagenciesBS bs = new DesignatedagenciesBS();
/* 47 */     return bs.checkmedcainfo(items);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DesignatedagenciesDTO info) throws AppException {
/* 53 */     DesignatedagenciesBS bs = new DesignatedagenciesBS();
/* 54 */     List<DesignatedagenciesinfoDTO> items = new ArrayList<DesignatedagenciesinfoDTO>();
/* 55 */     JSONArray jList = JSONArray.fromObject(info.getSaveData());
/* 56 */     for (int i = 0; i < jList.size(); i++) {
/* 57 */       JSONObject jObj = jList.getJSONObject(i);
/* 58 */       DesignatedagenciesinfoDTO dto = new DesignatedagenciesinfoDTO();
/* 59 */       if (jObj.containsKey("aaz107")) {
/* 60 */         dto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/*    */       }
/* 62 */       if (jObj.containsKey("aae044")) {
/* 63 */         dto.setAae044(jObj.getString("aae044").trim());
/*    */       }
/* 65 */       if (jObj.containsKey("akb029")) {
/* 66 */         dto.setAkb029(jObj.getString("akb029").trim());
/*    */       }
/* 68 */       if (jObj.containsKey("akb030")) {
/* 69 */         dto.setAkb030(jObj.getString("akb030").trim());
/*    */       }
/* 71 */       if (jObj.containsKey("ekf004")) {
/* 72 */         dto.setEkf004(jObj.getString("ekf004").trim());
/*    */       }
/* 74 */       if (jObj.containsKey("akb031")) {
/* 75 */         dto.setAkb031(jObj.getString("akb031").trim());
/*    */       }
/* 77 */       items.add(dto);
/*    */     } 
/* 79 */     info.setItems(items);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 87 */     bs.save(info);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\designatedgencies\DesignatedgenciesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
