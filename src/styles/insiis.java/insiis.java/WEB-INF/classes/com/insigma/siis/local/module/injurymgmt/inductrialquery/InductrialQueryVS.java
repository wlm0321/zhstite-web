/*     */ package WEB.com.insigma.siis.local.module.injurymgmt.inductrialquery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.civilmgmt.inductrialquery.InductrialQueryBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BatchAdjustDataTypeDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import com.insigma.siis.local.module.injurymgmt.inductrialquery.InductrialQueryDTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InductrialQueryVS
/*     */   extends VSSupport
/*     */ {
/*     */   public InductrialQueryDTO takeac01(Long aac001) throws AppException {
/*  40 */     InductrialQueryBS bs = new InductrialQueryBS();
/*     */     
/*  42 */     return bs.takeac01(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InductrialQueryDTO> selectquery(String filter, String filter_1) throws AppException {
/*  52 */     return (new InductrialQueryBS()).takePerson(filter, filter_1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BatchAdjustDataTypeDTO queryCodeType(String eae003, String field) throws AppException {
/*  68 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String patchUpSQL(BatchAdjustDTO batchAdjustDTO) throws AppException {
/* 139 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldInfoRegFormDTO calc(String sql) throws AppException {
/* 162 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkFamilyInfo(Long hkc001) throws AppException {
/* 174 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\inductrialquery\InductrialQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
