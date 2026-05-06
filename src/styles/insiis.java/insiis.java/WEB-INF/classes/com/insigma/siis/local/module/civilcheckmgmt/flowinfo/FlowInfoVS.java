/*    */ package WEB.com.insigma.siis.local.module.civilcheckmgmt.flowinfo;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilcheckmgmt.flowinfo.FlowInfoBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*    */ import com.insigma.siis.local.module.civilcheckmgmt.flowinfo.FlowInfoFormDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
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
/*    */ public class FlowInfoVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<TownCheckDTO> takeHK25(Long aac001) throws AppException {
/* 28 */     return (new FlowInfoBS()).takeInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AlterInfoDTO checkPerson(InterfaceQueryDTO dto) throws AppException {
/* 38 */     return (new FlowInfoBS()).checkPerson(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(FlowInfoFormDTO dto) throws Exception {
/* 46 */     FlowInfoBS bs = new FlowInfoBS();
/* 47 */     if (dto.getFlag().equals("2")) {
/*    */       
/* 49 */       List<FlowInfoFormDTO> items = new ArrayList<FlowInfoFormDTO>();
/* 50 */       JSONArray jList = JSONArray.fromObject(dto.getInfoList());
/* 51 */       for (int i = 0; i < jList.size(); i++) {
/* 52 */         JSONObject jObj = jList.getJSONObject(i);
/* 53 */         FlowInfoFormDTO dto1 = new FlowInfoFormDTO();
/* 54 */         dto1.setAac001(Long.valueOf(Long.parseLong(jObj.getString("aac001"))));
/* 55 */         dto1.setHkc001(Long.valueOf(Long.parseLong(jObj.getString("hkc001"))));
/* 56 */         dto1.setFlag(jObj.getString("flag"));
/* 57 */         dto1.setHkc142(jObj.getString("hkc142"));
/* 58 */         items.add(dto1);
/*    */       } 
/* 60 */       bs.setItems(items);
/*    */     } 
/*    */     
/* 63 */     if (dto.getFlag().equals("9")) {
/* 64 */       bs.reback(dto);
/*    */     } else {
/* 66 */       dto.setHkc037((new CivilUtil()).takeUserArea());
/* 67 */       bs.save(dto);
/*    */     } 
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilcheckmgmt\flowinfo\FlowInfoVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
