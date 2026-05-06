/*    */ package WEB.com.insigma.siis.local.module.common.insuredefinitionrules;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.PersoninsurerulesBS;
/*    */ import com.insigma.siis.local.business.common.bs.PersoninsurerulesDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PersoninsurerulesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PersoninsurerulesDTO> getPersoninsureRules(String eac066, String aae140) throws AppException {
/* 19 */     PersoninsurerulesBS bs = new PersoninsurerulesBS();
/* 20 */     return bs.getInsureRules(eac066, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<PersoninsurerulesDTO> getPersonRules() throws AppException {
/* 28 */     PersoninsurerulesBS bs = new PersoninsurerulesBS();
/* 29 */     return bs.getRules();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveEa34(PersoninsurerulesDTO dto) throws AppException {
/* 37 */     PersoninsurerulesBS bs = new PersoninsurerulesBS();
/* 38 */     if (dto.getEaz130().longValue() == 0L) {
/* 39 */       bs.save(dto);
/*    */     } else {
/*    */       
/* 42 */       bs.update(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\insuredefinitionrules\PersoninsurerulesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
