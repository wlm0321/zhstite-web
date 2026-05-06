/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.common.entity.Dslw;
/*    */ import com.insigma.siis.local.common.Tax.TaxParam;
/*    */ import com.insigma.siis.local.common.Tax.TaxService;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegNewReadDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AddRegNewReadVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<AddRegNewReadDTO> checkDslw(Long aac001) throws AppException {
/* 24 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 25 */     return bs.checkDslw(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveDslw(Long aac001) throws AppException {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     TaxService tax = new TaxService();
/* 37 */     HBTransaction trans = null;
/* 38 */     trans = sess.beginTransaction();
/* 39 */     String msg = (new TaxParam()).getPerson(aac001);
/* 40 */     trans.commit();
/* 41 */     String x = tax.request(msg);
/* 42 */     String[] a = x.split("\\|");
/* 43 */     String eac151 = null;
/* 44 */     String tt = null;
/*    */     
/* 46 */     if (a != null && a.length > 0) {
/* 47 */       eac151 = a[13];
/* 48 */       tt = a[1];
/* 49 */       if (tt.equalsIgnoreCase("00")) {
/*    */         
/* 51 */         trans = sess.beginTransaction();
/* 52 */         Query query_ac01 = sess.createQuery("from Dslw a where a.aac001=:aac001 and a.flag='0' and a.eac151=:eac151");
/* 53 */         query_ac01.setLong("aac001", aac001.longValue());
/* 54 */         query_ac01.setString("eac151", eac151);
/* 55 */         Dslw dslw = query_ac01.list().get(0);
/* 56 */         dslw.setFlag("1");
/* 57 */         sess.update(dslw);
/* 58 */         trans.commit();
/*    */       } 
/*    */ 
/*    */ 
/*    */       
/* 63 */       if (!tt.equalsIgnoreCase("00"))
/* 64 */         throw new AppException("璇ヤ汉鍦ㄥ悜鍦扮◣浼犻€佺◣鍙蜂笉鎴愬姛锛?); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\AddRegNewReadVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
