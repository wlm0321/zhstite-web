/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.stop221sixmonths;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Stop221SixMonthsBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stop221sixmonths.Stop221SixMonthsDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.Ac23DTO;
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
/*    */ public class Stop221SixMonthsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ac23DTO> findStopInfo(String aac001) throws AppException {
/* 26 */     Stop221SixMonthsBS bs = new Stop221SixMonthsBS();
/* 27 */     return bs.findStopInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long findOPSENO(Long aaz002) throws AppException {
/* 38 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 39 */     return bs.findOPSENO(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long nostopSave(String nostopInfo) throws AppException {
/* 49 */     Stop221SixMonthsBS bs = new Stop221SixMonthsBS();
/* 50 */     return bs.nostopSave(nostopInfo);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(Stop221SixMonthsDTO svdto) throws AppException {
/* 59 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 60 */     logDto.setAaa121("A30080");
/* 61 */     Long aaz002 = null;
/*    */     try {
/* 63 */       aaz002 = BusinessLogBS.initializeBusLog("A30080", "1");
/* 64 */     } catch (Exception e) {
/* 65 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 67 */     svdto.setAaz002(aaz002);
/* 68 */     JSONArray jList = JSONArray.fromObject(svdto.getStopInfoData());
/* 69 */     List<Ac23DTO> ac23Lst = new ArrayList<Ac23DTO>();
/* 70 */     for (int i = 0; i < jList.size(); i++) {
/* 71 */       JSONObject jo = jList.getJSONObject(i);
/* 72 */       if (jo.getBoolean("check")) {
/* 73 */         Ac23DTO dto = new Ac23DTO();
/* 74 */         dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 75 */         dto.setAaz308(Long.valueOf(jo.getLong("aaz308")));
/* 76 */         dto.setEac160(jo.getString("eac160"));
/* 77 */         ac23Lst.add(dto);
/*    */       } 
/*    */     } 
/* 80 */     svdto.setList(ac23Lst);
/* 81 */     Stop221SixMonthsBS bs = new Stop221SixMonthsBS();
/* 82 */     bs.save(svdto);
/* 83 */     return aaz002;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\stop221sixmonths\Stop221SixMonthsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
