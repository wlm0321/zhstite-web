/*    */ package WEB.com.insigma.siis.local.module.unionrescue.personimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unionrescue.bs.PersonImportBS;
/*    */ import com.insigma.siis.local.module.unionrescue.personimport.PersonImportDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PersonImportVS
/*    */   extends VSSupport {
/*    */   public List<PersonImportDTO> check(Long aae001, String listData) throws AppException {
/* 12 */     PersonImportBS bs = new PersonImportBS();
/* 13 */     return bs.check(aae001, listData);
/*    */   }
/*    */   
/*    */   public void save(PersonImportDTO dto) throws AppException {
/* 17 */     (new PersonImportBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unionrescue\personimport\PersonImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
