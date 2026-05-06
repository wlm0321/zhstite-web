/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.oldedgeinfomodify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*    */ import com.insigma.siis.local.business.civilmgmt.oldedgeinfomodify.OldEdgeInfoModifyBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.oldinforeg.OldInfoRegBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.oldedgeinfomodify.OldEdgeInfoModifyFormDTO;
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
/*    */ public class OldEdgeIndoModifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public AlterInfoDTO checkPerson(Long aac001) throws AppException {
/* 29 */     return (new OldEdgeInfoModifyBS()).checkPerson(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/* 39 */     return (new OldInfoRegBS()).changeHkc009(hkc009);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OldEdgeInfoModifyFormDTO dto) throws AppException {
/* 50 */     List<HKC2DTO> items = new ArrayList<HKC2DTO>();
/* 51 */     JSONArray jList = JSONArray.fromObject(dto.getHkc2Data());
/* 52 */     Long aaz002 = BusinessLogBS.initializeBusLog("H00001", "2");
/* 53 */     for (int i = 0; i < jList.size(); i++) {
/* 54 */       JSONObject jObj = jList.getJSONObject(i);
/* 55 */       HKC2DTO dto1 = new HKC2DTO();
/* 56 */       dto1.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 57 */       dto1.setHkc023(jObj.getString("hkc023"));
/* 58 */       dto1.setAae044(jObj.getString("aae044"));
/* 59 */       dto1.setEac149(jObj.getString("eac149"));
/* 60 */       dto1.setHkc024(Short.valueOf(Short.parseShort(jObj.getString("age").equals("") ? "0" : jObj.getString("age"))));
/* 61 */       dto1.setHkc025(jObj.getString("hkc025"));
/* 62 */       dto1.setHkc026(jObj.getString("hkc026"));
/* 63 */       dto1.setHkc027(jObj.getString("hkc027"));
/* 64 */       dto1.setHkc028(jObj.getString("hkc028"));
/* 65 */       dto1.setHkc029(jObj.getString("hkc029"));
/* 66 */       dto1.setHkc030(jObj.getString("hkc030"));
/* 67 */       dto1.setHkc031(Double.valueOf(Double.parseDouble(jObj.getString("hkc031").equals("") ? "0" : jObj.getString("hkc031"))));
/* 68 */       dto1.setHkc032(jObj.getString("hkc032"));
/* 69 */       dto1.setHkc033(jObj.getString("hkc033"));
/* 70 */       dto1.setHkc034(jObj.getString("hkc034"));
/* 71 */       dto1.setHkc072(jObj.getString("aae144"));
/* 72 */       dto1.setHkc073(jObj.getString("hkc073"));
/* 73 */       dto1.setHkc167(jObj.getString("hkc167"));
/* 74 */       dto1.setHkc168(jObj.getString("hkc168"));
/* 75 */       dto1.setAac011(jObj.getString("aac011"));
/*    */       
/* 77 */       items.add(dto1);
/*    */     } 
/* 79 */     OldEdgeInfoModifyBS bs = new OldEdgeInfoModifyBS();
/* 80 */     bs.setItems(items);
/* 81 */     bs.save(dto);
/* 82 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\oldedgeinfomodify\OldEdgeIndoModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
