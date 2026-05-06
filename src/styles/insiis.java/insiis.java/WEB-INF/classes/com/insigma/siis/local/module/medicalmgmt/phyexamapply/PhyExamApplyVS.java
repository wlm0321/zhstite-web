/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.phyexamapply;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.PhyExamApplyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.PhyExamApplyDTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PhyExamApplyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryList(PhyExamApplyDTO peadto) {
/* 20 */     return (new PhyExamApplyBS()).queryList(peadto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long[] saveList(PhyExamApplyDTO peadto) throws AppException {
/* 29 */     PhyExamApplyBS peabs = new PhyExamApplyBS();
/* 30 */     JSONArray jList = JSONArray.fromObject(peadto.getGrid1Data());
/* 31 */     PhyExamApplyDTO peadto1 = new PhyExamApplyDTO();
/* 32 */     int size = jList.size();
/* 33 */     Long[] array = new Long[size];
/* 34 */     peadto1.setAae001(peadto.getAae001());
/* 35 */     peadto1.setEkz044(peadto.getEkz044());
/* 36 */     if (peadto.getAkb020() != null) {
/* 37 */       peadto1.setAkb020(peadto.getAkb020());
/*    */     }
/* 39 */     for (int i = 0; i < size; i++) {
/* 40 */       JSONObject jObj = jList.getJSONObject(i);
/* 41 */       peadto1.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 42 */       array[i] = peabs.saveList(peadto1);
/*    */     } 
/* 44 */     return array;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\phyexamapply\PhyExamApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
