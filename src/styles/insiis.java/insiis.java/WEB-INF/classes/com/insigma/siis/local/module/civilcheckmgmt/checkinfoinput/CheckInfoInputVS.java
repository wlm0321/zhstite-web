/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.checkinfoinput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.checkinfoinput.CheckInfoInputBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.oldinforeg.OldInfoRegBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.checkinfoinput.CheckInfoInputFormDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CheckInfoInputVS
/*    */   extends VSSupport
/*    */ {
/*    */   public personInfoDTO checkPerson(String aac001) throws AppException {
/* 32 */     return (new CheckInfoInputBS()).checkPerson(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/* 42 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CheckInfoInputFormDTO dto) throws AppException {
/* 55 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/* 56 */     JSONArray jList = JSONArray.fromObject(dto.getHkc2Data());
/* 57 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00001", "2");
/* 58 */     for (int i = 0; i < jList.size(); i++) {
/* 59 */       JSONObject jObj = jList.getJSONObject(i);
/* 60 */       HKC2DTO dto1 = new HKC2DTO();
/* 61 */       dto1.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 62 */       dto1.setHkc023(jObj.getString("hkc023"));
/* 63 */       dto1.setAae044(jObj.getString("aae044"));
/* 64 */       dto1.setEac149(jObj.getString("eac149"));
/* 65 */       dto1.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/* 66 */       dto1.setHkc025(jObj.getString("hkc025"));
/* 67 */       dto1.setHkc026(jObj.getString("hkc026"));
/* 68 */       dto1.setHkc027(jObj.getString("hkc027"));
/* 69 */       dto1.setHkc028(jObj.getString("hkc028"));
/* 70 */       dto1.setHkc029(jObj.getString("hkc029"));
/* 71 */       dto1.setHkc030(jObj.getString("hkc030"));
/* 72 */       dto1.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/* 73 */       dto1.setHkc032(jObj.getString("hkc032"));
/* 74 */       dto1.setHkc033(jObj.getString("hkc033"));
/* 75 */       dto1.setHkc034(jObj.getString("hkc034"));
/* 76 */       dto1.setHkc072(jObj.getString("aae144"));
/* 77 */       dto1.setHkc073(jObj.getString("hkc073"));
/* 78 */       dto1.setHkc167(jObj.getString("hkc167"));
/* 79 */       dto1.setHkc168(jObj.getString("hkc168"));
/* 80 */       dto1.setAac011(jObj.getString("aac011"));
/*    */       
/* 82 */       items.add(dto1);
/*    */     } 
/* 84 */     dto.setAaz002((String)aaz002);
/* 85 */     CheckInfoInputBS bs = new CheckInfoInputBS();
/* 86 */     bs.setItems(items);
/* 87 */     bs.save(dto);
/* 88 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\checkinfoinput\CheckInfoInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
