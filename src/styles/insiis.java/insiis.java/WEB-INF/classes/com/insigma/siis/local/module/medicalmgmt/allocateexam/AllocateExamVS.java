/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocateexam;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateExamBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateExamDTO;
/*    */ import java.sql.SQLException;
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
/*    */ public class AllocateExamVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long aaz002;
/*    */   private Long aaz308;
/*    */   
/*    */   public List<?> query(AllocateExamDTO aedto) throws AppException {
/* 27 */     AllocateExamBS aebs = new AllocateExamBS();
/* 28 */     return aebs.query(aedto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(AllocateExamDTO aedto) throws AppException, SQLException {
/* 37 */     AllocateExamBS aebs = new AllocateExamBS();
/* 38 */     JSONArray jList = JSONArray.fromObject(aedto.getGrid1Data());
/* 39 */     aedto.setAke010bg(aedto.getAke010bg().replace("-", ""));
/* 40 */     aedto.setAke010ed(aedto.getAke010ed().replace("-", ""));
/* 41 */     for (int i = 0; i < jList.size(); i++) {
/* 42 */       JSONObject jObj = jList.getJSONObject(i);
/* 43 */       AllocateExamDTO aedto1 = new AllocateExamDTO();
/* 44 */       boolean checked = jObj.getBoolean("check");
/* 45 */       if (checked) {
/*    */         try {
/* 47 */           this.aaz002 = BusinessLogBS.initializeBusLog("K10033", "2");
/* 48 */           this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KCT4");
/* 49 */         } catch (Exception e) {
/* 50 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 52 */         aedto1.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 53 */         aedto1.setAaz002(this.aaz002);
/* 54 */         aedto1.setAaz308(this.aaz308);
/* 55 */         aedto1.setEke087(Long.valueOf(jObj.getLong("eke087")));
/* 56 */         aedto1.setEke089(Double.valueOf(jObj.getDouble("eke089")));
/* 57 */         aedto1.setEke088(Double.valueOf(jObj.getDouble("eke088")));
/* 58 */         aedto1.setEke090(Double.valueOf(jObj.getDouble("eke090")));
/* 59 */         aedto1.setAae001(Long.valueOf(jObj.getLong("aae001")));
/* 60 */         aedto1.setAke010bg(aedto.getAke010bg());
/* 61 */         aedto1.setAke010ed(aedto.getAke010ed());
/* 62 */         aebs.save(aedto1);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocateexam\AllocateExamVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
