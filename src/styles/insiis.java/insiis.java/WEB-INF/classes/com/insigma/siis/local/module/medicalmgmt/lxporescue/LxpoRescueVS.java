/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.lxporescue;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.LxpoRescueBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.lxporescue.LxpoRescueDTO;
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
/*    */ public class LxpoRescueVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<LxpoRescueDTO> getlxpoInfo(LxpoRescueDTO dto) throws AppException {
/* 21 */     return (new LxpoRescueBS()).getlxpoInfo(dto);
/*    */   }
/*    */   public List<LxpoRescueDTO> getlxpoInfosh(LxpoRescueDTO dto) throws AppException {
/* 24 */     return (new LxpoRescueBS()).getlxpoInfosh(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(LxpoRescueDTO lxpodto) throws AppException {
/* 32 */     (new LxpoRescueBS()).save(lxpodto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(LxpoRescueDTO lxpodto) throws AppException {
/* 41 */     LxpoRescueBS bzbs = new LxpoRescueBS();
/* 42 */     JSONArray jList = JSONArray.fromObject(lxpodto.getGridData());
/* 43 */     for (int m = 0; m < jList.size(); m++) {
/* 44 */       JSONObject jObj = jList.getJSONObject(m);
/* 45 */       boolean checked = jObj.getBoolean("check");
/* 46 */       if (checked) {
/* 47 */         Long aaz216 = Long.valueOf(jObj.getString("aaz216"));
/* 48 */         Long aaz002 = Long.valueOf(jObj.getString("aaz002"));
/* 49 */         String aae016n = "1";
/* 50 */         bzbs.audit(aaz216, aaz002, aae016n);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\lxporescue\LxpoRescueVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
