/*    */ package WEB.com.insigma.siis.local.business.finance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac11;
/*    */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PerBankAccountMgmtBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<PerBankAccountDTO> search(Long aac001) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     Query query = sess.createQuery("from Ac11 a where a.aac001=:aac001 and a.aae100='1'");
/* 30 */     query.setLong("aac001", aac001.longValue());
/* 31 */     List<Ac11> listAc11 = query.list();
/* 32 */     List<PerBankAccountDTO> list = new ArrayList<PerBankAccountDTO>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 38 */     for (Ac11 i : listAc11) {
/* 39 */       PerBankAccountDTO dto = new PerBankAccountDTO();
/* 40 */       BeanUtil.propertyCopy(i, dto);
/* 41 */       list.add(dto);
/*    */     } 
/* 43 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PerBankAccountDTO BankAccDTO) throws AppException {
/* 52 */     HBSession sess = HBUtil.getHBSession();
/* 53 */     if (BankAccDTO.getAaz304().longValue() == 0L) {
/* 54 */       Ac11 ac11in = new Ac11();
/* 55 */       BeanUtil.propertyCopy(BankAccDTO, ac11in);
/* 56 */       Long aaz304 = Long.valueOf(HBUtil.getSequence("SQ_AAZ304"));
/* 57 */       ac11in.setAaz304(aaz304);
/* 58 */       sess.save(ac11in);
/*    */     } else {
/*    */       
/* 61 */       Ac11 ac11update = (Ac11)sess.load(Ac11.class, BankAccDTO.getAaz304());
/* 62 */       BeanUtil.propertyCopy(BankAccDTO, ac11update);
/* 63 */       sess.update(ac11update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\PerBankAccountMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
