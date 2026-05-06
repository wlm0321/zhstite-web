/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.treatmentcover;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.abnormalunit.TreatmentstopBS;
/*    */ import com.insigma.siis.local.module.organizationmgmt.treatmentstop.TreatmentstopDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TreatmentcoverVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<TreatmentstopDTO> getAbnormalInfo(TreatmentstopDTO dto) throws AppException {
/* 21 */     TreatmentstopBS bs = new TreatmentstopBS();
/* 22 */     return bs.getAbnormalInfo(dto);
/*    */   }
/*    */   
/*    */   public void saveRecover(TreatmentstopDTO dto) throws AppException {
/* 26 */     TreatmentstopBS bs = new TreatmentstopBS();
/* 27 */     bs.saveRecover(dto);
/*    */   }
/*    */   
/*    */   public List<TreatmentstopDTO> getAbnormalInsure(TreatmentstopDTO dto) throws AppException {
/* 31 */     TreatmentstopBS bs = new TreatmentstopBS();
/* 32 */     return bs.getAbnormalInsure(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean checkKk06(Long aaz001) throws AppException {
/* 39 */     HBSession session = HBUtil.getHBSession();
/* 40 */     Query query = null;
/* 41 */     query = session.createQuery("select k from Kk06 k where aae100='1' and k.aaz001='" + aaz001 + "' and aae035 <=" + DateUtil.sysDateToNum() + " and nvl(aae036,99999999)>" + DateUtil.sysDateToNum());
/* 42 */     if (query.list().size() > 0) {
/* 43 */       return true;
/*    */     }
/* 45 */     return false;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\treatmentcover\TreatmentcoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
